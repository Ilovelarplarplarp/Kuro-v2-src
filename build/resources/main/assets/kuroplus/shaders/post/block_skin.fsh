#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ Block Overlay: the outline and the animated skin of the block being looked at, worked out for every pixel
// of the finished world image. A pixel belongs to the block when the world position behind it (from the depth
// buffer) lies on one of the faces of the block's box.

uniform sampler2D SceneSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform BlockSkinConfig {
    mat4 InvViewProj;
    vec4 B_Min;    // the box's low corner from the camera, w z-zero-to-one
    vec4 B_Max;    // its high corner, w time in seconds
    vec4 B_Color;  // rgb the overlay's colour, w skin (0 none, 1..10)
    vec4 B_P0;     // skin cover, fill, line thickness in blocks, shape (0 frame, 1 corners)
    vec4 B_P1;     // line strength, sheen, settle (0..1 as the marks arrive), glow past the edges
    vec4 B_Sweep;  // xyz the way the overlay travelled to reach this block, w how far across it the sweep has got (0..1)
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

const float TAU = 6.2831853;
const vec3 WHITE = vec3(1.0);
#define C(h) (vec3(float((h >> 16) & 255), float((h >> 8) & 255), float(h & 255)) / 255.0)

// ---- helpers for the two metals

float sat(float x) { return clamp(x, 0.0, 1.0); }
float cubic(float x) { return x * x * (3.0 - 2.0 * x); }
float smooth_(float lo, float hi, float x) { return cubic(sat((x - lo) / (hi - lo))); }
vec3 mx(vec3 a, vec3 b, float amount) { return mix(a, b, sat(amount)); }

// 1 at whole numbers, 0 halfway between, smooth across the wrap.
float wave(float cycles) { return cubic(abs(fract(cycles) * 2.0 - 1.0)); }
float sin01(float cycles) { return 2.0 * wave(cycles - .25) - 1.0; }
float periodicDistance(float x, float period) {
    float scaled = x / period;
    return abs(scaled - floor(scaled + .5)) * period;
}
float bell(float distance_, float radius) { return cubic(sat(1.0 - abs(distance_) / radius)); }
float reciprocalGlow(float distance_, float radius) {
    float x = distance_ / radius;
    return 1.0 / (1.0 + x * x);
}

uint scramble(uint h) {
    h ^= h >> 16;
    h *= 0x7FEB352Du;
    h ^= h >> 15;
    h *= 0x846CA68Bu;
    return h ^ (h >> 16);
}
uint hash(int x, int y) { return scramble(uint(x) * 0x9E3779B9u ^ uint(y) * 0x85EBCA77u); }
float unit(uint h) { return float(h >> 8) * (1.0 / 16777216.0); }

float noise(float x, float y) {
    float fx = floor(x), fy = floor(y);
    int ix = int(fx), iy = int(fy);
    float sx = cubic(x - fx), sy = cubic(y - fy);
    float a = unit(hash(ix, iy)), b = unit(hash(ix + 1, iy)), c = unit(hash(ix, iy + 1)), d = unit(hash(ix + 1, iy + 1));
    return mix(mix(a, b, sx), mix(c, d, sx), sy);
}

// Four rotated octaves of smooth value noise.
float fbm(float x, float y) {
    float result = .55 * noise(x, y);
    float a = 1.57 * x - 1.19 * y + 5.31, b = 1.19 * x + 1.57 * y - 3.77;
    result += .265 * noise(a, b);
    x = 1.57 * a - 1.19 * b - 7.13;
    y = 1.19 * a + 1.57 * b + 9.61;
    result += .13 * noise(x, y);
    a = 1.57 * x - 1.19 * y + 13.17;
    b = 1.19 * x + 1.57 * y + 2.83;
    return result + .055 * noise(a, b);
}

// Cool steel, blue-grey reflections, silver and white highlights.
vec3 chromeRamp(float value) {
    float x = sat(value);
    vec3 c = mx(C(0x080D16), C(0x303F53), smooth_(0.0, .24, x));
    c = mx(c, C(0x788DA8), smooth_(.17, .48, x));
    c = mx(c, C(0xB8CBDF), smooth_(.39, .7, x));
    c = mx(c, C(0xE6F2FC), smooth_(.63, .9, x));
    return mx(c, WHITE, smooth_(.84, 1.0, x));
}

// Deep bronze through amber and polished yellow gold to champagne.
vec3 goldRamp(float value) {
    float x = sat(value);
    vec3 c = mx(C(0x1D0B02), C(0x5A2B05), smooth_(0.0, .24, x));
    c = mx(c, C(0xAA5D0B), smooth_(.17, .45, x));
    c = mx(c, C(0xE3A52C), smooth_(.37, .67, x));
    c = mx(c, C(0xFFD76B), smooth_(.59, .85, x));
    c = mx(c, C(0xFFEDAC), smooth_(.77, .96, x));
    return mx(c, C(0xFFF8DE), smooth_(.91, 1.0, x));
}

// Chrome and Gold are mirrors of a simple room: a dark floor, a bright horizon, a pale sky and one lamp. What a
// point shows depends on where the ray from your eye bounces to (R), so the reflection slides as you move.
vec3 metal(vec2 pc, vec2 fuv, vec3 R, float t, float edge, bool gold) {
    float x = fuv.x - .5, y = fuv.y - .5;
    float rippleA = sin01(pc.x * 1.08 + pc.y * .27 + t * .061), rippleB = sin01(pc.y * 1.42 - pc.x * .46 - t * .047);
    float rippleC = sin01(pc.x * 2.18 + pc.y * .61 + t * .083);
    float bevel = 1.0 - smooth_(0.0, .092, edge);
    // how far above the horizon the reflected ray points, bent a little by slow ripples in the surface
    // Only part of it comes from the angle: a floor seen from above reflects nothing but sky, and a whole face of
    // plain white is no mirror to the eye. The rest runs across the face, so the horizon always crosses it somewhere.
    float h = R.y * .3 + (pc.y - .5) * .55 + .058 * rippleA + .032 * rippleB + .014 * rippleC + bevel * y * .19;
    float value = .075 + .225 * smooth_(-.52, -.09, h);
    value += .37 * smooth_(-.055, .055, h);
    value += .18 * smooth_(.015, .56, h);
    value -= .255 * bell(h - .105, .092);   // a dark strip just above the horizon
    value += .53 * bell(h, .052);           // the horizon itself
    value += .13 * bell(h - .31, .145);     // an overhead softbox
    value += .145 * bell(h + .275, .11);    // a muted second reflection below
    // the lamp: a hard highlight where the reflected ray points at it, and its wide soft bloom
    float lamp = max(dot(normalize(R + vec3(.05 * rippleA, 0.0, .05 * rippleB)), normalize(vec3(.45, .65, .35))), 0.0);
    float glint = pow(lamp, 90.0) + .25 * pow(lamp, 12.0);
    float sideLight = sat(.5 + .66 * y - .42 * x);   // the bevel catches more light on one side
    value = mix(value, .14 + .72 * sideLight, bevel * .72);
    vec3 c = gold ? goldRamp(value) : chromeRamp(value);
    c = mx(c, gold ? C(0xFFF1B0) : C(0xD5F0FF), glint * .68);
    c = mx(c, gold ? C(0xFFF8D6) : WHITE, bell(edge - .031, .032) * (.25 + .43 * sideLight));
    c = mx(c, gold ? C(0x482000) : C(0x182334), (1.0 - smooth_(0.0, .028, edge)) * .28);
    return mx(c, WHITE, glint * glint * .64 + bell(h, .035) * .19);
}

// ---- Scenes inside the block. The block is a glass box and each scene is a small 3D world in it, worked out
// from the line of sight through the box, so it has real depth and turns as you walk round it.

vec3 gQ;    // where the line of sight enters the box; the box runs -.5 to .5 each way
vec3 gD;    // its direction
vec2 gLat;  // for scenes built in layers behind a face: how far the line of sight slides across the face per block of depth

float hashv(vec2 p) {
    vec3 h = fract(vec3(p.xyx) * .1031);
    h += dot(h, h.yzx + 33.33);
    return fract((h.x + h.y) * h.z);
}

float noise2(vec2 p) {
    vec2 cell = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hashv(cell), hashv(cell + vec2(1.0, 0.0)), f.x), mix(hashv(cell + vec2(0.0, 1.0)), hashv(cell + vec2(1.0)), f.x), f.y);
}

