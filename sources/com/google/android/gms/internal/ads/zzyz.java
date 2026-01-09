package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzyz implements Runnable {
    public final /* synthetic */ zzza zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzyz(zzza zzzaVar, int i10, long j10, long j11) {
        this.zza = zzzaVar;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzzc zzzcVar;
        zzzcVar = this.zza.zzb;
        zzzcVar.zzZ(this.zzb, this.zzc, this.zzd);
    }
}
