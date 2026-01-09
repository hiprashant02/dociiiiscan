package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpo implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzpo(zzpx zzpxVar, int i10, long j10, long j11) {
        this.zza = zzpxVar;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zze(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
