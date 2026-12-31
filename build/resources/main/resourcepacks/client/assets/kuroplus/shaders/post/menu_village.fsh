#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ menu village, the finishing pass: puts the night sky behind the village (Scene, drawn by core/menu_blocks at
// up to twice the size; its alpha is how much of the pixel the village covers), a soft glow round what shines,
// falling snow, a darker left side for the menu to sit on, and the menu itself (Ui, drawn on nothing, colour already
// weighted by its alpha). In a section its list is not drawn flat: it is put on that section's notice board.

uniform sampler2D Scene;
uniform sampler2D Ui;

layout(std140) uniform MenuVillageConfig {
    vec4 P_A;   // time in seconds, aspect (width / height), picture moved right (in half-widths), how far flown in 0..1
    vec4 P_ACC; // the theme accent colour
    vec4 P_R;   // the camera's right, up and forward, scaled so forward + x * right + y * up is the ray through a pixel
    vec4 P_U;
    vec4 P_F;
    vec4 P_E;   // the eye; w 1 while a list is on a board
    vec4 P_O;   // the board's face: bottom-left corner, right and up edges
    vec4 P_BR;
    vec4 P_BU;
    vec4 P_UV;  // where the list is on the flat menu: u v of its bottom-left, then of its top-right
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;
#else
in vec2 texCoord;
out vec4 fragColor;
#endif

#define TIME P_A.x

float hash2(vec2 p) {
    vec3 h = fract(vec3(p.xyx) * .1031);
    h += dot(h, h.yzx + 33.33);
    return fract((h.x + h.y) * h.z);
}

float noise(vec2 p) {
    vec2 cell = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash2(cell), hash2(cell + vec2(1, 0)), f.x),
               mix(hash2(cell + vec2(0, 1)), hash2(cell + vec2(1)), f.x), f.y);
}

// the night sky along a ray: deep blue, stars, two slow curtains of northern lights in the theme colours
vec3 sky(vec3 ray) {
    vec3 col = mix(vec3(.022, .036, .085), vec3(.004, .007, .022), smoothstep(-.3, .6, ray.y));
    vec2 p = vec2(atan(ray.z, ray.x), ray.y) * vec2(70.0, 90.0);
    float seed = hash2(floor(p));
    float star = smoothstep(.12, .03, length(fract(p) - .5)) * step(.93, seed);
    col += vec3(.85, .9, 1.0) * star * (.6 + .4 * sin(TIME * 1.6 + seed * 90.0)) * .7;
    for (int i = 0; i < 2; i++) {
        float along = atan(ray.z, ray.x) * (2.0 + float(i)) + float(i) * 4.0;
        float wave = noise(vec2(along * 1.3, TIME * .05 + float(i) * 9.0));
        float band = exp(-pow((ray.y - .05 - .34 * wave + .12 * float(i)) * 5.0, 2.0));
        float rays = .55 + .45 * noise(vec2(along * 9.0, TIME * .12));
        col += mix(P_ACC.rgb, vec3(.2, .4, 1.0), float(i) * .7) * band * rays * .12;
    }
    return col;
}

