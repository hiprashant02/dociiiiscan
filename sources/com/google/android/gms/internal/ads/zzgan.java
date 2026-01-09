package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgan extends zzgap {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgan(com.google.common.util.concurrent.f fVar, zzgaz zzgazVar) {
        super(fVar, zzgazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgap
    final /* bridge */ /* synthetic */ Object zze(Object obj, Object obj2) {
        zzgaz zzgazVar = (zzgaz) obj;
        com.google.common.util.concurrent.f zza = zzgazVar.zza(obj2);
        zzftw.zzd(zza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgazVar);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgap
    final /* synthetic */ void zzf(Object obj) {
        zzn((com.google.common.util.concurrent.f) obj);
    }
}
