package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdar implements Runnable {
    public final /* synthetic */ zzdas zza;
    public final /* synthetic */ Object zzb;

    public /* synthetic */ zzdar(zzdas zzdasVar, Object obj) {
        this.zza = zzdasVar;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.zza(this.zzb);
        } catch (Throwable th2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "EventEmitter.notify");
            com.google.android.gms.ads.internal.util.zze.zzb("Event emitter exception.", th2);
        }
    }
}
