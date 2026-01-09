package com.google.android.gms.internal.mlkit_vision_barcode;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzrh implements Runnable {
    public final /* synthetic */ zzrl zza;
    public final /* synthetic */ zzra zzb;
    public final /* synthetic */ zzne zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzrh(zzrl zzrlVar, zzra zzraVar, zzne zzneVar, String str) {
        this.zza = zzrlVar;
        this.zzb = zzraVar;
        this.zzc = zzneVar;
        this.zzd = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
