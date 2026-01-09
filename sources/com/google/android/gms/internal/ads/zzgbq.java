package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgbq {
    private final boolean zza;
    private final zzfww zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzgbq(boolean z10, zzfww zzfwwVar, zzgbr zzgbrVar) {
        this.zza = z10;
        this.zzb = zzfwwVar;
    }

    public final com.google.common.util.concurrent.f zza(Callable callable, Executor executor) {
        return new zzgbf(this.zzb, this.zza, executor, callable);
    }
}
