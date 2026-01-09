package io.opentelemetry.context;

import java.util.concurrent.Executor;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f46772a;

    public /* synthetic */ h(Executor executor) {
        this.f46772a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Context.lambda$taskWrapping$0(this.f46772a, runnable);
    }
}
