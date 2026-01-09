package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfp implements Runnable {
    public final /* synthetic */ zzcfr zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzcfp(zzcfr zzcfrVar, String str) {
        this.zza = zzcfrVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfr.zza(this.zza, this.zzb);
    }
}
