package io.opentelemetry.api.baggage.propagation;

import io.opentelemetry.api.baggage.BaggageEntry;
import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f46752a;

    public /* synthetic */ a(StringBuilder sb2) {
        this.f46752a = sb2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        W3CBaggagePropagator.a(this.f46752a, (String) obj, (BaggageEntry) obj2);
    }
}
