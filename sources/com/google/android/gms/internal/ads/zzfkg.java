package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Timer;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfkg {
    private final zzfki zza;
    private final WebView zzb;
    private zzfmi zzc;
    private final HashMap zzd;
    private final zzfkv zze;

    private zzfkg(zzfki zzfkiVar, WebView webView, boolean z10) {
        HashMap hashMap = new HashMap();
        this.zzd = hashMap;
        this.zze = new zzfkv();
        zzflr.zza();
        this.zza = zzfkiVar;
        this.zzb = webView;
        if (zza() != webView) {
            for (zzfjv zzfjvVar : hashMap.values()) {
                zzfjvVar.zzd(webView);
            }
            this.zzc = new zzfmi(webView);
        }
        if (b2.l.a("WEB_MESSAGE_LISTENER")) {
            zzh();
            b2.k.b(this.zzb, "omidJsSessionService", new HashSet(Arrays.asList("*")), new zzfkf(this));
            return;
        }
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    public static zzfkg zzb(zzfki zzfkiVar, WebView webView, boolean z10) {
        return new zzfkg(zzfkiVar, webView, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzc(zzfkg zzfkgVar, String str) {
        HashMap hashMap = zzfkgVar.zzd;
        zzfjv zzfjvVar = (zzfjv) hashMap.get(str);
        if (zzfjvVar != null) {
            zzfjvVar.zzc();
            hashMap.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zze(zzfkg zzfkgVar, String str) {
        zzfka zzfkaVar = zzfka.DEFINED_BY_JAVASCRIPT;
        zzfkd zzfkdVar = zzfkd.DEFINED_BY_JAVASCRIPT;
        zzfkh zzfkhVar = zzfkh.JAVASCRIPT;
        zzfjz zzfjzVar = new zzfjz(zzfjw.zza(zzfkaVar, zzfkdVar, zzfkhVar, zzfkhVar, false), zzfjx.zzb(zzfkgVar.zza, zzfkgVar.zzb, null, null), str);
        zzfkgVar.zzd.put(str, zzfjzVar);
        zzfjzVar.zzd(zzfkgVar.zza());
        for (zzfku zzfkuVar : zzfkgVar.zze.zza()) {
            zzfjzVar.zzb((View) zzfkuVar.zzb().get(), zzfkuVar.zza(), zzfkuVar.zzc());
        }
        zzfjzVar.zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        b2.k.j(this.zzb, "omidJsSessionService");
    }

    final View zza() {
        zzfmi zzfmiVar = this.zzc;
        if (zzfmiVar == null) {
            return null;
        }
        return (View) zzfmiVar.get();
    }

    public final void zzf(View view, zzfkc zzfkcVar, String str) {
        for (zzfjv zzfjvVar : this.zzd.values()) {
            zzfjvVar.zzb(view, zzfkcVar, "Ad overlay");
        }
        this.zze.zzb(view, zzfkcVar, "Ad overlay");
    }

    public final void zzg(zzcfc zzcfcVar) {
        for (zzfjv zzfjvVar : this.zzd.values()) {
            zzfjvVar.zzc();
        }
        Timer timer = new Timer();
        timer.schedule(new zzfke(this, zzcfcVar, timer), 1000L);
    }
}
