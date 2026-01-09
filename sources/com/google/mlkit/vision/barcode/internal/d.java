package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.internal.mlkit_vision_barcode.zzrw;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final e f20249a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.d f20250b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(e eVar, com.google.mlkit.common.sdkinternal.d dVar) {
        this.f20249a = eVar;
        this.f20250b = dVar;
    }

    public final BarcodeScannerImpl a() {
        td.b bVar;
        bVar = BarcodeScannerImpl.f20241i;
        return b(bVar);
    }

    public final BarcodeScannerImpl b(td.b bVar) {
        return new BarcodeScannerImpl(bVar, (h) this.f20249a.get(bVar), this.f20250b.a(bVar.b()), zzrw.zzb(b.d()));
    }
}
