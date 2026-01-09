package com.ironsource;
/* loaded from: classes4.dex */
public final class la extends iw {

    /* renamed from: d  reason: collision with root package name */
    private final yo f25127d;

    /* renamed from: e  reason: collision with root package name */
    private final dw f25128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(w2 adTools, yo outcomeReporter, dw waterfallInstances) {
        super(adTools, outcomeReporter);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(outcomeReporter, "outcomeReporter");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        this.f25127d = outcomeReporter;
        this.f25128e = waterfallInstances;
    }

    @Override // com.ironsource.iw
    public void a() {
    }

    @Override // com.ironsource.iw
    public void b(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        this.f25127d.a(this.f25128e.b(), instance);
    }

    @Override // com.ironsource.iw
    public void c(a0 instanceToShow) {
        kotlin.jvm.internal.r.g(instanceToShow, "instanceToShow");
    }

    @Override // com.ironsource.iw
    public void a(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
    }
}
