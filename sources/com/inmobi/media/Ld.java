package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import com.inmobi.media.Ld;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public final class Ld {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f21691a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21692b;

    public Ld(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f21691a = new ArrayList();
        this.f21692b = new WeakReference(view);
        if (E3.f21428a.F()) {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: af.f1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return Ld.a(Ld.this, view2, windowInsets);
                }
            });
        }
    }

    public static final WindowInsets a(Ld this$0, View view, WindowInsets windowInsets) {
        Nd a10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(view, "<anonymous parameter 0>");
        kotlin.jvm.internal.r.g(windowInsets, "windowInsets");
        if (this$0.f21691a.isEmpty()) {
            return windowInsets;
        }
        Iterator it2 = this$0.f21691a.iterator();
        while (it2.hasNext()) {
            Pd pd2 = (Pd) ((Kd) it2.next());
            pd2.getClass();
            kotlin.jvm.internal.r.g(windowInsets, "windowInsets");
            pd2.f21861a.a(windowInsets);
            try {
                Activity activity = (Activity) pd2.f21865e.get();
                if (!pd2.f21861a.a()) {
                    InterfaceC0879f5 interfaceC0879f5 = pd2.f21862b;
                    if (interfaceC0879f5 != null) {
                        ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler", "listener is not interested in computing insets, skipping");
                    }
                } else if (activity == null) {
                    InterfaceC0879f5 interfaceC0879f52 = pd2.f21862b;
                    if (interfaceC0879f52 != null) {
                        ((C0894g5) interfaceC0879f52).b("WindowInsetsHandler", "Activity is null, skipping safeArea computation");
                    }
                } else {
                    if (AbstractC1152y2.a(activity)) {
                        a10 = AbstractC0915hb.b(windowInsets);
                    } else {
                        a10 = AbstractC0915hb.a(windowInsets);
                    }
                    Integer f10 = N3.f();
                    int intValue = f10 != null ? f10.intValue() : N3.a(windowInsets);
                    N3.a(Integer.valueOf(intValue));
                    pd2.a(a10, intValue);
                }
            } catch (Error e10) {
                InterfaceC0879f5 interfaceC0879f53 = pd2.f21862b;
                if (interfaceC0879f53 != null) {
                    ((C0894g5) interfaceC0879f53).b("WindowInsetsHandler", "Error in getting safeArea " + e10.getMessage());
                }
            } catch (Exception e11) {
                InterfaceC0879f5 interfaceC0879f54 = pd2.f21862b;
                if (interfaceC0879f54 != null) {
                    ((C0894g5) interfaceC0879f54).a("WindowInsetsHandler", "Exception in getting safeArea", e11);
                }
            }
        }
        return windowInsets;
    }

    public final void a() {
        View view;
        this.f21691a.clear();
        if (!E3.f21428a.F() || (view = (View) this.f21692b.get()) == null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(null);
    }
}
