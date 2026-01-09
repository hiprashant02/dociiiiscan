package com.google.mlkit.vision.text.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzro;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public final class l extends com.google.mlkit.common.sdkinternal.e {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.i f20319a;

    public l(com.google.mlkit.common.sdkinternal.i iVar) {
        this.f20319a = iVar;
    }

    @Override // com.google.mlkit.common.sdkinternal.e
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        j eVar;
        zd.d dVar = (zd.d) obj;
        zzrd zzb = zzro.zzb(dVar.b());
        Context b10 = this.f20319a.b();
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(b10) < 204700000 && !dVar.d()) {
            eVar = new f(b10);
        } else {
            eVar = new e(b10, dVar, zzb);
        }
        return new c(zzb, eVar, dVar);
    }
}
