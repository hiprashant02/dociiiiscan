package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.CrashConfig;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbev {
    public static final zzbds zza;

    static {
        zzbds.zzb("gads:ad_loader:timeout_ms", 60000L);
        zza = zzbds.zzb("gads:rendering:timeout_ms", 60000L);
        zzbds.zzb("gads:resolve_future:default_timeout_ms", CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }
}
