package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzef implements Runnable {
    public final /* synthetic */ zzeg zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzef(zzeg zzegVar, Context context) {
        this.zza = zzegVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzei.zzd(this.zza.zza, this.zzb);
    }
}
