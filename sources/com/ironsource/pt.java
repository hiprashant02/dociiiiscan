package com.ironsource;
/* loaded from: classes4.dex */
public class pt extends iw {

    /* renamed from: d  reason: collision with root package name */
    private final yo f26733d;

    /* renamed from: e  reason: collision with root package name */
    private final dw f26734e;

    /* renamed from: f  reason: collision with root package name */
    private final g0 f26735f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt(w2 adTools, yo outcomeReporter, dw waterfallInstances, g0 adInstanceLoadStrategy) {
        super(adTools, outcomeReporter);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(outcomeReporter, "outcomeReporter");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        kotlin.jvm.internal.r.g(adInstanceLoadStrategy, "adInstanceLoadStrategy");
        this.f26733d = outcomeReporter;
        this.f26734e = waterfallInstances;
        this.f26735f = adInstanceLoadStrategy;
    }

    @Override // com.ironsource.iw
    public void a() {
        a0 a10 = this.f26735f.c().a();
        if (a10 != null) {
            this.f26733d.a(this.f26734e.b(), a10);
        }
    }

    @Override // com.ironsource.iw
    public void b(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
    }

    @Override // com.ironsource.iw
    public void c(a0 instanceToShow) {
        kotlin.jvm.internal.r.g(instanceToShow, "instanceToShow");
        this.f26733d.a(this.f26734e.b(), instanceToShow);
    }

    @Override // com.ironsource.iw
    public void a(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        if (!this.f26735f.a(instance) && (!this.f26735f.a() || (instance = this.f26735f.c().a()) == null)) {
            return;
        }
        this.f26733d.a(this.f26734e.b(), instance);
    }
}
