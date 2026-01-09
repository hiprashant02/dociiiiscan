package com.google.android.gms.internal.ads;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzci implements Runnable {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzdj zzb;

    public /* synthetic */ zzci(Context context, zzdj zzdjVar) {
        this.zza = context;
        this.zzb = zzdjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj.zzd(this.zza, this.zzb);
    }
}
