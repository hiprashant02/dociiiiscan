package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdgg implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;
    private final zzhfh zzc;
    private final zzhfh zzd;
    private final zzhfh zze;
    private final zzhfh zzf;

    public zzdgg(zzhfh zzhfhVar, zzhfh zzhfhVar2, zzhfh zzhfhVar3, zzhfh zzhfhVar4, zzhfh zzhfhVar5, zzhfh zzhfhVar6) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar2;
        this.zzc = zzhfhVar3;
        this.zzd = zzhfhVar4;
        this.zze = zzhfhVar5;
        this.zzf = zzhfhVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcuj zza = ((zzcuu) this.zzb).zza();
        zzdaw zza2 = ((zzdbq) this.zzc).zza();
        zzdfv zza3 = ((zzdfx) this.zzd).zza();
        zzcxv zzb = ((zzcny) this.zze).zzb();
        zzefu zzefuVar = (zzefu) this.zzf.zzb();
        zzcpc zzd = ((zzcgl) this.zza.zzb()).zzd();
        zzd.zzi(zza.zzl());
        zzd.zzf(zza2);
        zzd.zzd(zza3);
        zzd.zze(new zzeia(null));
        zzd.zzg(new zzcpy(zzb, null));
        zzd.zzc(new zzcnw(null));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdR)).booleanValue()) {
            zzd.zzj(zzegd.zzb(zzefuVar));
        }
        zzcqj zzb2 = zzd.zzk().zzb();
        zzhfg.zzb(zzb2);
        return zzb2;
    }
}
