package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpn implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ long zzb;

    public /* synthetic */ zzpn(zzpx zzpxVar, long j10) {
        this.zza = zzpxVar;
        this.zzb = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zzc(this.zza, this.zzb);
    }
}
