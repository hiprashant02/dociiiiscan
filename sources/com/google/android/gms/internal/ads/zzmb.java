package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
@Deprecated
/* loaded from: classes3.dex */
public final class zzmb {
    private final zzir zza;

    @Deprecated
    public zzmb(Context context, zzcdr zzcdrVar) {
        this.zza = new zzir(context, zzcdrVar);
    }

    @Deprecated
    public final zzmb zza(zzkr zzkrVar) {
        zzir zzirVar = this.zza;
        zzdc.zzf(!zzirVar.zzr);
        zzkrVar.getClass();
        zzirVar.zzf = new zzij(zzkrVar);
        return this;
    }

    @Deprecated
    public final zzmb zzb(zzyv zzyvVar) {
        zzir zzirVar = this.zza;
        zzdc.zzf(!zzirVar.zzr);
        zzyvVar.getClass();
        zzirVar.zze = new zziq(zzyvVar);
        return this;
    }

    @Deprecated
    public final zzmc zzc() {
        zzir zzirVar = this.zza;
        zzdc.zzf(!zzirVar.zzr);
        zzirVar.zzr = true;
        return new zzmc(zzirVar);
    }
}
