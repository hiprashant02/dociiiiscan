package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzccz implements Runnable {
    public final /* synthetic */ zzcbg zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzccz(zzcbg zzcbgVar, boolean z10, long j10) {
        this.zza = zzcbgVar;
        this.zzb = z10;
        this.zzc = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzv(this.zzb, this.zzc);
    }
}
