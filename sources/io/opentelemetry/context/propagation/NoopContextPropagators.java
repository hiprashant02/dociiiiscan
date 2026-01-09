package io.opentelemetry.context.propagation;
/* loaded from: classes5.dex */
public class NoopContextPropagators {
    public static ContextPropagators getInstance() {
        return DefaultContextPropagators.noop();
    }
}
