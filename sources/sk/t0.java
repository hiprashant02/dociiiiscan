package sk;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Executors.kt */
/* loaded from: classes5.dex */
public final class t0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final d0 f52572a;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        d0 d0Var = this.f52572a;
        bk.j jVar = bk.j.f7725a;
        if (d0Var.B0(jVar)) {
            this.f52572a.s0(jVar, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f52572a.toString();
    }
}
