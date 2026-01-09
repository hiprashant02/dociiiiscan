package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfrv implements Runnable {
    public final /* synthetic */ zzfsf zza;
    public final /* synthetic */ zzfrm zzb;
    public final /* synthetic */ zzfsk zzc;

    public /* synthetic */ zzfrv(zzfsf zzfsfVar, zzfrm zzfrmVar, zzfsk zzfskVar) {
        this.zza = zzfsfVar;
        this.zzb = zzfrmVar;
        this.zzc = zzfskVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsf.zzb(this.zza, this.zzb, this.zzc);
    }
}
