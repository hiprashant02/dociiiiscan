package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class iw {

    /* renamed from: c  reason: collision with root package name */
    public static final a f24858c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final o1 f24859a;

    /* renamed from: b  reason: collision with root package name */
    private final yo f24860b;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final iw a(w2 adTools, w1 adUnitData, yo outcomeReporter, dw waterfallInstances, g0 adInstanceLoadStrategy) {
            kotlin.jvm.internal.r.g(adTools, "adTools");
            kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
            kotlin.jvm.internal.r.g(outcomeReporter, "outcomeReporter");
            kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
            kotlin.jvm.internal.r.g(adInstanceLoadStrategy, "adInstanceLoadStrategy");
            if (adUnitData.q()) {
                return new pt(adTools, outcomeReporter, waterfallInstances, adInstanceLoadStrategy);
            }
            return new la(adTools, outcomeReporter, waterfallInstances);
        }
    }

    public iw(o1 adTools, yo outcomeReporter) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(outcomeReporter, "outcomeReporter");
        this.f24859a = adTools;
        this.f24860b = outcomeReporter;
    }

    private final void b(a0 a0Var, List<? extends a0> list) {
        for (a0 a0Var2 : list) {
            if (a0Var2 == a0Var) {
                a0Var.a(true);
                return;
            }
            a0Var2.a(false);
            IronLog ironLog = IronLog.INTERNAL;
            o1 o1Var = this.f24859a;
            ironLog.verbose(o1.a(o1Var, a0Var2.p() + " - not ready to show", (String) null, 2, (Object) null));
        }
    }

    public abstract void a();

    public abstract void a(a0 a0Var);

    public final void a(a0 instance, String str, rk publisherDataHolder) {
        kotlin.jvm.internal.r.g(instance, "instance");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
        this.f24860b.a(instance, str, publisherDataHolder);
    }

    public abstract void b(a0 a0Var);

    public abstract void c(a0 a0Var);

    public final void a(a0 instanceToShow, List<? extends a0> orderedInstances) {
        kotlin.jvm.internal.r.g(instanceToShow, "instanceToShow");
        kotlin.jvm.internal.r.g(orderedInstances, "orderedInstances");
        b(instanceToShow, orderedInstances);
        c(instanceToShow);
    }
}
