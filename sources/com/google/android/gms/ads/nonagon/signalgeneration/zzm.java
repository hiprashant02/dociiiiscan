package com.google.android.gms.ads.nonagon.signalgeneration;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzm implements Runnable {
    public final /* synthetic */ zzo zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzm(zzo zzoVar, boolean z10) {
        this.zza = zzoVar;
        this.zzb = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzj(this.zzb, false);
    }
}
