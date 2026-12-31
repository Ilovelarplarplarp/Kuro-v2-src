#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif
// Kuro+ Death Effects on the real model: the body's own texture, worked out per pixel.
//   0 Decay      it rots green-brown, slumps into a puddle and soaks into the ground
//   1 Dissolve   breaks away from the feet up, a glowing edge just ahead of the break
//   2 Explosion  heats white-hot and flickers, then its pieces blast out, charred
//   3 Soul       pales into a ghost of the chosen colour and fades away from the feet up
//   4 Ash        a burn line runs down the body, charring it, with embers on the line
//   5 Shards     (unused in game: Shards keeps its glass-shard particle body) turns to glass, cracks of light
//   6 Frost      ice creeps over it from head to toe behind a white rime line, cracks, then the particle shards take over
// TextureMat: [0] progress, seconds, style, length; [1] colour (black: the style's own), hold (see death.vsh).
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
LOC(7) in vec3 bodyPos;
LOC(8) in float heightFrac;
LOC(9) flat in float piece;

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

// a thin bright band where x is near 0
float band(float x, float width) {
    return exp(-x * x / (width * width));
}

void main() {
    vec4 tex = texture(Sampler0, texCoord0);
#ifdef ALPHA_CUTOUT
    if (tex.a < ALPHA_CUTOUT) discard;
#endif
#ifdef PER_FACE_LIGHTING
    vec4 shade = gl_FrontFacing ? vertexPerFaceColorFront : vertexPerFaceColorBack;
#else
    vec4 shade = vertexColor;
#endif
    float t = TextureMat[0].x, sec = TextureMat[0].y;
    int style = int(TextureMat[0].z + 0.5);
    float hold = TextureMat[1].w;
    vec3 tint = TextureMat[1].rgb;
    // no colour given: each style's own (the same as DeathParticles' natural colours)
    if (dot(tint, vec3(1.0)) < 0.001) {
        tint = style == 0 ? vec3(0.42, 0.54, 0.18) : style == 1 ? vec3(0.49, 0.95, 1.0) : style == 2 ? vec3(1.0, 0.54, 0.12)
                : style == 3 ? vec3(0.5, 0.91, 1.0) : style == 4 ? vec3(1.0, 0.42, 0.11) : style == 5 ? vec3(0.56, 0.8, 1.0) : vec3(0.62, 0.86, 1.0);
    }

    vec3 base = tex.rgb * shade.rgb * ColorModulator.rgb;
    vec3 light = lightMapColor.rgb;
    vec3 n3 = bodyPos * 7.0;
    float n = fbm(n3);
    float hf = clamp(heightFrac + (n - 0.5) * 0.1, 0.0, 1.0);
    vec3 col = base;
    vec3 glow = vec3(0.0);
    float b = style == 2 ? max(0.04, hold) : style == 5 ? hold * (0.6 + 0.4 * piece) : 0.46;

    if (style == 6) {
        // Frost: the rime line runs from the head to the feet; above it the body is ice
        float line = 1.02 * (1.0 - smoothstep(0.0, 0.34, t));
        float frozen = smoothstep(line - 0.015, line + 0.015, hf);
        vec3 ice = mix(tint, vec3(0.85, 0.95, 1.0), 0.45);
        float rime = pow(fbm(n3 * 3.1 + 11.0), 2.0);
        vec3 frost = mix(base * 0.35 + ice * 0.7, vec3(0.92, 0.98, 1.0), rime * 0.75);
        col = mix(base, frost, frozen);
        glow += vec3(1.0) * band(hf - line, 0.025) * (1.0 - smoothstep(0.32, 0.36, t)) * 1.4;
        // sparkles in the ice, and cracks of light just before it breaks
        glow += vec3(1.0) * frozen * step(0.985, h31(floor(n3 * 6.0))) * (0.6 + 0.4 * sin(sec * 9.0 + n * 30.0));
        float crack = smoothstep(b - 0.09, b, t) * band(fbm(n3 * 2.2 + 5.0) - 0.5, 0.02);
        glow += ice * crack * 2.2;
        light = mix(light, vec3(1.0), frozen * 0.5);
    } else if (style == 5) {
        // Shards: the body turns to glass and cracks of light spread over it
        float glass = smoothstep(0.0, max(0.05, hold * 0.6), t);
        col = mix(base, base * 0.45 + tint * 0.55 + vec3(0.15), glass);
        float crack = glass * band(fbm(n3 * 2.0 + 3.0) - 0.5, 0.025);
        glow += mix(tint, vec3(1.0), 0.5) * crack * 2.4;
    } else if (style == 2) {
        // Explosion: white-hot and flickering, then charred pieces
        // it glows from inside: the colour itself turns to fire, hottest at the end
        float heat = clamp(t / b, 0.0, 1.0) * (1.0 - smoothstep(b, b + 0.3, t));
        float flick = 0.8 + 0.2 * sin(sec * 45.0 + n * 20.0);
        vec3 fire = mix(tint, vec3(1.0, 0.92, 0.6), heat * heat * n);
        col = mix(base, fire, heat * 0.85 * flick);
        light = mix(light, vec3(1.0), heat);
        glow += tint * heat * heat * 0.35;
        col = mix(col, base * 0.15, smoothstep(b, b + 0.3, t));
    } else if (style == 4) {
        // Ash: the burn line runs down from the head; above it the body is gone, at it the body chars and glows
        float burnAt = hold + (1.0 - hf) * 0.38 + n * 0.05;
        if (t > burnAt) discard;
        float near = clamp(1.0 - (burnAt - t) / 0.09, 0.0, 1.0);
        col = mix(base, vec3(0.05, 0.04, 0.035), near);
        glow += mix(tint, vec3(1.0, 0.76, 0.4), n) * near * near * 1.8;
        light = mix(light, vec3(1.0), near);
    } else if (style == 1) {
        // Dissolve: breaks into bits from the feet up, a bright edge just ahead of the break
        float start = hold + hf * 0.45 + n * 0.08;
        if (t > start) discard;
        float edge = clamp(1.0 - (start - t) / 0.06, 0.0, 1.0);
        col = mix(base, tint * 0.5, edge * 0.5);
        glow += mix(tint, vec3(1.0), edge) * edge * edge * 2.0;
    } else if (style == 3) {
        // Soul: pales into a ghost, then lifts away in wisps, the feet first
        // the texture stays readable as it pales, like a see-through ghost of the body
        float pale = smoothstep(0.0, hold + 0.15, t);
        col = mix(base, tint * (0.35 + 0.8 * dot(tex.rgb, vec3(0.33))), pale * 0.8);
        light = mix(light, vec3(1.0), pale * 0.7);
        float leave = hold + 0.3 * (0.6 * hf + 0.4 * n);
        if (t > leave) discard;
        float edge = clamp(1.0 - (leave - t) / 0.05, 0.0, 1.0);
        glow += mix(tint, vec3(1.0), 0.5) * edge * 1.8 + tint * pale * 0.25;
    } else {
        // Decay: rots from flesh to sickly green to dark brown, then soaks into the ground
        float rotT = smoothstep(0.0, max(0.2, hold + 0.35), t);
        vec3 rot = rotT < 0.5 ? mix(base, base * 0.35 + tint * 0.6, rotT * 2.0)
                : mix(base * 0.35 + tint * 0.6, vec3(0.2, 0.16, 0.1) * (0.7 + 0.5 * n), (rotT - 0.5) * 1.4);
        col = mix(rot, rot * 0.7, n * 0.4);
        if (n < smoothstep(0.72, 1.0, t)) discard;
        glow += tint * 0.12 * smoothstep(0.3, 0.5, rotT) * (1.0 - smoothstep(0.7, 0.9, rotT));
    }

    // Frost: at the break the body is gone, the particle ice shards burst out where it stood
    if (style == 6 && t > b) discard;
    // Explosion: thrown pieces fade out one by one, each at its own moment
    if (style == 2 && t > b) {
        if (piece < smoothstep(b + 0.2, 1.0, t)) discard;
    }

    vec4 lit = vec4(col * light + glow, tex.a * shade.a * ColorModulator.a);
    fragColor = apply_fog(lit, sphericalVertexDistance, cylindricalVertexDistance,
            FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}
