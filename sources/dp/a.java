package dp;

import dp.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import xj.e0;
/* compiled from: BuiltInConverters.java */
/* loaded from: classes5.dex */
final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f41542a = true;

    /* compiled from: BuiltInConverters.java */
    /* renamed from: dp.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0506a implements dp.f<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        static final C0506a f41543a = new C0506a();

        C0506a() {
        }

        @Override // dp.f
        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) {
            try {
                return c0.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes5.dex */
    static final class d implements dp.f<Object, String> {

        /* renamed from: a  reason: collision with root package name */
        static final d f41546a = new d();

        d() {
        }

        @Override // dp.f
        /* renamed from: a */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes5.dex */
    static final class e implements dp.f<ResponseBody, e0> {

        /* renamed from: a  reason: collision with root package name */
        static final e f41547a = new e();

        e() {
        }

        @Override // dp.f
        /* renamed from: a */
        public e0 convert(ResponseBody responseBody) {
            responseBody.close();
            return e0.f54843a;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes5.dex */
    static final class f implements dp.f<ResponseBody, Void> {

        /* renamed from: a  reason: collision with root package name */
        static final f f41548a = new f();

        f() {
        }

        @Override // dp.f
        /* renamed from: a */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // dp.f.a
    public dp.f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, y yVar) {
        if (RequestBody.class.isAssignableFrom(c0.h(type))) {
            return b.f41544a;
        }
        return null;
    }

    @Override // dp.f.a
    public dp.f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, y yVar) {
        if (type == ResponseBody.class) {
            if (c0.l(annotationArr, fp.w.class)) {
                return c.f41545a;
            }
            return C0506a.f41543a;
        } else if (type == Void.class) {
            return f.f41548a;
        } else {
            if (this.f41542a && type == e0.class) {
                try {
                    return e.f41547a;
                } catch (NoClassDefFoundError unused) {
                    this.f41542a = false;
                    return null;
                }
            }
            return null;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes5.dex */
    static final class b implements dp.f<RequestBody, RequestBody> {

        /* renamed from: a  reason: collision with root package name */
        static final b f41544a = new b();

        b() {
        }

        @Override // dp.f
        /* renamed from: a */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes5.dex */
    static final class c implements dp.f<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        static final c f41545a = new c();

        c() {
        }

        @Override // dp.f
        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }
}
