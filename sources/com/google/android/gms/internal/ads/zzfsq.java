package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfsq implements Runnable {
    public final /* synthetic */ zzfsw zza;
    public final /* synthetic */ Runnable zzb;

    public /* synthetic */ zzfsq(zzfsw zzfswVar, Runnable runnable) {
        this.zza = zzfswVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsw.zzg(this.zza, this.zzb);
    }
}
