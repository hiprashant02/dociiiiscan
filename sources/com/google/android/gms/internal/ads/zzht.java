package com.google.android.gms.internal.ads;

import android.media.AudioManager;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzht implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ zzhw zza;

    public /* synthetic */ zzht(zzhw zzhwVar) {
        this.zza = zzhwVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i10) {
        zzhw.zzc(this.zza, i10);
    }
}
