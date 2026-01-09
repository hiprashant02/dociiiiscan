package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdox implements Runnable {
    public final /* synthetic */ zzdoz zza;

    public /* synthetic */ zzdox(zzdoz zzdozVar) {
        this.zza = zzdozVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.zzc.execute(new zzdoy(this.zza));
    }
}