void main() {
    vec2 uv = texCoord * 2.0 - 1.0;
    vec4 scene = texture(Scene, texCoord);
    vec3 ray = normalize(P_F.xyz + (uv.x - P_A.z) * P_R.xyz + uv.y * P_U.xyz);
    // the scene was cleared to nothing, so its colour is already weighted by how much of the pixel it covers
    vec3 col = scene.rgb + sky(ray) * (1.0 - scene.a);

    // glow: what is bright in a ring of neighbours spills over
    vec3 spill = vec3(0.0);
    for (int i = 0; i < 14; i++) {
        float a = float(i) * 2.399963, r = .004 + .018 * sqrt((float(i) + .5) / 14.0);
        vec3 s = texture(Scene, texCoord + vec2(cos(a) / P_A.y, sin(a)) * r).rgb;
        spill += max(s - .56, 0.0);
    }
    col += spill * (2.2 / 14.0);

    // falling snow in three depths
    vec2 wide = uv * vec2(P_A.y, 1.0);
    for (int i = 0; i < 3; i++) {
        float size = 6.0 + 5.0 * float(i);
        vec2 p = wide * size + vec2(sin(TIME * .3 + float(i) * 2.0) * .5, TIME * (.55 + .25 * float(i)));
        vec2 cell = floor(p);
        float h = hash2(cell + float(i) * 31.0);
        vec2 at = fract(p) - .5 - (vec2(h, fract(h * 9.1)) - .5) * .6;
        col += vec3(.8, .88, 1.0) * smoothstep(.055, .0, length(at)) * step(.62, h) * (.42 - .1 * float(i));
    }

    // the menu sits on the left: darker there, and darker toward the corners
    col *= mix(mix(.5 - .2 * P_A.w, .85, min(P_E.w, 1.0)), 1.0, smoothstep(-.9, .1 + .3 * P_A.w, uv.x));
    col *= 1.0 - .22 * dot(uv, uv);

    vec4 over = texture(Ui, texCoord);
    if (P_E.w > .5) {
        // the list's flat place stays empty; where this pixel's ray meets the board's face, the list is there
        vec2 in2 = step(P_UV.xy, texCoord) * step(texCoord, P_UV.zw);
        over *= 1.0 - in2.x * in2.y;
        vec3 n = normalize(cross(P_BR.xyz, P_BU.xyz));
        float dn = dot(ray, n);
        if (dn < 0.0) {
            float along = dot(P_O.xyz - P_E.xyz, n) / dn;
            vec3 q = P_E.xyz + ray * along - P_O.xyz;
            vec2 st = vec2(dot(q, P_BR.xyz) / dot(P_BR.xyz, P_BR.xyz), dot(q, P_BU.xyz) / dot(P_BU.xyz, P_BU.xyz));
            if (along > 0.0 && st == clamp(st, 0.0, 1.0)) {
                vec4 face = texture(Ui, mix(P_UV.xy, P_UV.zw, st));
                // the buttons stand up out of the snow (Play) or the ice (More): their feet sink under a wavy line of
                // drift or frost, and snow (or frost) lies along the top edge of each (sizes in blocks)
                float tall = length(P_BU.xyz), wide = length(P_BR.xyz), y = st.y * tall;
                bool ice = P_E.w > 1.5;
                float line = .35 + .25 * noise(vec2(st.x * wide * 1.3, 3.0)) + .1 * noise(vec2(st.x * wide * 5.0, 9.0));
                float buried = smoothstep(line + .04, line - .04, y);
                vec4 above = texture(Ui, mix(P_UV.xy, P_UV.zw, st + vec2(0.0, (.10 + .08 * noise(vec2(st.x * wide * 4.0, 1.0))) / tall)));
                float cap = smoothstep(.15, .4, face.a) * (1.0 - smoothstep(.05, .2, above.a));
                vec3 rime = ice ? vec3(.62, .88, .95) : vec3(.86, .91, 1.0);
                // the buttons' soft shadow on what is behind them, so they read over the bright tree and snow
                float shade = texture(Ui, mix(P_UV.xy, P_UV.zw, st + vec2(-.006, .012))).a;
                vec3 shown = face.rgb + col * (1.0 - face.a) * (1.0 - .5 * smoothstep(.05, .5, shade));
                shown = mix(shown, rime * (.75 + .25 * noise(st * vec2(wide, tall) * 6.0)), cap);
                // a bright lip of powder (or frost) where the button meets the ground
                float lip = smoothstep(.12, 0.0, abs(y - line)) * smoothstep(.1, .3, max(face.a, above.a));
                col = mix(shown, col, buried) + rime * lip * .35;
            }
        }
    }
    col = over.rgb + col * (1.0 - over.a);
    fragColor = vec4(col, 1.0);
}
