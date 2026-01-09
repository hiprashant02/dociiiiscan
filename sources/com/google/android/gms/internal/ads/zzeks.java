package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeks implements Callable {
    public final /* synthetic */ zzekt zza;

    public /* synthetic */ zzeks(zzekt zzektVar) {
        this.zza = zzektVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzekt.zzc(this.zza);
    }
}
