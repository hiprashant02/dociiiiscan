package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcjk implements Runnable {
    public final /* synthetic */ zzcjl zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzcjk(zzcjl zzcjlVar, Runnable runnable) {
        this.zza = zzcjlVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbzk.zzf.execute(new zzcjf(this.zza, this.zzb));
    }
}
