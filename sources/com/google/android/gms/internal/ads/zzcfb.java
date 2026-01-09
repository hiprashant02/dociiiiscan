package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfb implements Runnable {
    public final /* synthetic */ zzcfd zza;
    public final /* synthetic */ zzeby zzb;

    public /* synthetic */ zzcfb(zzcfd zzcfdVar, zzeby zzebyVar) {
        this.zza = zzcfdVar;
        this.zzb = zzebyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf(new zzcfc(this.zza));
    }
}
