package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzens implements Callable {
    public final /* synthetic */ zzent zza;

    public /* synthetic */ zzens(zzent zzentVar) {
        this.zza = zzentVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzent.zzc(this.zza);
    }
}
