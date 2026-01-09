package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzenm {
    public final com.google.common.util.concurrent.f zza;
    private final long zzb;
    private final Clock zzc;

    public zzenm(com.google.common.util.concurrent.f fVar, long j10, Clock clock) {
        this.zza = fVar;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j10;
    }

    public final boolean zza() {
        if (this.zzb < this.zzc.elapsedRealtime()) {
            return true;
        }
        return false;
    }
}
