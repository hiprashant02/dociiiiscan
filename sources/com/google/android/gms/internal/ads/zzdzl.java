package com.google.android.gms.internal.ads;

import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdzl {
    private final zzdzh zza;
    private final zzgcd zzb;

    public zzdzl(zzdzh zzdzhVar, zzgcd zzgcdVar) {
        this.zza = zzdzhVar;
        this.zzb = zzgcdVar;
    }

    public final void zza(zzfex zzfexVar) {
        zzdzh zzdzhVar = this.zza;
        Objects.requireNonNull(zzdzhVar);
        zzdzj zzdzjVar = new zzdzj(zzdzhVar);
        zzgcd zzgcdVar = this.zzb;
        zzgbs.zzr(zzgcdVar.zzb(zzdzjVar), new zzdzk(this, zzfexVar), zzgcdVar);
    }
}
