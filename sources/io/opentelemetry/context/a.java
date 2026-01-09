package io.opentelemetry.context;

import java.util.function.Supplier;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Supplier f46759b;

    public /* synthetic */ a(Context context, Supplier supplier) {
        this.f46758a = context;
        this.f46759b = supplier;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return Context.i(this.f46758a, this.f46759b);
    }
}