float fbm2(vec2 p) {
    mat2 turn = mat2(.80, .60, -.60, .80);
    float sum = 0.0, amp = .5;
    for (int i = 0; i < 4; i++) {
        sum += amp * noise2(p);
        p = turn * p * 2.03 + 11.0;
        amp *= .5;
    }
    return sum;
}

float hash3(vec3 p) {
    p = fract(p * .1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

float noise3(vec3 p) {
    vec3 i = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash3(i), hash3(i + vec3(1.0, 0.0, 0.0)), f.x), mix(hash3(i + vec3(0.0, 1.0, 0.0)), hash3(i + vec3(1.0, 1.0, 0.0)), f.x), f.y),
               mix(mix(hash3(i + vec3(0.0, 0.0, 1.0)), hash3(i + vec3(1.0, 0.0, 1.0)), f.x), mix(hash3(i + vec3(0.0, 1.0, 1.0)), hash3(i + vec3(1.0)), f.x), f.y), f.z);
}

// How far along the line of sight the box ends.
float exitT() {
    vec3 d = mix(gD, vec3(1e-5), vec3(lessThan(abs(gD), vec3(1e-5))));
    vec3 t = (mix(vec3(-.5), vec3(.5), vec3(greaterThan(d, vec3(0.0)))) - gQ) / d;
    return max(min(t.x, min(t.y, t.z)), 0.0);
}

