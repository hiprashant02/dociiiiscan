package androidx.work.impl;

import androidx.work.WorkerParameters;
/* compiled from: WorkLauncher.kt */
/* loaded from: classes.dex */
public final class o0 implements n0 {

    /* renamed from: a  reason: collision with root package name */
    private final u f7174a;

    /* renamed from: b  reason: collision with root package name */
    private final k2.b f7175b;

    public o0(u processor, k2.b workTaskExecutor) {
        kotlin.jvm.internal.r.g(processor, "processor");
        kotlin.jvm.internal.r.g(workTaskExecutor, "workTaskExecutor");
        this.f7174a = processor;
        this.f7175b = workTaskExecutor;
    }

    @Override // androidx.work.impl.n0
    public void a(a0 workSpecId, WorkerParameters.a aVar) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        this.f7175b.d(new j2.v(this.f7174a, workSpecId, aVar));
    }

    @Override // androidx.work.impl.n0
    public void d(a0 workSpecId, int i10) {
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        this.f7175b.d(new j2.w(this.f7174a, workSpecId, false, i10));
    }
}
