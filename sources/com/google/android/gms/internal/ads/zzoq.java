package com.google.android.gms.internal.ads;

import android.media.metrics.NetworkEvent;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzoq implements Runnable {
    public final /* synthetic */ zzov zza;
    public final /* synthetic */ NetworkEvent zzb;

    public /* synthetic */ zzoq(zzov zzovVar, NetworkEvent networkEvent) {
        this.zza = zzovVar;
        this.zzb = networkEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.reportNetworkEvent(this.zzb);
    }
}
