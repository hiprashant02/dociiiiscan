package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdye implements Callable {
    public final /* synthetic */ com.google.common.util.concurrent.f zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;

    public /* synthetic */ zzdye(com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2) {
        this.zza = fVar;
        this.zzb = fVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        com.google.common.util.concurrent.f fVar = this.zzb;
        return new zzdyt((zzdyx) this.zza.get(), ((zzdyr) fVar.get()).zzb, ((zzdyr) fVar.get()).zza);
    }
}
