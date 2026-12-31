#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Kuro+ menu sky: the Atmosphere module's Nebula sky style on a slowly turning dome, with its stars.
// hash2, noise, skyFbm, skyNebula and the stars are copied from atmosphere.fsh: keep the two in step.

layout(std140) uniform MenuNebulaConfig {
    vec4 M_A; // sky colour, w time
    vec4 M_B; // second colour, w aspect (width / height)
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;
#else
in vec2 texCoord;
out vec4 fragColor;
#endif

#define SKY_T M_A.w
#define SKY_A M_A.rgb
#define SKY_B M_B.rgb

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

float skyFbm(vec2 p) {
    mat2 turn = mat2(.80, .60, -.60, .80);
    float sum = 0.0, amp = .5;
    for (int i = 0; i < 4; i++) {
        sum += amp * noise(p);
        p = turn * p * 2.03 + 11.0;
        amp *= .5;
    }
    return sum;
}

vec3 skyNebula(vec3 color, vec3 ray) {
    float t = SKY_T;
    vec2 p = ray.xz / (max(ray.y, 0.0) + .40) * 1.5;
    vec2 q = p + vec2(skyFbm(p + vec2(t * .020, 0.0)), skyFbm(p + vec2(5.2, -t * .016))) * 1.3;
    float gas = skyFbm(q * 1.35);
    float lanes = skyFbm(q * 2.6 + 9.0);
    vec3 tint = mix(SKY_A, SKY_B, smoothstep(.30, .70, skyFbm(q * .7 + 3.0)));
    float rise = smoothstep(0.0, .22, ray.y);
    color += tint * smoothstep(.34, .80, gas) * (.35 + .65 * lanes) * .85 * rise;
    return color + vec3(1.0) * pow(smoothstep(.62, .92, gas), 3.0) * .22 * rise;
}

void main() {
    // looking up into the sky at 45 degrees, turning very slowly
    vec2 uv = (texCoord * 2.0 - 1.0) * vec2(M_B.w, 1.0) * .62;
    float yaw = SKY_T * .006, pitch = .78;
    vec3 f = vec3(sin(yaw) * cos(pitch), sin(pitch), -cos(yaw) * cos(pitch));
    vec3 r = normalize(cross(f, vec3(0.0, 1.0, 0.0)));
    vec3 u = cross(r, f);
    vec3 ray = normalize(f + uv.x * r + uv.y * u);

    vec3 color = mix(vec3(.018, .028, .075), vec3(.004, .006, .022), smoothstep(0.0, .8, clamp(ray.y, 0.0, 1.0)));
    vec2 p = vec2(atan(ray.z, ray.x), asin(clamp(ray.y, -1.0, 1.0))) * 220.0;
    float seed = hash2(floor(p));
    float star = (1.0 - smoothstep(.028, .105, length(fract(p) - .5))) * smoothstep(.958, 1.0, seed);
    float twinkle = .78 + .22 * sin(SKY_T * 1.7 + seed * 83.0);
    color += vec3(.86, .83, 1.0) * star * twinkle * smoothstep(.04, .22, ray.y) * .6;
    fragColor = vec4(skyNebula(color, ray), 1.0);
}
