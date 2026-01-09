package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzke implements zzfuo {
    public final /* synthetic */ AtomicBoolean zza;

    public /* synthetic */ zzke(AtomicBoolean atomicBoolean) {
        this.zza = atomicBoolean;
    }

    @Override // com.google.android.gms.internal.ads.zzfuo
    public final Object zza() {
        return Boolean.valueOf(this.zza.get());
    }
}
