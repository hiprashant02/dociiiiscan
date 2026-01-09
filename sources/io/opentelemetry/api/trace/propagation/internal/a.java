package io.opentelemetry.api.trace.propagation.internal;

import java.util.function.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f46757a;

    public /* synthetic */ a(StringBuilder sb2) {
        this.f46757a = sb2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        W3CTraceContextEncoding.a(this.f46757a, (String) obj, (String) obj2);
    }
}
