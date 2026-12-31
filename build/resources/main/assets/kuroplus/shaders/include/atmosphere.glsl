// Kuro+ Atmosphere, shared by post/atmosphere (the full pass) and post/atmosphere_sky (the half-resolution sky).

// Kuro+ Atmosphere: sky, clouds, height fog, grading and vignette over the finished world image.
// Ported to the 26.2 renderer from the Atmosphere mod's atmosphere.fsh. The blur, bloom and shadow-map
// inputs of the original are not available here, so those terms use neutral values.

#ifndef SKY_PASS
// not in the sky pass, which never reads the scene (26.3 refuses a declared sampler that is not read)
uniform sampler2D SceneSampler;
#endif
uniform sampler2D DepthSampler;

layout(std140) uniform AtmosphereConfig {
    mat4 InvViewProj;
    vec4 A_SkyTop;      // rgb, w mode
    vec4 A_SkyHorizon;  // rgb, w time
    vec4 A_FogCool;     // rgb, w view distance
    vec4 A_FogWarm;     // rgb, w outside (sky light at the eye, 0..1)
    vec4 A_SunColor;    // rgb, w has sky
    vec4 A_SunDir;      // xyz, w density
    vec4 A_SunScreen;   // xy sun on screen, z aspect, w scatter height
    vec4 A_P0;          // shafts, camera y, lighting, haze
    vec4 A_P1;          // grade, vignette, clouds, bloom
    vec4 A_P2;          // z-zero-to-one, terrain fog start, end, amount
    vec4 A_Aurora;      // sky style: main rgb, w strength (0 = none)
    vec4 A_Aurora2;     // x sky time, y style
    vec4 A_Aurora3;     // second rgb
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
#else
in vec2 texCoord;
#endif
#ifdef KURO_SSO
layout(location = 0) out vec4 fragColor;
#else
out vec4 fragColor;
#endif

#define uMode int(A_SkyTop.w + 0.5)
#define uSkyTop A_SkyTop.rgb
#define uSkyHorizon A_SkyHorizon.rgb
#define uTime A_SkyHorizon.w
#define uFogCool A_FogCool.rgb
#define uDistance A_FogCool.w
#define uFogWarm A_FogWarm.rgb
#define uOutside A_FogWarm.w
#define uSunColor A_SunColor.rgb
#define uHasSky A_SunColor.w
#define uSunDirection A_SunDir.xyz
#define uDensity A_SunDir.w
#define uSunScreen A_SunScreen
#define uScatterHeight A_SunScreen.w
#define uShafts A_P0.x
#define uCameraY A_P0.y
#define uLighting A_P0.z
#define uHaze A_P0.w
#define uGrade A_P1.x
#define uVignette A_P1.y
#define uClouds A_P1.z
#define uBloom A_P1.w
#define uSoftness 0.0
#define uTerrainFog A_P2.yzw

const int DAWN = 0, DUST = 1, SNOW = 2, EMBERS = 3, JAPAN = 4, AUTUMN = 5, STORM = 6, NIGHT = 7, AURORA = 8;

const vec3 LUMA = vec3(.2126, .7152, .0722);

float hash2(vec2 p) {
    vec3 h = fract(vec3(p.xyx) * .1031);
    h += dot(h, h.yzx + 33.33);
    return fract((h.x + h.y) * h.z);
}

float noise(vec2 p) {
    vec2 cell = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash2(cell), hash2(cell + vec2(1, 0)), f.x),
               mix(hash2(cell + vec2(0, 1)), hash2(cell + vec2(1)), f.x), f.y);
}

float cloudNoise(vec2 p) {
    // Long, soft cloud bands read as high cirrus in clear weather presets.
    if (uMode != STORM) p.y *= .48;
    mat2 turn = mat2(.80, .60, -.60, .80);
    return noise(p) * .57 + noise(turn * p * 2.03 + 17.0) * .29
        + noise(turn * turn * p * 4.19 - 13.0) * .14;
}

