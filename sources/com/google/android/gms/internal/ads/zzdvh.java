package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdvh implements Runnable {
    public final /* synthetic */ zzdvi zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzdvh(zzdvi zzdviVar, Context context) {
        this.zza = zzdviVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdvi.zzc(this.zza, this.zzb);
    }
}
