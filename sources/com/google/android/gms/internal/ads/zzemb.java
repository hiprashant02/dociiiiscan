package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzemb implements Callable {
    public final /* synthetic */ zzemc zza;

    public /* synthetic */ zzemb(zzemc zzemcVar) {
        this.zza = zzemcVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzemc.zzc(this.zza);
    }
}
