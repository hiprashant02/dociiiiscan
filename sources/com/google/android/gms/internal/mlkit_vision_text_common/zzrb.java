package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.mlkit.vision.text.internal.n;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzrb implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzmw zzb;
    public final /* synthetic */ n zzc;

    public /* synthetic */ zzrb(zzrd zzrdVar, zzmw zzmwVar, n nVar) {
        this.zza = zzrdVar;
        this.zzb = zzmwVar;
        this.zzc = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg(this.zzb, this.zzc);
    }
}
