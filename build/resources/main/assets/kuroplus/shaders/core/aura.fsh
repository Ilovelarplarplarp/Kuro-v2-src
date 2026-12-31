#version 330
#ifdef KURO_SSO
// 26.3 (renderpearl): separate shader objects want every input and output at a fixed location
#extension GL_ARB_separate_shader_objects : require
#define LOC(n) layout(location = n)
#else
#define LOC(n)
#endif
// Kuro+ Aura: every pixel of the aura, worked out here. The quads (AuraRender) are only where it may draw:
//   0 floor   a level square under the player, 1.6 x the radius each way: the ground ring and the style's floor art
//   1 orb     a camera-facing square: a lit glass sphere with a moving core and a soft halo around it
//   2 flame   an upright strip (x -1..1, y 0..1 bottom to top): a licking flame
//   3 column  an upright strip around the player: the light seen through a cylinder (Vortex strands, Storm bolts)
//   4 halo    a level square above the head: a bright ring
// Styles: 0 Orbit, 1 Halo, 2 Flame, 3 Arcane, 4 Vortex, 5 Storm.
// TextureMat: [0] time (s), style, flare (0..1 after a hit), ground ring on; [1] main colour; [2] accent; [3].x radius.
// Drawn with additive light (src alpha, one): dark means see-through.
#ifdef KURO_SSO
#include <minecraft:dynamictransforms.glsl>
#else
#moj_import <minecraft:dynamictransforms.glsl>
#endif

// the entity layout binds these; 26.3 refuses a pipeline whose bound samplers the shader does not read
uniform sampler2D Sampler0;
uniform sampler2D Sampler2;

LOC(0) in vec2 local;
LOC(1) in vec4 tint;
LOC(2) flat in int kind;
LOC(3) flat in float seed;
LOC(4) in float distance;

LOC(0) out vec4 fragColor;

const float TAU = 6.2831853;

float hash(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float noise(vec2 p) {
    vec2 i = floor(p), f = fract(p), u = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1, 0)), u.x), mix(hash(i + vec2(0, 1)), hash(i + vec2(1, 1)), u.x), u.y);
}

float fbm(vec2 p) {
    return noise(p) * .5 + noise(p * 2.03 + 7.1) * .3 + noise(p * 4.11 + 3.3) * .2;
}

float hash3(vec3 p) {
    return hash(p.xy + p.z * 17.13);
}

float noise3(vec3 p) {
    vec3 i = floor(p), f = fract(p), u = f * f * (3.0 - 2.0 * f);
    float a = mix(mix(hash3(i), hash3(i + vec3(1, 0, 0)), u.x), mix(hash3(i + vec3(0, 1, 0)), hash3(i + vec3(1, 1, 0)), u.x), u.y);
    float b = mix(mix(hash3(i + vec3(0, 0, 1)), hash3(i + vec3(1, 0, 1)), u.x), mix(hash3(i + vec3(0, 1, 1)), hash3(i + vec3(1, 1, 1)), u.x), u.y);
    return mix(a, b, u.z);
}

// a thin bright line where x is near 0
float line(float x, float width) {
    return exp(-x * x / (width * width));
}

// distance (in radius units) from polar point (r, a) to a regular polygon of n sides and circumradius r0
float polygon(float r, float a, float n, float r0) {
    float seg = TAU / n;
    return r * cos(mod(a, seg) - seg * .5) - r0 * cos(seg * .5);
}

