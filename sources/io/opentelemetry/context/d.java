package io.opentelemetry.context;

import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiConsumer f46765b;

    public /* synthetic */ d(Context context, BiConsumer biConsumer) {
        this.f46764a = context;
        this.f46765b = biConsumer;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f46764a.lambda$wrapConsumer$7(this.f46765b, obj, obj2);
    }
}
