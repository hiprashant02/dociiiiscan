package com.inmobi.media;

import android.view.ViewParent;
/* loaded from: classes4.dex */
public final class W3 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y3 f22053a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(Y3 y32) {
        super(0);
        this.f22053a = y32;
    }

    @Override // jk.a
    public final Object invoke() {
        Q3 q32;
        T3 t32;
        ViewParent parent = this.f22053a.getParent();
        Ya ya2 = null;
        if (parent instanceof Q3) {
            q32 = (Q3) parent;
        } else {
            q32 = null;
        }
        if (q32 != null && (t32 = q32.f21900d) != null) {
            InterfaceC1135x interfaceC1135x = ((O4) t32).f21784a.f21815b;
            if (interfaceC1135x instanceof Ya) {
                ya2 = (Ya) interfaceC1135x;
            }
            if (ya2 != null) {
                ya2.m();
            }
        }
        return xj.e0.f54843a;
    }
}
