package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzclp implements Runnable {
    public final /* synthetic */ zzclx zza;
    public final /* synthetic */ Throwable zzb;

    public /* synthetic */ zzclp(zzclx zzclxVar, Throwable th2) {
        this.zza = zzclxVar;
        this.zzb = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzclx.zzh(this.zza, this.zzb);
    }
}
