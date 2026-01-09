package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzjs implements Runnable {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ zzka zzc;
    public final /* synthetic */ zzoz zzd;

    public /* synthetic */ zzjs(Context context, boolean z10, zzka zzkaVar, zzoz zzozVar) {
        this.zza = context;
        this.zzb = z10;
        this.zzc = zzkaVar;
        this.zzd = zzozVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzov zzb = zzov.zzb(this.zza);
        if (zzb == null) {
            zzdx.zzf("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return;
        }
        if (this.zzb) {
            this.zzc.zzz(zzb);
        }
        this.zzd.zzb(zzb.zza());
    }
}
