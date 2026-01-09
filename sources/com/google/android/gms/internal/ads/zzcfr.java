package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcfr {
    private final zzcfs zza;
    private final zzcfq zzb;

    public zzcfr(zzcfs zzcfsVar, zzcfq zzcfqVar) {
        this.zzb = zzcfqVar;
        this.zza = zzcfsVar;
    }

    public static /* synthetic */ void zza(zzcfr zzcfrVar, String str) {
        Uri parse = Uri.parse(str);
        zzcet zzaO = ((zzcfk) zzcfrVar.zzb.zza).zzaO();
        if (zzaO == null) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
            return;
        }
        zzaO.zzn(parse);
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zze.zza("Click string is empty, not proceeding.");
            return "";
        }
        zzcfs zzcfsVar = this.zza;
        zzauy zzI = ((zzcfy) zzcfsVar).zzI();
        if (zzI == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaut zzc = zzI.zzc();
        if (zzc == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        } else if (zzcfsVar.getContext() == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
            return "";
        } else {
            return zzc.zze(zzcfsVar.getContext(), str, ((zzcga) zzcfsVar).zzF(), zzcfsVar.zzi());
        }
    }

    @JavascriptInterface
    public String getViewSignals() {
        zzcfs zzcfsVar = this.zza;
        zzauy zzI = ((zzcfy) zzcfsVar).zzI();
        if (zzI == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaut zzc = zzI.zzc();
        if (zzc == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        } else if (zzcfsVar.getContext() == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
            return "";
        } else {
            return zzc.zzh(zzcfsVar.getContext(), ((zzcga) zzcfsVar).zzF(), zzcfsVar.zzi());
        }
    }

    @JavascriptInterface
    public void notify(String str) {
        if (TextUtils.isEmpty(str)) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL is empty, ignoring message");
            return;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcfp(this, str));
    }
}
