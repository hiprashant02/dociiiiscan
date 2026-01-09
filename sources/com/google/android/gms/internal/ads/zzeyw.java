package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeyw implements zzgbo {
    final /* synthetic */ zzekg zza;
    final /* synthetic */ zzfgn zzb;
    final /* synthetic */ zzfgc zzc;
    final /* synthetic */ zzdfe zzd;
    final /* synthetic */ zzeyx zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeyw(zzeyx zzeyxVar, zzekg zzekgVar, zzfgn zzfgnVar, zzfgc zzfgcVar, zzdfe zzdfeVar) {
        this.zza = zzekgVar;
        this.zzb = zzfgnVar;
        this.zzc = zzfgcVar;
        this.zzd = zzdfeVar;
        this.zze = zzeyxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzfgq zzfgqVar;
        zzfgn zzfgnVar;
        Executor executor;
        Executor executor2;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfN)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Interstitial ad failed to load", th2);
        }
        zzdfe zzdfeVar = this.zzd;
        com.google.android.gms.ads.internal.client.zze zza = zzdfeVar.zza().zza(th2);
        zzeyx zzeyxVar = this.zze;
        synchronized (zzeyxVar) {
            zzeyxVar.zzi = null;
            zzdfeVar.zzb().zzdz(zza);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzim)).booleanValue()) {
                executor = zzeyxVar.zzb;
                executor.execute(new zzeys(this, zza));
                executor2 = zzeyxVar.zzb;
                executor2.execute(new zzeyt(this, zza));
            }
            zzfcm.zzb(zza.zza, th2, "InterstitialAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbeb.zzc.zze()).booleanValue() || (zzfgnVar = this.zzb) == null) {
                zzfgqVar = zzeyxVar.zzg;
                zzfgc zzfgcVar = this.zzc;
                zzfgcVar.zza(zza);
                zzfgcVar.zzh(th2);
                zzfgcVar.zzg(false);
                zzfgqVar.zzc(zzfgcVar.zzm());
            } else {
                zzfgnVar.zzc(zza);
                zzfgc zzfgcVar2 = this.zzc;
                zzfgcVar2.zzh(th2);
                zzfgcVar2.zzg(false);
                zzfgnVar.zza(zzfgcVar2);
                zzfgnVar.zzh();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfgq zzfgqVar;
        zzfgn zzfgnVar;
        Executor executor;
        Executor executor2;
        zzejr zzejrVar;
        zzezx zzezxVar;
        zzdea zzdeaVar = (zzdea) obj;
        zzeyx zzeyxVar = this.zze;
        synchronized (zzeyxVar) {
            zzeyxVar.zzi = null;
            zzbbz zzbbzVar = zzbci.zzim;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
                zzczj zzn = zzdeaVar.zzn();
                zzejrVar = zzeyxVar.zzd;
                zzn.zza(zzejrVar);
                zzezxVar = zzeyxVar.zze;
                zzn.zzd(zzezxVar);
            }
            this.zza.zzb(zzdeaVar);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
                executor = zzeyxVar.zzb;
                executor.execute(new zzeyu(this));
                executor2 = zzeyxVar.zzb;
                executor2.execute(new zzeyv(this));
            }
            if (!((Boolean) zzbeb.zzc.zze()).booleanValue() || (zzfgnVar = this.zzb) == null) {
                zzfgqVar = zzeyxVar.zzg;
                zzfgc zzfgcVar = this.zzc;
                zzfgcVar.zzb(zzdeaVar.zzp().zzb);
                zzfgcVar.zzd(zzdeaVar.zzl().zzg());
                zzfgcVar.zzg(true);
                zzfgqVar.zzc(zzfgcVar.zzm());
            } else {
                zzfgnVar.zzg(zzdeaVar.zzp().zzb);
                zzfgnVar.zze(zzdeaVar.zzl().zzg());
                zzfgc zzfgcVar2 = this.zzc;
                zzfgcVar2.zzg(true);
                zzfgnVar.zza(zzfgcVar2);
                zzfgnVar.zzh();
            }
        }
    }
}
