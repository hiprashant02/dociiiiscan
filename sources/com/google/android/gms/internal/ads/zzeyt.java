package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeyt implements Runnable {
    public final /* synthetic */ zzeyw zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzeyt(zzeyw zzeywVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzeywVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzezx zzezxVar;
        zzezxVar = this.zza.zze.zze;
        zzezxVar.zzdz(this.zzb);
    }
}
