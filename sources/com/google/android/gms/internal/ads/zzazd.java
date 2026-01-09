package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzazd implements ValueCallback {
    public final /* synthetic */ zzaze zza;
    public final /* synthetic */ zzayw zzb;
    public final /* synthetic */ WebView zzc;
    public final /* synthetic */ boolean zzd;

    public /* synthetic */ zzazd(zzaze zzazeVar, zzayw zzaywVar, WebView webView, boolean z10) {
        this.zza = zzazeVar;
        this.zzb = zzaywVar;
        this.zzc = webView;
        this.zzd = z10;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.zza.zze.zzc(this.zzb, this.zzc, (String) obj, this.zzd);
    }
}
