package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzauq implements zzaut {
    private static zzauq zzb;
    private final Context zzc;
    private final zzfoe zzd;
    private final zzfol zze;
    private final zzfon zzf;
    private final zzavv zzg;
    private final zzfmr zzh;
    private final Executor zzi;
    private final zzfok zzj;
    private final zzawk zzl;
    private final zzawc zzm;
    private final zzavt zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;
    volatile long zza = 0;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    zzauq(Context context, zzfmr zzfmrVar, zzfoe zzfoeVar, zzfol zzfolVar, zzfon zzfonVar, zzavv zzavvVar, Executor executor, zzfmm zzfmmVar, int i10, zzawk zzawkVar, zzawc zzawcVar, zzavt zzavtVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzfmrVar;
        this.zzd = zzfoeVar;
        this.zze = zzfolVar;
        this.zzf = zzfonVar;
        this.zzg = zzavvVar;
        this.zzi = executor;
        this.zzr = i10;
        this.zzl = zzawkVar;
        this.zzm = zzawcVar;
        this.zzn = zzavtVar;
        this.zzq = false;
        this.zzj = new zzauo(this, zzfmmVar);
    }

    public static synchronized zzauq zza(Context context, zzard zzardVar, boolean z10) {
        zzauq zzs;
        synchronized (zzauq.class) {
            zzfms zzc = zzfmt.zzc();
            zzc.zza(zzardVar.zzf());
            zzc.zzg(zzardVar.zzi());
            zzs = zzs(context, Executors.newCachedThreadPool(), zzc.zzh(), z10);
        }
        return zzs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
        if (r3.zzc().zzj().equals(r5.zzj()) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ void zzj(com.google.android.gms.internal.ads.zzauq r12) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzauq.zzj(com.google.android.gms.internal.ads.zzauq):void");
    }

    private static synchronized zzauq zzs(Context context, Executor executor, zzfmt zzfmtVar, boolean z10) {
        zzauq zzauqVar;
        zzave zzaveVar;
        zzawk zzawkVar;
        zzawc zzawcVar;
        zzfmt zzfmtVar2;
        zzavt zzavtVar;
        synchronized (zzauq.class) {
            if (zzb == null) {
                zzfmr zza = zzfmr.zza(context, executor, z10);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdD)).booleanValue()) {
                    zzaveVar = zzave.zzc(context);
                } else {
                    zzaveVar = null;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdE)).booleanValue()) {
                    zzawkVar = zzawk.zzd(context, executor);
                } else {
                    zzawkVar = null;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcS)).booleanValue()) {
                    zzawcVar = new zzawc();
                } else {
                    zzawcVar = null;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzda)).booleanValue()) {
                    zzavtVar = new zzavt();
                    zzfmtVar2 = zzfmtVar;
                } else {
                    zzfmtVar2 = zzfmtVar;
                    zzavtVar = null;
                }
                zzfni zzc = zzfni.zzc(context, executor, zza, zzfmtVar2);
                zzavu zzavuVar = new zzavu(context);
                zzavv zzavvVar = new zzavv(zzfmtVar, zzc, new zzawi(context, zzavuVar), zzavuVar, zzaveVar, zzawkVar, zzawcVar, zzavtVar);
                int zzb2 = zzfnr.zzb(context, zza);
                zzfmm zzfmmVar = new zzfmm();
                zzauq zzauqVar2 = new zzauq(context, zza, new zzfoe(context, zzb2), new zzfol(context, zzb2, new zzaun(zza), ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcC)).booleanValue()), new zzfon(context, zzavvVar, zza, zzfmmVar), zzavvVar, executor, zzfmmVar, zzb2, zzawkVar, zzawcVar, zzavtVar);
                zzb = zzauqVar2;
                zzauqVar2.zzm();
                zzb.zzp();
            }
            zzauqVar = zzb;
        }
        return zzauqVar;
    }

    private final void zzt() {
        zzawk zzawkVar = this.zzl;
        if (zzawkVar != null) {
            zzawkVar.zzh();
        }
    }

    private final zzfod zzu(int i10) {
        if (!zzfnr.zza(this.zzr)) {
            return null;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcA)).booleanValue()) {
            return this.zze.zzc(1);
        }
        return this.zzd.zzc(1);
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final String zzd(Context context, String str, View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final String zze(Context context, String str, View view, Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcS)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfmu zza = this.zzf.zza();
        if (zza != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String zza2 = zza.zza(context, null, str, view, activity);
            this.zzh.zzf(5000, System.currentTimeMillis() - currentTimeMillis, zza2, null);
            return zza2;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final String zzf(Context context) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcS)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfmu zza = this.zzf.zza();
        if (zza != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String zzc = zza.zzc(context, null);
            this.zzh.zzf(IronSourceConstants.errorCode_biddingDataException, System.currentTimeMillis() - currentTimeMillis, zzc, null);
            return zzc;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final String zzg(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final String zzh(Context context, View view, Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcS)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfmu zza = this.zzf.zza();
        if (zza != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String zzb2 = zza.zzb(context, null, view, activity);
            this.zzh.zzf(IronSourceConstants.errorCode_isReadyException, System.currentTimeMillis() - currentTimeMillis, zzb2, null);
            return zzb2;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final void zzk(MotionEvent motionEvent) {
        zzfmu zza = this.zzf.zza();
        if (zza != null) {
            try {
                zza.zzd(null, motionEvent);
            } catch (zzfom e10) {
                this.zzh.zzc(e10.zza(), -1L, e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final void zzl(int i10, int i11, int i12) {
        DisplayMetrics displayMetrics;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmb)).booleanValue() && (displayMetrics = this.zzc.getResources().getDisplayMetrics()) != null) {
            float f10 = i10;
            float f11 = displayMetrics.density;
            float f12 = i11;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, f10 * f11, f12 * f11, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain);
            obtain.recycle();
            float f13 = displayMetrics.density;
            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 2, f10 * f13, f12 * f13, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain2);
            obtain2.recycle();
            float f14 = displayMetrics.density;
            MotionEvent obtain3 = MotionEvent.obtain(0L, i12, 1, f10 * f14, f12 * f14, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            zzk(obtain3);
            obtain3.recycle();
        }
    }

    final synchronized void zzm() {
        long currentTimeMillis = System.currentTimeMillis();
        zzfod zzu = zzu(1);
        if (zzu != null) {
            if (this.zzf.zzc(zzu)) {
                this.zzq = true;
                this.zzk.countDown();
                return;
            }
            return;
        }
        this.zzh.zzd(4013, System.currentTimeMillis() - currentTimeMillis);
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzavt zzavtVar = this.zzn;
        if (zzavtVar != null) {
            zzavtVar.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaut
    public final void zzo(View view) {
        this.zzg.zzd(view);
    }

    public final void zzp() {
        if (!this.zzp) {
            synchronized (this.zzo) {
                if (!this.zzp) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzfod zzb2 = this.zzf.zzb();
                    if ((zzb2 == null || zzb2.zzd(3600L)) && zzfnr.zza(this.zzr)) {
                        this.zzi.execute(new zzaup(this));
                    }
                }
            }
        }
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }
}
