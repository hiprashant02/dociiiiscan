package hl;

import java.util.Map;
/* compiled from: SchemaCache.kt */
/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    private final Map<el.f, Map<a<Object>, Object>> f44639a = u.a(1);

    /* compiled from: SchemaCache.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> {
    }

    public final <T> T a(el.f descriptor, a<T> key) {
        Object obj;
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(key, "key");
        Map<a<Object>, Object> map = this.f44639a.get(descriptor);
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }

    public final <T> T b(el.f descriptor, a<T> key, jk.a<? extends T> defaultValue) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(defaultValue, "defaultValue");
        T t10 = (T) a(descriptor, key);
        if (t10 != null) {
            return t10;
        }
        T invoke = defaultValue.invoke();
        c(descriptor, key, invoke);
        return invoke;
    }

    public final <T> void c(el.f descriptor, a<T> key, T value) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        Map<el.f, Map<a<Object>, Object>> map = this.f44639a;
        Map<a<Object>, Object> map2 = map.get(descriptor);
        if (map2 == null) {
            map2 = u.a(1);
            map.put(descriptor, map2);
        }
        map2.put(key, value);
    }
}
