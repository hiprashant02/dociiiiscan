package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbwz implements Runnable {
    public final /* synthetic */ zzbxd zza;
    public final /* synthetic */ Bitmap zzb;

    public /* synthetic */ zzbwz(zzbxd zzbxdVar, Bitmap bitmap) {
        this.zza = zzbxdVar;
        this.zzb = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbxd.zzd(this.zza, this.zzb);
    }
}
