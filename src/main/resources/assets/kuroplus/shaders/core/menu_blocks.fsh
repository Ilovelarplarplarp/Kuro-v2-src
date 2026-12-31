#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif

// Kuro+ menu village: lights the game's real block faces for a winter night. Moonlight and sky from above, a warm
// pool round every lantern and torch, windows lit from inside. The big tree is a model of its own: its needles, snow,
// fairy lights, baubles and star are painted here. tint.rgb is the block's
// colour times the corner darkening baked into the mesh; tint.a says what the face is (see KuroVillage.mesh).

uniform sampler2D Sampler0;

layout(std140) uniform MenuBlocksConfig {
    mat4 B_VP;
    vec4 B_CAM;
    vec4 B_GLOW[2];
    vec4 B_ACC;
    vec4 B_LIGHT[64];
    vec4 B_MOB[48];   // villagers and animals, two each: loop middle x z and its radii; turn, speed, start, feet height
};

LOC(0) in vec2 uv;
LOC(1) in vec4 tint;
LOC(2) in vec3 normal;
LOC(3) in vec3 world;

LOC(0) out vec4 fragColor;

#define TIME B_CAM.w
const vec3 WARM = vec3(1.0, .60, .26);

float hash3(vec3 p) {
    p = fract(p * .1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

float vnoise(vec3 p) {
    vec3 i = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash3(i), hash3(i + vec3(1, 0, 0)), f.x), mix(hash3(i + vec3(0, 1, 0)), hash3(i + vec3(1, 1, 0)), f.x), f.y),
               mix(mix(hash3(i + vec3(0, 0, 1)), hash3(i + vec3(1, 0, 1)), f.x), mix(hash3(i + vec3(0, 1, 1)), hash3(i + vec3(1, 1, 1)), f.x), f.y), f.z);
}

float awake(int place) {
    return place < 1 ? 0.0 : place <= 4 ? B_GLOW[0][place - 1] : B_GLOW[1][place - 5];
}

// how far a point is from the nearest crack in the ice: the edge between two cells, 0 on it
float crack(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    float d1 = 8.0, d2 = 8.0;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            vec2 g = vec2(x, y), o = vec2(hash3(vec3(i + g, 1.0)), hash3(vec3(i + g, 7.0)));
            float d = length(g + o - f);
            if (d < d1) { d2 = d1; d1 = d; } else if (d < d2) d2 = d;
        }
    }
    return d2 - d1;
}

