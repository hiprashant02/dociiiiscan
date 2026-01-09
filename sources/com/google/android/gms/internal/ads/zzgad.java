package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgad extends zzgaf {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgad(com.google.common.util.concurrent.f fVar, Class cls, zzgaz zzgazVar) {
        super(fVar, cls, zzgazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgaf
    final /* bridge */ /* synthetic */ Object zze(Object obj, Throwable th2) {
        zzgaz zzgazVar = (zzgaz) obj;
        com.google.common.util.concurrent.f zza = zzgazVar.zza(th2);
        zzftw.zzd(zza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgazVar);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgaf
    final /* synthetic */ void zzf(Object obj) {
        zzn((com.google.common.util.concurrent.f) obj);
    }
}
