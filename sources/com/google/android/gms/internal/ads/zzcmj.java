package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcmj implements zzcvc, zzcwq, zzcvw, com.google.android.gms.ads.internal.client.zza, zzcvs, zzdct, zzdch {
    private final Context zza;
    private final Executor zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzfbg zze;
    private final zzfau zzf;
    private final zzfik zzg;
    private final zzfcb zzh;
    private final zzauy zzi;
    private final zzbdp zzj;
    private final WeakReference zzk;
    private final WeakReference zzl;
    private final zzcuc zzm;
    private final zzcxm zzn;
    private boolean zzo;
    private final AtomicBoolean zzp = new AtomicBoolean();

    public zzcmj(Context context, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, zzfbg zzfbgVar, zzfau zzfauVar, zzfik zzfikVar, zzfcb zzfcbVar, View view, zzcel zzcelVar, zzauy zzauyVar, zzbdp zzbdpVar, zzbdr zzbdrVar, zzfgn zzfgnVar, zzcuc zzcucVar, zzcxm zzcxmVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = executor2;
        this.zzd = scheduledExecutorService;
        this.zze = zzfbgVar;
        this.zzf = zzfauVar;
        this.zzg = zzfikVar;
        this.zzh = zzfcbVar;
        this.zzi = zzauyVar;
        this.zzk = new WeakReference(view);
        this.zzl = new WeakReference(zzcelVar);
        this.zzj = zzbdpVar;
        this.zzm = zzcucVar;
        this.zzn = zzcxmVar;
    }

    public final List zzx() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzlx)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzq();
            Context context = this.zza;
            if (com.google.android.gms.ads.internal.util.zzs.zzC(context)) {
                com.google.android.gms.ads.internal.zzv.zzq();
                Integer zzt = com.google.android.gms.ads.internal.util.zzs.zzt(context);
                if (zzt != null) {
                    Integer valueOf = Integer.valueOf(Math.min(zzt.intValue(), 20));
                    ArrayList arrayList = new ArrayList();
                    for (String str : this.zzf.zzd) {
                        arrayList.add(Uri.parse(str).buildUpon().appendQueryParameter("dspct", Integer.toString(valueOf.intValue())).toString());
                    }
                    return arrayList;
                }
            }
        }
        return this.zzf.zzd;
    }

    public final void zzy() {
        String str;
        int i10;
        zzfau zzfauVar = this.zzf;
        List list = zzfauVar.zzd;
        if (list != null && !list.isEmpty()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdL)).booleanValue()) {
                str = this.zzi.zzc().zzh(this.zza, (View) this.zzk.get(), null);
            } else {
                str = null;
            }
            if ((((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzaF)).booleanValue() && this.zze.zzb.zzb.zzh) || !((Boolean) zzbeh.zzh.zze()).booleanValue()) {
                this.zzh.zza(this.zzg.zze(this.zze, zzfauVar, false, str, null, zzx()), this.zzn);
                return;
            }
            if (((Boolean) zzbeh.zzg.zze()).booleanValue() && ((i10 = zzfauVar.zzb) == 1 || i10 == 2 || i10 == 5)) {
                zzcel zzcelVar = (zzcel) this.zzl.get();
            }
            zzgbs.zzr((zzgbj) zzgbs.zzo(zzgbj.zzE(zzgbs.zzh(null)), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbi)).longValue(), TimeUnit.MILLISECONDS, this.zzd), new zzcmi(this, str), this.zzb);
        }
    }

    public final void zzz(int i10, int i11) {
        View view;
        if (i10 > 0 && ((view = (View) this.zzk.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            this.zzd.schedule(new zzcmf(this, i10, i11), i11, TimeUnit.MILLISECONDS);
        } else {
            zzy();
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if ((!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzaF)).booleanValue() || !this.zze.zzb.zzb.zzh) && ((Boolean) zzbeh.zzd.zze()).booleanValue()) {
            zzgbs.zzr((zzgbj) zzgbs.zze(zzgbj.zzE(this.zzj.zza()), Throwable.class, new zzcmd(), zzbzk.zzg), new zzcmh(this), this.zzb);
            return;
        }
        zzfcb zzfcbVar = this.zzh;
        zzfik zzfikVar = this.zzg;
        zzfbg zzfbgVar = this.zze;
        zzfau zzfauVar = this.zzf;
        Context context = this.zza;
        List zzd = zzfikVar.zzd(zzfbgVar, zzfauVar, zzfauVar.zzc);
        int i10 = 1;
        if (true == com.google.android.gms.ads.internal.zzv.zzp().zzA(context)) {
            i10 = 2;
        }
        zzfcbVar.zzc(zzd, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzdq(zzbvk zzbvkVar, String str, String str2) {
        zzfik zzfikVar = this.zzg;
        zzfcb zzfcbVar = this.zzh;
        zzfau zzfauVar = this.zzf;
        zzfcbVar.zza(zzfikVar.zzf(zzfauVar, zzfauVar.zzh, zzbvkVar), null);
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zze() {
        zzfik zzfikVar = this.zzg;
        zzfbg zzfbgVar = this.zze;
        zzfcb zzfcbVar = this.zzh;
        zzfau zzfauVar = this.zzf;
        zzfcbVar.zza(zzfikVar.zzd(zzfbgVar, zzfauVar, zzfauVar.zzi), null);
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzf() {
        zzfik zzfikVar = this.zzg;
        zzfbg zzfbgVar = this.zze;
        zzfcb zzfcbVar = this.zzh;
        zzfau zzfauVar = this.zzf;
        zzfcbVar.zza(zzfikVar.zzd(zzfbgVar, zzfauVar, zzfauVar.zzg), null);
    }

    @Override // com.google.android.gms.internal.ads.zzcvs
    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbH)).booleanValue()) {
            int i10 = zzeVar.zza;
            zzfau zzfauVar = this.zzf;
            ArrayList arrayList = new ArrayList();
            for (String str : zzfauVar.zzo) {
                arrayList.add(zzfik.zzc(str, "@gw_mpe@", "2." + i10));
            }
            this.zzh.zza(this.zzg.zzd(this.zze, zzfauVar, arrayList), null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvw
    public final void zzs() {
        if (!this.zzp.compareAndSet(false, true)) {
            return;
        }
        int intValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdU)).intValue();
        if (intValue > 0) {
            zzz(intValue, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdV)).intValue());
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdT)).booleanValue()) {
            this.zzc.execute(new zzcmc(this));
        } else {
            zzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final synchronized void zzt() {
        zzcuc zzcucVar;
        if (this.zzo) {
            ArrayList arrayList = new ArrayList(zzx());
            zzfau zzfauVar = this.zzf;
            arrayList.addAll(zzfauVar.zzf);
            this.zzh.zza(this.zzg.zze(this.zze, zzfauVar, true, null, null, arrayList), null);
        } else {
            zzfcb zzfcbVar = this.zzh;
            zzfik zzfikVar = this.zzg;
            zzfbg zzfbgVar = this.zze;
            zzfau zzfauVar2 = this.zzf;
            zzfcbVar.zza(zzfikVar.zzd(zzfbgVar, zzfauVar2, zzfauVar2.zzm), null);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdQ)).booleanValue() && (zzcucVar = this.zzm) != null) {
                List<String> list = zzcucVar.zzb().zzm;
                String zzg = zzcucVar.zza().zzg();
                ArrayList<String> arrayList2 = new ArrayList();
                for (String str : list) {
                    arrayList2.add(zzfik.zzc(str, "@gw_adnetstatus@", zzg));
                }
                long zza = zzcucVar.zza().zza();
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList2) {
                    arrayList3.add(zzfik.zzc(str2, "@gw_ttr@", Long.toString(zza, 10)));
                }
                zzfcbVar.zza(zzfikVar.zzd(zzcucVar.zzc(), zzcucVar.zzb(), arrayList3), null);
            }
            zzfcbVar.zza(zzfikVar.zzd(zzfbgVar, zzfauVar2, zzfauVar2.zzf), null);
        }
        this.zzo = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdch
    public final void zzu() {
        zzfau zzfauVar = this.zzf;
        if (zzfauVar.zze == 4) {
            this.zzh.zza(this.zzg.zzd(this.zze, zzfauVar, zzfauVar.zzaA), null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdct
    public final void zzw() {
        zzfik zzfikVar = this.zzg;
        zzfbg zzfbgVar = this.zze;
        zzfcb zzfcbVar = this.zzh;
        zzfau zzfauVar = this.zzf;
        zzfcbVar.zza(zzfikVar.zzd(zzfbgVar, zzfauVar, zzfauVar.zzau), null);
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzdch
    public final void zzv() {
    }
}
