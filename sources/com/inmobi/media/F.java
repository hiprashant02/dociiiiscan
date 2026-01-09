package com.inmobi.media;

import com.inmobi.media.F;
import com.inmobi.media.I;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class F extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ I f21480a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(I i10) {
        super(0);
        this.f21480a = i10;
    }

    public final void a() {
        I i10 = this.f21480a;
        i10.getClass();
        E3 e32 = E3.f21428a;
        if (!e32.A()) {
            InterfaceC0879f5 interfaceC0879f5 = i10.f21551d;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        } else {
            Ya view = i10.f21548a;
            H windowInsetListener = i10.f21559l;
            InterfaceC0879f5 interfaceC0879f52 = i10.f21551d;
            kotlin.jvm.internal.r.g(view, "view");
            kotlin.jvm.internal.r.g(windowInsetListener, "windowInsetListener");
            Pd listener = new Pd(null, windowInsetListener, interfaceC0879f52);
            if (e32.F()) {
                listener.f21863c = view;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("WindowInsetsHandler", "startListeningToInsets");
                }
                WeakHashMap weakHashMap = Pd.f21860g;
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new Ld(view);
                    weakHashMap.put(view, obj);
                }
                kotlin.jvm.internal.r.g(listener, "listener");
                ((Ld) obj).f21691a.add(listener);
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("WindowInsetsHandler_INSTANCE", listener + " created - " + weakHashMap.size());
                }
            } else if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
            }
            i10.f21558k = listener;
        }
        final I i11 = this.f21480a;
        i11.f21557j = i11.f21555h.scheduleWithFixedDelay(new Runnable() { // from class: af.z
            @Override // java.lang.Runnable
            public final void run() {
                F.a(I.this);
            }
        }, 0L, this.f21480a.f21549b, TimeUnit.MILLISECONDS);
    }

    @Override // jk.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return xj.e0.f54843a;
    }

    public static final void a(I this$0) {
        InterfaceC0879f5 interfaceC0879f5;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Throwable e10 = xj.p.e(AbstractC1166z2.a(new E(this$0)));
        if (e10 == null || (interfaceC0879f5 = this$0.f21551d) == null) {
            return;
        }
        ((C0894g5) interfaceC0879f5).b("AdExposureTracker", "Error calculating exposure metrics - " + e10.getMessage());
    }
}