vec3 unproject(vec2 point, float depth) {
    float z = A_P2.x > 0.5 ? depth : depth * 2.0 - 1.0;
    vec4 p = InvViewProj * vec4(point * 2.0 - 1.0, z, 1.0);
    return p.xyz / p.w;
}

// ---- Sky styles (Sky mode): drawn on the dome from the ray alone, animated by their own clock.
#define SKY_T A_Aurora2.x
#define SKY_STYLE int(A_Aurora2.y + 0.5)
#define SKY_A A_Aurora.rgb
#define REVERSE_Z (A_Aurora2.z > 0.5)
#define FAR_Z (REVERSE_Z ? 2e-5 : 1.0 - 2e-5)
#define SKY_B A_Aurora3.rgb
const vec3 SKY_ANCHOR = vec3(.3306, .5196, -.7879);
// How much of the sky behind it the current style hides (0 none, 1 all), set by skyStyle, and how much the clouds
// hide, set by clouds. The half-resolution sky pass hands on what shows through, so the full-resolution stars and
// sun sit behind the style and the clouds as before.
float skyCover = 0.0;
// The sky pass target holds 0..1 per channel; the sky goes past 1 near bright glows (the final clamp comes after the
// vignette). c / (1 + c) packs any brightness in, keeping full precision in the dark.
vec3 skyPack(vec3 c) { return c / (1.0 + c); }
vec3 skyUnpack(vec3 e) { e = min(e, vec3(.998)); return e / (1.0 - e); }
float cloudCover = 0.0;

float skyFbm(vec2 p) {
    mat2 turn = mat2(.80, .60, -.60, .80);
    float sum = 0.0, amp = .5;
    for (int i = 0; i < 4; i++) {
        sum += amp * noise(p);
        p = turn * p * 2.03 + 11.0;
        amp *= .5;
    }
    return sum;
}

// Flat coordinates around the anchor direction; z is how far the ray faces it.
vec3 skyAround(vec3 ray) {
    vec3 u = normalize(cross(SKY_ANCHOR, vec3(0.0, 1.0, 0.0)));
    vec3 v = cross(u, SKY_ANCHOR);
    float facing = dot(ray, SKY_ANCHOR);
    return vec3(vec2(dot(ray, u), dot(ray, v)) / max(facing, .05), facing);
}

// One curtain footprint on the ground plan: thin wavy lines, lit in vertical streaks, in drifting patches.
float auroraCurtain(vec2 p, float t) {
    float bend = noise(p * .16 + vec2(t * .021, 0.0)) * 7.0 + sin(p.x * .23 + t * .05) * 1.6;
    float line = (p.y + bend) * .11;
    float d = abs(fract(line) - .5) / .11;
    float ribbon = exp(-d * d * 1.1);
    float along = p.x * 3.4 + bend * 1.7 + floor(line) * 31.0;
    float streak = .25 + .75 * noise(vec2(along, t * .22));
    streak *= .45 + .55 * noise(vec2(along * 3.7, t * .37 + 7.0));
    float patches = smoothstep(.22, .55, noise(p * .055 + vec2(-t * .013, floor(line) * 5.0)));
    return ribbon * streak * patches;
}

// Curtains hang in a slab of sky: each step up the slab reads the same footprint, bright at the hem and
// fading upward, which is what draws the vertical rays.
vec3 skyAurora(vec3 ray) {
    if (ray.y < .04) return vec3(0.0);
    float t = SKY_T;
    float sum = 0.0;
    // each pixel starts its steps at its own offset: the steps then show as fine grain, not as bands
    float jitter = hash2(ray.xz * 913.0 + ray.y * 71.0);
    for (int i = 0; i < 24; i++) {
        float f = (float(i) + jitter) / 24.0;
        vec2 p = ray.xz * ((7.0 + f * 13.0) / ray.y);
        sum += auroraCurtain(p, t) * exp(-f * 2.3) * smoothstep(0.0, .07, f);
    }
    float pulse = .86 + .14 * sin(t * .6 + ray.x * 3.0);
    return SKY_A * sum * .34 * pulse * smoothstep(.04, .20, ray.y);
}

