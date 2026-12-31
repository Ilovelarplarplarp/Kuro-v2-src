#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif

// Kuro+ Totem Spirits: vanilla's entity vertex shader (same defines, same lighting) plus where the surface is from
// the camera, which way it faces, and where it is on the body (TextureMat[2]: the feet relative to the camera, and
// the height), so the fragment shader's shimmer stays on the body and the fade can run up it.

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
LOC(7) out vec3 viewPos;
LOC(8) out vec3 viewNormal;
LOC(9) out vec3 bodyPos;     // relative to the feet, in blocks
LOC(10) out float heightFrac; // 0 at the feet, 1 at the top of the head

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    sphericalVertexDistance = fog_spherical_distance(Position);
    cylindricalVertexDistance = fog_cylindrical_distance(Position);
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
    viewPos = Position;
    viewNormal = Normal;
    bodyPos = Position - TextureMat[2].xyz;
    heightFrac = clamp(bodyPos.y / max(TextureMat[2].w, 0.3), 0.0, 1.0);
}
