package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzetm implements Runnable {
    public final /* synthetic */ Throwable zza;

    public /* synthetic */ zzetm(Throwable th2) {
        this.zza = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkz)).booleanValue();
        Throwable th2 = this.zza;
        if (booleanValue) {
            com.google.android.gms.ads.internal.zzv.zzp().zzx(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
        } else {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "TopicsSignal.fetchTopicsSignal");
        }
    }
}
