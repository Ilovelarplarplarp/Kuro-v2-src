#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif

// Kuro+ Gear Overlay: the armour or sword is filled with an animated 3D skin (nebula, galaxy, fire...), worked out
// for every pixel from 3D noise, so it stays sharp at any distance with no texture to blow up. The skin is pinned to
// the model's surface (its texture position, 16 texels to a unit, so every piece shows the same amount of detail) and
// optionally pushed back along the view ray, so it has depth: it shifts like something seen under glass as you turn. A view
// direction alone is not enough: gear a few blocks away covers only a few degrees and would come out one flat colour. The vanilla texture still shapes it: its light and
// dark become the skin's light and dark, its holes stay holes, and a rim glow follows the model's real 3D edges.
// SKIN (0..7) is a compile-time define, one small pipeline per skin. TextureMat[3]: x time in seconds (0 in Parallax
// motion), y depth: how strongly the inner layers slide as you turn (small in Flow, full in Parallax).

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

LOC(0) out vec4 fragColor;

const float TAU = 6.2831853;

// ---- 3D noise: no tiles, no seams, any resolution

float h31(vec3 p) {
    uvec3 q = uvec3(ivec3(floor(p)) + 32768);
    uint h = q.x * 0x27d4eb2du ^ q.y * 0x165667b1u ^ q.z * 0x9e3779b9u;
    h ^= h >> 15u; h *= 0x2c1b3c6du; h ^= h >> 12u; h *= 0x297a2d39u; h ^= h >> 15u;
    return float(h >> 8u) / 16777216.0;
}
vec3 h33(vec3 p) {
    return vec3(h31(p), h31(p + 71.3), h31(p + 143.9));
}
float noise3(vec3 p) {
    vec3 i = floor(p), f = p - i, s = f * f * (3.0 - 2.0 * f);
    float a = h31(i), b = h31(i + vec3(1, 0, 0)), c = h31(i + vec3(0, 1, 0)), d = h31(i + vec3(1, 1, 0));
    float e = h31(i + vec3(0, 0, 1)), f1 = h31(i + vec3(1, 0, 1)), g = h31(i + vec3(0, 1, 1)), k = h31(i + vec3(1, 1, 1));
    return mix(mix(mix(a, b, s.x), mix(c, d, s.x), s.y), mix(mix(e, f1, s.x), mix(g, k, s.x), s.y), s.z);
}
float fbm(vec3 p, int oct) {
    float sum = 0.0, amp = 0.5, norm = 0.0;
    for (int i = 0; i < 6; i++) {
        if (i >= oct) break;
        sum += amp * noise3(p);
        norm += amp;
        amp *= 0.5;
        p = p * 2.03 + vec3(17.1, 5.7, 11.3);
    }
    return sum / norm;
}
// Sharp stars: one candidate per cell, a soft point whose size is fixed in view angle, so they stay crisp.
float stars(vec3 p, float density, float t, float seed) {
    vec3 cell = floor(p);
    float h = h31(cell + seed);
    if (h < 1.0 - density) return 0.0;
    vec3 d = p - (cell + 0.25 + 0.5 * h33(cell + seed * 1.7));
    float tw = 0.6 + 0.4 * sin(TAU * (t * (0.3 + h) + h * 9.0));
    return exp(-dot(d, d) * 260.0) * tw * (0.5 + 2.0 * (h - (1.0 - density)) / density);
}
vec3 hsv(float h, float s, float v) {
    vec3 k = clamp(abs(fract(h + vec3(1.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0) - 1.0, 0.0, 1.0);
    return v * (1.0 - s + s * k);
}

// ---- the skins, each a function of a view ray d (unit) and time t

vec3 skin(vec3 d, float t) {
    vec3 p = d * 3.0;
    vec3 o = vec3(0.0);
#if SKIN == 0
    { // Nebula: warped glowing gas, dark lanes, stars behind
        vec3 w = vec3(fbm(p + vec3(0, 0, t * 0.05), 4), fbm(p + vec3(5.2, 1.3, -t * 0.04), 4), fbm(p + vec3(2.1, 7.7, t * 0.03), 4));
        vec3 q = p + 1.6 * w;
        float gas = fbm(q, 5);
        float lanes = fbm(q * 2.3 + 4.0, 3);
        float hue = smoothstep(0.35, 0.65, fbm(q * 0.6 + 9.0, 3));
        vec3 col = mix(vec3(0.85, 0.25, 1.0), vec3(0.2, 0.5, 1.0), hue);
        col = mix(col, vec3(1.0, 0.35, 0.7), smoothstep(0.55, 0.75, fbm(q * 1.3 + 2.0, 2)) * 0.7);
        o += col * smoothstep(0.38, 0.78, gas) * (0.3 + 0.7 * lanes) * 2.0;
        o += vec3(1.0, 0.92, 1.0) * pow(smoothstep(0.6, 0.85, gas), 3.0) * 0.8;
        o += vec3(0.85, 0.9, 1.0) * stars(d * 40.0, 0.12, t, 3.0);
        o += vec3(0.6, 0.7, 1.0) * stars(d * 90.0, 0.25, t, 9.0) * 0.5;
    }
#elif SKIN == 1
    { // Galaxy: a bright spiralling band of stars and dust across the sky
        vec3 axis = normalize(vec3(0.3, 1.0, 0.2));
        float dust = fbm(p * 1.5 + vec3(t * 0.03, 0, 0), 5);
        // repeating bands, so the band keeps flowing past as Flow streams the skin
        float lat = sin(TAU * dot(d, axis) * 0.6) * 0.4 + (dust - 0.5) * 0.35;
        float band = exp(-lat * lat * 18.0);
        float lanes = smoothstep(0.42, 0.7, fbm(p * 3.0, 4));
        o += mix(vec3(0.3, 0.35, 1.0), vec3(0.8, 0.4, 1.0), dust) * band * (0.3 + 0.7 * lanes) * 1.0;
        o += vec3(1.0, 0.9, 0.8) * exp(-lat * lat * 120.0) * 0.35;
        o += vec3(0.08, 0.1, 0.3);
        o += vec3(0.9, 0.95, 1.0) * stars(d * 60.0, 0.2 + band * 0.5, t, 1.0);
        o += vec3(1.0) * stars(d * 25.0, 0.08, t, 5.0) * 1.4;
    }
#elif SKIN == 2
    { // Aurora: tall rippling curtains
        float warp = fbm(vec3(p.xz * 0.8, t * 0.08), 3);
        float curtain = pow(0.5 + 0.5 * sin(TAU * (d.x * 2.0 + d.z * 1.3 + warp * 1.5 + t * 0.12)), 3.0);
        float rays = fbm(vec3(p.x * 6.0, p.y * 0.4, p.z * 6.0 + t * 0.2), 3);
        float glow = curtain * (0.25 + 0.75 * smoothstep(0.35, 0.75, rays)) * 1.5;
        vec3 col = mix(vec3(0.1, 1.0, 0.5), vec3(0.1, 0.75, 1.0), warp);
        col = mix(col, vec3(0.8, 0.3, 1.0), smoothstep(0.1, 0.6, d.y) * 0.7);
        o += col * glow + vec3(0.02, 0.06, 0.1);
        o += vec3(0.85, 1.0, 0.9) * stars(d * 50.0, 0.1, t, 2.0) * 0.8;
    }
#elif SKIN == 3
    { // Inferno: flames climbing up through the gear
        vec3 q = p * 1.4 + vec3(0.0, -t * 0.9, 0.0);
        q.xz += 0.5 * vec2(fbm(q + 3.0, 3), fbm(q + 8.0, 3));
        float f = fbm(q, 5);
        float tongues = fbm(vec3(q.x * 3.0, q.y * 1.2, q.z * 3.0), 3);
        float heat = smoothstep(0.4, 0.85, f * 0.7 + tongues * 0.3);
        o += vec3(smoothstep(0.0, 0.35, heat), smoothstep(0.25, 0.8, heat) * 0.7, smoothstep(0.7, 1.0, heat) * 0.6) * 1.5 * heat;
        o += vec3(1.0, 0.55, 0.15) * stars(d * 50.0 + vec3(0.0, -t * 3.0, 0.0), 0.06, t, 4.0) * 1.5;
    }
#elif SKIN == 4
    { // Frost: 3D ice facets with glowing cracks between them
        vec3 q = p * 2.2;
        vec3 c = floor(q);
        float f1 = 9.0, f2 = 9.0, idv = 0.0;
        for (int z = -1; z <= 1; z++) for (int y = -1; y <= 1; y++) for (int x = -1; x <= 1; x++) {
            vec3 cell = c + vec3(x, y, z);
            vec3 h = h33(cell);
            vec3 fp = cell + 0.2 + 0.6 * h + 0.1 * sin(TAU * (t * 0.1 + h));
            float dd = length(q - fp);
            if (dd < f1) { f2 = f1; f1 = dd; idv = h.x; } else if (dd < f2) f2 = dd;
        }
        float crack = exp(-(f2 - f1) / 0.04);
        o += vec3(0.35, 0.65, 1.0) * (0.15 + 0.35 * idv) * (1.0 - f1 * 0.6);
        o += vec3(0.55, 0.88, 1.0) * crack * 1.3 + vec3(1.0) * crack * crack * 0.6;
        o += vec3(1.0) * stars(d * 70.0, 0.12, t, 6.0) * 1.3;
    }
#elif SKIN == 5
    { // Plasma: forking electric arcs
        float a1 = pow(1.0 - abs(2.0 * fbm(p * 1.2 + vec3(t * 0.15, 0, 0), 4) - 1.0), 28.0);
        float a2 = pow(1.0 - abs(2.0 * fbm(p * 1.7 + vec3(0, t * 0.12, 3.0), 4) - 1.0), 28.0);
        float flicker = 0.7 + 0.3 * sin(TAU * (t * 1.3 + fbm(p, 2) * 2.0));
        float arcs = (a1 + a2 * 0.8) * flicker;
        o += mix(vec3(0.65, 0.3, 1.0), vec3(0.3, 0.8, 1.0), smoothstep(0.35, 0.65, fbm(p * 0.7, 3))) * arcs * 1.4;
        o += vec3(1.0) * arcs * arcs * 0.5;
        o += vec3(0.25, 0.12, 0.5) * smoothstep(0.45, 0.8, fbm(p * 1.4, 3)) * 0.4;
    }
#elif SKIN == 6
    { // Prism: oily rainbow sheen sliding over the surface
        float w = fbm(p + vec3(0, 0, t * 0.06), 4);
        float shine = 0.45 + 0.55 * pow(0.5 + 0.5 * sin(TAU * (d.x * 2.0 - d.y * 1.5 + w + t * 0.15)), 2.0);
        o += hsv(fract(d.x * 0.8 + d.y * 0.6 + w * 0.9 + t * 0.08), 0.7, shine);
        o += vec3(1.0) * stars(d * 50.0, 0.08, t, 7.0) * 0.9;
    }
#else
    { // Void: near-black space with glowing violet seams
        vec3 q = p + 1.2 * vec3(fbm(p + vec3(0, 0, t * 0.04), 4), fbm(p + vec3(3.3, 0, -t * 0.03), 4), fbm(p + 6.1, 4));
        float gas = fbm(q, 5);
        float rim = exp(-pow((gas - 0.58) / 0.025, 2.0));
        o += vec3(0.3, 0.07, 0.5) * smoothstep(0.5, 0.85, gas) * 0.8;
        o += vec3(0.95, 0.35, 1.0) * rim;
        o += vec3(1.0) * stars(d * 70.0, 0.14, t, 8.0) * 1.5;
    }
#endif
    return pow(max(o, vec3(0.0)), vec3(0.75));
}

void main() {
    vec4 tex = texture(Sampler0, texCoord0);
    // the surface's own frame (which way its texture runs across the model), from screen derivatives: it must be
    // worked out before any discard
    // in vanilla-sized pixels, whatever the resource pack's resolution: TextureMat[3].z is the sprite's texels per
    // vanilla pixel for items; armour textures are 64 wide in vanilla
#ifdef PER_FACE_LIGHTING
    float texels = max(1.0, float(textureSize(Sampler0, 0).x) / 64.0);
#else
    float texels = max(1.0, TextureMat[3].z);
#endif
    vec2 surface = texCoord0 * vec2(textureSize(Sampler0, 0)) / (16.0 * texels) * 0.6;
    vec3 dp1 = dFdx(viewPos), dp2 = dFdy(viewPos);
    // some resource-pack models carry zero normals: normalize() of those is NaN and the whole skin turns black
    vec3 n = dot(viewNormal, viewNormal) > 1e-8 ? normalize(viewNormal) * (gl_FrontFacing ? 1.0 : -1.0)
            : normalize(cross(dp1, dp2) + vec3(0.0, 0.0, 1e-6));
    vec2 duv1 = dFdx(surface), duv2 = dFdy(surface);
    vec3 dp2perp = cross(dp2, n), dp1perp = cross(n, dp1);
    vec3 T = dp2perp * duv1.x + dp1perp * duv2.x;
    vec3 B = dp2perp * duv1.y + dp1perp * duv2.y;
    float scale = inversesqrt(max(max(dot(T, T), dot(B, B)), 1e-12));
    T *= scale;
    B *= scale;
#ifdef ALPHA_CUTOUT
    if (tex.a < ALPHA_CUTOUT) discard;
#endif
#ifdef PER_FACE_LIGHTING
    vec4 shade = gl_FrontFacing ? vertexPerFaceColorFront : vertexPerFaceColorBack;
#else
    vec4 shade = vertexColor;
#endif
    // Flow runs the skins' own clocks 2.5x faster; 0 in Parallax, which then holds still
    float t = TextureMat[3].x * 2.5;
    vec3 v = normalize(viewPos);
    // the line of sight in the surface's frame: how far it slides across the face for each unit it goes in
    vec3 vt = vec3(dot(v, T), dot(v, B), -dot(v, n));
    vec2 slide = vt.xy / max(vt.z, 0.3) * TextureMat[3].y;
    // Flow: the whole skin streams across the gear and boils as it moves through the 3D noise (z)
    vec3 base = vec3(surface, 0.0) + vec3(0.04, 0.025, 0.12) * t;
    float lum = dot(tex.rgb, vec3(0.299, 0.587, 0.114));

    // look into the gear (like the block skins' scenes): the skin itself sits a little way in, with a sheet of fine
    // sparks just under the surface and a deep star field far behind, so near and far slide against each other as
    // you turn. One skin and two cheap star layers: stacking whole skins at several depths only averaged them to mud.
    vec3 sk = skin(base + vec3(slide * 0.6, 0.0), t);
    vec3 tint = mix(sk / max(max(sk.r, max(sk.g, sk.b)), 0.05), vec3(1.0), 0.55);
    float near = stars(vec3((base.xy + slide * 0.12) * 22.0, base.z * 3.0 + 40.0), 0.10, t, 21.0);
    float far = stars(vec3((base.xy + slide * 2.2) * 9.0, base.z + 80.0), 0.16, t, 33.0);
    sk += tint * (near * 0.9 + far * 0.6);
    vec3 col = sk * (0.45 + 0.85 * lum);
    // rim light on the model's real silhouette edges, tinted by the skin, so it reads as a solid glowing object
    float rim = pow(1.0 - abs(vt.z), 3.0);
    col += sk * rim * 0.8;
    // the vanilla lighting only darkens a little: the skin glows by itself
    vec3 lit = shade.rgb * ColorModulator.rgb * lightMapColor.rgb;
    col *= mix(vec3(1.0), lit, 0.35);
#ifndef NO_OVERLAY
    col = mix(overlayColor.rgb, col, overlayColor.a);
#endif
    fragColor = apply_fog(vec4(col, tex.a * shade.a * ColorModulator.a), sphericalVertexDistance, cylindricalVertexDistance,
            FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}
