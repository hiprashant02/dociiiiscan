package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.vision.barcode.internal.g;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzrj implements Runnable {
    public final /* synthetic */ zzrl zza;
    public final /* synthetic */ zzne zzb;
    public final /* synthetic */ g zzc;

    public /* synthetic */ zzrj(zzrl zzrlVar, zzne zzneVar, g gVar) {
        this.zza = zzrlVar;
        this.zzb = zzneVar;
        this.zzc = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg(this.zzb, this.zzc);
    }
}
