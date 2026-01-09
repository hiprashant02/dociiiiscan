package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzend implements Callable {
    public final /* synthetic */ zzene zza;

    public /* synthetic */ zzend(zzene zzeneVar) {
        this.zza = zzeneVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzene.zzc(this.zza);
    }
}
