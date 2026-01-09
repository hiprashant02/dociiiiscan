package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfrx implements Runnable {
    public final /* synthetic */ zzfsf zza;
    public final /* synthetic */ zzfsm zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ zzfsk zzd;

    public /* synthetic */ zzfrx(zzfsf zzfsfVar, zzfsm zzfsmVar, int i10, zzfsk zzfskVar) {
        this.zza = zzfsfVar;
        this.zzb = zzfsmVar;
        this.zzc = i10;
        this.zzd = zzfskVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfsf.zza(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
