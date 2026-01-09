package com.google.android.gms.ads.internal;

import android.content.Context;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzh implements Callable {
    public final /* synthetic */ zzk zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzh(zzk zzkVar, Context context) {
        this.zza = zzkVar;
        this.zzb = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zza.zzb(this.zzb, null);
    }
}
