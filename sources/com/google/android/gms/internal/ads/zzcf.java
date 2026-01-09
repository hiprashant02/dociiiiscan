package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcf implements Runnable {
    public final /* synthetic */ zzcg zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzcf(zzcg zzcgVar, int i10) {
        this.zza = zzcgVar;
        this.zzb = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcg.zza(this.zza, this.zzb);
    }
}
