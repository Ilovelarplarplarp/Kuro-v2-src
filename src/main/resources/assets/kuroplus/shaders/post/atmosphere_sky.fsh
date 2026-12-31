#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ Atmosphere, sky pass, drawn at half resolution: the soft part of the sky (its gradient, the sky style and the
// clouds), which has no detail finer than a few pixels, so a quarter of the pixels gives the same picture at about a
// quarter of the cost. Worked out from the view ray alone, under the ground too, so scaling it back up never bleeds
// across the skyline; skipped where no sky is near and no far terrain shows it. Out: rgb the sky, a how much of what lies behind the style and
// the clouds (the stars, the sun) shows through. The full pass adds the pixel-sharp stars and sun on top.
#define SKY_PASS
#ifdef KURO_SSO
#include <kuroplus:atmosphere.glsl>
#else
#moj_import <kuroplus:atmosphere.glsl>
#endif

bool isSky(float d) {
    return REVERSE_Z ? d <= 1e-7 : d >= 1.0 - 1e-7;
}

void main() {
    if (uHasSky < .5) {
        fragColor = vec4(0.0, 0.0, 0.0, 1.0);
        return;
    }
    // any sky within a pixel or two of this one? (the linear scale-up also reads the neighbours)
    vec2 px = 1.0 / vec2(textureSize(DepthSampler, 0));
    bool near = false;
    for (int y = -1; y <= 1; y++) for (int x = -1; x <= 1; x++) {
        near = near || isSky(texture(DepthSampler, texCoord + vec2(x, y) * px * 2.0).r);
    }
    float depth = texture(DepthSampler, texCoord).r;
    bool sky = isSky(depth);
    vec3 position = unproject(texCoord, sky ? FAR_Z : depth);
    vec3 ray = normalize(position);
    // terrain far out near the horizon, where the full pass blends the sky above the horizon into the fog
    bool band = !sky && uMode != JAPAN && uTerrainFog.y > 0.0
            && smoothstep(uTerrainFog.x, uTerrainFog.y, max(length(position.xz), abs(position.y))) * uTerrainFog.z > .001
            && 1.0 - smoothstep(.025, .38, abs(ray.y)) > .001;
    if (!near && !band) {
        fragColor = vec4(0.0, 0.0, 0.0, 1.0);
        return;
    }
    // over terrain: the sky straight above the horizon in this direction, which is what the band shows
    if (!sky) ray = normalize(vec3(ray.x, max(0.0, ray.y), ray.z));
    float facing = max(dot(ray, uSunDirection), 0.0);
    vec3 color = skyColor(ray, facing, false);
    cloudCover = 0.0;
    if (uClouds > 0.0) color = clouds(color, ray, facing);
    fragColor = vec4(skyPack(max(color, 0.0)), (1.0 - skyCover) * (1.0 - cloudCover));
}
