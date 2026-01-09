package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzemw implements Callable {
    public final /* synthetic */ zzemx zza;

    public /* synthetic */ zzemw(zzemx zzemxVar) {
        this.zza = zzemxVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzemx.zzc(this.zza);
    }
}
