package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeqn implements Callable {
    public final /* synthetic */ zzeqo zza;

    public /* synthetic */ zzeqn(zzeqo zzeqoVar) {
        this.zza = zzeqoVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeqo.zzc(this.zza);
    }
}
