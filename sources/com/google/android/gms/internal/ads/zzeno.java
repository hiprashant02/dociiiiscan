package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeno implements Callable {
    public /* synthetic */ zzeno(zzenp zzenpVar) {
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new zzenq(Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis() - com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zza()).longValue());
    }
}
