package io.opentelemetry.context;

import java.util.function.Consumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46770a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Consumer f46771b;

    public /* synthetic */ g(Context context, Consumer consumer) {
        this.f46770a = context;
        this.f46771b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f46770a.lambda$wrapConsumer$6(this.f46771b, obj);
    }
}
