package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzkf implements Runnable {
    public final /* synthetic */ zzkn zza;
    public final /* synthetic */ zzlq zzb;

    public /* synthetic */ zzkf(zzkn zzknVar, zzlq zzlqVar) {
        this.zza = zzknVar;
        this.zzb = zzlqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkn.zzh(this.zza, this.zzb);
    }
}
