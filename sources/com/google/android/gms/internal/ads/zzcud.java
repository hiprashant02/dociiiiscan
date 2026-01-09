package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcud implements Callable {
    public final /* synthetic */ zzcuf zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;
    public final /* synthetic */ Bundle zzc;

    public /* synthetic */ zzcud(zzcuf zzcufVar, com.google.common.util.concurrent.f fVar, Bundle bundle) {
        this.zza = zzcufVar;
        this.zzb = fVar;
        this.zzc = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzcuf.zza(this.zza, this.zzb, this.zzc);
    }
}
