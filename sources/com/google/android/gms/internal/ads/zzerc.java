package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzerc implements Callable {
    public final /* synthetic */ zzerd zza;

    public /* synthetic */ zzerc(zzerd zzerdVar) {
        this.zza = zzerdVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzerd.zzc(this.zza);
    }
}
