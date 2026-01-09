package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzesi implements Callable {
    public final /* synthetic */ zzesj zza;

    public /* synthetic */ zzesi(zzesj zzesjVar) {
        this.zza = zzesjVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzesj.zzc(this.zza);
    }
}
