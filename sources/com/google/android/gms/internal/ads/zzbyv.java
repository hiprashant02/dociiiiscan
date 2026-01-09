package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbyv implements Callable {
    public final /* synthetic */ zzbza zza;

    public /* synthetic */ zzbyv(zzbza zzbzaVar) {
        this.zza = zzbzaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzbza.zzo(this.zza);
    }
}
