package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfh implements Runnable {
    public final /* synthetic */ zzcfk zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzcfh(zzcfk zzcfkVar, String str) {
        this.zza = zzcfkVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*android.webkit.WebView*/.loadUrl(this.zzb);
    }
}
