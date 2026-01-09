package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfe implements Runnable {
    public final /* synthetic */ zzcfk zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ ValueCallback zzc;

    public /* synthetic */ zzcfe(zzcfk zzcfkVar, String str, ValueCallback valueCallback) {
        this.zza = zzcfkVar;
        this.zzb = str;
        this.zzc = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfk.zzaQ(this.zza, this.zzb, this.zzc);
    }
}
