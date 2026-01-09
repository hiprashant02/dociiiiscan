package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrw;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class e extends com.google.mlkit.common.sdkinternal.e {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.i f20251a;

    public e(com.google.mlkit.common.sdkinternal.i iVar) {
        this.f20251a = iVar;
    }

    @Override // com.google.mlkit.common.sdkinternal.e
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        i jVar;
        td.b bVar = (td.b) obj;
        Context b10 = this.f20251a.b();
        zzrl zzb = zzrw.zzb(b.d());
        if (!j.b(b10) && GoogleApiAvailabilityLight.getInstance().getApkVersion(b10) < 204500000) {
            jVar = new k(b10, bVar, zzb);
        } else {
            jVar = new j(b10, bVar, zzb);
        }
        return new h(this.f20251a, bVar, jVar, zzb);
    }
}
