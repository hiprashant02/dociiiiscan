package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfac implements Runnable {
    public final /* synthetic */ zzfae zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzfac(zzfae zzfaeVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzfaeVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzezx zzezxVar;
        zzezxVar = this.zza.zze.zzd;
        zzezxVar.zzdz(this.zzb);
    }
}
