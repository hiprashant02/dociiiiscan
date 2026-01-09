package io.opentelemetry.context;

import io.opentelemetry.context.ThreadLocalContextStorage;
/* loaded from: classes5.dex */
public interface Scope extends AutoCloseable {
    static Scope noop() {
        return ThreadLocalContextStorage.NoopScope.INSTANCE;
    }

    @Override // java.lang.AutoCloseable
    void close();
}
