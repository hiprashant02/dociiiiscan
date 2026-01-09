package io.opentelemetry.api.common;

import java.util.function.Predicate;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AttributeKey f46754a;

    public /* synthetic */ c(AttributeKey attributeKey) {
        this.f46754a = attributeKey;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean lambda$remove$1;
        lambda$remove$1 = ArrayBackedAttributesBuilder.lambda$remove$1(this.f46754a, (AttributeKey) obj);
        return lambda$remove$1;
    }
}
