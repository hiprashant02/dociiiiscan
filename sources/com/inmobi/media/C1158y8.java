package com.inmobi.media;

import android.view.View;
/* renamed from: com.inmobi.media.y8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1158y8 implements rd {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A8 f23132a;

    public C1158y8(A8 a82) {
        this.f23132a = a82;
    }

    @Override // com.inmobi.media.rd
    public final void a(View view, boolean z10) {
        Z0 z02;
        kotlin.jvm.internal.r.g(view, "view");
        A8 a82 = this.f23132a;
        if (z10) {
            a82.p();
        } else {
            C0852d8 h10 = a82.h();
            if (h10 != null && (z02 = h10.f22398l) != null) {
                z02.a();
            }
        }
        this.f23132a.a(view, z10);
    }
}
