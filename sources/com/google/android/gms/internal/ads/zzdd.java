package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdd {
    private static Executor zza;

    public static synchronized Executor zza() {
        Executor executor;
        synchronized (zzdd.class) {
            if (zza == null) {
                zza = zzeu.zzF("ExoPlayer:BackgroundExecutor");
            }
            executor = zza;
        }
        return executor;
    }
}
