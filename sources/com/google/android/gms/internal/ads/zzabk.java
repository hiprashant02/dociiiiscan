package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzabk implements Runnable {
    public final /* synthetic */ zzabr zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzabk(zzabr zzabrVar, Object obj, long j10) {
        this.zza = zzabrVar;
        this.zzb = obj;
        this.zzc = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzabr.zzh(this.zza, this.zzb, this.zzc);
    }
}
