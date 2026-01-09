package io.opentelemetry.context;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k implements Scope {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThreadLocalContextStorage f46775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f46776b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f46777c;

    public /* synthetic */ k(ThreadLocalContextStorage threadLocalContextStorage, Context context, Context context2) {
        this.f46775a = threadLocalContextStorage;
        this.f46776b = context;
        this.f46777c = context2;
    }

    @Override // io.opentelemetry.context.Scope, java.lang.AutoCloseable
    public final void close() {
        this.f46775a.lambda$attach$0(this.f46776b, this.f46777c);
    }
}
