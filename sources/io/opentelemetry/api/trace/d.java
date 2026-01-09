package io.opentelemetry.api.trace;

import io.opentelemetry.api.common.AttributeKey;
import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpanBuilder f46756a;

    public /* synthetic */ d(SpanBuilder spanBuilder) {
        this.f46756a = spanBuilder;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f46756a.lambda$setAllAttributes$0((AttributeKey) obj, obj2);
    }
}
