package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.tasks.OnFailureListener;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzre implements OnFailureListener {
    public final /* synthetic */ zzrf zza;
    public final /* synthetic */ long zzb;

    public /* synthetic */ zzre(zzrf zzrfVar, long j10) {
        this.zza = zzrfVar;
        this.zzb = j10;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.zza.zzb(this.zzb, exc);
    }
}