vec3 skyGlow(vec3 color, vec3 ray) {
    vec3 a = skyAround(ray);
    float r2 = a.z > 0.0 ? dot(a.xy, a.xy) : 9.0;
    float breathe = .92 + .08 * sin(SKY_T * .7);
    float wide = exp(-r2 * 1.1) * breathe;
    color = mix(color, SKY_A * (.20 + .55 * wide), .78);
    skyCover = .78;
    color += mix(SKY_A, vec3(1.0), .65) * exp(-r2 * 16.0 / breathe) * .55;
    return color + SKY_B * exp(-r2 * 4.0) * .16;
}

vec3 skyNebula(vec3 color, vec3 ray) {
    float t = SKY_T;
    vec2 p = ray.xz / (max(ray.y, 0.0) + .40) * 1.5;
    vec2 q = p + vec2(skyFbm(p + vec2(t * .020, 0.0)), skyFbm(p + vec2(5.2, -t * .016))) * 1.3;
    float gas = skyFbm(q * 1.35);
    float lanes = skyFbm(q * 2.6 + 9.0);
    vec3 tint = mix(SKY_A, SKY_B, smoothstep(.30, .70, skyFbm(q * .7 + 3.0)));
    float rise = smoothstep(0.0, .22, ray.y);
    color += tint * smoothstep(.34, .80, gas) * (.35 + .65 * lanes) * .85 * rise;
    return color + vec3(1.0) * pow(smoothstep(.62, .92, gas), 3.0) * .22 * rise;
}

vec3 skyVortex(vec3 color, vec3 ray) {
    vec3 a = skyAround(ray);
    if (a.z <= 0.0) return color;
    float r = length(a.xy);
    float angle = atan(a.y, a.x) + 2.2 / (r + .35) - SKY_T * .16;
    vec2 swirl = vec2(cos(angle), sin(angle)) * (1.3 + r * 1.9);
    float gas = skyFbm(swirl + r * 2.4);
    vec3 tint = mix(SKY_B, SKY_A, smoothstep(.30, .72, gas));
    float fade = exp(-r * .95);
    color = mix(color, tint * (.10 + .95 * smoothstep(.28, .78, gas)), fade * .92);
    skyCover = fade * .92;
    return color + mix(SKY_A, vec3(1.0), .5) * exp(-r * r * 34.0) * .6;
}

vec3 skyGalaxy(vec3 color, vec3 ray) {
    vec3 a = skyAround(ray);
    if (a.z <= 0.0) return color;
    vec2 uv = vec2(a.x * .86 + a.y * .50, (a.y * .86 - a.x * .50) * 1.9);
    float r = length(uv);
    float angle = atan(uv.y, uv.x) - SKY_T * .045;
    float arms = pow(.5 + .5 * cos(2.0 * (angle + log(r + .03) * 3.1)), 2.2);
    float dust = skyFbm(vec2(cos(angle), sin(angle)) * (2.0 + r * 7.0));
    float disc = exp(-r * 3.3) * (.16 + arms) * (.55 + .75 * dust);
    color += mix(SKY_B, SKY_A, smoothstep(.0, .55, r)) * disc * 1.25;
    float grain = hash2(floor(uv * 190.0));
    color += vec3(1.0) * step(.985, grain) * arms * exp(-r * 3.0) * (.6 + .4 * sin(SKY_T * 2.0 + grain * 90.0));
    return color + mix(SKY_B, vec3(1.0), .75) * exp(-r * r * 85.0) * .95;
}