// How close the line of sight passes to a point in the box.
float passes(vec3 p) {
    vec3 v = p - gQ;
    return length(v - gD * max(dot(v, gD), 0.0));
}

// Infinity: the box is lined with mirrors and lit round its rim, so the rim repeats inward for ever.
vec3 infinity(vec2 fuv, vec3 A, vec3 B, float t) {
    vec3 c = vec3(.004, .005, .012);
    for (int k = 1; k <= 12; k++) {
        float fk = float(k);
        vec2 p = fuv - .5 + gLat * fk * .10;
        p = abs(mod(p + .5, 2.0) - 1.0) - .5; // past a side wall the view folds back, as in a mirror
        float e = max(abs(p.x), abs(p.y));
        float lamps = .65 + .35 * smoothstep(.2, .8, abs(fract((abs(p.x) > abs(p.y) ? p.y : p.x) * 9.0) - .5) * 2.0);
        float pulse = .7 + .3 * sin(t * 1.6 - fk * .7);
        c += mix(A, B, fk / 12.0) * (bell(e - .44, .022) * lamps + .22 * bell(e - .44, .09)) * pow(.8, fk) * pulse * 1.5;
    }
    return c;
}

// Plasma: a globe with a bright electrode at the centre and arcs wandering from it to the glass.
vec3 plasmaGlobe(vec3 A, vec3 B, float t) {
    vec3 c = vec3(.012, .008, .022);
    float core = passes(vec3(0.0));
    c += mix(A, WHITE, .7) * .004 / (core * core + .003) + A * .02 / (core + .08);
    for (int i = 0; i < 7; i++) {
        float fi = float(i);
        vec3 dir = normalize(vec3(sin(t * .31 * (1.0 + fi * .13) + fi * 2.1), sin(t * .27 + fi * 1.7) * .8, cos(t * .23 * (1.0 + .1 * fi) + fi * 4.3)));
        float near = 1e9;
        for (int j = 0; j < 12; j++) {
            float along = (float(j) + .5) / 12.0;
            vec3 kink = vec3(noise2(vec2(along * 6.0 + fi * 9.0, t * 2.3)), noise2(vec2(along * 6.0 + fi * 5.0, t * 2.3 + 7.0)), noise2(vec2(along * 6.0 + fi * 3.0, t * 2.3 + 13.0))) - .5;
            near = min(near, passes(dir * .48 * along + kink * .13 * sin(along * 3.14159)));
        }
        float flicker = .6 + .4 * noise2(vec2(t * 9.0, fi * 3.0));
        c += mix(A, B, .5 + .5 * sin(fi * 1.9)) * .0011 / (near * near + .0011) * flicker;
        c += WHITE * .00018 / (near * near + .00012) * flicker;
    }
    return c;
}

