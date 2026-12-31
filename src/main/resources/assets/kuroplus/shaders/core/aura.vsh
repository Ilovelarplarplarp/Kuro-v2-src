#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif
// Kuro+ Aura: places the few quads AuraRender sends (camera relative, in the entity vertex layout). UV0 is the quad's
// own -1..1 square, UV1.x what the quad is (floor, orb, flame, column, halo), UV1.y a seed. See aura.fsh.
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

LOC(0) in vec3 Position;
LOC(1) in vec4 Color;
LOC(2) in vec2 UV0;
LOC(3) in ivec2 UV1;
LOC(4) in ivec2 UV2;
LOC(5) in vec3 Normal;

LOC(0) out vec2 local;
LOC(1) out vec4 tint;
LOC(2) flat out int kind;
LOC(3) flat out float seed;
LOC(4) out float distance;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    local = UV0;
    tint = Color;
    kind = UV1.x;
    seed = float(UV1.y);
    distance = length(Position);
}
