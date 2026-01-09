package dp;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
/* compiled from: Converter.java */
/* loaded from: classes5.dex */
public interface f<F, T> {

    /* compiled from: Converter.java */
    /* loaded from: classes5.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: protected */
        public static Type a(int i10, ParameterizedType parameterizedType) {
            return c0.g(i10, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static Class<?> b(Type type) {
            return c0.h(type);
        }

        public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, y yVar) {
            return null;
        }

        public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, y yVar) {
            return null;
        }

        public f<?, String> e(Type type, Annotation[] annotationArr, y yVar) {
            return null;
        }
    }

    T convert(F f10);
}
