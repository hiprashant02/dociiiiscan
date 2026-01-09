package com.google.android.gms.internal.ads;

import android.media.metrics.TrackChangeEvent;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzop implements Runnable {
    public final /* synthetic */ zzov zza;
    public final /* synthetic */ TrackChangeEvent zzb;

    public /* synthetic */ zzop(zzov zzovVar, TrackChangeEvent trackChangeEvent) {
        this.zza = zzovVar;
        this.zzb = trackChangeEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzov.zzs(this.zza, this.zzb);
    }
}