float smin(float a, float b, float k) {
    float h = clamp(.5 + .5 * (b - a) / k, 0.0, 1.0);
    return mix(b, a, h) - k * h * (1.0 - h);
}

float lavaShape(vec3 p, float t) {
    float d = p.y + .46; // the pool at the bottom
    for (int i = 0; i < 5; i++) {
        float fi = float(i);
        vec3 at = vec3(sin(fi * 2.4 + t * .21) * .2, sin(t * (.17 + fi * .04) + fi * 1.9) * .36, cos(fi * 1.7 + t * .19) * .2);
        d = smin(d, length(p - at) - (.1 + .04 * sin(fi * 3.0 + t * .3)), .13);
    }
    return d;
}

// Lava Lamp: soft blobs rising, merging and sinking in a lit liquid.
vec3 lavaLamp(vec3 A, vec3 B, float t) {
    float end = exitT(), at = 0.0;
    vec3 liquid = mix(A * .22, B * .30, gQ.y + .5 + gD.y * end * .5) + A * .25 * exp(-(gQ.y + gD.y * end + .5) * 5.0);
    for (int i = 0; i < 40; i++) {
        vec3 p = gQ + gD * at;
        float d = lavaShape(p, t);
        if (d < .003) {
            vec2 e = vec2(.004, 0.0);
            vec3 n = normalize(vec3(lavaShape(p + e.xyy, t), lavaShape(p + e.yxy, t), lavaShape(p + e.yyx, t)) - d);
            vec3 body = mix(B, A, smoothstep(-.4, .4, p.y));
            float lit = .75 + .6 * max(dot(n, normalize(vec3(.3, -.8, .4))), 0.0); // the lamp is underneath
            float rim = pow(1.0 - max(dot(n, -gD), 0.0), 3.0);
            return body * lit * 1.1 + mix(body, WHITE, .6) * rim * .7;
        }
        at += d;
        if (at > end) break;
    }
    return liquid;
}

// Storm: a thundercloud filling the box, lit from inside whenever the lightning goes.
vec3 storm(vec3 A, float t) {
    float end = exitT(), seen = 1.0;
    float beat = floor(t * .8), flash = pow(max(0.0, 1.0 - fract(t * .8) * 3.5), 2.0) * step(.45, hashv(vec2(beat, 3.0)));
    flash *= .6 + .4 * sin(t * 60.0);
    vec3 bolt = vec3(hashv(vec2(beat, 7.0)) - .5, .05, hashv(vec2(beat, 11.0)) - .5) * vec3(.6, 1.0, .6);
    vec3 c = vec3(0.0), sky = mix(vec3(.07, .09, .14), vec3(.03, .04, .07), gQ.y + .5);
    float jitter = hash3(gQ * 91.0 + gD * 17.0);
    for (int i = 0; i < 20; i++) {
        vec3 p = gQ + gD * end * (float(i) + jitter) / 20.0;
        vec3 w = p * 3.2 + vec3(t * .06, 0.0, t * .04);
        float density = smoothstep(.42, .7, noise3(w) * .6 + noise3(w * 2.1 + 5.0) * .3 + noise3(w * 4.3 + 9.0) * .1) * smoothstep(-.5, -.15, p.y);
        float amount = density * end * .55;
        float near = length(p - bolt);
        vec3 lit = vec3(.42, .47, .58) * (.35 + .65 * smoothstep(-.3, .5, p.y)) + mix(A, WHITE, .6) * flash * .5 / (near * near * 9.0 + .12);
        c += seen * amount * lit;
        seen *= 1.0 - min(amount, 1.0);
    }
    c += sky * seen;
    // the bolt itself, for the instant it is there
    float near = 1e9;
    for (int j = 0; j < 9; j++) {
        float along = float(j) / 8.0;
        near = min(near, passes(bolt + vec3((hashv(vec2(beat, along * 40.0)) - .5) * .16, -along * .52, (hashv(vec2(beat + 5.0, along * 40.0)) - .5) * .16)));
    }
    c += mix(A, WHITE, .8) * flash * .0009 / (near * near + .0005);
    // rain: thin fast streaks in two layers behind the face
    for (int k = 0; k < 2; k++) {
        vec2 p = (gQ.xy + gQ.zy) * (k == 0 ? 14.0 : 23.0) + gLat * float(k + 1) * 3.0;
        float column = floor(p.x), fall = fract(p.y * .12 + t * (2.2 + hashv(vec2(column, 5.0))) + hashv(vec2(column, 1.0)));
        c += vec3(.5, .6, .75) * bell(fract(p.x) - .5, .09) * smoothstep(.86, 1.0, fall) * .12;
    }
    return c;
}

