#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ Hand Glow, first pass, drawn at half resolution: the soft glow and the rising flare around the captured
// hands. Both are wide and smooth, so a quarter of the pixels is enough; the composite pass scales them back up
// with linear filtering. Out: r glow, g flare, b whether any hand is close enough for the outline/inner edge.

uniform sampler2D HandSampler;

layout(std140) uniform HandGlowConfig {
    vec4 Color1;
    vec4 Color2;
    vec4 OutlineColor;
    vec4 Params0; // x time (s), y style, z tint blend, w fill opacity
    vec4 Params1; // x glow radius (px), y glow brightness, z inner glow, w outline width (px)
    vec4 Params2; // x glow on, y outline on, z rainbow, w keep shading
    vec4 Params3; // x gradient speed, y gradient scale, z rainbow speed, w unused
    vec4 Params4; // x flare strength (0 off), y flare height (px), z flare speed, w unused
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;
#else
in vec2 texCoord;
out vec4 fragColor;
#endif

const float TAU = 6.28318530718;

float hash(vec2 p) {
    uvec2 q = uvec2(ivec2(floor(p)) + 32768);
    uint h = q.x * 0x27d4eb2du ^ q.y * 0x165667b1u;
    h ^= h >> 15u; h *= 0x2c1b3c6du; h ^= h >> 12u;
    return float(h >> 8u) / 16777216.0;
}

float noise(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1, 0)), u.x), mix(hash(i + vec2(0, 1)), hash(i + vec2(1, 1)), u.x), u.y);
}

float fbm(vec2 p) {
    return noise(p) * 0.55 + noise(p * 2.1 + 7.3) * 0.3 + noise(p * 4.3 + 3.1) * 0.15;
}

float maskAt(vec2 uv) {
    return texture(HandSampler, uv).a;
}

void main() {
    vec2 px = 1.0 / vec2(textureSize(HandSampler, 0));
    float t = Params0.x;

    // anything at all near? (also what the composite pass uses to skip its edge work)
    float reach = max(Params1.w * 3.0, 2.0) + 3.0;
    float near = maskAt(texCoord);
    for (int i = 0; i < 8; i++) {
        float ang = float(i) * TAU / 8.0;
        near = max(near, maskAt(texCoord + vec2(cos(ang), sin(ang)) * reach * px));
    }

    // outer glow: rings of taps packed toward the silhouette, so the halo is brightest at the edge
    float glow = 0.0;
    float radius = max(Params1.x, 0.5);
    if (Params2.x > 0.5) {
        float total = 0.0;
        for (int ring = 1; ring <= 4; ring++) {
            float k = float(ring) / 4.0;
            float r = radius * k * k * 1.15;
            float w = exp(-k * 2.2);
            for (int i = 0; i < 12; i++) {
                float ang = (float(i) + float(ring) * 0.37) * TAU / 12.0;
                glow += maskAt(texCoord + vec2(cos(ang), sin(ang)) * r * px) * w;
                total += w;
            }
        }
        glow /= total;
        // the halo breathes: flowing noise, not a flat ring
        vec2 sp = texCoord * vec2(textureSize(HandSampler, 0)) / 90.0;
        float energy = fbm(sp + vec2(t * 0.35, -t * 0.5));
        glow = (1.0 - exp(-glow * 4.0)) * (0.7 + 0.6 * energy);
    }

    // flare: wisps rising off the hands. Each pixel looks down along a path that sways with flowing noise
    float flare = 0.0;
    if (Params4.x > 0.0) {
        float h = max(Params4.y, 1.0);
        float ft = t * Params4.z;
        float acc = 0.0, tot = 0.0;
        for (int i = 1; i <= 10; i++) {
            float k = float(i) / 10.0;
            float d = h * k;
            float sway = (fbm(vec2(texCoord.x * 14.0, texCoord.y * 5.0 - ft * 1.4)) - 0.5) * d * 1.1;
            float w = (1.0 - k) * (1.0 - k);
            acc += maskAt(texCoord - vec2(sway, d) * px) * w;
            tot += w;
        }
        flare = acc / tot;
        float tongues = fbm(vec2(texCoord.x * 26.0 + ft * 0.25, texCoord.y * 9.0 - ft * 2.4));
        flare *= smoothstep(0.3, 0.8, tongues * 0.75 + 0.35);
        flare = (1.0 - exp(-flare * 3.0)) * Params4.x;
    }

    fragColor = vec4(glow, flare, near, 1.0);
}
