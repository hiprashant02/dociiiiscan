package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbrw extends zzbsc {
    private String zza;
    private boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final Object zzi;
    private final zzcel zzj;
    private final Activity zzk;
    private zzcgf zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbsd zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    static {
        CollectionUtils.setOf(b9.e.f23567c, b9.e.f23566b, "top-center", "center", b9.e.f23569e, b9.e.f23568d, "bottom-center");
    }

    public zzbrw(zzcel zzcelVar, zzbsd zzbsdVar) {
        super(zzcelVar, "resize");
        this.zza = b9.e.f23566b;
        this.zzb = true;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = -1;
        this.zzi = new Object();
        this.zzj = zzcelVar;
        this.zzk = zzcelVar.zzi();
        this.zzo = zzbsdVar;
    }

    public final void zzm(boolean z10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkU)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkV)).booleanValue()) {
            View view = (View) this.zzj;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkW)).booleanValue()) {
                try {
                    ViewGroup viewGroup2 = this.zzr;
                    zzcel zzcelVar = this.zzj;
                    viewGroup2.addView((View) zzcelVar);
                    zzcelVar.zzaj(this.zzl);
                } catch (IllegalStateException e10) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to add webview back to view hierarchy.", e10);
                }
            } else {
                ViewGroup viewGroup3 = this.zzr;
                zzcel zzcelVar2 = this.zzj;
                viewGroup3.addView((View) zzcelVar2);
                zzcelVar2.zzaj(this.zzl);
            }
        }
        if (z10) {
            zzl("default");
            zzbsd zzbsdVar = this.zzo;
            if (zzbsdVar != null) {
                zzbsdVar.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    public final void zzb(boolean z10) {
        synchronized (this.zzi) {
            if (this.zzp != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkT)).booleanValue() && Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    zzbzk.zzf.zza(new zzbru(this, z10));
                } else {
                    zzm(z10);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0264, code lost:
        zzh("Resize location out of screen or close button is not visible.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x026a, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0286 A[Catch: all -> 0x046d, TryCatch #1 {, blocks: (B:213:0x0007, B:215:0x000b, B:216:0x0010, B:218:0x0012, B:220:0x001a, B:221:0x001f, B:223:0x0021, B:225:0x002b, B:226:0x0030, B:228:0x0032, B:230:0x0038, B:231:0x003d, B:233:0x003f, B:235:0x004d, B:236:0x005e, B:238:0x006c, B:239:0x007d, B:241:0x008b, B:242:0x009c, B:244:0x00aa, B:245:0x00bb, B:247:0x00c9, B:248:0x00d7, B:250:0x00e5, B:251:0x00e7, B:253:0x00eb, B:255:0x00ef, B:257:0x00f5, B:260:0x00fd, B:264:0x0121, B:270:0x012d, B:339:0x0264, B:340:0x0269, B:342:0x026b, B:344:0x0286, B:346:0x028a, B:348:0x0296, B:350:0x02ce, B:382:0x0381, B:389:0x03b0, B:390:0x03c8, B:391:0x03e5, B:393:0x03ed, B:394:0x03f4, B:395:0x041b, B:398:0x041e, B:400:0x0444, B:401:0x0456, B:383:0x0388, B:384:0x038f, B:385:0x0396, B:386:0x039d, B:387:0x03a3, B:388:0x03aa, B:349:0x02cb, B:403:0x0458, B:404:0x045d, B:271:0x0136, B:273:0x013a, B:301:0x018d, B:309:0x01dc, B:311:0x01e7, B:313:0x01ea, B:315:0x01ef, B:317:0x01f4, B:320:0x01fb, B:302:0x0198, B:304:0x01ae, B:306:0x01b9, B:303:0x01a3, B:305:0x01b1, B:307:0x01be, B:308:0x01d1, B:310:0x01df, B:321:0x020f, B:329:0x0239, B:335:0x0249, B:332:0x023f, B:334:0x0247, B:325:0x022f, B:327:0x0235, B:336:0x0253, B:337:0x025b, B:406:0x045f, B:407:0x0464, B:409:0x0466, B:410:0x046b), top: B:417:0x0007, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(java.util.Map r19) {
        /*
            Method dump skipped, instructions count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbrw.zzc(java.util.Map):void");
    }

    public final void zzd(int i10, int i11, boolean z10) {
        synchronized (this.zzi) {
            this.zzc = i10;
            this.zzd = i11;
        }
    }

    public final void zze(int i10, int i11) {
        this.zzc = i10;
        this.zzd = i11;
    }

    public final boolean zzf() {
        boolean z10;
        synchronized (this.zzi) {
            if (this.zzp != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }
}
