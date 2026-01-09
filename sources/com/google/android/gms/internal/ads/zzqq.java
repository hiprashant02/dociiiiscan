package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzqq {
    public static void zza(AudioTrack audioTrack, zzph zzphVar) {
        AudioDeviceInfo audioDeviceInfo;
        if (zzphVar == null) {
            audioDeviceInfo = null;
        } else {
            audioDeviceInfo = zzphVar.zza;
        }
        audioTrack.setPreferredDevice(audioDeviceInfo);
    }
}
