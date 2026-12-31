#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif

// Kuro+ Totem Spirits: the body's own skin, see-through, left where it popped its totem. The skin keeps its light
// and dark under a soft tint, its real 3D edges glow (rim light), a slow shimmer rises through it (3D noise pinned to
// the body, set back along the view ray), and at the end it lifts away in wisps from the feet up behind a bright edge.
// TextureMat (see SpiritModel.data): [0] age 0..1, seconds, opacity; [1] tint, tint strength; [2] feet, height.

#ifdef KURO_SSO
#include <minecraft:fog.glsl>
#else
#moj_import <minecraft:fog.glsl>
#endif
#ifdef KURO_SSO
#include <minecraft:dynamictransforms.glsl>
#else
#moj_import <minecraft:dynamictransforms.glsl>
#endif

uniform sampler2D Sampler0;

LOC(0) in float sphericalVertexDistance;
LOC(1) in float cylindricalVertexDistance;
#ifdef PER_FACE_LIGHTING
LOC(2) in vec4 vertexPerFaceColorBack;
LOC(3) in vec4 vertexPerFaceColorFront;
#else
LOC(2) in vec4 vertexColor;
#endif
LOC(4) in vec4 lightMapColor;
#ifndef NO_OVERLAY
LOC(5) in vec4 overlayColor;
#endif
LOC(6) in vec2 texCoord0;
LOC(7) in vec3 viewPos;
LOC(8) in vec3 viewNormal;
LOC(9) in vec3 bodyPos;
LOC(10) in float heightFrac;

LOC(0) out vec4 fragColor;

float h31(vec3 p) {
    uvec3 q = uvec3(ivec3(floor(p)) + 32768);
    uint h = q.x * 0x27d4eb2du ^ q.y * 0x165667b1u ^ q.z * 0x9e3779b9u;
    h ^= h >> 15u; h *= 0x2c1b3c6du; h ^= h >> 12u; h *= 0x297a2d39u; h ^= h >> 15u;
    return float(h >> 8u) / 16777216.0;
}

float noise3(vec3 p) {
    vec3 i = floor(p), f = p - i, s = f * f * (3.0 - 2.0 * f);
    float a = h31(i), b = h31(i + vec3(1, 0, 0)), c = h31(i + vec3(0, 1, 0)), d = h31(i + vec3(1, 1, 0));
    float e = h31(i + vec3(0, 0, 1)), f1 = h31(i + vec3(1, 0, 1)), g = h31(i + vec3(0, 1, 1)), k = h31(i + vec3(1, 1, 1));
    return mix(mix(mix(a, b, s.x), mix(c, d, s.x), s.y), mix(mix(e, f1, s.x), mix(g, k, s.x), s.y), s.z);
}

float fbm(vec3 p) {
    return noise3(p) * 0.5 + noise3(p * 2.03 + 7.1) * 0.3 + noise3(p * 4.1 + 3.3) * 0.2;
}

void main() {
    vec4 tex = texture(Sampler0, texCoord0);
    // screen derivatives before any discard
    vec3 dp1 = dFdx(viewPos), dp2 = dFdy(viewPos);
#ifdef ALPHA_CUTOUT
    if (tex.a < ALPHA_CUTOUT) discard;
#endif
#ifdef PER_FACE_LIGHTING
    vec4 shade = gl_FrontFacing ? vertexPerFaceColorFront : vertexPerFaceColorBack;
#else
    vec4 shade = vertexColor;
#endif
    float age = TextureMat[0].x, sec = TextureMat[0].y, opacity = TextureMat[0].z;
    vec3 tint = TextureMat[1].rgb;
    float tintAmount = TextureMat[1].w;

    // some resource-pack models carry zero normals: normalize() of those is NaN
    vec3 n = dot(viewNormal, viewNormal) > 1e-8 ? normalize(viewNormal) * (gl_FrontFacing ? 1.0 : -1.0)
            : normalize(cross(dp1, dp2) + vec3(0.0, 0.0, 1e-6));
    vec3 v = normalize(viewPos);
    float rim = pow(1.0 - abs(dot(n, -v)), 3.0);

    // the shimmer: rises slowly through the body, and shifts like something under glass as you turn
    float s = fbm((bodyPos + v * 0.25) * 4.0 - vec3(0.0, sec * 0.12, 0.0));
    float wisp = smoothstep(0.55, 0.85, s);

    // the real skin, with its light and dark kept under the tint
    float lum = dot(tex.rgb, vec3(0.299, 0.587, 0.114));
    vec3 skin = tex.rgb * shade.rgb * ColorModulator.rgb;
    vec3 col = mix(skin, tint * (0.45 + 0.85 * lum), tintAmount);
    // vanilla light only half applies: a spirit glows a little in the dark
    col *= mix(vec3(1.0), lightMapColor.rgb, 0.5);
    vec3 glow = mix(tint, vec3(1.0), 0.35);
    col += glow * (rim * 0.9 + wisp * 0.18);

    // at the end it lifts away in wisps from the feet up, a bright edge just ahead of the break
    float leave = smoothstep(0.55, 1.0, age);
    float hold = heightFrac * 0.6 + s * 0.4;
    if (hold < leave * 1.05) discard;
    float edge = leave > 0.0 ? 1.0 - clamp((hold - leave * 1.05) / 0.06, 0.0, 1.0) : 0.0;
    col += glow * edge * 1.2;

    float breathe = 0.9 + 0.1 * sin(sec * 2.2 + heightFrac * 5.0);
    float alpha = opacity * smoothstep(0.0, 0.05, age) * (1.0 - 0.5 * leave) * breathe;
    alpha = clamp(alpha * (1.0 + rim * 0.8) + edge * 0.4, 0.0, 1.0) * tex.a * shade.a * ColorModulator.a;

    col = pow(max(col, vec3(0.0)), vec3(0.75));
    fragColor = apply_fog(vec4(col, alpha), sphericalVertexDistance, cylindricalVertexDistance,
            FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}
