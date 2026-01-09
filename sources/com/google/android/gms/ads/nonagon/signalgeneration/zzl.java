package com.google.android.gms.ads.nonagon.signalgeneration;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzl implements Runnable {
    public final /* synthetic */ zzo zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ boolean zzc;

    public /* synthetic */ zzl(zzo zzoVar, boolean z10, boolean z11) {
        this.zza = zzoVar;
        this.zzb = z10;
        this.zzc = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzj(this.zzb, this.zzc);
    }
}
