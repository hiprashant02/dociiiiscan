package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzaaq implements Executor {
    public final /* synthetic */ zzdq zza;

    public /* synthetic */ zzaaq(zzdq zzdqVar) {
        this.zza = zzdqVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.zzi(runnable);
    }
}
