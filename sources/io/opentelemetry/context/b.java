package io.opentelemetry.context;

import java.util.function.BiFunction;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements BiFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46760a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiFunction f46761b;

    public /* synthetic */ b(Context context, BiFunction biFunction) {
        this.f46760a = context;
        this.f46761b = biFunction;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        Object lambda$wrapFunction$5;
        lambda$wrapFunction$5 = this.f46760a.lambda$wrapFunction$5(this.f46761b, obj, obj2);
        return lambda$wrapFunction$5;
    }
}