float caustic(vec2 p, float t) {
    float a = 1.0 - abs(2.0 * noise2(p * 5.0 + vec2(t * .25, t * .1)) - 1.0), b = 1.0 - abs(2.0 * noise2(p * 7.3 + vec2(-t * .2, t * .17) + 9.0) - 1.0);
    return pow(a * b, 3.0);
}

// Depths: open water lit from above: shafts of sunlight, their net of light on the sand, rising bubbles.
vec3 depths(vec3 A, float t) {
    float end = exitT();
    vec3 deep = mix(A, vec3(0.0, .25, .45), .55) * .10, shallow = mix(A, vec3(.25, .95, .9), .55) * .55, far = gQ + gD * end;
    vec3 c = mix(deep, shallow, smoothstep(-.6, .7, far.y));
    if (far.y < -.495) { // the sand
        vec3 sand = vec3(.62, .55, .38) * (.25 + .15 * fbm2(far.xz * 9.0));
        c = mix(c, sand + shallow * caustic(far.xz * 1.3, t) * 1.3, .75);
    }
    float jitter = hash3(gQ * 73.0 + gD * 29.0), shafts = 0.0;
    for (int i = 0; i < 16; i++) {
        vec3 p = gQ + gD * end * (float(i) + jitter) / 16.0;
        shafts += caustic(p.xz + vec2(.22, .09) * (p.y + .5), t) * smoothstep(-.6, .5, p.y);
    }
    c += mix(shallow, WHITE, .35) * shafts / 16.0 * end * 1.6;
    for (int i = 0; i < 10; i++) {
        float fi = float(i), h = hashv(vec2(fi, 2.0)), rise = fract(t * (.08 + .1 * h) + hashv(vec2(fi, 5.0)));
        vec3 at = vec3((hashv(vec2(fi, 8.0)) - .5) * .7 + sin(rise * 14.0 + fi) * .02, rise - .5, (hashv(vec2(fi, 13.0)) - .5) * .7);
        float d = passes(at), r = .012 + .022 * h;
        c += WHITE * (bell(d - r, .005) * .55 + bell(d - r * .45, r * .3) * .25) * smoothstep(0.0, .08, rise) * smoothstep(1.0, .9, rise);
    }
    return c;
}

// Rift: sheets of stars at different depths drifting past each other, with veils of light between them.
vec3 rift(vec2 fuv, vec3 A, vec3 B, float t) {
    vec3 c = mix(vec3(.010, .004, .028), A * .07, .5);
    for (int k = 0; k < 7; k++) {
        float fk = float(k), turn = fk * 1.3 + t * .025 * (1.0 + fk * .3);
        vec2 p = fuv - .5 + gLat * (.12 + fk * .24);
        p = mat2(cos(turn), sin(turn), -sin(turn), cos(turn)) * p * (3.0 + fk * 2.2) + t * vec2(.02, .035) * (fk + 1.0);
        vec2 i = floor(p), d = p - i - (.2 + .6 * vec2(hashv(i + 3.1 + fk), hashv(i + 7.7 + fk)));
        float h = hashv(i + fk * 17.0), dim = 1.0 / (1.0 + fk * .45);
        c += mix(mix(A, B, hashv(i + 1.3)), WHITE, .35) * step(.5, h) * exp(-dot(d, d) * 42.0) * (.5 + .5 * sin(t * (1.0 + h * 2.0) + h * 30.0)) * 1.5 * dim;
        c += mix(B, A, fk / 6.0) * pow(fbm2(p * .32 + fk * 5.0), 3.0) * .55 * dim;
    }
    return c;
}

