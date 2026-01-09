package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.ironsource.b9;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdjm {
    private final zzdoe zza;
    private final zzdmt zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdjm(zzdoe zzdoeVar, zzdmt zzdmtVar) {
        this.zza = zzdoeVar;
        this.zzb = zzdmtVar;
    }

    public static /* synthetic */ void zzb(zzdjm zzdjmVar, WindowManager windowManager, View view, zzcel zzcelVar, Map map) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Hide native ad policy validator overlay.");
        zzcelVar.zzF().setVisibility(8);
        if (zzcelVar.zzF().getWindowToken() != null) {
            windowManager.removeView(zzcelVar.zzF());
        }
        zzcelVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (zzdjmVar.zzc != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(zzdjmVar.zzc);
        }
    }

    public static /* synthetic */ void zzc(zzdjm zzdjmVar, View view, WindowManager windowManager, zzcel zzcelVar, Map map) {
        int i10;
        zzcelVar.zzN().zzC(new zzdjk(zzdjmVar, map));
        if (map != null) {
            Context context = view.getContext();
            int zzf = zzf(context, (String) map.get("validator_width"), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzig)).intValue());
            int zzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzih)).intValue());
            int zzf3 = zzf(context, (String) map.get("validator_x"), 0);
            int zzf4 = zzf(context, (String) map.get("validator_y"), 0);
            zzcelVar.zzaj(zzcgf.zzb(zzf, zzf2));
            try {
                zzcelVar.zzG().getSettings().setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzii)).booleanValue());
                zzcelVar.zzG().getSettings().setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzij)).booleanValue());
            } catch (NullPointerException unused) {
            }
            WindowManager.LayoutParams zzb = com.google.android.gms.ads.internal.util.zzbv.zzb();
            zzb.x = zzf3;
            zzb.y = zzf4;
            windowManager.updateViewLayout(zzcelVar.zzF(), zzb);
            String str = (String) map.get(b9.h.f23634n);
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                if (!"1".equals(str) && !"2".equals(str)) {
                    i10 = rect.top;
                } else {
                    i10 = rect.bottom;
                }
                zzdjmVar.zzc = new zzdjl(view, zzcelVar, str, zzb, i10 - zzf4, windowManager);
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnScrollChangedListener(zzdjmVar.zzc);
                }
            }
            String str2 = (String) map.get("overlay_url");
            if (!TextUtils.isEmpty(str2)) {
                zzcelVar.loadUrl(str2);
            }
        }
    }

    public static /* synthetic */ void zzd(zzdjm zzdjmVar, Map map, boolean z10, int i10, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "validatorHtmlLoaded");
        hashMap.put("id", (String) map.get("id"));
        zzdjmVar.zzb.zzj("sendMessageToNativeJs", hashMap);
    }

    private static final int zzf(Context context, String str, int i10) {
        try {
            i10 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        com.google.android.gms.ads.internal.client.zzbb.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(context, i10);
    }

    public final View zza(View view, WindowManager windowManager) {
        zzcel zza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzc(), null, null);
        zza.zzF().setVisibility(4);
        zza.zzF().setContentDescription("policy_validator");
        zza.zzag("/sendMessageToSdk", new zzdjg(this));
        zza.zzag("/hideValidatorOverlay", new zzdjh(this, windowManager, view));
        zza.zzag("/open", new zzbjv(null, null, null, null, null));
        WeakReference weakReference = new WeakReference(zza);
        zzdji zzdjiVar = new zzdji(this, view, windowManager);
        zzdmt zzdmtVar = this.zzb;
        zzdmtVar.zzm(weakReference, "/loadNativeAdPolicyViolations", zzdjiVar);
        zzdmtVar.zzm(new WeakReference(zza), "/showValidatorOverlay", new zzdjj());
        return zza.zzF();
    }
}
