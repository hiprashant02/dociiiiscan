package com.google.android.gms.internal.ads;

import android.media.metrics.PlaybackErrorEvent;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzor implements Runnable {
    public final /* synthetic */ zzov zza;
    public final /* synthetic */ PlaybackErrorEvent zzb;

    public /* synthetic */ zzor(zzov zzovVar, PlaybackErrorEvent playbackErrorEvent) {
        this.zza = zzovVar;
        this.zzb = playbackErrorEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.reportPlaybackErrorEvent(this.zzb);
    }
}
