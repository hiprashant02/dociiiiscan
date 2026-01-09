package com.google.android.gms.internal.ads;

import android.graphics.Rect;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdoa implements zzayh {
    public final /* synthetic */ zzcel zza;

    public /* synthetic */ zzdoa(zzcel zzcelVar) {
        this.zza = zzcelVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayh
    public final void zzdn(zzayg zzaygVar) {
        zzcgd zzN = this.zza.zzN();
        Rect rect = zzaygVar.zzd;
        zzN.zzr(rect.left, rect.top, false);
    }
}
