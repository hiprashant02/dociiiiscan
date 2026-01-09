package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpu implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzpu(zzpx zzpxVar, boolean z10) {
        this.zza = zzpxVar;
        this.zzb = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zzi(this.zza, this.zzb);
    }
}
