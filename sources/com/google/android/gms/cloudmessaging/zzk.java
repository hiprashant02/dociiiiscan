package com.google.android.gms.cloudmessaging;
/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzk implements Runnable {
    public final /* synthetic */ zzm zza;
    public final /* synthetic */ zzp zzb;

    public /* synthetic */ zzk(zzm zzmVar, zzp zzpVar) {
        this.zza = zzmVar;
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zze(this.zzb.zza);
    }
}
