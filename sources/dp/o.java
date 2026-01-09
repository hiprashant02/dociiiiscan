package dp;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ParameterHandler.java */
/* loaded from: classes5.dex */
public abstract class o<T> {

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    class a extends o<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            for (T t10 : iterable) {
                o.this.a(vVar, t10);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    class b extends o<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dp.o
        void a(v vVar, Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                o.this.a(vVar, Array.get(obj, i10));
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class c<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41619a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41620b;

        /* renamed from: c  reason: collision with root package name */
        private final dp.f<T, RequestBody> f41621c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(Method method, int i10, dp.f<T, RequestBody> fVar) {
            this.f41619a = method;
            this.f41620b = i10;
            this.f41621c = fVar;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            if (t10 != null) {
                try {
                    vVar.l(this.f41621c.convert(t10));
                    return;
                } catch (IOException e10) {
                    Method method = this.f41619a;
                    int i10 = this.f41620b;
                    throw c0.p(method, e10, i10, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
                }
            }
            throw c0.o(this.f41619a, this.f41620b, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class d<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f41622a;

        /* renamed from: b  reason: collision with root package name */
        private final dp.f<T, String> f41623b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f41624c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(String str, dp.f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f41622a = str;
            this.f41623b = fVar;
            this.f41624c = z10;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            String convert;
            if (t10 == null || (convert = this.f41623b.convert(t10)) == null) {
                return;
            }
            vVar.a(this.f41622a, convert, this.f41624c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class e<T> extends o<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41625a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41626b;

        /* renamed from: c  reason: collision with root package name */
        private final dp.f<T, String> f41627c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f41628d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public e(Method method, int i10, dp.f<T, String> fVar, boolean z10) {
            this.f41625a = method;
            this.f41626b = i10;
            this.f41627c = fVar;
            this.f41628d = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f41627c.convert(value);
                            if (convert != null) {
                                vVar.a(key, convert, this.f41628d);
                            } else {
                                Method method = this.f41625a;
                                int i10 = this.f41626b;
                                throw c0.o(method, i10, "Field map value '" + value + "' converted to null by " + this.f41627c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f41625a;
                            int i11 = this.f41626b;
                            throw c0.o(method2, i11, "Field map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw c0.o(this.f41625a, this.f41626b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw c0.o(this.f41625a, this.f41626b, "Field map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class f<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f41629a;

        /* renamed from: b  reason: collision with root package name */
        private final dp.f<T, String> f41630b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public f(String str, dp.f<T, String> fVar) {
            Objects.requireNonNull(str, "name == null");
            this.f41629a = str;
            this.f41630b = fVar;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            String convert;
            if (t10 == null || (convert = this.f41630b.convert(t10)) == null) {
                return;
            }
            vVar.b(this.f41629a, convert);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class g<T> extends o<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41631a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41632b;

        /* renamed from: c  reason: collision with root package name */
        private final dp.f<T, String> f41633c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public g(Method method, int i10, dp.f<T, String> fVar) {
            this.f41631a = method;
            this.f41632b = i10;
            this.f41633c = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            vVar.b(key, this.f41633c.convert(value));
                        } else {
                            Method method = this.f41631a;
                            int i10 = this.f41632b;
                            throw c0.o(method, i10, "Header map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw c0.o(this.f41631a, this.f41632b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw c0.o(this.f41631a, this.f41632b, "Header map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class h extends o<Headers> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41634a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41635b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public h(Method method, int i10) {
            this.f41634a = method;
            this.f41635b = i10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Headers headers) {
            if (headers != null) {
                vVar.c(headers);
                return;
            }
            throw c0.o(this.f41634a, this.f41635b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class i<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41636a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41637b;

        /* renamed from: c  reason: collision with root package name */
        private final Headers f41638c;

        /* renamed from: d  reason: collision with root package name */
        private final dp.f<T, RequestBody> f41639d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public i(Method method, int i10, Headers headers, dp.f<T, RequestBody> fVar) {
            this.f41636a = method;
            this.f41637b = i10;
            this.f41638c = headers;
            this.f41639d = fVar;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            if (t10 == null) {
                return;
            }
            try {
                vVar.d(this.f41638c, this.f41639d.convert(t10));
            } catch (IOException e10) {
                Method method = this.f41636a;
                int i10 = this.f41637b;
                throw c0.o(method, i10, "Unable to convert " + t10 + " to RequestBody", e10);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class j<T> extends o<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41640a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41641b;

        /* renamed from: c  reason: collision with root package name */
        private final dp.f<T, RequestBody> f41642c;

        /* renamed from: d  reason: collision with root package name */
        private final String f41643d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public j(Method method, int i10, dp.f<T, RequestBody> fVar, String str) {
            this.f41640a = method;
            this.f41641b = i10;
            this.f41642c = fVar;
            this.f41643d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            vVar.d(Headers.of("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f41643d), this.f41642c.convert(value));
                        } else {
                            Method method = this.f41640a;
                            int i10 = this.f41641b;
                            throw c0.o(method, i10, "Part map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw c0.o(this.f41640a, this.f41641b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw c0.o(this.f41640a, this.f41641b, "Part map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class k<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41644a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41645b;

        /* renamed from: c  reason: collision with root package name */
        private final String f41646c;

        /* renamed from: d  reason: collision with root package name */
        private final dp.f<T, String> f41647d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f41648e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public k(Method method, int i10, String str, dp.f<T, String> fVar, boolean z10) {
            this.f41644a = method;
            this.f41645b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f41646c = str;
            this.f41647d = fVar;
            this.f41648e = z10;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            if (t10 != null) {
                vVar.f(this.f41646c, this.f41647d.convert(t10), this.f41648e);
                return;
            }
            Method method = this.f41644a;
            int i10 = this.f41645b;
            throw c0.o(method, i10, "Path parameter \"" + this.f41646c + "\" value must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class l<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f41649a;

        /* renamed from: b  reason: collision with root package name */
        private final dp.f<T, String> f41650b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f41651c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public l(String str, dp.f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f41649a = str;
            this.f41650b = fVar;
            this.f41651c = z10;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            String convert;
            if (t10 == null || (convert = this.f41650b.convert(t10)) == null) {
                return;
            }
            vVar.g(this.f41649a, convert, this.f41651c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class m<T> extends o<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41652a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41653b;

        /* renamed from: c  reason: collision with root package name */
        private final dp.f<T, String> f41654c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f41655d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public m(Method method, int i10, dp.f<T, String> fVar, boolean z10) {
            this.f41652a = method;
            this.f41653b = i10;
            this.f41654c = fVar;
            this.f41655d = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f41654c.convert(value);
                            if (convert != null) {
                                vVar.g(key, convert, this.f41655d);
                            } else {
                                Method method = this.f41652a;
                                int i10 = this.f41653b;
                                throw c0.o(method, i10, "Query map value '" + value + "' converted to null by " + this.f41654c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f41652a;
                            int i11 = this.f41653b;
                            throw c0.o(method2, i11, "Query map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw c0.o(this.f41652a, this.f41653b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw c0.o(this.f41652a, this.f41653b, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class n<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        private final dp.f<T, String> f41656a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f41657b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public n(dp.f<T, String> fVar, boolean z10) {
            this.f41656a = fVar;
            this.f41657b = z10;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            if (t10 == null) {
                return;
            }
            vVar.g(this.f41656a.convert(t10), null, this.f41657b);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: dp.o$o  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0508o extends o<MultipartBody.Part> {

        /* renamed from: a  reason: collision with root package name */
        static final C0508o f41658a = new C0508o();

        private C0508o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dp.o
        /* renamed from: d */
        public void a(v vVar, MultipartBody.Part part) {
            if (part != null) {
                vVar.e(part);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class p extends o<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f41659a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41660b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public p(Method method, int i10) {
            this.f41659a = method;
            this.f41660b = i10;
        }

        @Override // dp.o
        void a(v vVar, Object obj) {
            if (obj != null) {
                vVar.m(obj);
                return;
            }
            throw c0.o(this.f41659a, this.f41660b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes5.dex */
    static final class q<T> extends o<T> {

        /* renamed from: a  reason: collision with root package name */
        final Class<T> f41661a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public q(Class<T> cls) {
            this.f41661a = cls;
        }

        @Override // dp.o
        void a(v vVar, T t10) {
            vVar.h(this.f41661a, t10);
        }
    }

    o() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(v vVar, T t10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final o<Object> b() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final o<Iterable<T>> c() {
        return new a();
    }
}
