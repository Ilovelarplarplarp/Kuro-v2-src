#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ Hand Glow: composites the separately captured first-person hands back onto the screen
// with a gradient fill/tint, a soft outer glow, an inner edge glow and an outline. The glow and flare are worked
// out at half resolution first (hand_halo.fsh): full-resolution blur taps over the whole screen cost ~80 fps.

uniform sampler2D HandSampler;
uniform sampler2D HaloSampler;

layout(std140) uniform HandGlowConfig {
    vec4 Color1;
    vec4 Color2;
    vec4 OutlineColor;
    vec4 Params0; // x time (s), y style (0 normal, 1 tint, 2 fill, 3 hidden), z tint blend, w fill opacity
    vec4 Params1; // x glow radius (px), y glow brightness, z inner glow, w outline width (px)
    vec4 Params2; // x glow on, y outline on, z rainbow, w keep shading
    vec4 Params3; // x gradient speed, y gradient scale, z rainbow speed, w unused
    vec4 Params4; // x flare strength (0 off), y flare height (px), z flare speed, w unused
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
#else
in vec2 texCoord;
#endif

#ifdef KURO_SSO
layout(location = 0) out vec4 fragColor;
#else
out vec4 fragColor;
#endif

const float TAU = 6.28318530718;

vec3 hueToRgb(float h) {
    vec3 k = clamp(abs(fract(h + vec3(0.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0) - 1.0, 0.0, 1.0);
    return k * k * (3.0 - 2.0 * k);
}

// the colour the effect paints with at this spot: a slow diagonal wave between the two colours, or a rainbow
vec3 paint(vec2 uv, float t) {
    vec2 p = uv * Params3.y;
    if (Params2.z > 0.5) {
        return mix(hueToRgb(fract(p.x * 0.55 + p.y * 0.35 - t * Params3.z * 0.2)), vec3(1.0), 0.12);
    }
    float wave = 0.5 + 0.5 * sin((p.x * 1.4 - p.y * 0.8) * TAU * 0.6 + t * Params3.x * 1.6);
    return mix(Color1.rgb, Color2.rgb, smoothstep(0.0, 1.0, wave));
}

float maskAt(vec2 uv) {
    return texture(HandSampler, uv).a;
}

void main() {
    vec2 px = 1.0 / vec2(textureSize(HandSampler, 0));
    vec4 hand = texture(HandSampler, texCoord);
    float a = hand.a;
    float t = Params0.x;
    int style = int(Params0.y + 0.5);

    // glow and flare come from the half-resolution pass (hand_halo), scaled up smoothly
    vec3 halo = texture(HaloSampler, texCoord).rgb;
    // far from the hands nothing shows: skip the rest (most of the screen)
    if (a < 0.002 && halo.b < 0.002 && max(halo.r * Params1.y, halo.g) < 0.004) discard;
    float glow = max(halo.r, halo.g);

    // outline just outside the silhouette, and how close an inside pixel is to the edge
    float outline = 0.0;
    float edgeInside = 0.0;
    if ((Params2.y > 0.5 || Params1.z > 0.0) && halo.b > 0.002) {
        float width = max(Params1.w, 0.5);
        float maxN = 0.0;
        float minN = 1.0;
        for (int i = 0; i < 8; i++) {
            float ang = float(i) * TAU / 8.0;
            float s = maskAt(texCoord + vec2(cos(ang), sin(ang)) * width * px);
            maxN = max(maxN, s);
            float s2 = maskAt(texCoord + vec2(cos(ang), sin(ang)) * width * 3.0 * px);
            minN = min(minN, min(s, s2));
        }
        outline = Params2.y > 0.5 ? clamp(maxN - a, 0.0, 1.0) : 0.0;
        edgeInside = a * (1.0 - minN);
    }

    vec3 col = paint(texCoord, t);
    float lum = dot(hand.rgb, vec3(0.299, 0.587, 0.114));

    // the hands themselves
    vec3 body = hand.rgb;
    float bodyA = a;
    if (style == 1) {
        body = mix(hand.rgb, col * (0.35 + lum * 1.1), Params0.z);
    } else if (style == 2) {
        body = Params2.w > 0.5 ? col * mix(0.55, 1.35, lum) : col;
        bodyA = a * Params0.w;
    } else if (style == 3) {
        bodyA = 0.0;
    }
    // inner glow brightens the rim inside the hands
    float inner = edgeInside * Params1.z;
    body = mix(body, col * 1.2, clamp(inner, 0.0, 1.0));
    bodyA = max(bodyA, a * clamp(inner, 0.0, 1.0));

    // layer back to front: glow, outline, hands
    float glowA = clamp(glow * Params1.y, 0.0, 1.0) * (1.0 - a);
    vec4 outc = vec4(col, glowA);
    float oa = outline * OutlineColor.a;
    outc.rgb = mix(outc.rgb, OutlineColor.rgb, oa);
    outc.a = oa + outc.a * (1.0 - oa);
    outc.rgb = outc.a > 0.0 ? mix(outc.rgb, body, bodyA / max(bodyA + outc.a * (1.0 - bodyA), 1e-4)) : body;
    outc.a = bodyA + outc.a * (1.0 - bodyA);

    if (outc.a <= 0.002) discard;
    fragColor = vec4(outc.rgb, outc.a);
}
