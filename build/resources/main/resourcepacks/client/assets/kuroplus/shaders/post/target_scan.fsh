#version 330
#ifdef KURO_SSO
#extension GL_ARB_separate_shader_objects : require
#endif

// Target ESP "Scan" shader — faithful port of target_scan.frag onto Kuro+'s PostPass pipeline.
// Paints the undulating scan band, hot laser core, exponential glow, ambient hologram, and
// directional velocity trail directly onto the target entity's 3D silhouette & depth buffer.

uniform sampler2D TargetSampler;
uniform sampler2D DepthSampler;
uniform sampler2D WorldDepthSampler;

layout(std140) uniform TargetScanConfig {
    mat4 InvMvp;
    vec4 Color;       // rgb = scan color, a = alpha
    vec4 CenterBand;  // xyz = camera-relative entity feet center, w = camera-relative band Y
    vec4 DirVelTime;  // x = dir (+1/-1), y = abs(vel), z = waveTime, w = u_alpha (fade 0..1)
    vec4 Flags;       // x = zZeroToOne (1.0 or 0.0), y = throughWalls (1.0 or 0.0), z = reverse depth (26.2+: far is 0), w = unused
};

#ifdef KURO_SSO
layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;
#else
in vec2 texCoord;
out vec4 fragColor;
#endif

const float BAND_HALF = 0.02;
const float WAVE_AMP = 0.03;
const float TRAIL_LEN = 0.5;
const float TRAIL_STRENGTH = 0.5;
const float GLOW_LEN = 0.12;
const float GLOW_STRENGTH = 0.6;
const float AMBIENT_LEN = 0.55;
const float AMBIENT_STRENGTH = 0.12;
const float HOT_MIX = 0.7;

void main() {
    float mask = texture(TargetSampler, texCoord).a;
    float rawDepth = texture(DepthSampler, texCoord).r;
    bool reverseZ = Flags.z > 0.5;
    if (mask < 0.01 || (reverseZ ? rawDepth <= 0.00001 : rawDepth >= 0.99999)) {
        discard;
    }

    if (Flags.y < 0.5) {
        float worldDepth = texture(WorldDepthSampler, texCoord).r;
        // behind the world: under reverse depth nearer is larger, and values shrink with distance, so the margin is a share
        if (reverseZ ? rawDepth < worldDepth * 0.97 : rawDepth > worldDepth + 0.0005) {
            discard;
        }
    }

    float ndcZ = Flags.x > 0.5 ? rawDepth : (rawDepth * 2.0 - 1.0);
    vec4 clip = vec4(texCoord * 2.0 - 1.0, ndcZ, 1.0);
    vec4 wp = InvMvp * clip;
    vec3 pos = wp.xyz / wp.w;

    vec2 radial = pos.xz - CenterBand.xz;
    float theta = atan(radial.y, radial.x);
    float uTime = DirVelTime.z;
    float wave = WAVE_AMP * (sin(theta * 3.0 + uTime * 2.6) + 0.45 * sin(theta * 5.0 - uTime * 3.4));
    float d = pos.y - (CenterBand.w + wave);
    float dist = abs(d);

    float core = 1.0 - smoothstep(BAND_HALF * 0.7, BAND_HALF, dist);
    float hot = 1.0 - smoothstep(BAND_HALF * 0.25, BAND_HALF * 0.45, dist);
    float glow = exp(-dist / GLOW_LEN) * GLOW_STRENGTH;
    float ambient = exp(-dist / AMBIENT_LEN) * AMBIENT_STRENGTH;

    float trail = 0.0;
    float behind = -d * DirVelTime.x - BAND_HALF;
    if (behind > 0.0) {
        float trailLen = TRAIL_LEN * (0.25 + 0.75 * DirVelTime.y);
        trail = (1.0 - clamp(behind / trailLen, 0.0, 1.0)) * TRAIL_STRENGTH;
    }

    vec3 hotColor = mix(Color.rgb, vec3(1.0), HOT_MIX);
    vec3 result = Color.rgb * (core + glow + ambient + trail) + hotColor * hot;
    float intensity = clamp(core + hot + glow + ambient + trail, 0.0, 1.0);
    fragColor = vec4(result, clamp(intensity * Color.a * DirVelTime.w, 0.0, 1.0));
}
