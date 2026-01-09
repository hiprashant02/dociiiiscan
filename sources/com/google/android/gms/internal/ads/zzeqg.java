package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeqg implements Callable {
    public final /* synthetic */ zzeqh zza;

    public /* synthetic */ zzeqg(zzeqh zzeqhVar) {
        this.zza = zzeqhVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeqh.zzc(this.zza);
    }
}
