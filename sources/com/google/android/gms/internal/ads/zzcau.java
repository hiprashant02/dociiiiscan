package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxEvent;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcau extends FrameLayout implements zzcal {
    final zzcbi zza;
    private final zzcbg zzb;
    private final FrameLayout zzc;
    private final View zzd;
    private final zzbcx zze;
    private final long zzf;
    private final zzcam zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String[] zzo;
    private Bitmap zzp;
    private final ImageView zzq;
    private boolean zzr;

    public zzcau(Context context, zzcbg zzcbgVar, int i10, boolean z10, zzbcx zzbcxVar, zzcbf zzcbfVar, zzdre zzdreVar) {
        super(context);
        zzcam zzcakVar;
        String str;
        this.zzb = zzcbgVar;
        this.zze = zzbcxVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.zzc = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Preconditions.checkNotNull(zzcbgVar.zzj());
        zzcan zzcanVar = zzcbgVar.zzj().zza;
        zzcbh zzcbhVar = new zzcbh(context, zzcbgVar.zzm(), zzcbgVar.zzs(), zzbcxVar, zzcbgVar.zzk());
        if (i10 == 3) {
            zzcakVar = new zzcea(context, zzcbhVar);
        } else if (i10 == 2) {
            zzcakVar = new zzcby(context, zzcbhVar, zzcbgVar, z10, zzcan.zza(zzcbgVar), zzcbfVar, zzdreVar);
        } else {
            zzcakVar = new zzcak(context, zzcbgVar, z10, zzcan.zza(zzcbgVar), zzcbfVar, new zzcbh(context, zzcbgVar.zzm(), zzcbgVar.zzs(), zzbcxVar, zzcbgVar.zzk()), zzdreVar);
        }
        this.zzg = zzcakVar;
        View view = new View(context);
        this.zzd = view;
        view.setBackgroundColor(0);
        frameLayout.addView(zzcakVar, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzV)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzS)).booleanValue()) {
            zzp();
        }
        this.zzq = new ImageView(context);
        this.zzf = ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzX)).longValue();
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzU)).booleanValue();
        this.zzk = booleanValue;
        if (zzbcxVar != null) {
            if (true != booleanValue) {
                str = "0";
            } else {
                str = "1";
            }
            zzbcxVar.zzd("spinner_used", str);
        }
        this.zza = new zzcbi(this);
        zzcakVar.zzr(this);
    }

    private final void zzJ() {
        zzcbg zzcbgVar = this.zzb;
        if (zzcbgVar.zzi() != null && this.zzi && !this.zzj) {
            zzcbgVar.zzi().getWindow().clearFlags(128);
            this.zzi = false;
        }
    }

    public final void zzK(String str, String... strArr) {
        HashMap hashMap = new HashMap();
        Integer zzl = zzl();
        if (zzl != null) {
            hashMap.put("playerId", zzl.toString());
        }
        hashMap.put(BoxEvent.TYPE, str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                hashMap.put(str2, str3);
                str2 = null;
            }
        }
        this.zzb.zzd("onVideoEvent", hashMap);
    }

    private final boolean zzL() {
        if (this.zzq.getParent() != null) {
            return true;
        }
        return false;
    }

    public final void finalize() {
        try {
            this.zza.zza();
            zzcam zzcamVar = this.zzg;
            if (zzcamVar != null) {
                zzbzk.zzf.execute(new zzcao(zzcamVar));
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            this.zza.zzb();
        } else {
            this.zza.zza();
            this.zzm = this.zzl;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcaq(this, z10));
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcal
    public final void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            this.zza.zzb();
            z10 = true;
        } else {
            this.zza.zza();
            this.zzm = this.zzl;
            z10 = false;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcat(this, z10));
    }

    public final void zzA(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzz(i10);
    }

    public final void zzB(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzA(i10);
    }

    public final void zzC(int i10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzV)).booleanValue()) {
            this.zzc.setBackgroundColor(i10);
            this.zzd.setBackgroundColor(i10);
        }
    }

    public final void zzD(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzB(i10);
    }

    public final void zzE(String str, String[] strArr) {
        this.zzn = str;
        this.zzo = strArr;
    }

    public final void zzF(int i10, int i11, int i12, int i13) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Set video bounds to x:" + i10 + ";y:" + i11 + ";w:" + i12 + ";h:" + i13);
        }
        if (i12 != 0 && i13 != 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
            layoutParams.setMargins(i10, i11, 0, 0);
            this.zzc.setLayoutParams(layoutParams);
            requestLayout();
        }
    }

    public final void zzG(float f10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzb.zze(f10);
        zzcamVar.zzn();
    }

    public final void zzH(float f10, float f11) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null) {
            zzcamVar.zzu(f10, f11);
        }
    }

    public final void zzI() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzb.zzd(false);
        zzcamVar.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzce)).booleanValue()) {
            this.zza.zza();
        }
        zzK(b9.h.f23621g0, new String[0]);
        zzJ();
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzb(String str, String str2) {
        zzK("error", "what", str, "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzc(String str, String str2) {
        zzK("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzd() {
        zzK("pause", new String[0]);
        zzJ();
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zze() {
        boolean z10;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzce)).booleanValue()) {
            this.zza.zzb();
        }
        zzcbg zzcbgVar = this.zzb;
        if (zzcbgVar.zzi() != null && !this.zzi) {
            if ((zzcbgVar.zzi().getWindow().getAttributes().flags & 128) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.zzj = z10;
            if (!z10) {
                zzcbgVar.zzi().getWindow().addFlags(128);
                this.zzi = true;
            }
        }
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzf() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null && this.zzm == 0) {
            zzK("canplaythrough", IronSourceConstants.EVENTS_DURATION, String.valueOf(zzcamVar.zzc() / 1000.0f), "videoWidth", String.valueOf(zzcamVar.zze()), "videoHeight", String.valueOf(zzcamVar.zzd()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzg() {
        this.zzd.setVisibility(4);
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcap(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzh() {
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcar(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzi() {
        if (this.zzr && this.zzp != null && !zzL()) {
            ImageView imageView = this.zzq;
            imageView.setImageBitmap(this.zzp);
            imageView.invalidate();
            FrameLayout frameLayout = this.zzc;
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(imageView);
        }
        this.zza.zza();
        this.zzm = this.zzl;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcas(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzj(int i10, int i11) {
        if (this.zzk) {
            zzbbz zzbbzVar = zzbci.zzW;
            int max = Math.max(i10 / ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue(), 1);
            int max2 = Math.max(i11 / ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue(), 1);
            Bitmap bitmap = this.zzp;
            if (bitmap != null && bitmap.getWidth() == max && this.zzp.getHeight() == max2) {
                return;
            }
            this.zzp = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            this.zzr = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcal
    public final void zzk() {
        if (this.zzh && zzL()) {
            this.zzc.removeView(this.zzq);
        }
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null && this.zzp != null) {
            long elapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
            if (zzcamVar.getBitmap(this.zzp) != null) {
                this.zzr = true;
            }
            long elapsedRealtime2 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - elapsedRealtime;
            if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                com.google.android.gms.ads.internal.util.zze.zza("Spinner frame grab took " + elapsedRealtime2 + "ms");
            }
            if (elapsedRealtime2 > this.zzf) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Spinner frame grab crossed jank threshold! Suspending spinner.");
                this.zzk = false;
                this.zzp = null;
                zzbcx zzbcxVar = this.zze;
                if (zzbcxVar != null) {
                    zzbcxVar.zzd("spinner_jank", Long.toString(elapsedRealtime2));
                }
            }
        }
    }

    public final Integer zzl() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null) {
            return zzcamVar.zzw();
        }
        return null;
    }

    public final void zzp() {
        String string;
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        TextView textView = new TextView(zzcamVar.getContext());
        Resources zze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        if (zze == null) {
            string = "AdMob - ";
        } else {
            string = zze.getString(R.string.watermark_label_prefix);
        }
        textView.setText(String.valueOf(string).concat(zzcamVar.zzj()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout frameLayout = this.zzc;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.bringChildToFront(textView);
    }

    public final void zzq() {
        this.zza.zza();
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null) {
            zzcamVar.zzt();
        }
        zzJ();
    }

    public final void zzr(Integer num) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.zzn)) {
            zzcamVar.zzC(this.zzn, this.zzo, num);
        } else {
            zzK("no_src", new String[0]);
        }
    }

    public final void zzs() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzb.zzd(true);
        zzcamVar.zzn();
    }

    public final void zzt() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar != null) {
            long zza = zzcamVar.zza();
            if (this.zzl != zza && zza > 0) {
                float f10 = ((float) zza) / 1000.0f;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcc)).booleanValue()) {
                    zzK("timeupdate", "time", String.valueOf(f10), "totalBytes", String.valueOf(zzcamVar.zzh()), "qoeCachedBytes", String.valueOf(zzcamVar.zzf()), "qoeLoadedBytes", String.valueOf(zzcamVar.zzg()), "droppedFrames", String.valueOf(zzcamVar.zzb()), "reportTime", String.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis()));
                } else {
                    zzK("timeupdate", "time", String.valueOf(f10));
                }
                this.zzl = zza;
            }
        }
    }

    public final void zzu() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzo();
    }

    public final void zzv() {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzp();
    }

    public final void zzw(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzq(i10);
    }

    public final void zzx(MotionEvent motionEvent) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.dispatchTouchEvent(motionEvent);
    }

    public final void zzy(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzx(i10);
    }

    public final void zzz(int i10) {
        zzcam zzcamVar = this.zzg;
        if (zzcamVar == null) {
            return;
        }
        zzcamVar.zzy(i10);
    }
}