vec3 skyBlackHole(vec3 color, vec3 ray) {
    vec3 a = skyAround(ray);
    if (a.z <= 0.0) return color;
    float t = SKY_T;
    float r = length(a.xy);
    const float HOLE = .15;
    color += SKY_A * exp(-r * 4.2) * .30;
    // the disc lies almost edge on; its near half crosses in front of the hole
    float e = length(vec2(a.x, a.y * 3.6 + a.x * .35));
    float angle = atan(a.y * 3.6 + a.x * .35, a.x) - t * .45;
    float gas = skyFbm(vec2(cos(angle), sin(angle)) * 2.6 + e * 9.0);
    float disc = smoothstep(.19, .25, e) * (1.0 - smoothstep(.42, .74, e)) * (.35 + .9 * gas);
    disc *= 1.0 + .65 * a.x / max(e, .05);
    bool front = a.y * 3.6 + a.x * .35 < 0.0;
    color *= smoothstep(HOLE * .93, HOLE * 1.02, r);
    skyCover = 1.0 - smoothstep(HOLE * .93, HOLE * 1.02, r);
    // light bent over the top of the hole
    float halo = exp(-pow((r - HOLE * 1.10) / .013, 2.0)) + exp(-pow((r - HOLE * 1.55) / .05, 2.0)) * .35 * (.6 + .4 * gas);
    color += mix(SKY_B, vec3(1.0), .6) * halo * .95;
    if (front || r > HOLE) color += mix(SKY_B, mix(SKY_A, vec3(1.0), .5), smoothstep(.2, .9, disc)) * disc * 1.1;
    return color;
}

vec3 skyPlanet(vec3 color, vec3 ray) {
    vec3 a = skyAround(ray);
    if (a.z <= 0.0) return color;
    float t = SKY_T;
    const float R = .36;
    float r = length(a.xy);
    vec3 light = normalize(vec3(-.62, .42, .66));
    // ring, tilted; the far half goes behind the planet
    vec2 tilt = vec2(a.x * .94 + a.y * .34, (a.y * .94 - a.x * .34) * 3.8);
    float e = length(tilt) / R;
    float ring = smoothstep(1.32, 1.40, e) * (1.0 - smoothstep(2.05, 2.15, e)) * (.45 + .55 * noise(vec2(e * 34.0, 0.0)));
    ring *= .82 + .18 * sin(e * 60.0 + t * .3);
    vec3 ringColor = mix(SKY_B, vec3(1.0), .35) * ring * .75;
    if (tilt.y > 0.0) color += ringColor * step(R, r);
    color += SKY_A * exp(-max(r - R, 0.0) * 15.0) * .55 * (.35 + .65 * max(dot(normalize(vec3(a.xy, .2)), light), 0.0));
    if (r < R) {
        vec3 n = vec3(a.xy / R, sqrt(1.0 - r * r / (R * R)));
        float lon = atan(n.x, n.z) + t * .035;
        float bands = skyFbm(vec2(lon * 1.9, n.y * 5.5 + skyFbm(vec2(lon * 3.0, n.y * 3.0)) * 1.4));
        vec3 ground = mix(SKY_B * .55, SKY_A, smoothstep(.30, .72, bands));
        float lit = max(dot(n, light), 0.0);
        vec3 globe = ground * (.035 + lit) + SKY_A * pow(1.0 - n.z, 3.0) * lit * .8;
        color = mix(color, globe, smoothstep(R, R * .985, r));
        skyCover = smoothstep(R, R * .985, r);
    }
    if (tilt.y <= 0.0) {
        color = mix(color, ringColor + color * (1.0 - ring * .8), 1.0);
        skyCover = 1.0 - (1.0 - skyCover) * (1.0 - ring * .8);
    }
    return color;
}

vec3 skySunset(vec3 color, vec3 ray) {
    float t = SKY_T;
    float h = clamp(ray.y, 0.0, 1.0);
    float toward = dot(normalize(ray.xz + 1e-5), normalize(SKY_ANCHOR.xz));
    vec3 band = mix(SKY_A, SKY_B, smoothstep(0.0, .34, h));
    color = mix(band * (.40 + .40 * max(toward, 0.0)), color, smoothstep(.16, .80, h));
    skyCover = 1.0 - smoothstep(.16, .80, h);
    float sun = exp(-h * 11.0) * pow(max(toward, 0.0), 5.0);
    color += mix(SKY_A, vec3(1.0, .95, .85), .6) * sun * (1.0 + .06 * sin(t * 1.3)) * .55;
    vec2 p = vec2(atan(ray.z, ray.x) * 2.2 + t * .012, h * 13.0);
    float streaks = smoothstep(.50, .78, skyFbm(p)) * smoothstep(.02, .12, h) * (1.0 - smoothstep(.28, .55, h));
    skyCover = 1.0 - (1.0 - skyCover) * (1.0 - streaks * .7);
    return mix(color, mix(SKY_B * .35, SKY_A * 1.15, .5 + .5 * toward), streaks * .7);
}

