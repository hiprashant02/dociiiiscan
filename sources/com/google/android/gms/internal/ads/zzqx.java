package com.google.android.gms.internal.ads;

import android.media.AudioRouting;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzqx implements AudioRouting.OnRoutingChangedListener {
    public final /* synthetic */ zzqy zza;

    public /* synthetic */ zzqx(zzqy zzqyVar) {
        this.zza = zzqyVar;
    }

    @Override // android.media.AudioRouting.OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        zzqy.zza(this.zza, audioRouting);
    }
}
