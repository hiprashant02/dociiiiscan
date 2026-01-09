package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcmg implements Runnable {
    public final /* synthetic */ zzcmj zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzcmg(zzcmj zzcmjVar, int i10, int i11) {
        this.zza = zzcmjVar;
        this.zzb = i10;
        this.zzc = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzz(this.zzb - 1, this.zzc);
    }
}
