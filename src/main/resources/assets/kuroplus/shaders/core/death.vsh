#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif
// Kuro+ Death Effects on the real model: vanilla's entity vertex shader (same defines, same lighting) plus the
// break-up. Every face of the model is one piece: Explosion throws the pieces outward under
// gravity, Decay sags the body toward the ground. TextureMat carries the animation (see DeathModel.data):
// [0] progress 0..1, seconds, style, length in seconds; [1] colour, hold; [2] feet relative to the camera, height.
#if defined(PER_FACE_LIGHTING) || !defined(NO_CARDINAL_LIGHTING)
#ifdef KURO_SSO
#include <minecraft:light.glsl>
#else
#moj_import <minecraft:light.glsl>
#endif
#endif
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
#ifdef KURO_SSO
#include <minecraft:projection.glsl>
#else
#moj_import <minecraft:projection.glsl>
#endif
#ifdef KURO_SSO
#include <minecraft:sample_lightmap.glsl>
#else
// the game's sample_lightmap.glsl written out: 1.21.11 does not ship that file, and one missing import there stops
// every shader from loading
vec4 sample_lightmap(sampler2D lightMap, ivec2 uv) {
    return texture(lightMap, clamp((uv / 256.0) + 0.5 / 16.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));
}
#endif

LOC(0) in vec3 Position;
LOC(1) in vec4 Color;
LOC(2) in vec2 UV0;
LOC(3) in ivec2 UV1;
LOC(4) in ivec2 UV2;
LOC(5) in vec3 Normal;

#ifndef NO_OVERLAY
uniform sampler2D Sampler1;
#endif
uniform sampler2D Sampler2;

LOC(0) out float sphericalVertexDistance;
LOC(1) out float cylindricalVertexDistance;
#ifdef PER_FACE_LIGHTING
LOC(2) out vec4 vertexPerFaceColorBack;
LOC(3) out vec4 vertexPerFaceColorFront;
#else
LOC(2) out vec4 vertexColor;
#endif
LOC(4) out vec4 lightMapColor;
#ifndef NO_OVERLAY
LOC(5) out vec4 overlayColor;
#endif
LOC(6) out vec2 texCoord0;
LOC(7) out vec3 bodyPos;      // where this point was on the standing body, relative to the feet (steady noise)
LOC(8) out float heightFrac;  // 0 at the feet, 1 at the top of the head
LOC(9) flat out float piece;  // which piece of the model, 0..1

float hash1(float n) {
    return fract(sin(n * 12.9898 + 4.1414) * 43758.5453);
}

// when each style breaks apart, matching DeathParticles
float breakAt(int style, float hold, float piece) {
    if (style == 2) return max(0.04, hold);
    if (style == 5) return hold * (0.6 + 0.4 * piece);
    return 0.46;
}

void main() {
    float t = TextureMat[0].x;
    int style = int(TextureMat[0].z + 0.5);
    float length_ = TextureMat[0].w;
    float hold = TextureMat[1].w;
    vec3 feet = TextureMat[2].xyz;
    float h = max(TextureMat[2].w, 0.3);

    vec3 p = Position;
    bodyPos = Position - feet;
    heightFrac = clamp(bodyPos.y / h, 0.0, 1.0);
    // one key per face, the same for its four corners and every frame. The body's own model numbers its faces in
    // the overlay (DeathModel.MARK); anything else (armour) falls back to its facing and how far out its plane is,
    // so its faces that share a plane fly as one piece. gl_VertexID can't be used: it moves with the shared buffer.
    float key;
    if (UV1.y == 0x5A5A) {
        key = float(UV1.x) * 1.618;
    } else {
        vec3 nk = floor(Normal * 4.0 + 0.5);
        key = dot(nk, vec3(3.1, 5.7, 7.3)) + floor(dot(bodyPos, Normal) * 48.0 + 0.5) * 0.731;
    }
    piece = hash1(key);
    vec3 r = vec3(piece, hash1(key + 7.13), hash1(key + 13.7));

    if (style == 0) {
        // Decay: the body slumps into a puddle, the top last
        float slump = smoothstep(hold + (1.0 - heightFrac) * 0.1, hold + 0.55, t);
        float sag = pow(slump, 1.6);
        vec2 out2 = normalize(bodyPos.xz + vec2(1e-4)) * sag * (0.15 + 0.5 * heightFrac);
        p.y = feet.y + max(0.03, bodyPos.y * (1.0 - sag));
        p.xz += out2;
    } else if (style == 2) {
        // Explosion: swells and trembles before it goes
        float swell = clamp(t / max(0.04, hold), 0.0, 1.0);
        p += Normal * 0.05 * swell + (r - 0.5) * 0.025 * swell * swell * sin(TextureMat[0].y * 70.0 + key);
    }
    float b = breakAt(style, hold, piece);
    if (style == 2 && t > b) {
        // thrown out along the face and away from the body's middle, then gravity; they stop on the ground
        float s = (t - b) * length_;
        vec3 away = vec3(bodyPos.x, 0.0, bodyPos.z);
        vec3 dir = normalize(away * 2.0 + Normal + (r - 0.5) * 1.2 + vec3(0.0, 0.4, 0.0));
        float speed = (style == 2 ? 2.8 : 2.0) * (0.55 + 0.9 * r.y);
        vec3 d = dir * speed * s;
        d.y += (style == 2 ? 1.6 : 1.0) * s - 4.9 * s * s;
        p += d;
        p.y = max(p.y, feet.y + 0.02 + r.z * 0.03);
    }

    gl_Position = ProjMat * ModelViewMat * vec4(p, 1.0);
    sphericalVertexDistance = fog_spherical_distance(p);
    cylindricalVertexDistance = fog_cylindrical_distance(p);
#ifdef PER_FACE_LIGHTING
    vec2 light = minecraft_compute_light(Light0_Direction, Light1_Direction, Normal);
    vertexPerFaceColorBack = minecraft_mix_light_separate(-light, Color);
    vertexPerFaceColorFront = minecraft_mix_light_separate(light, Color);
#else
    vertexColor = minecraft_mix_light(Light0_Direction, Light1_Direction, Normal, Color);
#endif
    lightMapColor = sample_lightmap(Sampler2, UV2);
#ifndef NO_OVERLAY
    overlayColor = texelFetch(Sampler1, UV1, 0);
#endif
    texCoord0 = UV0;
}
