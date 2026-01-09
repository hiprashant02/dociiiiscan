package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzaze implements Runnable {
    final ValueCallback zza;
    final /* synthetic */ zzayw zzb;
    final /* synthetic */ WebView zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzazg zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaze(zzazg zzazgVar, zzayw zzaywVar, WebView webView, boolean z10) {
        this.zzb = zzaywVar;
        this.zzc = webView;
        this.zzd = z10;
        this.zze = zzazgVar;
        this.zza = new zzazd(this, zzaywVar, webView, z10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.zzc;
        if (webView.getSettings().getJavaScriptEnabled()) {
            try {
                webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zza);
            } catch (Throwable unused) {
                this.zza.onReceiveValue("");
            }
        }
    }
}
