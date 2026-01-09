package io.opentelemetry.api.common;

import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayBackedAttributesBuilder f46753a;

    public /* synthetic */ b(ArrayBackedAttributesBuilder arrayBackedAttributesBuilder) {
        this.f46753a = arrayBackedAttributesBuilder;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ArrayBackedAttributesBuilder.b(this.f46753a, (AttributeKey) obj, obj2);
    }
}
