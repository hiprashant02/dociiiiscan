package io.opentelemetry.api.common;

import java.util.Map;
import java.util.function.BiConsumer;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public interface Attributes {
    static AttributesBuilder builder() {
        return new ArrayBackedAttributesBuilder();
    }

    static Attributes empty() {
        return ArrayBackedAttributes.EMPTY;
    }

    static <T> Attributes of(AttributeKey<T> attributeKey, T t10) {
        if (attributeKey != null && !attributeKey.getKey().isEmpty() && t10 != null) {
            return new ArrayBackedAttributes(new Object[]{attributeKey, t10});
        }
        return empty();
    }

    Map<AttributeKey<?>, Object> asMap();

    void forEach(BiConsumer<? super AttributeKey<?>, ? super Object> biConsumer);

    <T> T get(AttributeKey<T> attributeKey);

    boolean isEmpty();

    int size();

    AttributesBuilder toBuilder();

    static <T, U> Attributes of(AttributeKey<T> attributeKey, T t10, AttributeKey<U> attributeKey2, U u10) {
        if (attributeKey != null && !attributeKey.getKey().isEmpty() && t10 != null) {
            if (attributeKey2 != null && !attributeKey2.getKey().isEmpty() && u10 != null) {
                if (attributeKey.getKey().equals(attributeKey2.getKey())) {
                    return of(attributeKey2, u10);
                }
                if (attributeKey.getKey().compareTo(attributeKey2.getKey()) > 0) {
                    return new ArrayBackedAttributes(new Object[]{attributeKey2, u10, attributeKey, t10});
                }
                return new ArrayBackedAttributes(new Object[]{attributeKey, t10, attributeKey2, u10});
            }
            return of(attributeKey, t10);
        }
        return of(attributeKey2, u10);
    }

    static <T, U, V> Attributes of(AttributeKey<T> attributeKey, T t10, AttributeKey<U> attributeKey2, U u10, AttributeKey<V> attributeKey3, V v10) {
        return ArrayBackedAttributes.sortAndFilterToAttributes(attributeKey, t10, attributeKey2, u10, attributeKey3, v10);
    }

    static <T, U, V, W> Attributes of(AttributeKey<T> attributeKey, T t10, AttributeKey<U> attributeKey2, U u10, AttributeKey<V> attributeKey3, V v10, AttributeKey<W> attributeKey4, W w10) {
        return ArrayBackedAttributes.sortAndFilterToAttributes(attributeKey, t10, attributeKey2, u10, attributeKey3, v10, attributeKey4, w10);
    }

    static <T, U, V, W, X> Attributes of(AttributeKey<T> attributeKey, T t10, AttributeKey<U> attributeKey2, U u10, AttributeKey<V> attributeKey3, V v10, AttributeKey<W> attributeKey4, W w10, AttributeKey<X> attributeKey5, X x10) {
        return ArrayBackedAttributes.sortAndFilterToAttributes(attributeKey, t10, attributeKey2, u10, attributeKey3, v10, attributeKey4, w10, attributeKey5, x10);
    }

    static <T, U, V, W, X, Y> Attributes of(AttributeKey<T> attributeKey, T t10, AttributeKey<U> attributeKey2, U u10, AttributeKey<V> attributeKey3, V v10, AttributeKey<W> attributeKey4, W w10, AttributeKey<X> attributeKey5, X x10, AttributeKey<Y> attributeKey6, Y y10) {
        return ArrayBackedAttributes.sortAndFilterToAttributes(attributeKey, t10, attributeKey2, u10, attributeKey3, v10, attributeKey4, w10, attributeKey5, x10, attributeKey6, y10);
    }
}
