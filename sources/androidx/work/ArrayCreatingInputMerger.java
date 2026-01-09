package androidx.work;

import androidx.work.f;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ArrayCreatingInputMerger.kt */
/* loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends i {
    private final Object b(Object obj, Object obj2, Class<?> cls) {
        int length = Array.getLength(obj);
        Object newArray = Array.newInstance(cls, length + 1);
        System.arraycopy(obj, 0, newArray, 0, length);
        Array.set(newArray, length, obj2);
        kotlin.jvm.internal.r.f(newArray, "newArray");
        return newArray;
    }

    private final Object c(Object obj, Object obj2) {
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2);
        Class<?> componentType = obj.getClass().getComponentType();
        kotlin.jvm.internal.r.d(componentType);
        Object newArray = Array.newInstance(componentType, length + length2);
        System.arraycopy(obj, 0, newArray, 0, length);
        System.arraycopy(obj2, 0, newArray, length, length2);
        kotlin.jvm.internal.r.f(newArray, "newArray");
        return newArray;
    }

    private final Object d(Object obj, Class<?> cls) {
        Object newArray = Array.newInstance(cls, 1);
        Array.set(newArray, 0, obj);
        kotlin.jvm.internal.r.f(newArray, "newArray");
        return newArray;
    }

    @Override // androidx.work.i
    public f a(List<f> inputs) {
        Class<?> cls;
        kotlin.jvm.internal.r.g(inputs, "inputs");
        f.a aVar = new f.a();
        HashMap hashMap = new HashMap();
        for (f fVar : inputs) {
            Map<String, Object> i10 = fVar.i();
            kotlin.jvm.internal.r.f(i10, "input.keyValueMap");
            for (Map.Entry<String, Object> entry : i10.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    cls = value.getClass();
                } else {
                    cls = String.class;
                }
                Object obj = hashMap.get(key);
                kotlin.jvm.internal.r.f(key, "key");
                if (obj == null) {
                    if (!cls.isArray()) {
                        value = d(value, cls);
                    }
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (kotlin.jvm.internal.r.b(cls2, cls)) {
                        kotlin.jvm.internal.r.f(value, "value");
                        value = c(obj, value);
                    } else if (kotlin.jvm.internal.r.b(cls2.getComponentType(), cls)) {
                        value = b(obj, value, cls);
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                kotlin.jvm.internal.r.f(value, "if (existingValue == nul…      }\n                }");
                hashMap.put(key, value);
            }
        }
        aVar.d(hashMap);
        f a10 = aVar.a();
        kotlin.jvm.internal.r.f(a10, "output.build()");
        return a10;
    }
}
