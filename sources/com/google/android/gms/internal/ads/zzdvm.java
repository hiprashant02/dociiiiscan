package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdvm implements zzgaz {
    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        Throwable th2 = (ExecutionException) obj;
        if (th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return zzgbs.zzg(th2);
    }
}
