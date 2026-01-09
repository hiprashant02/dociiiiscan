package com.google.android.gms.internal.ads;

import android.media.metrics.PlaybackMetrics;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzos implements Runnable {
    public final /* synthetic */ zzov zza;
    public final /* synthetic */ PlaybackMetrics zzb;

    public /* synthetic */ zzos(zzov zzovVar, PlaybackMetrics playbackMetrics) {
        this.zza = zzovVar;
        this.zzb = playbackMetrics;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.reportPlaybackMetrics(this.zzb);
    }
}
