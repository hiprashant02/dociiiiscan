package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfsp implements Runnable {
    public final /* synthetic */ zzfsw zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzfsp(zzfsw zzfswVar, Runnable runnable) {
        this.zza = zzfswVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsw.zzf(this.zza, this.zzb);
    }
}
