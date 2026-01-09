package dp;

import com.google.api.client.http.HttpMethods;
import dp.c0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HttpServiceMethod.java */
/* loaded from: classes5.dex */
public abstract class j<ResponseT, ReturnT> extends z<ReturnT> {

    /* renamed from: a  reason: collision with root package name */
    private final w f41579a;

    /* renamed from: b  reason: collision with root package name */
    private final Call.Factory f41580b;

    /* renamed from: c  reason: collision with root package name */
    private final f<ResponseBody, ResponseT> f41581c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes5.dex */
    public static final class a<ResponseT, ReturnT> extends j<ResponseT, ReturnT> {

        /* renamed from: d  reason: collision with root package name */
        private final dp.c<ResponseT, ReturnT> f41582d;

        a(w wVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, dp.c<ResponseT, ReturnT> cVar) {
            super(wVar, factory, fVar);
            this.f41582d = cVar;
        }

        @Override // dp.j
        protected ReturnT c(dp.b<ResponseT> bVar, Object[] objArr) {
            return this.f41582d.b(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes5.dex */
    public static final class b<ResponseT> extends j<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final dp.c<ResponseT, dp.b<ResponseT>> f41583d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f41584e;

        b(w wVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, dp.c<ResponseT, dp.b<ResponseT>> cVar, boolean z10) {
            super(wVar, factory, fVar);
            this.f41583d = cVar;
            this.f41584e = z10;
        }

        @Override // dp.j
        protected Object c(dp.b<ResponseT> bVar, Object[] objArr) {
            dp.b<ResponseT> b10 = this.f41583d.b(bVar);
            bk.e eVar = (bk.e) objArr[objArr.length - 1];
            try {
                if (this.f41584e) {
                    return l.b(b10, eVar);
                }
                return l.a(b10, eVar);
            } catch (Exception e10) {
                return l.d(e10, eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes5.dex */
    public static final class c<ResponseT> extends j<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final dp.c<ResponseT, dp.b<ResponseT>> f41585d;

        c(w wVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, dp.c<ResponseT, dp.b<ResponseT>> cVar) {
            super(wVar, factory, fVar);
            this.f41585d = cVar;
        }

        @Override // dp.j
        protected Object c(dp.b<ResponseT> bVar, Object[] objArr) {
            dp.b<ResponseT> b10 = this.f41585d.b(bVar);
            bk.e eVar = (bk.e) objArr[objArr.length - 1];
            try {
                return l.c(b10, eVar);
            } catch (Exception e10) {
                return l.d(e10, eVar);
            }
        }
    }

    j(w wVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar) {
        this.f41579a = wVar;
        this.f41580b = factory;
        this.f41581c = fVar;
    }

    private static <ResponseT, ReturnT> dp.c<ResponseT, ReturnT> d(y yVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (dp.c<ResponseT, ReturnT>) yVar.a(type, annotationArr);
        } catch (RuntimeException e10) {
            throw c0.n(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<ResponseBody, ResponseT> e(y yVar, Method method, Type type) {
        try {
            return yVar.i(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw c0.n(method, e10, "Unable to create converter for %s", type);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <ResponseT, ReturnT> j<ResponseT, ReturnT> f(y yVar, Method method, w wVar) {
        Type genericReturnType;
        boolean z10;
        boolean z11 = wVar.f41691k;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type f10 = c0.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (c0.h(f10) == x.class && (f10 instanceof ParameterizedType)) {
                f10 = c0.g(0, (ParameterizedType) f10);
                z10 = true;
            } else {
                z10 = false;
            }
            genericReturnType = new c0.b(null, dp.b.class, f10);
            annotations = b0.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
        }
        dp.c d10 = d(yVar, method, genericReturnType, annotations);
        Type a10 = d10.a();
        if (a10 != Response.class) {
            if (a10 != x.class) {
                if (wVar.f41683c.equals(HttpMethods.HEAD) && !Void.class.equals(a10)) {
                    throw c0.m(method, "HEAD method must use Void as response type.", new Object[0]);
                }
                f e10 = e(yVar, method, a10);
                Call.Factory factory = yVar.f41721b;
                if (!z11) {
                    return new a(wVar, factory, e10, d10);
                }
                if (z10) {
                    return new c(wVar, factory, e10, d10);
                }
                return new b(wVar, factory, e10, d10, false);
            }
            throw c0.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        throw c0.m(method, "'" + c0.h(a10).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // dp.z
    public final ReturnT a(Object[] objArr) {
        return c(new m(this.f41579a, objArr, this.f41580b, this.f41581c), objArr);
    }

    protected abstract ReturnT c(dp.b<ResponseT> bVar, Object[] objArr);
}
