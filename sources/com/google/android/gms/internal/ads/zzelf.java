package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzelf implements zzesv {
    private final com.google.common.util.concurrent.f zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzelf(com.google.common.util.concurrent.f fVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = fVar;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 6;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        zzeld zzeldVar = new zzeld();
        com.google.common.util.concurrent.f fVar = this.zza;
        Executor executor = this.zzb;
        com.google.common.util.concurrent.f zzn = zzgbs.zzn(fVar, zzeldVar, executor);
        zzbbz zzbbzVar = zzbci.zzmA;
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue() > 0) {
            zzn = zzgbs.zzo(zzn, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgbs.zzf(zzn, Throwable.class, new zzele(), executor);
    }
}
