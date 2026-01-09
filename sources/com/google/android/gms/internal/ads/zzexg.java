package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzexg implements zzekh {
    private final Context zza;
    private final Executor zzb;
    private final zzcgl zzc;
    private final zzejr zzd;
    private final zzejv zze;
    private final ViewGroup zzf;
    private zzbdd zzg;
    private final zzcxv zzh;
    private final zzfgq zzi;
    private final zzdab zzj;
    private final zzfbn zzk;
    private com.google.common.util.concurrent.f zzl;
    private boolean zzm;
    private com.google.android.gms.ads.internal.client.zze zzn;
    private zzekg zzo;

    public zzexg(Context context, Executor executor, com.google.android.gms.ads.internal.client.zzr zzrVar, zzcgl zzcglVar, zzejr zzejrVar, zzejv zzejvVar, zzfbn zzfbnVar, zzdab zzdabVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcglVar;
        this.zzd = zzejrVar;
        this.zze = zzejvVar;
        this.zzk = zzfbnVar;
        this.zzh = zzcglVar.zze();
        this.zzi = zzcglVar.zzy();
        this.zzf = new FrameLayout(context);
        this.zzj = zzdabVar;
        zzfbnVar.zzs(zzrVar);
        this.zzm = true;
        this.zzn = null;
        this.zzo = null;
    }

    public final void zzt() {
        this.zzl = null;
        com.google.android.gms.ads.internal.client.zze zzeVar = this.zzn;
        this.zzn = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzik)).booleanValue() && zzeVar != null) {
            this.zzb.execute(new zzexc(this, zzeVar));
        }
        zzekg zzekgVar = this.zzo;
        if (zzekgVar != null) {
            zzekgVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzekh
    public final boolean zza() {
        com.google.common.util.concurrent.f fVar = this.zzl;
        if (fVar != null && !fVar.isDone()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzekh
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzekf zzekfVar, zzekg zzekgVar) {
        zzcpd zzk;
        if (str == null) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Ad unit ID should not be null for banner ad.");
            this.zzb.execute(new zzexe(this));
            return false;
        }
        if (zza()) {
            if (!this.zzk.zzS()) {
                this.zzm = true;
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziY)).booleanValue() && zzmVar.zzf) {
                this.zzc.zzk().zzo(true);
            }
            Bundle zza = zzdqo.zza(new Pair(zzdqm.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzdqm.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis())));
            zzfbn zzfbnVar = this.zzk;
            zzfbnVar.zzt(str);
            zzfbnVar.zzH(zzmVar);
            zzfbnVar.zzA(zza);
            Context context = this.zza;
            zzfbp zzJ = zzfbnVar.zzJ();
            zzfgc zzb = zzfgb.zzb(context, zzfgm.zzf(zzJ), 3, zzmVar);
            zzfgn zzfgnVar = null;
            if (((Boolean) zzbeo.zzd.zze()).booleanValue() && zzfbnVar.zzh().zzk) {
                zzejr zzejrVar = this.zzd;
                if (zzejrVar != null) {
                    zzejrVar.zzdz(zzfcq.zzd(7, null, null));
                }
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzik)).booleanValue()) {
                    zzcpc zzd = this.zzc.zzd();
                    zzcuj zzcujVar = new zzcuj();
                    zzcujVar.zzf(context);
                    zzcujVar.zzk(zzJ);
                    zzd.zzi(zzcujVar.zzl());
                    zzdau zzdauVar = new zzdau();
                    zzejr zzejrVar2 = this.zzd;
                    Executor executor = this.zzb;
                    zzdauVar.zzj(zzejrVar2, executor);
                    zzdauVar.zzk(zzejrVar2, executor);
                    zzd.zzf(zzdauVar.zzn());
                    zzd.zze(new zzeia(this.zzg));
                    zzd.zzd(new zzdfv(zzdib.zza, null));
                    zzd.zzg(new zzcpy(this.zzh, this.zzj));
                    zzd.zzc(new zzcnw(this.zzf));
                    zzk = zzd.zzk();
                } else {
                    zzcpc zzd2 = this.zzc.zzd();
                    zzcuj zzcujVar2 = new zzcuj();
                    zzcujVar2.zzf(context);
                    zzcujVar2.zzk(zzJ);
                    zzd2.zzi(zzcujVar2.zzl());
                    zzdau zzdauVar2 = new zzdau();
                    zzejr zzejrVar3 = this.zzd;
                    Executor executor2 = this.zzb;
                    zzdauVar2.zzj(zzejrVar3, executor2);
                    zzdauVar2.zza(zzejrVar3, executor2);
                    zzdauVar2.zza(this.zze, executor2);
                    zzdauVar2.zzl(zzejrVar3, executor2);
                    zzdauVar2.zzd(zzejrVar3, executor2);
                    zzdauVar2.zze(zzejrVar3, executor2);
                    zzdauVar2.zzf(zzejrVar3, executor2);
                    zzdauVar2.zzb(zzejrVar3, executor2);
                    zzdauVar2.zzk(zzejrVar3, executor2);
                    zzdauVar2.zzi(zzejrVar3, executor2);
                    zzd2.zzf(zzdauVar2.zzn());
                    zzd2.zze(new zzeia(this.zzg));
                    zzd2.zzd(new zzdfv(zzdib.zza, null));
                    zzd2.zzg(new zzcpy(this.zzh, this.zzj));
                    zzd2.zzc(new zzcnw(this.zzf));
                    zzk = zzd2.zzk();
                }
                if (((Boolean) zzbeb.zzc.zze()).booleanValue()) {
                    zzfgnVar = zzk.zzh();
                    zzfgnVar.zzi(3);
                    zzfgnVar.zzb(zzmVar.zzp);
                    zzfgnVar.zzf(zzmVar.zzm);
                }
                this.zzo = zzekgVar;
                zzcrk zzc = zzk.zzc();
                com.google.common.util.concurrent.f zzh = zzc.zzh(zzc.zzi());
                this.zzl = zzh;
                zzgbs.zzr(zzh, new zzexf(this, zzfgnVar, zzb, zzk), this.zzb);
                return true;
            }
        }
        return false;
    }

    public final ViewGroup zzc() {
        return this.zzf;
    }

    public final zzfbn zzf() {
        return this.zzk;
    }

    public final void zzl() {
        this.zzh.zzd(this.zzj.zzc());
    }

    public final void zzm() {
        this.zzh.zze(this.zzj.zzd());
    }

    public final void zzn(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        this.zze.zza(zzbhVar);
    }

    public final void zzo(zzcxp zzcxpVar) {
        this.zzh.zzo(zzcxpVar, this.zzb);
    }

    public final void zzp(zzbdd zzbddVar) {
        this.zzg = zzbddVar;
    }

    public final void zzq() {
        synchronized (this) {
            com.google.common.util.concurrent.f fVar = this.zzl;
            if (fVar != null && fVar.isDone()) {
                try {
                    zzcnz zzcnzVar = (zzcnz) this.zzl.get();
                    this.zzl = null;
                    ViewGroup viewGroup = this.zzf;
                    viewGroup.removeAllViews();
                    zzcnzVar.zzd();
                    ViewParent parent = zzcnzVar.zzd().getParent();
                    if (parent instanceof ViewGroup) {
                        String str = "";
                        if (zzcnzVar.zzl() != null) {
                            str = zzcnzVar.zzl().zzg();
                        }
                        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Banner view provided from " + str + " already has a parent view. Removing its old parent.");
                        ((ViewGroup) parent).removeView(zzcnzVar.zzd());
                    }
                    zzbbz zzbbzVar = zzbci.zzik;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
                        zzczj zzn = zzcnzVar.zzn();
                        zzn.zza(this.zzd);
                        zzn.zzc(this.zze);
                    }
                    viewGroup.addView(zzcnzVar.zzd());
                    zzekg zzekgVar = this.zzo;
                    if (zzekgVar != null) {
                        zzekgVar.zzb(zzcnzVar);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).booleanValue()) {
                        Executor executor = this.zzb;
                        zzejr zzejrVar = this.zzd;
                        Objects.requireNonNull(zzejrVar);
                        executor.execute(new zzexd(zzejrVar));
                    }
                    if (zzcnzVar.zza() >= 0) {
                        this.zzm = false;
                        zzcxv zzcxvVar = this.zzh;
                        zzcxvVar.zzd(zzcnzVar.zza());
                        zzcxvVar.zze(zzcnzVar.zzc());
                    } else {
                        this.zzm = true;
                        this.zzh.zzd(zzcnzVar.zzc());
                    }
                } catch (InterruptedException | ExecutionException e10) {
                    zzt();
                    com.google.android.gms.ads.internal.util.zze.zzb("Error occurred while refreshing the ad. Making a new ad request.", e10);
                    this.zzm = true;
                    this.zzh.zza();
                }
            } else if (this.zzl != null) {
                com.google.android.gms.ads.internal.util.zze.zza("Show timer went off but there is an ongoing ad request.");
                this.zzm = true;
            } else {
                com.google.android.gms.ads.internal.util.zze.zza("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                this.zzm = true;
                this.zzh.zza();
            }
        }
    }

    public final boolean zzs() {
        ViewParent parent = this.zzf.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        com.google.android.gms.ads.internal.zzv.zzq();
        return com.google.android.gms.ads.internal.util.zzs.zzX(view, view.getContext());
    }
}
