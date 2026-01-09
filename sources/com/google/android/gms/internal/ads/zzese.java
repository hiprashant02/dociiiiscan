package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzese implements Callable {
    public final /* synthetic */ zzesf zza;

    public /* synthetic */ zzese(zzesf zzesfVar) {
        this.zza = zzesfVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzesf.zzc(this.zza);
    }
}
