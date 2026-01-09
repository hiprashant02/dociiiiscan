package dp;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
/* compiled from: CallAdapter.java */
/* loaded from: classes5.dex */
public interface c<R, T> {

    /* compiled from: CallAdapter.java */
    /* loaded from: classes5.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: protected */
        public static Type b(int i10, ParameterizedType parameterizedType) {
            return c0.g(i10, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static Class<?> c(Type type) {
            return c0.h(type);
        }

        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, y yVar);
    }

    Type a();

    T b(b<R> bVar);
}
