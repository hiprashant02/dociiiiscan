package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzelq implements Callable {
    public final /* synthetic */ zzelr zza;

    public /* synthetic */ zzelq(zzelr zzelrVar) {
        this.zza = zzelrVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzelr.zzc(this.zza);
    }
}
