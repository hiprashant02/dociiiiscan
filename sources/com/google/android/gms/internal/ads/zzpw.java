package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpw implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzpw(zzpx zzpxVar, String str) {
        this.zza = zzpxVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zzb(this.zza, this.zzb);
    }
}
