package com.google.android.gms.internal.mlkit_vision_common;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzmi implements Runnable {
    public final /* synthetic */ zzmj zza;
    public final /* synthetic */ zzmb zzb;
    public final /* synthetic */ zziv zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzmi(zzmj zzmjVar, zzmb zzmbVar, zziv zzivVar, String str) {
        this.zza = zzmjVar;
        this.zzb = zzmbVar;
        this.zzc = zzivVar;
        this.zzd = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb(this.zzb, this.zzc, this.zzd);
    }
}
