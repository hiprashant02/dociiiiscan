package dp;

import dp.a;
import dp.c;
import dp.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
/* compiled from: Retrofit.java */
/* loaded from: classes5.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Method, z<?>> f41720a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    final Call.Factory f41721b;

    /* renamed from: c  reason: collision with root package name */
    final HttpUrl f41722c;

    /* renamed from: d  reason: collision with root package name */
    final List<f.a> f41723d;

    /* renamed from: e  reason: collision with root package name */
    final List<c.a> f41724e;

    /* renamed from: f  reason: collision with root package name */
    final Executor f41725f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f41726g;

    /* compiled from: Retrofit.java */
    /* loaded from: classes5.dex */
    class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final u f41727a = u.g();

        /* renamed from: b  reason: collision with root package name */
        private final Object[] f41728b = new Object[0];

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Class f41729c;

        a(Class cls) {
            this.f41729c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f41728b;
            }
            if (this.f41727a.i(method)) {
                return this.f41727a.h(method, this.f41729c, obj, objArr);
            }
            return y.this.c(method).a(objArr);
        }
    }

    y(Call.Factory factory, HttpUrl httpUrl, List<f.a> list, List<c.a> list2, Executor executor, boolean z10) {
        this.f41721b = factory;
        this.f41722c = httpUrl;
        this.f41723d = list;
        this.f41724e = list2;
        this.f41725f = executor;
        this.f41726g = z10;
    }

    private void k(Class<?> cls) {
        Method[] declaredMethods;
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<?> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                    sb2.append(cls2.getName());
                    if (cls2 != cls) {
                        sb2.append(" which is an interface of ");
                        sb2.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb2.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.f41726g) {
                u g10 = u.g();
                for (Method method : cls.getDeclaredMethods()) {
                    if (!g10.i(method) && !Modifier.isStatic(method.getModifiers())) {
                        c(method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return e(null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) {
        k(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    z<?> c(Method method) {
        z<?> zVar;
        z<?> zVar2 = this.f41720a.get(method);
        if (zVar2 != null) {
            return zVar2;
        }
        synchronized (this.f41720a) {
            zVar = this.f41720a.get(method);
            if (zVar == null) {
                zVar = z.b(this, method);
                this.f41720a.put(method, zVar);
            }
        }
        return zVar;
    }

    public b d() {
        return new b(this);
    }

    public c<?, ?> e(c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f41724e.indexOf(aVar) + 1;
        int size = this.f41724e.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            c<?, ?> a10 = this.f41724e.get(i10).a(type, annotationArr, this);
            if (a10 != null) {
                return a10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41724e.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41724e.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41724e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> f(f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f41723d.indexOf(aVar) + 1;
        int size = this.f41723d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<T, RequestBody> fVar = (f<T, RequestBody>) this.f41723d.get(i10).c(type, annotationArr, annotationArr2, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41723d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41723d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41723d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<ResponseBody, T> g(f.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f41723d.indexOf(aVar) + 1;
        int size = this.f41723d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<ResponseBody, T> fVar = (f<ResponseBody, T>) this.f41723d.get(i10).d(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f41723d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f41723d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f41723d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> h(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return f(null, type, annotationArr, annotationArr2);
    }

    public <T> f<ResponseBody, T> i(Type type, Annotation[] annotationArr) {
        return g(null, type, annotationArr);
    }

    public <T> f<T, String> j(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f41723d.size();
        for (int i10 = 0; i10 < size; i10++) {
            f<T, String> fVar = (f<T, String>) this.f41723d.get(i10).e(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        return a.d.f41546a;
    }

    /* compiled from: Retrofit.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final u f41731a;

        /* renamed from: b  reason: collision with root package name */
        private Call.Factory f41732b;

        /* renamed from: c  reason: collision with root package name */
        private HttpUrl f41733c;

        /* renamed from: d  reason: collision with root package name */
        private final List<f.a> f41734d;

        /* renamed from: e  reason: collision with root package name */
        private final List<c.a> f41735e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f41736f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f41737g;

        b(u uVar) {
            this.f41734d = new ArrayList();
            this.f41735e = new ArrayList();
            this.f41731a = uVar;
        }

        public b a(f.a aVar) {
            List<f.a> list = this.f41734d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return c(HttpUrl.get(str));
        }

        public b c(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> pathSegments = httpUrl.pathSegments();
            if ("".equals(pathSegments.get(pathSegments.size() - 1))) {
                this.f41733c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public y d() {
            if (this.f41733c != null) {
                Call.Factory factory = this.f41732b;
                if (factory == null) {
                    factory = new OkHttpClient();
                }
                Call.Factory factory2 = factory;
                Executor executor = this.f41736f;
                if (executor == null) {
                    executor = this.f41731a.c();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f41735e);
                arrayList.addAll(this.f41731a.a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f41734d.size() + 1 + this.f41731a.e());
                arrayList2.add(new dp.a());
                arrayList2.addAll(this.f41734d);
                arrayList2.addAll(this.f41731a.d());
                return new y(factory2, this.f41733c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f41737g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public b e(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f41732b = factory;
            return this;
        }

        public b f(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return e(okHttpClient);
        }

        public b() {
            this(u.g());
        }

        b(y yVar) {
            this.f41734d = new ArrayList();
            this.f41735e = new ArrayList();
            u g10 = u.g();
            this.f41731a = g10;
            this.f41732b = yVar.f41721b;
            this.f41733c = yVar.f41722c;
            int size = yVar.f41723d.size() - g10.e();
            for (int i10 = 1; i10 < size; i10++) {
                this.f41734d.add(yVar.f41723d.get(i10));
            }
            int size2 = yVar.f41724e.size() - this.f41731a.b();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f41735e.add(yVar.f41724e.get(i11));
            }
            this.f41736f = yVar.f41725f;
            this.f41737g = yVar.f41726g;
        }
    }
}