void main() {
    float t = TextureMat[0].x;
    int style = int(TextureMat[0].y + .5);
    float flare = TextureMat[0].z;
    bool ring = TextureMat[0].w > .5;
    vec3 M = TextureMat[1].rgb, A = TextureMat[2].rgb, W = vec3(1.0);
    vec3 col = vec3(0.0);
    float a = 0.0;

    if (kind == 0) {
        // the floor: polar coordinates in units of the radius
        vec2 p = local * 1.6;
        float r = length(p), ang = atan(p.y, p.x);
        if (ring) {
            float rr = 1.0 + .05 * sin(t * 3.1) + .35 * flare;
            float w = .035 + .045 * flare;
            float band = line(r - rr, w);
            vec3 hue = mix(M, A, .5 + .5 * sin(ang * 2.0 + t * 1.3));
            // light running round the ring, and a faint second ring inside it
            float runner = pow(max(0.0, sin(ang * 3.0 - t * 2.4)), 6.0);
            col += hue * band * (1.0 + .8 * runner) + W * band * band * .35;
            col += hue * line(r - rr * .86, .012) * .35;
            // a faint wash of light on the ground inside the ring
            col += hue * smoothstep(rr, 0.0, r) * .07;
            a = max(a, band);
        }
        if (style == 3) {
            // Arcane: a rune circle turning slowly, with a hexagram inside
            float spin = t * .25;
            float outer = line(r - 1.32, .014) + line(r - 1.12, .01);
            float cell = floor((ang + spin) / (TAU / 18.0));
            vec2 g = vec2(fract((ang + spin) / (TAU / 18.0)), (r - 1.14) / .16);
            float inBand = step(0.0, g.y) * step(g.y, 1.0);
            // each cell a glyph: a few strokes picked by its hash
            float h = hash(vec2(cell, 3.7)), glyph = 0.0;
            glyph += line(g.x - .5, .05) * step(.3, h);
            glyph += line(g.y - .5, .07) * step(h, .7) * step(.2, g.x) * step(g.x, .8);
            glyph += line(g.x - g.y, .06) * step(.55, fract(h * 7.0));
            glyph *= inBand * step(.15, g.x) * step(g.x, .85);
            float star = line(polygon(r, ang + spin * 1.6, 3.0, 1.02), .012) + line(polygon(r, ang + spin * 1.6 + TAU / 6.0, 3.0, 1.02), .012);
            float runes = (outer + glyph * .9 + star * .8) * smoothstep(1.45, 1.3, r);
            vec3 hue = mix(A, W, .35) * (.85 + .15 * sin(t * 2.0));
            col += hue * runes * (1.0 + flare);
            a = max(a, clamp(runes, 0.0, 1.0));
        } else if (style == 4) {
            // Vortex: spiral arms drawn in towards the feet
            float arms = pow(max(0.0, sin(3.0 * ang + 5.0 * log(max(r, .05)) - t * 3.0)), 5.0);
            float fade = smoothstep(1.5, .3, r) * smoothstep(.05, .3, r);
            col += mix(M, A, arms) * arms * fade * .7;
            a = max(a, arms * fade * .7);
        } else if (style == 2) {
            // Flame: a pool of heat and drifting embers on the ground
            float heat = exp(-r * r * 1.6) * (.75 + .25 * fbm(p * 3.0 + vec2(0, -t * 1.5)));
            vec2 e = p * 9.0 + vec2(0.0, t * .6);
            float ember = step(.985, hash(floor(e))) * line(length(fract(e) - .5), .12) * (.6 + .4 * sin(t * 6.0 + hash(floor(e)) * 40.0));
            col += mix(M, A, heat) * heat * .45 + mix(A, W, .5) * ember * smoothstep(1.3, .2, r);
            a = max(a, heat * .45);
        } else if (style == 5) {
            // Storm: crackling light over the ground, flickering
            float n = 1.0 - abs(2.0 * fbm(vec2(ang * 2.0, r * 3.0 - t * 2.0) + floor(t * 9.0) * .37) - 1.0);
            float crack = pow(n, 14.0) * smoothstep(1.4, .4, r) * step(.35, hash(vec2(floor(t * 9.0), 1.0)));
            col += mix(A, W, .6) * crack * 1.3;
            a = max(a, crack);
        }
        if (a < .004) discard;
    } else if (kind == 1) {
        // an orb: a lit glass sphere filling the middle of the square, a soft halo round it
        vec2 p = local;
        float s = .42, d = length(p) / s;
        float halo = exp(-max(length(p) - s * .9, 0.0) * 7.0) * .5;
        col = mix(M, A, .5) * halo;
        a = halo;
        if (d < 1.0) {
            vec3 n = vec3(p / s, sqrt(1.0 - d * d));
            vec3 L = normalize(vec3(-.45, .6, .65));
            float diff = max(dot(n, L), 0.0);
            float spec = pow(max(dot(reflect(-L, n), vec3(0, 0, 1)), 0.0), 28.0);
            float fres = pow(1.0 - n.z, 2.5);
            // the core, seen through the glass: moving 3D noise, so it turns as a ball, not as a picture
            vec3 q = n * 2.4 + vec3(seed * 1.7, seed * .9, t * .7);
            float swirl = noise3(q) * .6 + noise3(q * 2.1 + 5.0) * .4;
            vec3 body;
            if (style == 5) {
                // Storm orbs: arcs crawling over the surface
                float arc = pow(1.0 - abs(2.0 * noise3(n * 4.0 + vec3(0, 0, floor(t * 12.0) * .5)) - 1.0), 10.0);
                body = mix(M * .25, A, swirl * .6) + mix(A, W, .7) * arc * 1.4;
            } else if (style == 3) {
                // Arcane orbs: a ring of light turning inside the glass
                float inner = line(length(n.xy - vec2(sin(t + seed), cos(t * .8 + seed)) * .15) - .45, .07);
                body = mix(M * .3, A, swirl * .5) + mix(A, W, .5) * inner;
            } else {
                body = mix(M * .35, A, smoothstep(.25, .85, swirl));
            }
            vec3 sphere = body * (.45 + .65 * diff) + W * spec * .9 + mix(A, W, .35) * fres * 1.1 + W * exp(-d * d * 5.0) * .35;
            float edge = smoothstep(1.0, .94, d);
            col = mix(col, sphere, edge);
            a = mix(a, 1.0, edge);
        }
        if (a < .004) discard;
    } else if (kind == 2) {
        // a flame: noise rising through a tapering shape; white-hot at the root
        vec2 q = vec2(local.x, local.y);
        float n = fbm(vec2(q.x * 2.2 + seed, q.y * 2.8 - t * 2.4));
        float n2 = noise(vec2(q.x * 5.0 - seed, q.y * 6.0 - t * 4.0));
        float x = q.x + (n - .5) * .55 * q.y;
        float w = pow(max(1.0 - q.y, 0.0), .65) * .8;
        float body = smoothstep(w, w * .25, abs(x)) * smoothstep(1.0, .5, q.y + (n2 - .5) * .45) * smoothstep(0.0, .1, q.y);
        float heat = body * (1.0 - q.y * .75);
        col = mix(M * .7, A, smoothstep(.15, .6, heat)) * body * 1.2 + W * smoothstep(.6, .9, heat) * .8;
        float glow = exp(-abs(x) * 3.0) * smoothstep(1.0, 0.0, q.y) * .18;
        col += M * glow;
        a = clamp(body + glow, 0.0, 1.0);
        if (a < .004) discard;
    } else if (kind == 3) {
        // a cylinder of light around the player: the near side and (dimmer) the far side through it
        float x = clamp(local.x, -.999, .999), y = local.y;
        float front = asin(x), back = 3.14159265 - front;
        float depthGain = 1.0 / max(sqrt(1.0 - x * x), .25) * .35;
        float fade = smoothstep(0.0, .12, y) * smoothstep(1.0, .45, y);
        float light = 0.0;
        if (style == 4) {
            // Vortex: strands spiralling up
            float s1 = pow(max(0.0, sin(3.0 * front + y * 9.0 - t * 3.5)), 10.0);
            float s2 = pow(max(0.0, sin(3.0 * back + y * 9.0 - t * 3.5)), 10.0);
            light = (s1 + s2 * .45) * (.6 + depthGain);
            col = mix(M, A, y) * light;
        } else if (style == 5) {
            // Storm: a few bolts at a time, each holding for a moment then jumping elsewhere
            for (int k = 0; k < 3; k++) {
                float slot = floor(t * 5.0 + float(k) * .37);
                float at = hash(vec2(slot, float(k) + 2.0)) * TAU;
                float jag = (fbm(vec2(y * 7.0, slot + float(k) * 9.0)) - .5) * .9;
                float dth = mod(front - at - jag + 3.14159265, TAU) - 3.14159265;
                float on = step(.25, hash(vec2(slot, float(k) + 7.0)));
                light += (line(dth, .03) + line(dth, .12) * .25) * on;
            }
            col = mix(A, W, .55) * light;
        }
        light *= fade;
        col *= fade;
        a = clamp(light, 0.0, 1.0);
        if (a < .004) discard;
    } else {
        // the halo above the head
        float r = length(local);
        float band = line(r - .72, .05);
        float sparkle = pow(max(0.0, sin(atan(local.y, local.x) * 10.0 + t * 2.0)), 18.0) * band;
        col = mix(A, W, .4) * band * 1.2 + W * sparkle * .8 + A * exp(-abs(r - .72) * 9.0) * .25;
        a = clamp(band + sparkle, 0.0, 1.0);
        if (a < .004) discard;
    }

    // never true (nothing is a billion blocks away): keeps both samplers read, so no compiler drops them
    if (distance > 1e9) col += texture(Sampler0, local).rgb + texture(Sampler2, local).rgb;
    col *= 1.0 + flare * .8;
    // lift the mids so the colours stay rich rather than muddy
    col = pow(max(col, 0.0), vec3(.75));
    fragColor = vec4(col, clamp(a, 0.0, 1.0) * tint.a);
}
