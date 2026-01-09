package io.opentelemetry.context;

import java.util.concurrent.Executor;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46762a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f46763b;

    public /* synthetic */ c(Context context, Executor executor) {
        this.f46762a = context;
        this.f46763b = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f46762a.lambda$wrap$3(this.f46763b, runnable);
    }
}
