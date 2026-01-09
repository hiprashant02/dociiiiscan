package com.google.android.gms.measurement.internal;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzhf implements Runnable {
    public final /* synthetic */ zzid zza;

    public /* synthetic */ zzhf(zzid zzidVar) {
        this.zza = zzidVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzid zzidVar = this.zza;
        zzidVar.zzg();
        if (!zzidVar.zzs.zzm().zzm.zzb()) {
            long zza = zzidVar.zzs.zzm().zzn.zza();
            zzidVar.zzs.zzm().zzn.zzb(1 + zza);
            zzidVar.zzs.zzf();
            if (zza >= 5) {
                zzidVar.zzs.zzay().zzk().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                zzidVar.zzs.zzm().zzm.zza(true);
                return;
            }
            zzidVar.zzs.zzE();
            return;
        }
        zzidVar.zzs.zzay().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
    }
}