void main() {
    vec4 tex = texture(Sampler0, uv);
    int code = int(tint.a * 255.0 + .5), kind = code / 16, place = code - kind * 16;
    if (kind >= 4 && kind <= 6 || kind == 8 || kind == 10) tex = vec4(1.0); // the tree and the icicles have no texture: they are painted below
    if (tex.a < .5) discard;
    vec3 n = normalize(normal);
    vec3 albedo = tex.rgb * tint.rgb;

    // the night sky from above and the moon from one side; the island's underside falls into the dark
    vec3 moon = normalize(vec3(-.5, .72, .48));
    vec3 light = vec3(.095, .13, .26) * (.5 + .5 * n.y) + vec3(.33, .43, .76) * max(dot(n, moon), 0.0);
    light *= .35 + .65 * smoothstep(B_ACC.w - 12.0, B_ACC.w - 1.0, world.y);

    vec3 view = normalize(B_CAM.xyz - world), mirrored = vec3(0.0);
    for (int i = 0; i < 64; i++) {
        vec4 l = B_LIGHT[i];
        if (l.w < 0.0) break;
        vec3 d = l.xyz - world;
        float d2 = dot(d, d);
        if (d2 > 220.0) continue;
        // wraps a little round corners, and fades to nothing at fifteen blocks
        float facing = clamp(dot(n, d) * inversesqrt(d2) * .8 + .2, 0.0, 1.0);
        light += WARM * facing * 1.35 * (1.0 + 1.1 * awake(int(l.w + .5))) * smoothstep(220.0, 30.0, d2) / (1.0 + d2 * .09);
        // ice is a mirror: the lamp seen in it
        if (kind == 9) mirrored += WARM * pow(max(dot(reflect(-d * inversesqrt(d2), n), view), 0.0), 28.0) * 1.5 * smoothstep(220.0, 20.0, d2);
    }
    vec3 col = albedo * light;

    if (kind == 1) {
        // lanterns, torches, the star: they shine with their own colour
        col = tex.rgb * (1.25 + .12 * sin(TIME * 5.0 + world.x * 9.0 + world.z * 5.0)) * (1.0 + awake(place));
    } else if (kind == 2) {
        // a window with the fire lit inside
        float flicker = .88 + .12 * sin(TIME * 2.3 + world.x * 3.1 + world.z * 4.7);
        col = mix(col, vec3(1.0, .70, .34) * (1.55 + 1.4 * awake(place)) * flicker, .88);
        // dark glazing bars: a cross and a frame on each pane
        vec2 f = abs(n.x) > .5 ? fract(world.zy) : abs(n.z) > .5 ? fract(world.xy) : fract(world.xz);
        vec2 off = abs(f - .5);
        float bar = max(max(step(off.x, .05), step(off.y, .05)), max(step(.43, off.x), step(.43, off.y)));
        col = mix(col, vec3(.06, .035, .02), bar * .9);
    } else if (kind == 3) {
        // a fairy-light bulb: warm, each twinkling at its own pace
        float h = hash3(floor(world) + 5.0);
        col = vec3(1.0, .74, .36) * (2.4 + .8 * sin(TIME * (1.2 + 2.0 * h) + h * 40.0));
    } else if (kind == 9) {
        // the frozen pond: deep teal that glows faintly from below, pale veins where it cracked, the sky at a glance
        // and the lamps mirrored in it
        float under = vnoise(vec3(world.xz * .3, TIME * .05));
        vec3 deep = mix(vec3(.03, .20, .30), vec3(.12, .55, .68), under);
        float vein = smoothstep(.07, .0, crack(world.xz * .45)) + .5 * smoothstep(.05, .0, crack(world.xz * 1.3 + 4.0));
        float glance = pow(1.0 - max(dot(n, view), 0.0), 4.0);
        col = deep * (min(light, vec3(1.2)) * .7 + .35) + vec3(.6, .95, 1.0) * vein * (.30 + .3 * light.b)
                + vec3(.10, .18, .35) * glance + mirrored;
    } else if (kind == 10) {
        // smoke: soft grey, lit a little by the night and the windows below it
        col = vec3(.58, .62, .72) * (min(light, vec3(1.0)) * .55 + .28) * (.85 + .3 * tint.g);
    } else if (kind == 11) {
        // a garland: dark needles with warm bulbs and the odd red bow among them
        vec3 g = world * 3.0, id = floor(g);
        float h = hash3(id), d = length(fract(g) - .5);
        vec3 hue = h < .72 ? vec3(.85, .12, .10) : vec3(1.0, .74, .36);
        col = albedo * light * vec3(.55, 1.0, .65) + hue * step(.55, h) * smoothstep(.24, .08, d) * (1.8 + .6 * sin(TIME * 2.0 + h * 30.0));
    } else if (kind == 8) {
        // an icicle: pale ice, bright at its edges, the moon catching it
        float edge = pow(1.0 - max(dot(n, view), 0.0), 2.0);
        col = vec3(.55, .78, .95) * (min(light, vec3(1.2)) * .9 + .20) + vec3(.7, .9, 1.0) * edge * .45
                + vec3(1.0) * pow(max(dot(reflect(-moon, n), view), 0.0), 30.0) * .6;
    } else if (kind == 4) {
        // the big tree's boughs: v runs from a tier's top (0) to its rim (1)
        float tier = floor(tint.r * 255.0 / 16.0 + .5), v = uv.y, under = step(.5, tint.b);
        float fine = vnoise(world * vec3(19.0, 3.0, 19.0)), broad = vnoise(world * .9 + tier * 3.1);
        vec3 alb = mix(vec3(.02, .09, .05), vec3(.09, .30, .14), fine * .6 + broad * .4);
        alb *= mix(.3, 1.0, smoothstep(0.0, .4, v)) * (1.0 - .6 * under); // dark under the tier above
        // snow lies in drifts on the boughs and frosts their tips
        float snow = smoothstep(.66, .78, vnoise(world * vec3(1.7, 1.1, 1.7) + 11.0) * .7 + n.y * .25 + .12) * smoothstep(.12, .4, v);
        snow = max(snow, smoothstep(.93, 1.0, v) * .4) * (1.0 - under);
        alb = mix(alb, vec3(.80, .87, 1.0), snow);
        col = alb * (min(light, vec3(1.1)) * 1.3 + mix(B_ACC.rgb, vec3(1.0), .5) * (.10 + .2 * awake(place)));
        // fairy lights: a bulb to a cell, the rows staggered, about a block apart at the rim
        float cells = max(6.0, floor(tint.g * 255.0 / 32.0 * 6.283 + .5));
        vec2 gp = vec2(uv.x * cells, v * 3.0);
        gp.x += .5 * mod(floor(gp.y), 2.0);
        vec2 id = vec2(mod(floor(gp.x), cells), floor(gp.y));
        float h = hash3(vec3(id, tier + 3.0)), pick = fract(h * 37.0);
        vec2 f = (fract(gp) - .5) * vec2(1.0, 1.25) + (vec2(h, fract(h * 17.0)) - .5) * .35;
        float d = length(f);
        vec3 hue = pick < .4 ? B_ACC.rgb : pick < .65 ? vec3(1.0, .95, .85) : pick < .85 ? vec3(.25, .45, 1.0) : WARM;
        float twinkle = .55 + .45 * sin(TIME * (1.5 + 2.0 * fract(h * 91.0)) + h * 60.0);
        col += hue * step(.25, h) * (1.0 - under) * twinkle * (1.0 + awake(place))
                * (smoothstep(.12, .05, d) * 2.6 + (.05 + alb * .9) * exp(-d * d * 20.0));
    } else if (kind == 5) {
        // the star: gold that shines by itself, its facets catching the eye differently
        vec3 eye = normalize(B_CAM.xyz - world);
        col = vec3(1.0, .80, .34) * (1.0 + .9 * abs(dot(n, eye))) * (1.0 + .12 * sin(TIME * 3.0)) * (1.0 + .6 * awake(place));
    } else if (kind == 6) {
        // a bauble: coloured glass with the moon and the tree's lights glinting in it
        vec3 eye = normalize(B_CAM.xyz - world);
        float rim = pow(1.0 - max(dot(n, eye), 0.0), 3.0);
        col = tint.rgb * (light * 1.3 + .22 + .25 * awake(place)) + vec3(.9) * pow(max(dot(reflect(-moon, n), eye), 0.0), 40.0)
                + WARM * .8 * pow(max(dot(reflect(-eye, n), vec3(0.0, -1.0, 0.0)), 0.0), 6.0) * .5 + vec3(.25, .35, .6) * rim;
    }

    // the Play clearing wakes under the mouse: bands of blue light run through the powder; the pond shimmers under
    // its ice for More
    if (kind == 0 && place == 1 && n.y > .5) col += vec3(.25, .55, 1.0) * pow(.5 + .5 * sin(dot(world.xz, vec2(.9, .55)) * 1.3 - TIME * 4.0), 6.0) * awake(place) * .9 * smoothstep(30.0, 60.0, length(world - B_CAM.xyz));
    if (kind == 9) col += vec3(.3, .9, 1.0) * pow(.5 + .5 * sin(dot(world.xz, vec2(.5, 1.0)) * 1.7 - TIME * 3.0 + 4.0 * vnoise(world * .4)), 4.0) * awake(place) * .8 * smoothstep(30.0, 60.0, length(world - B_CAM.xyz));

    // far things take on the night
    float dist = length(world - B_CAM.xyz);
    col = mix(col, vec3(.02, .035, .08), 1.0 - exp(-max(dist - 60.0, 0.0) * .0022));
    // bright pools roll off instead of burning out to white, and keep their colour
    col *= 1.2 / (1.0 + .65 * max(col.r, max(col.g, col.b)));
    fragColor = vec4(pow(max(col, 0.0), vec3(.78)), 1.0);
}
