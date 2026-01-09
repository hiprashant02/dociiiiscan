package io.opentelemetry.api.trace;

import io.opentelemetry.api.common.AttributeKey;
import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Span f46755a;

    public /* synthetic */ c(Span span) {
        this.f46755a = span;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Span.a(this.f46755a, (AttributeKey) obj, obj2);
    }
}
