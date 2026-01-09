package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzevy implements Runnable {
    public final /* synthetic */ zzevz zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzevy(zzevz zzevzVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzevzVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzews zzewsVar;
        zzewsVar = this.zza.zze.zzd;
        zzewsVar.zzdz(this.zzb);
    }
}
