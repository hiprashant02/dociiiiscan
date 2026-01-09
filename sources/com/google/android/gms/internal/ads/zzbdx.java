package com.google.android.gms.internal.ads;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.commons.core.configs.TelemetryConfig;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbdx {
    public static final zzbds zza = zzbds.zzb("gads:app_permissions_caching_expiry_ms:expiry", 60000);
    public static final zzbds zzb = zzbds.zzb("gads:audio_caching_expiry_ms:expiry", TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    public static final zzbds zzc = zzbds.zzb("gads:battery_caching_expiry_ms:expiry", 10000);
    public static final zzbds zzd = zzbds.zzb("gads:device_info_caching_expiry_ms:expiry", 300000);
    public static final zzbds zze = zzbds.zzb("gads:hsdp_caching_expiry_ms:expiry", TTAdConstant.AD_MAX_EVENT_TIME);
    public static final zzbds zzf = zzbds.zzb("gads:memory_caching_expiry_ms:expiry", TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    public static final zzbds zzg = zzbds.zzb("gads:sdk_environment_caching_expiry_ms:expiry", TTAdConstant.AD_MAX_EVENT_TIME);
    public static final zzbds zzh = zzbds.zzb("gads:telephony_caching_expiry_ms:expiry", TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
}
