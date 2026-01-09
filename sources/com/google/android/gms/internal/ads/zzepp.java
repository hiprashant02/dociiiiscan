package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzepp implements Callable {
    public final /* synthetic */ zzeps zza;

    public /* synthetic */ zzepp(zzeps zzepsVar) {
        this.zza = zzepsVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeps.zzc(this.zza);
    }
}
