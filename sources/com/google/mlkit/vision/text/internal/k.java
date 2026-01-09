package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzro;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final l f20317a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.d f20318b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(l lVar, com.google.mlkit.common.sdkinternal.d dVar) {
        this.f20317a = lVar;
        this.f20318b = dVar;
    }

    public final zd.c a(zd.d dVar) {
        return new TextRecognizerImpl((c) this.f20317a.get(dVar), this.f20318b.a(dVar.a()), zzro.zzb(dVar.b()), dVar);
    }
}
