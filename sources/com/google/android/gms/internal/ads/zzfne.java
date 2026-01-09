package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfne implements Callable {
    public final /* synthetic */ zzfni zza;

    public /* synthetic */ zzfne(zzfni zzfniVar) {
        this.zza = zzfniVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzfni.zza(this.zza);
    }
}
