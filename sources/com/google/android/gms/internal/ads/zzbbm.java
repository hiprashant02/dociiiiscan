package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbbm {
    zzayc zza;
    boolean zzb;
    private final ExecutorService zzc;

    public zzbbm() {
        this.zzc = com.google.android.gms.ads.internal.util.client.zzb.zzb;
    }

    public static /* bridge */ /* synthetic */ ExecutorService zza(zzbbm zzbbmVar) {
        return zzbbmVar.zzc;
    }

    public zzbbm(Context context) {
        ExecutorService executorService = com.google.android.gms.ads.internal.util.client.zzb.zzb;
        this.zzc = executorService;
        executorService.execute(new zzbbh(this, context));
    }
}
