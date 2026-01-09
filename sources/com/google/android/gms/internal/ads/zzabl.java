package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabl implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzabl(zzabr zzabrVar, long j10, int i10) {
        this.zza = zzabrVar;
        this.zzb = j10;
        this.zzc = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzc(this.zza, this.zzb, this.zzc);
    }
}