// x how far from the border of this cell, yz the cell's id.
vec3 cells(vec2 p) {
    vec2 i = floor(p), f = fract(p), best = vec2(0.0), id = vec2(0.0);
    float d1 = 9.0;
    for (int y = -1; y <= 1; y++) for (int x = -1; x <= 1; x++) {
        vec2 g = vec2(float(x), float(y)), o = g + vec2(hashv(i + g), hashv(i + g + 71.7)) - f;
        float d = dot(o, o);
        if (d < d1) { d1 = d; best = o; id = i + g; }
    }
    float border = 9.0;
    for (int y = -2; y <= 2; y++) for (int x = -2; x <= 2; x++) {
        vec2 g = vec2(float(x), float(y)), o = g + vec2(hashv(i + g), hashv(i + g + 71.7)) - f;
        if (dot(o - best, o - best) > 1e-4) border = min(border, dot(.5 * (best + o), normalize(o - best)));
    }
    return vec3(border, id);
}

// What a cut stone's facet shows: bright bars of the room's light, at a place that depends on the facet's tilt.
float sparkle(vec2 dir, float t) {
    float a = .5 + .5 * sin(dot(dir, vec2(7.0, 4.0)) + t * .4), b = .5 + .5 * sin(dot(dir, vec2(-5.0, 8.0)) - t * .3);
    return pow(a, 6.0) + pow(b, 10.0) * .8;
}

// Gem: a cut stone. Each facet bends the view its own way, and bends red, green and blue slightly apart.
vec3 gem(vec2 fuv, vec3 A, float t) {
    vec3 c = A * .14;
    for (int layer = 0; layer < 2; layer++) { // the facets of the near side, and those of the far side seen through them
        vec3 cell = cells((fuv + gLat * (layer == 0 ? 0.0 : .3)) * (layer == 0 ? 3.2 : 2.3) + float(layer) * 7.0);
        vec2 tilt = (vec2(hashv(cell.yz), hashv(cell.yz + 9.0)) - .5) * 1.3, dir = gLat * .9 + tilt;
        vec3 fire = vec3(sparkle(dir, t), sparkle(dir * 1.07, t), sparkle(dir * 1.14, t));
        float weight = layer == 0 ? 1.0 : .5;
        c += mix(A, WHITE, .55) * fire * 1.1 * weight + A * hashv(cell.yz + 3.0) * .22 * weight;
        c += mix(A, WHITE, .7) * (1.0 - smoothstep(0.0, .03, cell.x)) * .45 * weight; // the edge between two facets
    }
    return c;
}

// Embers: a bed of coals on the floor of the box and sparks climbing off it.
vec3 embers(float t) {
    float end = exitT();
    vec3 far = gQ + gD * end, c = vec3(.014, .009, .007) + vec3(1.0, .32, .06) * .16 * exp(-(far.y + .5) * 3.5);
    if (far.y < -.495) {
        float n = fbm2(far.xz * 7.0 + t * .03), hot = smoothstep(.32, .68, n) * (.7 + .3 * sin(t * 1.3 + n * 22.0));
        c += mix(vec3(.55, .05, 0.0), vec3(1.0, .68, .2), hot) * hot * 1.1 + vec3(.05, .03, .025) * n;
    }
    for (int i = 0; i < 28; i++) {
        float fi = float(i), h = hashv(vec2(fi, 1.7)), life = fract(t * (.1 + .16 * h) + hashv(vec2(fi, 9.1)));
        vec3 at = vec3((hashv(vec2(fi, 4.4)) - .5) * .72 + sin(life * 9.0 + fi) * .05, life - .5, (hashv(vec2(fi, 6.3)) - .5) * .72 + cos(life * 7.0 + fi * 2.0) * .05);
        float d = passes(at), fade = (1.0 - life) * smoothstep(0.0, .1, life);
        c += mix(vec3(1.0, .45, .08), vec3(1.0, .9, .55), h) * fade * .00007 / (d * d + .00004);
    }
    return c;
}

vec3 inside(int which, vec2 fuv, float t, vec3 base) {
    vec3 A = base, B = mix(base.brg, WHITE, .12);
    if (which == 1) return infinity(fuv, A, B, t);
    if (which == 3) return plasmaGlobe(A, B, t);
    if (which == 4) return lavaLamp(A, B, t);
    if (which == 5) return storm(A, t);
    if (which == 6) return depths(A, t);
    if (which == 7) return rift(fuv, A, B, t);
    if (which == 8) return gem(fuv, A, t);
    return embers(t);
}

