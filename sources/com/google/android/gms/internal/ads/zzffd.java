package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzffd {
    public static final zzffj zza(Callable callable, Object obj, zzffl zzfflVar) {
        zzgcd zzgcdVar;
        zzgcdVar = zzfflVar.zzb;
        return zzb(callable, zzgcdVar, obj, zzfflVar);
    }

    public static final zzffj zzb(Callable callable, zzgcd zzgcdVar, Object obj, zzffl zzfflVar) {
        com.google.common.util.concurrent.f fVar;
        fVar = zzffl.zza;
        return new zzffj(zzfflVar, obj, fVar, Collections.emptyList(), zzgcdVar.zzb(callable));
    }

    public static final zzffj zzc(com.google.common.util.concurrent.f fVar, Object obj, zzffl zzfflVar) {
        com.google.common.util.concurrent.f fVar2;
        fVar2 = zzffl.zza;
        return new zzffj(zzfflVar, obj, fVar2, Collections.emptyList(), fVar);
    }

    public static final zzffj zzd(zzfey zzfeyVar, zzgcd zzgcdVar, Object obj, zzffl zzfflVar) {
        return zzb(new zzffc(zzfeyVar), zzgcdVar, obj, zzfflVar);
    }
}
