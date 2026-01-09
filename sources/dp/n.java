package dp;

import dp.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OptionalConverterFactory.java */
/* loaded from: classes5.dex */
public final class n extends f.a {

    /* renamed from: a  reason: collision with root package name */
    static final f.a f41615a = new n();

    /* compiled from: OptionalConverterFactory.java */
    /* loaded from: classes5.dex */
    static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* renamed from: a  reason: collision with root package name */
        final f<ResponseBody, T> f41616a;

        a(f<ResponseBody, T> fVar) {
            this.f41616a = fVar;
        }

        @Override // dp.f
        /* renamed from: a */
        public Optional<T> convert(ResponseBody responseBody) {
            return Optional.ofNullable(this.f41616a.convert(responseBody));
        }
    }

    n() {
    }

    @Override // dp.f.a
    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, y yVar) {
        if (f.a.b(type) != Optional.class) {
            return null;
        }
        return new a(yVar.i(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
