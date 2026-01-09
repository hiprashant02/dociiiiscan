package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdvr implements Callable {
    public final /* synthetic */ zzauy zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzdvr(zzauy zzauyVar, Context context) {
        this.zza = zzauyVar;
        this.zzb = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zza.zzc().zzf(this.zzb);
    }
}