// rgb and how solid. pc: pattern coordinates, one continuous sheet folded round the whole block; fuv: the point
// on its own face (0..1); R: where the ray from the eye bounces to.
vec4 skin(int which, vec2 pc, vec2 fuv, vec3 R, float ndv, float t, vec3 base) {
    float edge = min(min(fuv.x, 1.0 - fuv.x), min(fuv.y, 1.0 - fuv.y));
    if (which == 2) return vec4(metal(pc, fuv, R, t, edge, false), 1.0);
    if (which == 9) return vec4(metal(pc, fuv, R, t, edge, true), 1.0);
    // the scenes sit behind glass: a faint reflection of the room on it, and a brighter bevel at the border
    vec3 c = inside(which, fuv, t, base);
    c += vec3(.55, .7, 1.0) * smoothstep(-.1, .5, R.y) * pow(1.0 - ndv, 3.0) * .22;
    return vec4(c + base * bell(edge - .03, .03) * .25, 1.0);
}

// The world behind this pixel, blurred until the block's 16 pixel art is gone: what shows through a skin when Show
// Block is up. Seen sharp, the block's big square pixels make the smooth skin over them look pixelated too.
vec3 frosted(float px) {
    vec2 res = vec2(textureSize(SceneSampler, 0));
    float r = min(.1 / px, 90.0); // a tenth of a block, in screen pixels
    vec3 sum = vec3(0.0);
    for (int i = 0; i < 32; i++) { // a spiral of 32 points, evenly spread over the disc
        float a = float(i) * 2.39996, d = sqrt((float(i) + .5) / 32.0) * r;
        sum += texture(SceneSampler, texCoord + vec2(cos(a), sin(a)) * d / res).rgb;
    }
    return sum / 32.0;
}

// The scene colour with the overlay on it, for a point f on a face fs blocks in size; px is one pixel in blocks.
vec3 shade(vec3 scene, vec2 f, vec2 fs, float px, vec2 pc, vec3 N, vec3 V) {
    vec2 uv = f / fs, near = min(f, fs - f);
    float t = B_Max.w, edge = min(near.x, near.y), ndv = max(dot(N, V), 0.0);
    vec3 base = B_Color.rgb, c = scene;
    int which = int(B_Color.w + .5);
    if (which > 0) {
        vec4 s = skin(which, pc, uv, reflect(-V, N), ndv, t, base);
        // only a trace of the block's own picture: it is 16 pixel art, and any more of it makes the skin look
        // pixelated. Show Block is the setting for seeing the block through the skin.
        float lum = dot(scene, vec3(.299, .587, .114));
        vec3 sc = s.rgb * mix(1.0, .45 + 1.1 * lum, .1);
        if (B_P0.x < .995) c = frosted(px);
        sc += pow(1.0 - ndv, 4.0) * .3 * mix(base, WHITE, .5);   // brighter towards a glancing angle, as glossy things are
        c = mix(c, clamp(sc, 0.0, 1.0), s.a * B_P0.x);
    }
    c = mix(c, base, B_P0.y);
    float line = 1.0 - smoothstep(B_P0.z - px, B_P0.z + px, edge);
    if (B_P0.w > .5) { // corners: only where both edges are close
        float arm = .3 * min(fs.x, fs.y) * (.35 + .65 * B_P1.z);
        line *= (1.0 - smoothstep(arm - px, arm + px, near.x)) * (1.0 - smoothstep(arm - px, arm + px, near.y));
    }
    // sheen: a highlight going round the face
    float angle = atan(uv.y - .5, uv.x - .5) / TAU;
    float lit = bell(fract(angle - t * .3) - .5, .16) * B_P1.y;
    c = mix(c, mix(base, WHITE, lit * .8), line * B_P1.x);
    // the line's light on the face beside it
    return c + base * (1.0 - line) * exp(-max(edge - B_P0.z, 0.0) / (.05 * min(fs.x, fs.y))) * .3 * B_P1.w * B_P1.x;
}

