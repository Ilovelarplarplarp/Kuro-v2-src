#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

#ifdef KURO_SSO
#include <kuroplus:atmosphere.glsl>
#else
#moj_import <kuroplus:atmosphere.glsl>
#endif

// The half-resolution sky: rgb the soft sky, a how much of what lies behind it shows through (post/atmosphere_sky).
uniform sampler2D SkySampler;

void main() {
    vec2 uv = texCoord;
    vec4 original = texture(SceneSampler, uv);
    float depth = texture(DepthSampler, uv).r;
    // the far plane is depth 0 from 26.2 (reverse-Z) and 1 before it: tested as 0 alone, no pixel was ever sky on
    // 1.21.11 and 26.1, and the sky styles never replaced the sky there
    bool sky = REVERSE_Z ? depth <= 1e-7 : depth >= 1.0 - 1e-7;
    vec3 position = unproject(uv, sky ? FAR_Z : depth);
    float positionLength = length(position);
    vec3 ray = position / max(1e-6, positionLength);
    float distanceToSurface = sky ? max(uDistance * 1.75, 280.0) : positionLength;
    // Camera bob is a projection translation. Use a distant direction for sunlight on near surfaces.
    vec3 sunRay = uMode == JAPAN && !sky && distanceToSurface < 18.0 ? normalize(unproject(uv, FAR_Z)) : ray;
    float facing = max(dot(sunRay, uSunDirection), 0.0);
    float fog = fogAmount(ray, distanceToSurface, facing);
    vec3 dx = dFdx(position), dy = dFdy(position);
    // no light-scatter buffer here: treat every surface as open to the sky as far as the eye is outside
    vec4 light = !sky ? vec4(0.0, uOutside, uOutside, positionLength) : vec4(0);
    vec3 color = original.rgb;
    if (sky && uHasSky > .5) {
        // the soft sky (gradient, style, clouds) comes from the half-resolution pass; the sharp stars and the sun are
        // drawn here at full resolution, behind whatever of the style and the clouds covers them (soft.a shows through)
        vec4 soft = texture(SkySampler, uv);
        float horizonSun = pow(1.0 - clamp(ray.y, 0.0, 1.0), uMode == JAPAN ? 3.7 : 3.1);
        color = skyUnpack(soft.rgb) + (skyStars(ray) + skySun(facing, horizonSun)) * soft.a;
    } else if (!sky) {
        float z = positionLength;
        float discontinuity = max(length(dx), length(dy));
        float cleanDepth = 1.0 - smoothstep(max(.10, z * .013), max(.30, z * .035), discontinuity);
        float depthMatch = 1.0 - smoothstep(max(.19, z * .025), max(.48, z * .105), abs(z - light.a));
        float confidence = cleanDepth * depthMatch;
        color = grade(color);
        if (uLighting > 0.0) color = surfaceLight(color, ray, dx, dy, cleanDepth);
    }

    float warmFog = pow(facing, uMode == JAPAN ? 5.0 : 3.0);
    if (uMode == SNOW) warmFog *= .22;
    vec3 fogColor = mix(uFogCool, uFogWarm, warmFog);
    if (uMode == DAWN) fogColor = mix(fogColor, vec3(.62,.43,.48), .55 * (1.0 - pow(facing, 12.0)) * uLighting);
    float horizon = pow(1.0 - clamp(abs(ray.y), 0.0, 1.0), 6.0);
    float fogMix = sky ? fog * .29 * horizon * uHasSky : fog * .83;
    if (!sky && uHasSky > .5) {
        float range = max(length(position.xz), abs(position.y));
        if (uMode == JAPAN) {
            float distant = smoothstep(.68, 1.0, range / uDistance);
            if (distant > .001) {
                fogColor = mix(fogColor, skyColor(ray, facing, false), distant);
                fogMix = max(fogMix, distant);
            }
        } else if (uTerrainFog.y > 0.0) {
            // Recolor the outer band where Minecraft already blends terrain with its fog.
            float distant = smoothstep(uTerrainFog.x, uTerrainFog.y, range) * uTerrainFog.z;
            if (distant > .001) {
                float skyline = 1.0 - smoothstep(.025, .38, abs(ray.y));
                vec3 edgeColor = uMode == DAWN ? fogColor : uFogCool;
                if (uMode == SNOW) edgeColor = mix(uFogCool, uSkyTop, .62) * .90;
                if (skyline > .001) {
                    // the sky just above the horizon here, with its clouds: the sky pass works it out for this pixel
                    edgeColor = mix(edgeColor, skyUnpack(texture(SkySampler, uv).rgb), skyline);
                }
                fogColor = mix(fogColor, edgeColor, distant);
                fogMix = max(fogMix, distant);
            }
        }
    }
    color = mix(color, fogColor, fogMix);
    if (uMode == STORM && uHaze > 0.0) {
        float sinceFlash = mod(uTime, 11.5) - 8.28;
        float flash = smoothstep(-.045, 0.0, sinceFlash) * exp(-max(0.0, sinceFlash) * 13.5);
        color += vec3(.23, .30, .40) * flash * uHaze * (sky ? 1.0 : uOutside * .55);
    }
    if (!sky && uLighting > 0.0) {
        float glare = pow(facing, 34.0) * (.024 + .080 * uBloom) * light.b;
        if (uMode == JAPAN) {
            // Forward scatter survives partial source occlusion. A close wall still stays dark.
            float airPath = smoothstep(2.0, 22.0, distanceToSurface);
            glare = airPath * (glare + pow(facing, 16.0) * (.025 + .075 * uBloom));
        }
        color += uSunColor * glare * (.4 + .6 * fog) * uLighting;
    }
    if (!sky && uShafts > .001) {
        vec2 fromSun = (uv - uSunScreen.xy) * vec2(uSunScreen.z, 1);
        float beam = light.g * exp(-dot(fromSun, fromSun) * 2.05) * smoothstep(.16, .90, facing);
        float path = uMode == JAPAN ? smoothstep(1.6, 14.0, distanceToSurface) : 1.0;
        color += uSunColor * beam * uShafts * (.28 + .85 * fog) * path;
    }
    if (uBloom > 0.0) {
        // cheap bloom: lift what is already bright
        vec3 highlight = max(original.rgb - .72, 0.0) * 2.4;
        color += highlight * (1.0 - clamp(dot(color, LUMA), 0.0, 1.0)) * uBloom * .45;
    }
    vec2 q = uv * 2.0 - 1.0;
    float edge = smoothstep(.30, 1.55, dot(q,q));
    color *= 1.0 - edge * uVignette * .36;
    if (uMode == SNOW) color = mix(color, vec3(.74,.85,.96), pow(edge, 3.0) * uVignette * .10);
    fragColor = vec4(clamp(color, 0.0, 1.0), 1.0);
}
