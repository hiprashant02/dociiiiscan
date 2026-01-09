package ep;

import com.google.gson.Gson;
import dp.f;
import dp.y;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
/* compiled from: GsonConverterFactory.java */
/* loaded from: classes5.dex */
public final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f42315a;

    private a(Gson gson) {
        this.f42315a = gson;
    }

    public static a f(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // dp.f.a
    public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, y yVar) {
        return new b(this.f42315a, this.f42315a.q(com.google.gson.reflect.a.get(type)));
    }

    @Override // dp.f.a
    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, y yVar) {
        return new c(this.f42315a, this.f42315a.q(com.google.gson.reflect.a.get(type)));
    }
}
