package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfm implements Runnable {
    public final /* synthetic */ zzcfn zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ boolean zzd;
    public final /* synthetic */ boolean zze;

    public /* synthetic */ zzcfm(zzcfn zzcfnVar, int i10, int i11, boolean z10, boolean z11) {
        this.zza = zzcfnVar;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = z10;
        this.zze = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfn.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
