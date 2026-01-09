package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzedg implements zzecf {
    private final zzcpd zza;
    private final Context zzb;
    private final zzdoe zzc;
    private final zzfbp zzd;
    private final Executor zze;
    private final zzftl zzf;
    private final zzdqy zzg;

    public zzedg(zzcpd zzcpdVar, Context context, Executor executor, zzdoe zzdoeVar, zzfbp zzfbpVar, zzftl zzftlVar, zzdqy zzdqyVar) {
        this.zzb = context;
        this.zza = zzcpdVar;
        this.zze = executor;
        this.zzc = zzdoeVar;
        this.zzd = zzfbpVar;
        this.zzf = zzftlVar;
        this.zzg = zzdqyVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzc(zzedg zzedgVar, zzfbg zzfbgVar, zzfau zzfauVar, Object obj) {
        View zzdohVar;
        zzbbz zzbbzVar = zzbci.zzcs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzedgVar.zzg.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        Context context = zzedgVar.zzb;
        com.google.android.gms.ads.internal.client.zzr zza = zzfbv.zza(context, zzfauVar.zzu);
        zzcel zza2 = zzedgVar.zzc.zza(zza, zzfauVar, zzfbgVar.zzb.zzb);
        zza2.zzac(zzfauVar.zzW);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhU)).booleanValue() && zzfauVar.zzag) {
            zzdohVar = zzcps.zza(context, zza2.zzF(), zzfauVar);
        } else {
            zzdohVar = new zzdoh(context, zza2.zzF(), (com.google.android.gms.ads.internal.util.zzau) zzedgVar.zzf.apply(zzfauVar));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzedgVar.zzg.zza().putLong(zzdqm.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzcoa zza3 = zzedgVar.zza.zza(new zzcqw(zzfbgVar, zzfauVar, null), new zzcog(zzdohVar, zza2, new zzeda(zza2), zzfbv.zzb(zza)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            zzedgVar.zzg.zza().putLong(zzdqm.RENDERING_AD_COMPONENT_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzdod zzi = zza3.zzi();
        zzdqy zzdqyVar = zzedgVar.zzg;
        zzi.zzi(zza2, false, null, zzdqyVar.zza());
        zzcvu zzc = zza3.zzc();
        zzedb zzedbVar = new zzedb(zza2);
        zzgcd zzgcdVar = zzbzk.zzg;
        zzc.zzo(zzedbVar, zzgcdVar);
        zzfaz zzfazVar = zzfauVar.zzs;
        String str = zzfazVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfp)).booleanValue() && zza3.zzl().zze(true)) {
            str = zzcfw.zzb(str, zzcfw.zza(zzfauVar));
        }
        zza3.zzi();
        com.google.common.util.concurrent.f zzj = zzdod.zzj(zza2, zzfazVar.zzb, str, zzdqyVar.zza());
        if (zzfauVar.zzM) {
            zzj.addListener(new zzedc(zza2), zzedgVar.zze);
        }
        zzj.addListener(new zzedd(zzedgVar, zza2), zzedgVar.zze);
        return zzgbs.zzm(zzj, new zzede(zza3), zzgcdVar);
    }

    public static /* synthetic */ void zzd(zzedg zzedgVar, zzcel zzcelVar) {
        zzcelVar.zzab();
        zzfbp zzfbpVar = zzedgVar.zzd;
        zzcfn zzq = zzcelVar.zzq();
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzfbpVar.zza;
        if (zzfwVar != null && zzq != null) {
            zzq.zzs(zzfwVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbv)).booleanValue() && !zzcelVar.isAttachedToWindow()) {
            zzcelVar.onPause();
            zzcelVar.zzav(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final com.google.common.util.concurrent.f zza(zzfbg zzfbgVar, zzfau zzfauVar) {
        return zzgbs.zzn(zzgbs.zzh(null), new zzedf(this, zzfbgVar, zzfauVar), this.zze);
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
