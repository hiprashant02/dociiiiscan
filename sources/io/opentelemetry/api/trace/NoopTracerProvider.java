package io.opentelemetry.api.trace;
/* loaded from: classes5.dex */
public class NoopTracerProvider {
    public static TracerProvider getInstance() {
        return DefaultTracerProvider.getInstance();
    }
}
