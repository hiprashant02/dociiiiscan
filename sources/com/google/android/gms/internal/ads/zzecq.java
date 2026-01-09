package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzecq implements zzecf {
    private final zzcnn zza;
    private final Context zzb;
    private final zzdoe zzc;
    private final zzfbp zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbjm zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziX)).booleanValue();
    private final zzebe zzi;
    private final zzdqy zzj;
    private final zzdre zzk;

    public zzecq(zzcnn zzcnnVar, Context context, Executor executor, zzdoe zzdoeVar, zzfbp zzfbpVar, VersionInfoParcel versionInfoParcel, zzbjm zzbjmVar, zzebe zzebeVar, zzdqy zzdqyVar, zzdre zzdreVar) {
        this.zzb = context;
        this.zza = zzcnnVar;
        this.zze = executor;
        this.zzc = zzdoeVar;
        this.zzd = zzfbpVar;
        this.zzf = versionInfoParcel;
        this.zzg = zzbjmVar;
        this.zzi = zzebeVar;
        this.zzj = zzdqyVar;
        this.zzk = zzdreVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzecq zzecqVar, zzfau zzfauVar, zzfbg zzfbgVar, zzdoi zzdoiVar, Object obj) {
        zzecq zzecqVar2;
        zzbjm zzbjmVar;
        zzbbz zzbbzVar = zzbci.zzcs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzecqVar.zzj.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzdoe zzdoeVar = zzecqVar.zzc;
        zzfbp zzfbpVar = zzecqVar.zzd;
        zzcel zza = zzdoeVar.zza(zzfbpVar.zze, zzfauVar, zzfbgVar.zzb.zzb);
        zza.zzac(zzfauVar.zzW);
        zzdoiVar.zza(zzecqVar.zzb, zza.zzF());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzecqVar.zzj.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzbzp zzbzpVar = new zzbzp();
        zzcnn zzcnnVar = zzecqVar.zza;
        zzcqw zzcqwVar = new zzcqw(zzfbgVar, zzfauVar, null);
        VersionInfoParcel versionInfoParcel = zzecqVar.zzf;
        boolean z10 = zzecqVar.zzh;
        zzbjm zzbjmVar2 = zzecqVar.zzg;
        zzcnk zza2 = zzcnnVar.zza(zzcqwVar, new zzdee(new zzecs(versionInfoParcel, zzbzpVar, zzfauVar, zza, zzfbpVar, z10, zzbjmVar2, zzecqVar.zzi, zzecqVar.zzk), zza), new zzcnl(zzfauVar.zzaa));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzecqVar2 = zzecqVar;
            zzecqVar2.zzj.zza().putLong(zzdqm.RENDERING_AD_COMPONENT_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        } else {
            zzecqVar2 = zzecqVar;
        }
        zzdod zzh = zza2.zzh();
        if (true != z10) {
            zzbjmVar = null;
        } else {
            zzbjmVar = zzbjmVar2;
        }
        zzdqy zzdqyVar = zzecqVar2.zzj;
        zzh.zzi(zza, false, zzbjmVar, zzdqyVar.zza());
        zzbzpVar.zzc(zza2);
        zza2.zzc().zzo(new zzeco(zza), zzbzk.zzg);
        zzfaz zzfazVar = zzfauVar.zzs;
        String str = zzfazVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfp)).booleanValue() && zza2.zzi().zze(true)) {
            str = zzcfw.zzb(str, zzcfw.zza(zzfauVar));
        }
        zza2.zzh();
        return zzgbs.zzm(zzdod.zzj(zza, zzfazVar.zzb, str, zzdqyVar.zza()), new zzecp(zzecqVar2, zza, zzfauVar, zza2), zzecqVar2.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final com.google.common.util.concurrent.f zza(zzfbg zzfbgVar, zzfau zzfauVar) {
        zzdoi zzdoiVar = new zzdoi();
        com.google.common.util.concurrent.f zzh = zzgbs.zzh(null);
        zzecm zzecmVar = new zzecm(this, zzfauVar, zzfbgVar, zzdoiVar);
        Executor executor = this.zze;
        com.google.common.util.concurrent.f zzn = zzgbs.zzn(zzh, zzecmVar, executor);
        zzn.addListener(new zzecn(zzdoiVar), executor);
        return zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final boolean zzb(zzfbg zzfbgVar, zzfau zzfauVar) {
        zzfaz zzfazVar = zzfauVar.zzs;
        if (zzfazVar != null && zzfazVar.zza != null) {
            return true;
        }
        return false;
    }
}
