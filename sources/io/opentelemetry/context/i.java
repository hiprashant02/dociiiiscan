package io.opentelemetry.context;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46773a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f46774b;

    public /* synthetic */ i(Context context, Callable callable) {
        this.f46773a = context;
        this.f46774b = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$wrap$2;
        lambda$wrap$2 = this.f46773a.lambda$wrap$2(this.f46774b);
        return lambda$wrap$2;
    }
}
