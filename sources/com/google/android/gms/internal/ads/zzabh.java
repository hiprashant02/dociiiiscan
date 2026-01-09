package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabh implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzabh(zzabr zzabrVar, String str, long j10, long j11) {
        this.zza = zzabrVar;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzj(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
