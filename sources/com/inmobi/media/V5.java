package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
/* loaded from: classes4.dex */
public final class V5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final FrameLayout f22007a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22008b;

    /* renamed from: c  reason: collision with root package name */
    public int f22009c;

    /* renamed from: d  reason: collision with root package name */
    public int f22010d;

    public V5(FrameLayout view, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f22007a = view;
        this.f22008b = interfaceC0879f5;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f22008b;
            if (interfaceC0879f5 != null) {
                String str = Y5.f22106a;
                kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).a(str, "close called");
            }
            this.f22009c = AbstractC1152y2.b(this.f22007a.getWidth() / N3.b());
            this.f22010d = AbstractC1152y2.b(this.f22007a.getHeight() / N3.b());
            this.f22007a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            Boolean bool = Boolean.FALSE;
            synchronized (bool) {
                bool.notify();
                xj.e0 e0Var = xj.e0.f54843a;
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22008b;
            if (interfaceC0879f52 != null) {
                String str2 = Y5.f22106a;
                ((C0894g5) interfaceC0879f52).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ")));
            }
        }
    }
}
