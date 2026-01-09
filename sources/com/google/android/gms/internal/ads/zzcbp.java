package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcbp implements Runnable {
    public final /* synthetic */ zzcby zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzcbp(zzcby zzcbyVar, int i10, int i11) {
        this.zza = zzcbyVar;
        this.zzb = i10;
        this.zzc = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcby.zzO(this.zza, this.zzb, this.zzc);
    }
}
