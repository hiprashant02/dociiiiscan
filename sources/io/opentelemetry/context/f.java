package io.opentelemetry.context;

import java.util.function.Function;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function f46769b;

    public /* synthetic */ f(Context context, Function function) {
        this.f46768a = context;
        this.f46769b = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object lambda$wrapFunction$4;
        lambda$wrapFunction$4 = this.f46768a.lambda$wrapFunction$4(this.f46769b, obj);
        return lambda$wrapFunction$4;
    }
}
