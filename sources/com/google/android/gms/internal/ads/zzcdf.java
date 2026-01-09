package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcdf implements Callable {
    public final /* synthetic */ zzcdg zza;

    public /* synthetic */ zzcdf(zzcdg zzcdgVar) {
        this.zza = zzcdgVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzcdg.zzm(this.zza);
    }
}
