package dp;

import com.google.api.client.http.HttpMethods;
import dp.o;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequestFactory.java */
/* loaded from: classes5.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final Method f41681a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpUrl f41682b;

    /* renamed from: c  reason: collision with root package name */
    final String f41683c;

    /* renamed from: d  reason: collision with root package name */
    private final String f41684d;

    /* renamed from: e  reason: collision with root package name */
    private final Headers f41685e;

    /* renamed from: f  reason: collision with root package name */
    private final MediaType f41686f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f41687g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f41688h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f41689i;

    /* renamed from: j  reason: collision with root package name */
    private final o<?>[] f41690j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f41691k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFactory.java */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: x  reason: collision with root package name */
        private static final Pattern f41692x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y  reason: collision with root package name */
        private static final Pattern f41693y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a  reason: collision with root package name */
        final y f41694a;

        /* renamed from: b  reason: collision with root package name */
        final Method f41695b;

        /* renamed from: c  reason: collision with root package name */
        final Annotation[] f41696c;

        /* renamed from: d  reason: collision with root package name */
        final Annotation[][] f41697d;

        /* renamed from: e  reason: collision with root package name */
        final Type[] f41698e;

        /* renamed from: f  reason: collision with root package name */
        boolean f41699f;

        /* renamed from: g  reason: collision with root package name */
        boolean f41700g;

        /* renamed from: h  reason: collision with root package name */
        boolean f41701h;

        /* renamed from: i  reason: collision with root package name */
        boolean f41702i;

        /* renamed from: j  reason: collision with root package name */
        boolean f41703j;

        /* renamed from: k  reason: collision with root package name */
        boolean f41704k;

        /* renamed from: l  reason: collision with root package name */
        boolean f41705l;

        /* renamed from: m  reason: collision with root package name */
        boolean f41706m;

        /* renamed from: n  reason: collision with root package name */
        String f41707n;

        /* renamed from: o  reason: collision with root package name */
        boolean f41708o;

        /* renamed from: p  reason: collision with root package name */
        boolean f41709p;

        /* renamed from: q  reason: collision with root package name */
        boolean f41710q;

        /* renamed from: r  reason: collision with root package name */
        String f41711r;

        /* renamed from: s  reason: collision with root package name */
        Headers f41712s;

        /* renamed from: t  reason: collision with root package name */
        MediaType f41713t;

        /* renamed from: u  reason: collision with root package name */
        Set<String> f41714u;

        /* renamed from: v  reason: collision with root package name */
        o<?>[] f41715v;

        /* renamed from: w  reason: collision with root package name */
        boolean f41716w;

        a(y yVar, Method method) {
            this.f41694a = yVar;
            this.f41695b = method;
            this.f41696c = method.getAnnotations();
            this.f41698e = method.getGenericParameterTypes();
            this.f41697d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            return cls;
        }

        private Headers c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf != -1 && indexOf != 0 && indexOf != str.length() - 1) {
                    String substring = str.substring(0, indexOf);
                    String trim = str.substring(indexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(substring)) {
                        try {
                            this.f41713t = MediaType.get(trim);
                        } catch (IllegalArgumentException e10) {
                            throw c0.n(this.f41695b, e10, "Malformed content type: %s", trim);
                        }
                    } else {
                        builder.add(substring, trim);
                    }
                } else {
                    throw c0.m(this.f41695b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
            }
            return builder.build();
        }

        private void d(String str, String str2, boolean z10) {
            String str3 = this.f41707n;
            if (str3 == null) {
                this.f41707n = str;
                this.f41708o = z10;
                if (str2.isEmpty()) {
                    return;
                }
                int indexOf = str2.indexOf(63);
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (f41692x.matcher(substring).find()) {
                        throw c0.m(this.f41695b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f41711r = str2;
                this.f41714u = h(str2);
                return;
            }
            throw c0.m(this.f41695b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof fp.b) {
                d(HttpMethods.DELETE, ((fp.b) annotation).value(), false);
            } else if (annotation instanceof fp.f) {
                d("GET", ((fp.f) annotation).value(), false);
            } else if (annotation instanceof fp.g) {
                d(HttpMethods.HEAD, ((fp.g) annotation).value(), false);
            } else if (annotation instanceof fp.n) {
                d(HttpMethods.PATCH, ((fp.n) annotation).value(), true);
            } else if (annotation instanceof fp.o) {
                d("POST", ((fp.o) annotation).value(), true);
            } else if (annotation instanceof fp.p) {
                d(HttpMethods.PUT, ((fp.p) annotation).value(), true);
            } else if (annotation instanceof fp.m) {
                d(HttpMethods.OPTIONS, ((fp.m) annotation).value(), false);
            } else if (annotation instanceof fp.h) {
                fp.h hVar = (fp.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
            } else if (annotation instanceof fp.k) {
                String[] value = ((fp.k) annotation).value();
                if (value.length != 0) {
                    this.f41712s = c(value);
                    return;
                }
                throw c0.m(this.f41695b, "@Headers annotation is empty.", new Object[0]);
            } else if (annotation instanceof fp.l) {
                if (!this.f41709p) {
                    this.f41710q = true;
                    return;
                }
                throw c0.m(this.f41695b, "Only one encoding annotation is allowed.", new Object[0]);
            } else if (annotation instanceof fp.e) {
                if (!this.f41710q) {
                    this.f41709p = true;
                    return;
                }
                throw c0.m(this.f41695b, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        private o<?> f(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            o<?> oVar;
            if (annotationArr != null) {
                oVar = null;
                for (Annotation annotation : annotationArr) {
                    o<?> g10 = g(i10, type, annotationArr, annotation);
                    if (g10 != null) {
                        if (oVar == null) {
                            oVar = g10;
                        } else {
                            throw c0.o(this.f41695b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            } else {
                oVar = null;
            }
            if (oVar == null) {
                if (z10) {
                    try {
                        if (c0.h(type) == bk.e.class) {
                            this.f41716w = true;
                            return null;
                        }
                    } catch (NoClassDefFoundError unused) {
                    }
                }
                throw c0.o(this.f41695b, i10, "No Retrofit annotation found.", new Object[0]);
            }
            return oVar;
        }

        private o<?> g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof fp.y) {
                j(i10, type);
                if (!this.f41706m) {
                    if (!this.f41702i) {
                        if (!this.f41703j) {
                            if (!this.f41704k) {
                                if (!this.f41705l) {
                                    if (this.f41711r == null) {
                                        this.f41706m = true;
                                        if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                            throw c0.o(this.f41695b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                        }
                                        return new o.p(this.f41695b, i10);
                                    }
                                    throw c0.o(this.f41695b, i10, "@Url cannot be used with @%s URL", this.f41707n);
                                }
                                throw c0.o(this.f41695b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            throw c0.o(this.f41695b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                        }
                        throw c0.o(this.f41695b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "Multiple @Url method annotations found.", new Object[0]);
            } else if (annotation instanceof fp.s) {
                j(i10, type);
                if (!this.f41703j) {
                    if (!this.f41704k) {
                        if (!this.f41705l) {
                            if (!this.f41706m) {
                                if (this.f41711r != null) {
                                    this.f41702i = true;
                                    fp.s sVar = (fp.s) annotation;
                                    String value = sVar.value();
                                    i(i10, value);
                                    return new o.k(this.f41695b, i10, value, this.f41694a.j(type, annotationArr), sVar.encoded());
                                }
                                throw c0.o(this.f41695b, i10, "@Path can only be used with relative url on @%s", this.f41707n);
                            }
                            throw c0.o(this.f41695b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                        }
                        throw c0.o(this.f41695b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
            } else if (annotation instanceof fp.t) {
                j(i10, type);
                fp.t tVar = (fp.t) annotation;
                String value2 = tVar.value();
                boolean encoded = tVar.encoded();
                Class<?> h10 = c0.h(type);
                this.f41703j = true;
                if (Iterable.class.isAssignableFrom(h10)) {
                    if (type instanceof ParameterizedType) {
                        return new o.l(value2, this.f41694a.j(c0.g(0, (ParameterizedType) type), annotationArr), encoded).c();
                    }
                    throw c0.o(this.f41695b, i10, h10.getSimpleName() + " must include generic type (e.g., " + h10.getSimpleName() + "<String>)", new Object[0]);
                } else if (h10.isArray()) {
                    return new o.l(value2, this.f41694a.j(a(h10.getComponentType()), annotationArr), encoded).b();
                } else {
                    return new o.l(value2, this.f41694a.j(type, annotationArr), encoded);
                }
            } else if (annotation instanceof fp.v) {
                j(i10, type);
                boolean encoded2 = ((fp.v) annotation).encoded();
                Class<?> h11 = c0.h(type);
                this.f41704k = true;
                if (Iterable.class.isAssignableFrom(h11)) {
                    if (type instanceof ParameterizedType) {
                        return new o.n(this.f41694a.j(c0.g(0, (ParameterizedType) type), annotationArr), encoded2).c();
                    }
                    throw c0.o(this.f41695b, i10, h11.getSimpleName() + " must include generic type (e.g., " + h11.getSimpleName() + "<String>)", new Object[0]);
                } else if (h11.isArray()) {
                    return new o.n(this.f41694a.j(a(h11.getComponentType()), annotationArr), encoded2).b();
                } else {
                    return new o.n(this.f41694a.j(type, annotationArr), encoded2);
                }
            } else if (annotation instanceof fp.u) {
                j(i10, type);
                Class<?> h12 = c0.h(type);
                this.f41705l = true;
                if (Map.class.isAssignableFrom(h12)) {
                    Type i11 = c0.i(type, h12, Map.class);
                    if (i11 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) i11;
                        Type g10 = c0.g(0, parameterizedType);
                        if (String.class == g10) {
                            return new o.m(this.f41695b, i10, this.f41694a.j(c0.g(1, parameterizedType), annotationArr), ((fp.u) annotation).encoded());
                        }
                        throw c0.o(this.f41695b, i10, "@QueryMap keys must be of type String: " + g10, new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof fp.i) {
                j(i10, type);
                String value3 = ((fp.i) annotation).value();
                Class<?> h13 = c0.h(type);
                if (Iterable.class.isAssignableFrom(h13)) {
                    if (type instanceof ParameterizedType) {
                        return new o.f(value3, this.f41694a.j(c0.g(0, (ParameterizedType) type), annotationArr)).c();
                    }
                    throw c0.o(this.f41695b, i10, h13.getSimpleName() + " must include generic type (e.g., " + h13.getSimpleName() + "<String>)", new Object[0]);
                } else if (h13.isArray()) {
                    return new o.f(value3, this.f41694a.j(a(h13.getComponentType()), annotationArr)).b();
                } else {
                    return new o.f(value3, this.f41694a.j(type, annotationArr));
                }
            } else if (annotation instanceof fp.j) {
                if (type == Headers.class) {
                    return new o.h(this.f41695b, i10);
                }
                j(i10, type);
                Class<?> h14 = c0.h(type);
                if (Map.class.isAssignableFrom(h14)) {
                    Type i12 = c0.i(type, h14, Map.class);
                    if (i12 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) i12;
                        Type g11 = c0.g(0, parameterizedType2);
                        if (String.class == g11) {
                            return new o.g(this.f41695b, i10, this.f41694a.j(c0.g(1, parameterizedType2), annotationArr));
                        }
                        throw c0.o(this.f41695b, i10, "@HeaderMap keys must be of type String: " + g11, new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof fp.c) {
                j(i10, type);
                if (this.f41709p) {
                    fp.c cVar = (fp.c) annotation;
                    String value4 = cVar.value();
                    boolean encoded3 = cVar.encoded();
                    this.f41699f = true;
                    Class<?> h15 = c0.h(type);
                    if (Iterable.class.isAssignableFrom(h15)) {
                        if (type instanceof ParameterizedType) {
                            return new o.d(value4, this.f41694a.j(c0.g(0, (ParameterizedType) type), annotationArr), encoded3).c();
                        }
                        throw c0.o(this.f41695b, i10, h15.getSimpleName() + " must include generic type (e.g., " + h15.getSimpleName() + "<String>)", new Object[0]);
                    } else if (h15.isArray()) {
                        return new o.d(value4, this.f41694a.j(a(h15.getComponentType()), annotationArr), encoded3).b();
                    } else {
                        return new o.d(value4, this.f41694a.j(type, annotationArr), encoded3);
                    }
                }
                throw c0.o(this.f41695b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof fp.d) {
                j(i10, type);
                if (this.f41709p) {
                    Class<?> h16 = c0.h(type);
                    if (Map.class.isAssignableFrom(h16)) {
                        Type i13 = c0.i(type, h16, Map.class);
                        if (i13 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) i13;
                            Type g12 = c0.g(0, parameterizedType3);
                            if (String.class == g12) {
                                f j10 = this.f41694a.j(c0.g(1, parameterizedType3), annotationArr);
                                this.f41699f = true;
                                return new o.e(this.f41695b, i10, j10, ((fp.d) annotation).encoded());
                            }
                            throw c0.o(this.f41695b, i10, "@FieldMap keys must be of type String: " + g12, new Object[0]);
                        }
                        throw c0.o(this.f41695b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof fp.q) {
                j(i10, type);
                if (this.f41710q) {
                    fp.q qVar = (fp.q) annotation;
                    this.f41700g = true;
                    String value5 = qVar.value();
                    Class<?> h17 = c0.h(type);
                    if (value5.isEmpty()) {
                        if (Iterable.class.isAssignableFrom(h17)) {
                            if (type instanceof ParameterizedType) {
                                if (MultipartBody.Part.class.isAssignableFrom(c0.h(c0.g(0, (ParameterizedType) type)))) {
                                    return o.C0508o.f41658a.c();
                                }
                                throw c0.o(this.f41695b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            throw c0.o(this.f41695b, i10, h17.getSimpleName() + " must include generic type (e.g., " + h17.getSimpleName() + "<String>)", new Object[0]);
                        } else if (h17.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(h17.getComponentType())) {
                                return o.C0508o.f41658a.b();
                            }
                            throw c0.o(this.f41695b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        } else if (MultipartBody.Part.class.isAssignableFrom(h17)) {
                            return o.C0508o.f41658a;
                        } else {
                            throw c0.o(this.f41695b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                    }
                    Headers of2 = Headers.of("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
                    if (Iterable.class.isAssignableFrom(h17)) {
                        if (type instanceof ParameterizedType) {
                            Type g13 = c0.g(0, (ParameterizedType) type);
                            if (!MultipartBody.Part.class.isAssignableFrom(c0.h(g13))) {
                                return new o.i(this.f41695b, i10, of2, this.f41694a.h(g13, annotationArr, this.f41696c)).c();
                            }
                            throw c0.o(this.f41695b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        throw c0.o(this.f41695b, i10, h17.getSimpleName() + " must include generic type (e.g., " + h17.getSimpleName() + "<String>)", new Object[0]);
                    } else if (h17.isArray()) {
                        Class<?> a10 = a(h17.getComponentType());
                        if (!MultipartBody.Part.class.isAssignableFrom(a10)) {
                            return new o.i(this.f41695b, i10, of2, this.f41694a.h(a10, annotationArr, this.f41696c)).b();
                        }
                        throw c0.o(this.f41695b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    } else if (!MultipartBody.Part.class.isAssignableFrom(h17)) {
                        return new o.i(this.f41695b, i10, of2, this.f41694a.h(type, annotationArr, this.f41696c));
                    } else {
                        throw c0.o(this.f41695b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                }
                throw c0.o(this.f41695b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            } else if (annotation instanceof fp.r) {
                j(i10, type);
                if (this.f41710q) {
                    this.f41700g = true;
                    Class<?> h18 = c0.h(type);
                    if (Map.class.isAssignableFrom(h18)) {
                        Type i14 = c0.i(type, h18, Map.class);
                        if (i14 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) i14;
                            Type g14 = c0.g(0, parameterizedType4);
                            if (String.class == g14) {
                                Type g15 = c0.g(1, parameterizedType4);
                                if (!MultipartBody.Part.class.isAssignableFrom(c0.h(g15))) {
                                    return new o.j(this.f41695b, i10, this.f41694a.h(g15, annotationArr, this.f41696c), ((fp.r) annotation).encoding());
                                }
                                throw c0.o(this.f41695b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw c0.o(this.f41695b, i10, "@PartMap keys must be of type String: " + g14, new Object[0]);
                        }
                        throw c0.o(this.f41695b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw c0.o(this.f41695b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            } else if (annotation instanceof fp.a) {
                j(i10, type);
                if (!this.f41709p && !this.f41710q) {
                    if (!this.f41701h) {
                        try {
                            f h19 = this.f41694a.h(type, annotationArr, this.f41696c);
                            this.f41701h = true;
                            return new o.c(this.f41695b, i10, h19);
                        } catch (RuntimeException e10) {
                            throw c0.p(this.f41695b, e10, i10, "Unable to create @Body converter for %s", type);
                        }
                    }
                    throw c0.o(this.f41695b, i10, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw c0.o(this.f41695b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            } else if (annotation instanceof fp.x) {
                j(i10, type);
                Class<?> h20 = c0.h(type);
                for (int i15 = i10 - 1; i15 >= 0; i15--) {
                    o<?> oVar = this.f41715v[i15];
                    if ((oVar instanceof o.q) && ((o.q) oVar).f41661a.equals(h20)) {
                        throw c0.o(this.f41695b, i10, "@Tag type " + h20.getName() + " is duplicate of parameter #" + (i15 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new o.q(h20);
            } else {
                return null;
            }
        }

        static Set<String> h(String str) {
            Matcher matcher = f41692x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i10, String str) {
            if (f41693y.matcher(str).matches()) {
                if (this.f41714u.contains(str)) {
                    return;
                }
                throw c0.o(this.f41695b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f41711r, str);
            }
            throw c0.o(this.f41695b, i10, "@Path parameter name must match %s. Found: %s", f41692x.pattern(), str);
        }

        private void j(int i10, Type type) {
            if (!c0.j(type)) {
                return;
            }
            throw c0.o(this.f41695b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
        }

        w b() {
            for (Annotation annotation : this.f41696c) {
                e(annotation);
            }
            if (this.f41707n != null) {
                if (!this.f41708o) {
                    if (!this.f41710q) {
                        if (this.f41709p) {
                            throw c0.m(this.f41695b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    } else {
                        throw c0.m(this.f41695b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f41697d.length;
                this.f41715v = new o[length];
                int i10 = length - 1;
                int i11 = 0;
                while (true) {
                    boolean z10 = true;
                    if (i11 >= length) {
                        break;
                    }
                    o<?>[] oVarArr = this.f41715v;
                    Type type = this.f41698e[i11];
                    Annotation[] annotationArr = this.f41697d[i11];
                    if (i11 != i10) {
                        z10 = false;
                    }
                    oVarArr[i11] = f(i11, type, annotationArr, z10);
                    i11++;
                }
                if (this.f41711r == null && !this.f41706m) {
                    throw c0.m(this.f41695b, "Missing either @%s URL or @Url parameter.", this.f41707n);
                }
                boolean z11 = this.f41709p;
                if (!z11 && !this.f41710q && !this.f41708o && this.f41701h) {
                    throw c0.m(this.f41695b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z11 && !this.f41699f) {
                    throw c0.m(this.f41695b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.f41710q && !this.f41700g) {
                    throw c0.m(this.f41695b, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new w(this);
            }
            throw c0.m(this.f41695b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
    }

    w(a aVar) {
        this.f41681a = aVar.f41695b;
        this.f41682b = aVar.f41694a.f41722c;
        this.f41683c = aVar.f41707n;
        this.f41684d = aVar.f41711r;
        this.f41685e = aVar.f41712s;
        this.f41686f = aVar.f41713t;
        this.f41687g = aVar.f41708o;
        this.f41688h = aVar.f41709p;
        this.f41689i = aVar.f41710q;
        this.f41690j = aVar.f41715v;
        this.f41691k = aVar.f41716w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w b(y yVar, Method method) {
        return new a(yVar, method).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Request a(Object[] objArr) {
        o<?>[] oVarArr = this.f41690j;
        int length = objArr.length;
        if (length == oVarArr.length) {
            v vVar = new v(this.f41683c, this.f41682b, this.f41684d, this.f41685e, this.f41686f, this.f41687g, this.f41688h, this.f41689i);
            if (this.f41691k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(objArr[i10]);
                oVarArr[i10].a(vVar, objArr[i10]);
            }
            return vVar.k().tag(k.class, new k(this.f41681a, arrayList)).build();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + oVarArr.length + ")");
    }
}
