package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzetj implements Callable {
    public final /* synthetic */ zzetk zza;

    public /* synthetic */ zzetj(zzetk zzetkVar) {
        this.zza = zzetkVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzetk.zzc(this.zza);
    }
}
