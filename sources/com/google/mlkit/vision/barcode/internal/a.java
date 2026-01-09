package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements zzrk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zznd f20243a;

    public /* synthetic */ a(zznd zzndVar) {
        this.f20243a = zzndVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrk
    public final zzra zza() {
        zznc zzncVar;
        zznd zzndVar = this.f20243a;
        zznf zznfVar = new zznf();
        if (b.f()) {
            zzncVar = zznc.TYPE_THICK;
        } else {
            zzncVar = zznc.TYPE_THIN;
        }
        zznfVar.zze(zzncVar);
        zznu zznuVar = new zznu();
        zznuVar.zzb(zzndVar);
        zznfVar.zzh(zznuVar.zzc());
        return zzro.zzf(zznfVar);
    }
}
