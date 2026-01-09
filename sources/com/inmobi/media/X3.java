package com.inmobi.media;

import android.view.ViewParent;
import java.util.Map;
/* loaded from: classes4.dex */
public final class X3 extends kotlin.jvm.internal.s implements jk.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y3 f22067a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(Y3 y32) {
        super(2);
        this.f22067a = y32;
    }

    @Override // jk.p
    public final Object invoke(Object obj, Object obj2) {
        Q3 q32;
        String trackerName = (String) obj;
        Map macros = (Map) obj2;
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        ViewParent parent = this.f22067a.getParent();
        Ya ya2 = null;
        if (parent instanceof Q3) {
            q32 = (Q3) parent;
        } else {
            q32 = null;
        }
        if (q32 != null) {
            kotlin.jvm.internal.r.g(trackerName, "trackerName");
            kotlin.jvm.internal.r.g(macros, "macros");
            T3 t32 = q32.f21900d;
            if (t32 != null) {
                kotlin.jvm.internal.r.g(trackerName, "trackerName");
                kotlin.jvm.internal.r.g(macros, "macros");
                InterfaceC1135x interfaceC1135x = ((O4) t32).f21784a.f21815b;
                if (interfaceC1135x instanceof Ya) {
                    ya2 = (Ya) interfaceC1135x;
                }
                if (ya2 != null) {
                    ya2.a(trackerName, macros);
                }
            }
        }
        return xj.e0.f54843a;
    }
}
