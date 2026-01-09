package com.google.android.gms.ads.nonagon.signalgeneration;

import android.webkit.WebView;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzbt implements Runnable {
    public final /* synthetic */ zzbu zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbt(zzbu zzbuVar, String str) {
        this.zza = zzbuVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        webView = this.zza.zzb.zzb;
        webView.evaluateJavascript(this.zzb, null);
    }
}
