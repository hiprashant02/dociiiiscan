package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeys implements Runnable {
    public final /* synthetic */ zzeyw zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzeys(zzeyw zzeywVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzeywVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzejr zzejrVar;
        zzejrVar = this.zza.zze.zzd;
        zzejrVar.zzdz(this.zzb);
    }
}
