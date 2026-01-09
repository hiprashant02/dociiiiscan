package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzekn implements zzgbo {
    final /* synthetic */ zzekg zza;
    final /* synthetic */ zzfgn zzb;
    final /* synthetic */ zzfgc zzc;
    final /* synthetic */ zzdga zzd;
    final /* synthetic */ zzeko zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzekn(zzeko zzekoVar, zzekg zzekgVar, zzfgn zzfgnVar, zzfgc zzfgcVar, zzdga zzdgaVar) {
        this.zza = zzekgVar;
        this.zzb = zzfgnVar;
        this.zzc = zzfgcVar;
        this.zzd = zzdgaVar;
        this.zze = zzekoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzcgl zzcglVar;
        zzfgq zzfgqVar;
        zzfgn zzfgnVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfN)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Native ad failed to load", th2);
        }
        zzdga zzdgaVar = this.zzd;
        com.google.android.gms.ads.internal.client.zze zza = zzdgaVar.zza().zza(th2);
        zzdgaVar.zzb().zzdz(zza);
        zzeko zzekoVar = this.zze;
        zzcglVar = zzekoVar.zzb;
        zzcglVar.zzA().execute(new zzekm(this, zza));
        zzfcm.zzb(zza.zza, th2, "NativeAdLoader.onFailure");
        this.zza.zza();
        if (!((Boolean) zzbeb.zzc.zze()).booleanValue() || (zzfgnVar = this.zzb) == null) {
            zzfgqVar = zzekoVar.zze;
            zzfgc zzfgcVar = this.zzc;
            zzfgcVar.zza(zza);
            zzfgcVar.zzh(th2);
            zzfgcVar.zzg(false);
            zzfgqVar.zzc(zzfgcVar.zzm());
            return;
        }
        zzfgnVar.zzc(zza);
        zzfgc zzfgcVar2 = this.zzc;
        zzfgcVar2.zzh(th2);
        zzfgcVar2.zzg(false);
        zzfgnVar.zza(zzfgcVar2);
        zzfgnVar.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzeke zzekeVar;
        zzcgl zzcglVar;
        zzfgq zzfgqVar;
        zzfgn zzfgnVar;
        zzeko zzekoVar = this.zze;
        zzcqg zzcqgVar = (zzcqg) obj;
        synchronized (zzekoVar) {
            zzczj zzn = zzcqgVar.zzn();
            zzekeVar = zzekoVar.zzd;
            zzn.zza(zzekeVar.zzd());
            this.zza.zzb(zzcqgVar);
            zzcglVar = zzekoVar.zzb;
            zzcglVar.zzA().execute(new zzekl(this));
            if (!((Boolean) zzbeb.zzc.zze()).booleanValue() || (zzfgnVar = this.zzb) == null) {
                zzfgqVar = zzekoVar.zze;
                zzfgc zzfgcVar = this.zzc;
                zzfgcVar.zzb(zzcqgVar.zzp().zzb);
                zzfgcVar.zzd(zzcqgVar.zzl().zzg());
                zzfgcVar.zzg(true);
                zzfgqVar.zzc(zzfgcVar.zzm());
            } else {
                zzfgnVar.zzg(zzcqgVar.zzp().zzb);
                zzfgnVar.zze(zzcqgVar.zzl().zzg());
                zzfgc zzfgcVar2 = this.zzc;
                zzfgcVar2.zzg(true);
                zzfgnVar.zza(zzfgcVar2);
                zzfgnVar.zzh();
            }
        }
    }
}
