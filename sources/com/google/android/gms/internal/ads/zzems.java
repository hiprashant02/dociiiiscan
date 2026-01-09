package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzems implements Callable {
    public final /* synthetic */ zzemt zza;

    public /* synthetic */ zzems(zzemt zzemtVar) {
        this.zza = zzemtVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzemt.zzc(this.zza);
    }
}
