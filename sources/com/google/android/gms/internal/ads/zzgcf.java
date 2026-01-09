package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzgcf implements Executor {
    public final /* synthetic */ Executor zza;
    public final /* synthetic */ zzgag zzb;

    public /* synthetic */ zzgcf(Executor executor, zzgag zzgagVar) {
        this.zza = executor;
        this.zzb = zzgagVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zzgck.zze(this.zza, this.zzb, runnable);
    }
}
