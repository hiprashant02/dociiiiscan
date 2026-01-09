package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzatr implements Callable {
    public final /* synthetic */ zzatt zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzatr(zzatt zzattVar, Context context) {
        this.zza = zzattVar;
        this.zzb = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzatt.zzb(this.zza, this.zzb);
    }
}
