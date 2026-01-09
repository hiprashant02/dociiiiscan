package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfim implements Callable {
    public final /* synthetic */ zzfio zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzfim(zzfio zzfioVar, String str) {
        this.zza = zzfioVar;
        this.zzb = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzfio.zza(this.zza, this.zzb);
    }
}
