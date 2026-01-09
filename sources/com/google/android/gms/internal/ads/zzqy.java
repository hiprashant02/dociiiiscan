package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzqy {
    private final AudioTrack zza;
    private final zzpg zzb;
    private AudioRouting.OnRoutingChangedListener zzc = new zzqx(this);

    public zzqy(AudioTrack audioTrack, zzpg zzpgVar) {
        this.zza = audioTrack;
        this.zzb = zzpgVar;
        audioTrack.addOnRoutingChangedListener(this.zzc, new Handler(Looper.myLooper()));
    }

    public static /* synthetic */ void zza(zzqy zzqyVar, AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice;
        if (zzqyVar.zzc != null && (routedDevice = audioRouting.getRoutedDevice()) != null) {
            zzqyVar.zzb.zzh(routedDevice);
        }
    }

    public final void zzb() {
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.zzc;
        onRoutingChangedListener.getClass();
        this.zza.removeOnRoutingChangedListener(onRoutingChangedListener);
        this.zzc = null;
    }
}
