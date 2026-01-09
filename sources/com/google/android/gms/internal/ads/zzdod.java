package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdod {
    private final zzcva zza;
    private final zzdda zzb;
    private final zzcwj zzc;
    private final zzcww zzd;
    private final zzcxi zze;
    private final zzczz zzf;
    private final Executor zzg;
    private final zzdcw zzh;
    private final zzcmu zzi;
    private final com.google.android.gms.ads.internal.zzb zzj;
    private final zzbxi zzk;
    private final zzauy zzl;
    private final zzczq zzm;
    private final zzeat zzn;
    private final zzfio zzo;
    private final zzdre zzp;
    private final zzclx zzq;
    private final zzdoj zzr;

    public zzdod(zzcva zzcvaVar, zzcwj zzcwjVar, zzcww zzcwwVar, zzcxi zzcxiVar, zzczz zzczzVar, Executor executor, zzdcw zzdcwVar, zzcmu zzcmuVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbxi zzbxiVar, zzauy zzauyVar, zzczq zzczqVar, zzeat zzeatVar, zzfio zzfioVar, zzdre zzdreVar, zzdda zzddaVar, zzclx zzclxVar, zzdoj zzdojVar) {
        this.zza = zzcvaVar;
        this.zzc = zzcwjVar;
        this.zzd = zzcwwVar;
        this.zze = zzcxiVar;
        this.zzf = zzczzVar;
        this.zzg = executor;
        this.zzh = zzdcwVar;
        this.zzi = zzcmuVar;
        this.zzj = zzbVar;
        this.zzk = zzbxiVar;
        this.zzl = zzauyVar;
        this.zzm = zzczqVar;
        this.zzn = zzeatVar;
        this.zzo = zzfioVar;
        this.zzp = zzdreVar;
        this.zzb = zzddaVar;
        this.zzq = zzclxVar;
        this.zzr = zzdojVar;
    }

    public static /* synthetic */ boolean zzh(zzdod zzdodVar, View view, MotionEvent motionEvent) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkf)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
            zzdodVar.zzr.zzb(motionEvent);
        }
        zzdodVar.zzj.zza();
        if (view != null) {
            view.performClick();
            return false;
        }
        return false;
    }

    public static final com.google.common.util.concurrent.f zzj(zzcel zzcelVar, String str, String str2, Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcs)).booleanValue()) {
            bundle.putLong(zzdqm.RENDERING_WEBVIEW_LOAD_HTML_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzbzp zzbzpVar = new zzbzp();
        zzcelVar.zzN().zzC(new zzdnu(bundle, zzbzpVar));
        zzcelVar.zzae(str, str2, null);
        return zzbzpVar;
    }

    public final void zzi(zzcel zzcelVar, boolean z10, zzbjm zzbjmVar, Bundle bundle) {
        zzaut zzc;
        zzbbz zzbbzVar = zzbci.zzcs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            bundle.putLong(zzdqm.RENDERING_CONFIGURE_WEBVIEW_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzcelVar.zzN().zzV(new zzdnv(this), this.zzd, this.zze, new zzdnw(this), new zzdnx(this), z10, zzbjmVar, this.zzj, new zzdoc(this), this.zzk, this.zzn, this.zzo, this.zzp, null, this.zzb, null, null, null, this.zzq);
        zzcelVar.setOnTouchListener(new zzdny(this));
        zzcelVar.setOnClickListener(new zzdnz(this));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcQ)).booleanValue() && (zzc = this.zzl.zzc()) != null) {
            zzc.zzo(zzcelVar.zzF());
        }
        zzdcw zzdcwVar = this.zzh;
        Executor executor = this.zzg;
        zzdcwVar.zzo(zzcelVar, executor);
        zzdcwVar.zzo(new zzdoa(zzcelVar), executor);
        zzdcwVar.zza(zzcelVar.zzF());
        zzcelVar.zzag("/trackActiveViewUnit", new zzdob(this, zzcelVar));
        this.zzi.zzi(zzcelVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
            bundle.putLong(zzdqm.RENDERING_CONFIGURE_WEBVIEW_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
    }
}
