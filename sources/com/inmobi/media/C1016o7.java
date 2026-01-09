package com.inmobi.media;

import android.view.View;
/* renamed from: com.inmobi.media.o7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1016o7 implements rd {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22800a;

    public C1016o7(C1087t7 c1087t7) {
        this.f22800a = c1087t7;
    }

    @Override // com.inmobi.media.rd
    public final void a(View view, boolean z10) {
        Z0 z02;
        kotlin.jvm.internal.r.g(view, "view");
        C1087t7 c1087t7 = this.f22800a;
        if (z10) {
            c1087t7.p();
            return;
        }
        C0852d8 h10 = c1087t7.h();
        if (h10 != null && (z02 = h10.f22398l) != null) {
            z02.a();
        }
    }
}
