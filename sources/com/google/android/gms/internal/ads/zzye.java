package com.google.android.gms.internal.ads;

import android.media.Spatializer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzye implements Spatializer.OnSpatializerStateChangedListener {
    final /* synthetic */ zzyn zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzye(zzyf zzyfVar, zzyn zzynVar) {
        this.zza = zzynVar;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
        this.zza.zzu();
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
        this.zza.zzu();
    }
}
