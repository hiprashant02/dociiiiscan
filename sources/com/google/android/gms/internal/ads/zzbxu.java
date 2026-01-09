package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbxu implements Callable {
    public final /* synthetic */ zzbxw zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzbxu(zzbxw zzbxwVar, Context context) {
        this.zza = zzbxwVar;
        this.zzb = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzbxw.zza(this.zza, this.zzb);
    }
}
