package io.opentelemetry.context.propagation;

import io.opentelemetry.context.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
/* loaded from: classes5.dex */
public interface TextMapPropagator {
    static TextMapPropagator composite(TextMapPropagator... textMapPropagatorArr) {
        return composite(Arrays.asList(textMapPropagatorArr));
    }

    static TextMapPropagator noop() {
        return NoopTextMapPropagator.getInstance();
    }

    <C> Context extract(Context context, C c10, TextMapGetter<C> textMapGetter);

    Collection<String> fields();

    <C> void inject(Context context, C c10, TextMapSetter<C> textMapSetter);

    static TextMapPropagator composite(Iterable<TextMapPropagator> iterable) {
        ArrayList arrayList = new ArrayList();
        for (TextMapPropagator textMapPropagator : iterable) {
            arrayList.add(textMapPropagator);
        }
        if (arrayList.isEmpty()) {
            return NoopTextMapPropagator.getInstance();
        }
        if (arrayList.size() == 1) {
            return (TextMapPropagator) arrayList.get(0);
        }
        return new MultiTextMapPropagator(arrayList);
    }
}