// The outline's light on what is around the block: the ground it sits in, the blocks beside it. p is the world
// behind this pixel; the light falls off with its distance from the box.
float halo(vec3 p, float far) {
    if (!(far < 1e5)) return 0.0; // sky
    vec3 lo = B_Min.xyz, hi = B_Max.xyz;
    float d = length(max(max(lo - p, p - hi), 0.0)), s = min(hi.x - lo.x, min(hi.y - lo.y, hi.z - lo.z));
    return (.6 * exp(-d / (.04 * s)) + .4 * exp(-d / (.16 * s))) * .55 * B_P1.w * B_P1.x * B_Sweep.w;
}

vec3 unproject(vec2 point, float depth) {
    float z = B_Min.w > 0.5 ? depth : depth * 2.0 - 1.0;
    vec4 p = InvViewProj * vec4(point * 2.0 - 1.0, z, 1.0);
    return p.xyz / p.w;
}

void main() {
    vec3 scene = texture(SceneSampler, texCoord).rgb;
    vec3 p = unproject(texCoord, texture(DepthSampler, texCoord).r);
    vec3 ray = normalize(unproject(texCoord, .5)); // not from p: at the sky's depth p has no direction
    float far = length(p), eps = .003 + far * .004;
    vec3 size = B_Max.xyz - B_Min.xyz, lo = p - B_Min.xyz, hi = B_Max.xyz - p;
    // on a face: inside the box and within eps of one of its planes. Where two are that close (along an edge),
    // the one the surface actually faces wins.
    vec3 d = min(abs(lo), abs(hi));
    vec3 n = abs(normalize(cross(dFdx(p), dFdy(p)) + 1e-9));
    vec3 score = mix(vec3(-1.0), n + .01, vec3(lessThan(d, vec3(eps))));
    float best = max(score.x, max(score.y, score.z));
    if (any(lessThan(lo, vec3(-eps))) || any(lessThan(hi, vec3(-eps))) || !(best >= 0.0)) {
        fragColor = vec4(scene + B_Color.rgb * halo(p, far), 1.0);
        return;
    }
    vec2 f, fs, lat;
    vec3 N;
    if (score.x >= best) { f = lo.zy; fs = size.zy; lat = ray.zy; N = vec3(lo.x < hi.x ? -1.0 : 1.0, 0.0, 0.0); }
    else if (score.y >= best) { f = lo.xz; fs = size.xz; lat = ray.xz; N = vec3(0.0, lo.y < hi.y ? -1.0 : 1.0, 0.0); }
    else { f = lo.xy; fs = size.xy; lat = ray.xy; N = vec3(0.0, 0.0, lo.z < hi.z ? -1.0 : 1.0); }
    // one pixel, in blocks, at this point: the width every edge is softened over
    float px = clamp(max(length(dFdx(p)), length(dFdy(p))), far * .0004, far * .01);
    // across the face the limit is exact: the ground or a neighbour lying in the same plane is not the block
    if (any(lessThan(f, vec2(-px * .5))) || any(greaterThan(f, fs + px * .5))) {
        fragColor = vec4(scene + B_Color.rgb * halo(p, far), 1.0);
        return;
    }
    f = clamp(f, vec2(0.0), fs);
    // the block's inside as one slanted sheet: every face gets a part of it, and the parts meet at the edges
    vec3 q = clamp(lo / size, 0.0, 1.0) - .5;
    vec2 pc = vec2(dot(q, vec3(.75, .2, -.6)), dot(q, vec3(.35, .85, .45))) + .5;
    gQ = clamp(lo / size, 0.0, 1.0) - .5;
    gD = normalize(ray / size);
    gLat = lat / fs / max(abs(dot(ray, N)), .12);
    // moving to a new block: the overlay wipes across it from the side it came from, behind a bright leading edge
    float along = dot(q, B_Sweep.xyz) / (abs(B_Sweep.x) + abs(B_Sweep.y) + abs(B_Sweep.z) + 1e-5) + .5;
    float front = B_Sweep.w * 1.35 - .1;
    float shown = 1.0 - smoothstep(front - .22, front, along);
    float lead = bell(along - front + .04, .09) * (1.0 - B_Sweep.w);
    fragColor = vec4(mix(scene, shade(scene, f, fs, px, pc, N, -ray), shown) + mix(B_Color.rgb, WHITE, .6) * lead * 1.4, 1.0);
}
