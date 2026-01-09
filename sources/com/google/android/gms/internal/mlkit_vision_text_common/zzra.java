package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.mlkit.vision.text.internal.n;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzra implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzmw zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ n zze;

    public /* synthetic */ zzra(zzrd zzrdVar, zzmw zzmwVar, Object obj, long j10, n nVar) {
        this.zza = zzrdVar;
        this.zzb = zzmwVar;
        this.zzc = obj;
        this.zzd = j10;
        this.zze = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
