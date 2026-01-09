package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeuq implements Callable {
    public final /* synthetic */ com.google.common.util.concurrent.f zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;

    public /* synthetic */ zzeuq(com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2) {
        this.zza = fVar;
        this.zzb = fVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new zzeus((String) this.zza.get(), (String) this.zzb.get());
    }
}
