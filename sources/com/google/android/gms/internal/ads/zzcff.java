package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcff implements Runnable {
    public final /* synthetic */ zzcfk zza;
    public final /* synthetic */ String zzb = "about:blank";

    public /* synthetic */ zzcff(zzcfk zzcfkVar, String str) {
        this.zza = zzcfkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfk zzcfkVar = this.zza;
        String str = this.zzb;
        super/*android.webkit.WebView*/.loadUrl("about:blank");
    }
}
