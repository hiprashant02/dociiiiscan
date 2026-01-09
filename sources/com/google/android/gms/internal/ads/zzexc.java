package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzexc implements Runnable {
    public final /* synthetic */ zzexg zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzexc(zzexg zzexgVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzexgVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.zzdz(this.zzb);
    }
}
