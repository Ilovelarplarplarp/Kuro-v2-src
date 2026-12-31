#version 330
#ifdef KURO_SSO
// 26.3 and later: separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif

// Kuro+ menu village: the game's block models, placed in the village's own space (one unit is one block), and its
// villagers and animals, which this shader walks about.

layout(std140) uniform MenuBlocksConfig {
    mat4 B_VP;        // world to clip
    vec4 B_CAM;       // camera position, w time in seconds
    vec4 B_GLOW[2];   // how awake each place is, 0..1 (place 1 is B_GLOW[0].x)
    vec4 B_ACC;       // the theme accent colour, w the ground level
    vec4 B_LIGHT[64]; // lanterns and torches: position, w the place they belong to (below 0: no more lights)
    vec4 B_MOB[48];   // villagers and animals, two each: loop middle x z and its radii; turn, speed, start, feet height
};

LOC(0) in vec3 Position;
LOC(1) in vec2 UV0;
LOC(2) in vec4 Color;
LOC(3) in vec3 Normal;

LOC(0) out vec2 uv;
LOC(1) out vec4 tint;
LOC(2) out vec3 normal;
LOC(3) out vec3 world;

void main() {
    vec3 pos = Position, nrm = Normal;
    vec4 col = Color;
    int code = int(Color.a * 255.0 + .5);
    if (code / 16 == 7) {
        // a villager or an animal: its model stands at the origin facing -z; walk it round its loop
        int id = int(Color.r * 255.0 + .5), swing = code - 112;
        vec4 a = B_MOB[id * 2], b = B_MOB[id * 2 + 1];
        float t = B_CAM.w * b.y + b.z, ct = cos(b.x), st = sin(b.x);
        vec2 e = vec2(cos(t) * a.z, sin(t) * a.w), de = vec2(-sin(t) * a.z, cos(t) * a.w) * b.y;
        e = vec2(e.x * ct - e.y * st, e.x * st + e.y * ct);
        de = vec2(de.x * ct - de.y * st, de.x * st + de.y * ct);
        float pace = length(de);
        vec2 h = pace > 1e-4 ? de / pace : vec2(ct, st); // the way it faces: the way it is going
        float stride = min(pace * 1.5, 1.0);
        vec2 pivot = vec2(Color.g * 255.0, Color.b * 255.0 - 128.0) / 16.0; // height above the feet, and z
        if (swing == 1 || swing == 2) {
            // legs swing about their hips, opposite ways
            float ang = sin(B_CAM.w * 7.0 + float(id) * 1.3) * .6 * stride * (swing == 1 ? 1.0 : -1.0);
            float c = cos(ang), s = sin(ang);
            vec2 yz = pos.yz - pivot;
            pos.yz = pivot + vec2(yz.x * c - yz.y * s, yz.x * s + yz.y * c);
            nrm.yz = vec2(nrm.y * c - nrm.z * s, nrm.y * s + nrm.z * c);
        } else if (swing == 3) {
            // the head looks from side to side
            float ang = sin(B_CAM.w * .7 + float(id) * 1.7) * .45;
            float c = cos(ang), s = sin(ang);
            vec2 xz = pos.xz - vec2(0.0, pivot.y);
            pos.xz = vec2(0.0, pivot.y) + vec2(xz.x * c - xz.y * s, xz.x * s + xz.y * c);
            nrm.xz = vec2(nrm.x * c - nrm.z * s, nrm.x * s + nrm.z * c);
        }
        vec2 r = vec2(-h.y, h.x);
        float bob = abs(sin(B_CAM.w * 7.0 + float(id) * 1.3)) * .04 * stride;
        pos = vec3(a.x + e.x + pos.x * r.x - pos.z * h.x, b.w + pos.y + bob, a.y + e.y + pos.x * r.y - pos.z * h.y);
        nrm = vec3(nrm.x * r.x - nrm.z * h.x, nrm.y, nrm.x * r.y - nrm.z * h.y);
        col = vec4(1.0, 1.0, 1.0, 0.0); // from here on it is lit like any block face
    } else if (code / 16 == 10) {
        // chimney smoke: a puff (Position is its chimney's top, Normal its corner, red its phase) rises, drifts with
        // the wind, swells, and shrinks away at the end of its life
        float phase = Color.r, t = fract(B_CAM.w * .16 + phase);
        float size = (.22 + .55 * t) * (1.0 - smoothstep(.72, 1.0, t)) * .5;
        pos = Position + vec3(sin(t * 3.0 + phase * 20.0) * .4 + t * 1.3, t * 5.5, t * .4) + nrm * size;
        nrm = normalize(nrm);
    }
    world = pos;
    uv = UV0;
    tint = col;
    normal = nrm;
    gl_Position = B_VP * vec4(pos, 1.0);
}
