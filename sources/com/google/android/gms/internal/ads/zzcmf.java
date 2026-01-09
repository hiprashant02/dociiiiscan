package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcmf implements Runnable {
    public final /* synthetic */ zzcmj zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzcmf(zzcmj zzcmjVar, int i10, int i11) {
        this.zza = zzcmjVar;
        this.zzb = i10;
        this.zzc = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.zzb.execute(new zzcmg(this.zza, this.zzb, this.zzc));
    }
}