vec3 skyStyle(vec3 color, vec3 ray) {
    float glow = A_Aurora.w;
    if (glow <= 0.0) return color;
    int style = SKY_STYLE;
    vec3 styled = color;
    if (style == 0) styled = color + skyAurora(ray);
    else if (style == 1) styled = skyGlow(color, ray);
    else if (style == 2) styled = skyNebula(color, ray);
    else if (style == 3) styled = skyGalaxy(color, ray);
    else if (style == 4) styled = skyBlackHole(color, ray);
    else if (style == 5) styled = skyPlanet(color, ray);
    else if (style == 6) styled = skySunset(color, ray);
    else styled = skyVortex(color, ray);
    skyCover *= glow;
    return mix(color, styled, glow);
}

// A continuous direction-space cloud field has no slab endpoints to cut a
// viewport-sized arc. Layered octaves provide broad moving banks and soft wisps.
vec3 clouds(vec3 sky, vec3 ray, float facing) {
    bool storm = uMode == STORM;
    bool heavy = storm;
    vec2 wind = vec2(.72, .26) * uTime * (heavy ? .19 : .08);
    vec2 p;
    if (storm) {
        // Wide, broken stratus banks follow the dome instead of ending at a screen-space slab.
        p = vec2(dot(ray.xz, vec2(.84, .54)) * 3.0 + ray.y * .72,
            ray.y * 5.8 + dot(ray.xz, vec2(-.54, .84)) * .82) + wind * vec2(1.0, .35);
    } else {
        p = ray.xz * vec2(6.2, 7.4) + ray.y * vec2(1.25, -.82) + wind;
        p.y *= heavy ? .40 : .48;
    }
    float broad = cloudNoise(p);
    float detail = cloudNoise(p * 2.15 + vec2(17.3, -9.1));
    float field = broad * .76 + detail * .24;
    if (storm) {
        float strata = .5 + .5 * sin((ray.y * 7.2 + (broad - .5) * 3.1
            + (detail - .5) * .97) * 3.14159);
        field = broad * .49 + detail * .29 + strata * .22;
    }
    float threshold = storm ? .48 : uMode == SNOW ? .36
        : uMode == NIGHT ? .61 : uMode == AURORA ? .66 : uMode == JAPAN ? .64 : uMode == AUTUMN ? .65 : .45;
    float cover = smoothstep(threshold - .12, threshold + (storm ? .18 : .22), field);
    if (storm) cover = mix(.37, 1.0, cover);
    float skyFade = heavy ? 1.0 : 1.0 - .42 * smoothstep(.72, .99, max(ray.y, 0.0));
    float strength = storm ? 1.12 : uMode == SNOW ? .76
        : uMode == JAPAN ? .55 : uMode == AUTUMN ? .43 : uMode == NIGHT ? .24 : uMode == AURORA ? .16 : .50;
    float opacity = clamp(cover * strength * skyFade * uClouds, 0.0, .92);

    float relief = field - cloudNoise(p + uSunDirection.xz * .34);
    float ridge = clamp((storm ? .13 : .44) + relief * (storm ? 1.08 : .70)
        + (detail - .5) * (storm ? .48 : .36), 0.0, 1.0);
    vec3 underside = storm ? vec3(.024, .032, .052)
        : uMode == SNOW ? vec3(.43, .49, .59)
        : mix(uSkyTop, vec3(.48, .49, .58), .38);
    vec3 lit = storm ? vec3(.26, .32, .43) : uMode == SNOW
        ? mix(vec3(.68, .74, .82), uSunColor, .20) : mix(vec3(.83, .88, .94), uSunColor, .33);
    if (uMode == EMBERS) lit *= vec3(.88, .33, .12);
    if (uMode == JAPAN) lit = mix(lit, vec3(.43, .27, .64), .66);
    if (uMode == NIGHT) lit = mix(underside, vec3(.27, .37, .64), .60);
    if (uMode == AURORA) lit = mix(underside, vec3(.30, .34, .43), .60);
    vec3 cloud = mix(underside, lit, ridge) + uSunColor * pow(facing, 7.0) * (storm ? .008 : heavy ? .07 : .13);
    cloudCover = opacity;
    return mix(sky, cloud, opacity);
}

