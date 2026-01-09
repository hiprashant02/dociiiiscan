package com.google.mlkit.vision.text.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.vision.text.internal.l;
import hc.q;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class TextRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzbn.zzi(hc.c.e(l.class).b(q.k(com.google.mlkit.common.sdkinternal.i.class)).f(new hc.g() { // from class: ae.g
            @Override // hc.g
            public final Object a(hc.d dVar) {
                return new l((i) dVar.a(i.class));
            }
        }).d(), hc.c.e(k.class).b(q.k(l.class)).b(q.k(com.google.mlkit.common.sdkinternal.d.class)).f(o.f20325a).d());
    }
}
