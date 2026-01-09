package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfee {
    private final zzfdx zza;
    private final com.google.common.util.concurrent.f zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public zzfee(zzfdc zzfdcVar, zzfdw zzfdwVar, zzfdx zzfdxVar) {
        this.zza = zzfdxVar;
        this.zzb = zzgbs.zzf(zzgbs.zzn(zzfdwVar.zza(zzfdxVar), new zzfec(this, zzfdwVar, zzfdcVar, zzfdxVar), zzfdxVar.zzb()), Exception.class, new zzfed(this, zzfdwVar), zzfdxVar.zzb());
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zza(zzfee zzfeeVar, zzfdw zzfdwVar, Exception exc) {
        synchronized (zzfeeVar) {
            zzfeeVar.zzd = true;
            throw exc;
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzfee zzfeeVar, zzfdw zzfdwVar, zzfdc zzfdcVar, zzfdx zzfdxVar, zzfdl zzfdlVar) {
        com.google.common.util.concurrent.f zzh;
        synchronized (zzfeeVar) {
            zzfeeVar.zzd = true;
            zzfdwVar.zzb(zzfdlVar);
            if (!zzfeeVar.zzc) {
                zzfdcVar.zzd(zzfdxVar.zza(), zzfdlVar);
                zzh = zzgbs.zzh(null);
            } else {
                zzh = zzgbs.zzh(new zzfdv(zzfdlVar, zzfdxVar));
            }
        }
        return zzh;
    }

    public final synchronized com.google.common.util.concurrent.f zzc(zzfdx zzfdxVar) {
        if (!this.zzd && !this.zzc) {
            zzfdx zzfdxVar2 = this.zza;
            if (zzfdxVar2.zza() != null && zzfdxVar.zza() != null && zzfdxVar2.zza().equals(zzfdxVar.zza())) {
                this.zzc = true;
                return this.zzb;
            }
        }
        return null;
    }

    public final synchronized void zzd(zzgbo zzgboVar) {
        zzfeb zzfebVar = new zzfeb();
        zzfdx zzfdxVar = this.zza;
        zzgbs.zzr(zzgbs.zzn(this.zzb, zzfebVar, zzfdxVar.zzb()), zzgboVar, zzfdxVar.zzb());
    }
}