// Pixel-sharp stars: drawn at full resolution even where the rest of the sky comes from the half-resolution pass.
vec3 skyStars(vec3 ray) {
    if (uMode != JAPAN && uMode != NIGHT && uMode != AURORA) return vec3(0.0);
    vec2 p = vec2(atan(ray.z, ray.x), asin(clamp(ray.y, -1.0, 1.0))) * 220.0;
    float seed = hash2(floor(p));
    float star = (1.0 - smoothstep(.028, .105, length(fract(p) - .5))) * smoothstep(.958, 1.0, seed);
    float twinkle = .78 + .22 * sin(uTime * 1.7 + seed * 83.0);
    return vec3(.86, .83, 1.0) * star * twinkle * smoothstep(.04, .22, ray.y) * .6;
}

// The sun disc (sharp) and its halo. None in the Aurora sky mode, the only mode with sky styles.
vec3 skySun(float facing, float horizon) {
    float disc = smoothstep(.99917, .99965, facing);
    float halo = pow(facing, 92.0) * (.12 + .26 * uBloom) + pow(facing, 22.0) * (.031 + .105 * uBloom);
    float visibleSun = uMode == SNOW || uMode == STORM || uMode == AURORA ? 0.0 : 1.0;
    if (uMode == JAPAN) return uSunColor * (disc * .45 + halo * .83);
    float warmScatter = uMode == DAWN ? pow(facing, 38.0) * horizon * .09 * uLighting : 0.0;
    return uSunColor * (disc * .37 + halo + warmScatter) * visibleSun;
}

vec3 skyColor(vec3 ray, float facing, bool solarCore) {
    float horizon = pow(1.0 - clamp(ray.y, 0.0, 1.0), uMode == JAPAN ? 3.7 : 3.1);
    vec3 color = mix(uSkyTop, uSkyHorizon, horizon);
    if (uMode == JAPAN) {
        float middle = horizon * (1.0 - horizon) * 2.2;
        color = mix(color, vec3(.47,.34,.68), middle);
        color += uSunColor * pow(facing, 18.0) * (.032 + .08 * uBloom) * (.35 + .65 * horizon);
    }
    if (uMode == DAWN) {
        float light = pow(facing, 9.0);
        vec3 rose = mix(vec3(.61,.40,.47), uSkyHorizon, .26);
        color = mix(color, rose, horizon * (.83 - .42 * light) * uLighting);
    }
    if (uMode == EMBERS) {
        float glow = pow(facing, 3.4) * pow(horizon, .52);
        color = mix(vec3(.125,.038,.061), vec3(.36,.095,.068), horizon * .65);
        color += vec3(.81,.25,.041) * glow * .84;
    }
    if (uMode == SNOW) color = mix(color, vec3(.56, .64, .75), .34);
    if (solarCore) color += skyStars(ray);
    skyCover = 0.0;
#ifdef SKY_PASS
    // the styles live only in the half-resolution pass: in the full pass their code alone (even unused) slows every pixel
    if (uMode == AURORA) color = skyStyle(color, ray);
#endif
    if (solarCore) color += skySun(facing, horizon);
    return color;
}

float heightIntegral(float height, float scale) {
    return height < 0.0 ? height : scale * (1.0 - exp(-height / scale));
}

