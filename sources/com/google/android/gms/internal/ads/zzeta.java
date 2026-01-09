package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeta implements Callable {
    public final /* synthetic */ zzetb zza;

    public /* synthetic */ zzeta(zzetb zzetbVar) {
        this.zza = zzetbVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzetb.zzc(this.zza);
    }
}
