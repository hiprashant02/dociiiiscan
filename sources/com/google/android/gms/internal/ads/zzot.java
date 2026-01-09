package com.google.android.gms.internal.ads;

import android.media.metrics.PlaybackStateEvent;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzot implements Runnable {
    public final /* synthetic */ zzov zza;
    public final /* synthetic */ PlaybackStateEvent zzb;

    public /* synthetic */ zzot(zzov zzovVar, PlaybackStateEvent playbackStateEvent) {
        this.zza = zzovVar;
        this.zzb = playbackStateEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.reportPlaybackStateEvent(this.zzb);
    }
}
