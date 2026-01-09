package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.vision.barcode.internal.g;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzri implements Runnable {
    public final /* synthetic */ zzrl zza;
    public final /* synthetic */ zzne zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ g zze;

    public /* synthetic */ zzri(zzrl zzrlVar, zzne zzneVar, Object obj, long j10, g gVar) {
        this.zza = zzrlVar;
        this.zzb = zzneVar;
        this.zzc = obj;
        this.zzd = j10;
        this.zze = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
