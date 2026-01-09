package com.ironsource;
/* loaded from: classes4.dex */
public final class zc implements ok {

    /* renamed from: a  reason: collision with root package name */
    private final os f28638a;

    /* renamed from: b  reason: collision with root package name */
    private long f28639b;

    public zc(cf applicationLifecycleService, os task) {
        kotlin.jvm.internal.r.g(applicationLifecycleService, "applicationLifecycleService");
        kotlin.jvm.internal.r.g(task, "task");
        this.f28638a = task;
        applicationLifecycleService.a(this);
        f();
    }

    private final long e() {
        return System.currentTimeMillis() - this.f28639b;
    }

    private final void f() {
        this.f28639b = System.currentTimeMillis();
    }

    @Override // com.ironsource.ok
    public void b() {
        this.f28638a.a(Long.valueOf(e()));
        this.f28638a.run();
    }

    @Override // com.ironsource.ok
    public void c() {
        f();
    }

    @Override // com.ironsource.ok
    public void a() {
    }

    @Override // com.ironsource.ok
    public void d() {
    }
}
