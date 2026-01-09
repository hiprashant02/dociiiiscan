package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzefe {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final zzcqj zzc;
    private final zzefu zzd;
    private final zzfik zze;
    private final zzgcm zzf = zzgcm.zze();
    private final AtomicBoolean zzg = new AtomicBoolean();
    private zzeff zzh;
    private zzfbg zzi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzefe(Executor executor, ScheduledExecutorService scheduledExecutorService, zzcqj zzcqjVar, zzefu zzefuVar, zzfik zzfikVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = zzcqjVar;
        this.zzd = zzefuVar;
        this.zze = zzfikVar;
    }

    private final synchronized com.google.common.util.concurrent.f zzd(zzfau zzfauVar) {
        for (String str : zzfauVar.zza) {
            zzecf zza = this.zzc.zza(zzfauVar.zzb, str);
            if (zza != null && zza.zzb(this.zzi, zzfauVar)) {
                com.google.common.util.concurrent.f zza2 = zza.zza(this.zzi, zzfauVar);
                int i10 = zzfauVar.zzR;
                return zzgbs.zzo(zza2, i10, TimeUnit.MILLISECONDS, this.zzb);
            }
        }
        return zzgbs.zzg(new zzdvg(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(zzfau zzfauVar) {
        com.google.common.util.concurrent.f zzd = zzd(zzfauVar);
        this.zzd.zzf(this.zzi, zzfauVar, zzd, this.zze);
        zzgbs.zzr(zzd, new zzefd(this, zzfauVar), this.zza);
    }

    public final synchronized com.google.common.util.concurrent.f zzb(zzfbg zzfbgVar) {
        if (!this.zzg.getAndSet(true)) {
            List list = zzfbgVar.zzb.zza;
            if (list.isEmpty()) {
                this.zzf.zzd(new zzefy(3, zzegb.zzc(zzfbgVar)));
            } else {
                this.zzi = zzfbgVar;
                zzefu zzefuVar = this.zzd;
                this.zzh = new zzeff(zzfbgVar, zzefuVar, this.zzf);
                zzefuVar.zzk(list);
                zzfau zza = this.zzh.zza();
                while (zza != null) {
                    zze(zza);
                    zza = this.zzh.zza();
                }
            }
        }
        return this.zzf;
    }
}
