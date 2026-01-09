package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzegx implements zzecf {
    private final Context zza;
    private final zzdoe zzb;
    private final zzdnn zzc;
    private final zzfbp zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbjm zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziX)).booleanValue();
    private final zzebe zzi;
    private final zzdqy zzj;
    private final zzdre zzk;

    public zzegx(Context context, VersionInfoParcel versionInfoParcel, zzfbp zzfbpVar, Executor executor, zzdnn zzdnnVar, zzdoe zzdoeVar, zzbjm zzbjmVar, zzebe zzebeVar, zzdqy zzdqyVar, zzdre zzdreVar) {
        this.zza = context;
        this.zzd = zzfbpVar;
        this.zzc = zzdnnVar;
        this.zze = executor;
        this.zzf = versionInfoParcel;
        this.zzb = zzdoeVar;
        this.zzg = zzbjmVar;
        this.zzi = zzebeVar;
        this.zzj = zzdqyVar;
        this.zzk = zzdreVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzegx zzegxVar, zzfau zzfauVar, zzfbg zzfbgVar, zzdoi zzdoiVar, Object obj) {
        zzbjm zzbjmVar;
        zzbbz zzbbzVar = zzbci.zzcs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzegxVar.zzj.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzdoe zzdoeVar = zzegxVar.zzb;
        zzfbp zzfbpVar = zzegxVar.zzd;
        zzcel zza = zzdoeVar.zza(zzfbpVar.zze, zzfauVar, zzfbgVar.zzb.zzb);
        zza.zzac(zzfauVar.zzW);
        Context context = zzegxVar.zza;
        zzdoiVar.zza(context, zza.zzF());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzegxVar.zzj.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzbzp zzbzpVar = new zzbzp();
        zzdnn zzdnnVar = zzegxVar.zzc;
        zzcqw zzcqwVar = new zzcqw(zzfbgVar, zzfauVar, null);
        VersionInfoParcel versionInfoParcel = zzegxVar.zzf;
        zzbjm zzbjmVar2 = zzegxVar.zzg;
        boolean z10 = zzegxVar.zzh;
        zzebe zzebeVar = zzegxVar.zzi;
        zzdqy zzdqyVar = zzegxVar.zzj;
        zzdnj zzd = zzdnnVar.zzd(zzcqwVar, new zzdnk(new zzegw(context, zzdoeVar, zzfbpVar, versionInfoParcel, zzfauVar, zzbzpVar, zza, zzbjmVar2, z10, zzebeVar, zzdqyVar, zzegxVar.zzk), zza));
        zzbzpVar.zzc(zzd);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzdqyVar.zza().putLong(zzdqm.RENDERING_AD_COMPONENT_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzbkb.zzb(zza, zzd.zzg());
        zzd.zzc().zzo(new zzegq(zza), zzbzk.zzg);
        zzdod zzl = zzd.zzl();
        if (true != z10) {
            zzbjmVar = null;
        } else {
            zzbjmVar = zzbjmVar2;
        }
        zzl.zzi(zza, true, zzbjmVar, zzdqyVar.zza());
        zzfaz zzfazVar = zzfauVar.zzs;
        String str = zzfazVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfp)).booleanValue() && zzd.zzm().zze(true)) {
            str = zzcfw.zzb(str, zzcfw.zza(zzfauVar));
        }
        zzd.zzl();
        return zzgbs.zzm(zzdod.zzj(zza, zzfazVar.zzb, str, zzdqyVar.zza()), new zzegr(zzegxVar, zza, zzfauVar, zzd), zzegxVar.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final com.google.common.util.concurrent.f zza(zzfbg zzfbgVar, zzfau zzfauVar) {
        zzdoi zzdoiVar = new zzdoi();
        com.google.common.util.concurrent.f zzh = zzgbs.zzh(null);
        zzegs zzegsVar = new zzegs(this, zzfauVar, zzfbgVar, zzdoiVar);
        Executor executor = this.zze;
        com.google.common.util.concurrent.f zzn = zzgbs.zzn(zzh, zzegsVar, executor);
        zzn.addListener(new zzegt(zzdoiVar), executor);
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
