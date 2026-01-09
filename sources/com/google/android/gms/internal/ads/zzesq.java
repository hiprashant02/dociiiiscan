package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzesq implements Callable {
    public final /* synthetic */ zzess zza;

    public /* synthetic */ zzesq(zzess zzessVar) {
        this.zza = zzessVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzess.zzc(this.zza);
    }
}
