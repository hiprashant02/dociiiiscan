package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzrc extends AudioTrack.StreamEventCallback {
    final /* synthetic */ zzrd zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzrc(zzrd zzrdVar) {
        this.zza = zzrdVar;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i10) {
        AudioTrack audioTrack2;
        audioTrack2 = this.zza.zza.zzs;
        audioTrack.equals(audioTrack2);
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onPresentationEnded(AudioTrack audioTrack) {
        AudioTrack audioTrack2;
        zzrf zzrfVar = this.zza.zza;
        audioTrack2 = zzrfVar.zzs;
        if (audioTrack.equals(audioTrack2)) {
            zzrfVar.zzP = true;
        }
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        AudioTrack audioTrack2;
        audioTrack2 = this.zza.zza.zzs;
        audioTrack.equals(audioTrack2);
    }
}
