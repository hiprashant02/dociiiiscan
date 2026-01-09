package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzekz implements Callable {
    public final /* synthetic */ zzela zza;

    public /* synthetic */ zzekz(zzela zzelaVar) {
        this.zza = zzelaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzela.zzc(this.zza);
    }
}
