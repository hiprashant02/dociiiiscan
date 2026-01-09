package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpr implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzpr(zzpx zzpxVar, Exception exc) {
        this.zza = zzpxVar;
        this.zzb = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zzg(this.zza, this.zzb);
    }
}
