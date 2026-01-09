package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzpl implements Runnable {
    public final /* synthetic */ zzpx zza;
    public final /* synthetic */ zzhy zzb;

    public /* synthetic */ zzpl(zzpx zzpxVar, zzhy zzhyVar) {
        this.zza = zzpxVar;
        this.zzb = zzhyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpx.zza(this.zza, this.zzb);
    }
}
