package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabj implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzabj(zzabr zzabrVar, int i10, long j10) {
        this.zza = zzabrVar;
        this.zzb = i10;
        this.zzc = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzd(this.zza, this.zzb, this.zzc);
    }
}
