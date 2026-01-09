package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnFailureListener;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ c f20293a = new c();

    private /* synthetic */ c() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        MobileVisionBase.f20280f.e("MobileVisionBase", "Error preloading model resource", exc);
    }
}
