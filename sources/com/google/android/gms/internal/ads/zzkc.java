package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzkc implements Runnable {
    public final /* synthetic */ zzkn zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ boolean zzc;

    public /* synthetic */ zzkc(zzkn zzknVar, int i10, boolean z10) {
        this.zza = zzknVar;
        this.zzb = i10;
        this.zzc = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkn.zzi(this.zza, this.zzb, this.zzc);
    }
}
