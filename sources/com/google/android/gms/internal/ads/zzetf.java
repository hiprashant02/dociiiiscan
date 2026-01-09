package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzetf implements Callable {
    public final /* synthetic */ zzetg zza;

    public /* synthetic */ zzetf(zzetg zzetgVar) {
        this.zza = zzetgVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzetg.zzc(this.zza);
    }
}