float fogAmount(vec3 ray, float distanceToSurface, float facing) {
    float distance = min(distanceToSurface, max(72.0, uDistance));
    float start = 4.0;
    float amount = uMode == DAWN ? uDensity * .89 : uHaze * .38;
    if (uMode == STORM) amount *= 1.42;
    if (uMode == SNOW) amount *= .97;
    if (uMode == NIGHT || uMode == AURORA) amount *= .55;
    if (amount <= 0.0) return 0.0;
    float scale = uMode == STORM ? 15.0 : 22.0;
    float rise = ray.y * distance;
    float eyeHeight = uMode == DAWN ? uCameraY - uScatterHeight : -4.0;
    // Analytical average of an exponential layer with constant density below its base.
    float layer = abs(rise) < .08 ? exp(-max(eyeHeight + rise * .5, 0.0) / scale)
        : (heightIntegral(eyeHeight + rise, scale) - heightIntegral(eyeHeight, scale)) / rise;
    float optical = .065 + .30 * clamp(layer, 0.0, 1.0);
    float lighting = uMode == JAPAN ? .84 : .36 + .64 * uOutside;
    float extinction = max(0.0, distance - start) * optical * amount * lighting;
    float extinctionScale = uMode == STORM ? .025 : uMode == SNOW ? .022 : .018;
    return 1.0 - exp(-extinction * extinctionScale * (1.0 + .12 * facing));
}

vec3 grade(vec3 color) {
    vec3 tint = vec3(1);
    if (uMode == DUST) tint = vec3(1.10, 1.025, .86);
    if (uMode == SNOW) tint = vec3(.87, .94, 1.055);
    if (uMode == EMBERS) tint = vec3(.68, .48, .65);
    if (uMode == JAPAN) tint = vec3(1.06, .97, 1.06);
    if (uMode == AUTUMN) tint = vec3(1.12, 1.036, .78);
    if (uMode == STORM) {
        float green = smoothstep(.016,.12, color.g - color.r) * smoothstep(.02,.14, color.g - color.b);
        tint = mix(vec3(.88,.90,.91), vec3(1.10,.96,.40), green);
    }
    if (uMode == NIGHT) {
        float luminance = dot(color, LUMA);
        vec3 moon = vec3(.34,.51,1.08) * luminance;
        float warmth = smoothstep(.13,.38,color.r - color.b) * smoothstep(.38,.78,luminance) * .44;
        return mix(color, mix(moon, color, warmth), uGrade * .86);
    }
    if (uMode == AURORA) {
        float luminance = dot(color, LUMA);
        return mix(color, mix(vec3(.60,.69,.88) * luminance, color, .30), uGrade * .80);
    }
    return mix(color, color * tint, uGrade);
}

vec3 surfaceLight(vec3 color, vec3 ray, vec3 dx, vec3 dy, float cleanDepth) {
    float luminance = dot(color, LUMA);
    vec3 normal = cross(dx, dy);
    normal *= inversesqrt(max(1e-18, dot(normal, normal)));
    if (dot(ray, normal) > 0.0) normal = -normal;
    float diffuse = max(0.0, dot(normal, uSunDirection));
    float upward = max(normal.y, 0.0);
    vec3 cool = uMode == NIGHT || uMode == AURORA ? vec3(.62,.77,1.13)
        : uMode == JAPAN ? vec3(.81,.81,1.07) : vec3(.78,.87,1.035);
    if (uMode == STORM) cool = vec3(.85,.89,.93);
    vec3 warm = mix(vec3(1), uSunColor, .41) + vec3(.31);
    float skyLight = smoothstep(.045, .34, luminance) * uHasSky;
    float source = uMode == STORM || uMode == SNOW ? .27 : uMode == NIGHT || uMode == AURORA ? .36 : 1.0;
    float directional = (.58 * diffuse + .42 * upward) * source;
    color *= mix(vec3(1), mix(cool, warm, directional), skyLight * uLighting * cleanDepth);
    float contrast = 1.0 + (.17 - .10 * luminance) * uLighting;
    return max(vec3(0), (color - luminance) * contrast + luminance);
}

