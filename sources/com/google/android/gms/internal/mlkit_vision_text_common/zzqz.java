package com.google.android.gms.internal.mlkit_vision_text_common;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzqz implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzqs zzb;
    public final /* synthetic */ zzmw zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzqz(zzrd zzrdVar, zzqs zzqsVar, zzmw zzmwVar, String str) {
        this.zza = zzrdVar;
        this.zzb = zzqsVar;
        this.zzc = zzmwVar;
        this.zzd = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
