package io.grpc;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class MethodDescriptor<ReqT, RespT> {

    /* renamed from: a  reason: collision with root package name */
    private final MethodType f45219a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45220b;

    /* renamed from: c  reason: collision with root package name */
    private final String f45221c;

    /* renamed from: d  reason: collision with root package name */
    private final c<ReqT> f45222d;

    /* renamed from: e  reason: collision with root package name */
    private final c<RespT> f45223e;

    /* renamed from: f  reason: collision with root package name */
    private final Object f45224f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f45225g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f45226h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f45227i;

    /* renamed from: j  reason: collision with root package name */
    private final AtomicReferenceArray<Object> f45228j;

    /* loaded from: classes5.dex */
    public enum MethodType {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean clientSendsOneMessage() {
            if (this != UNARY && this != SERVER_STREAMING) {
                return false;
            }
            return true;
        }

        public final boolean serverSendsOneMessage() {
            if (this != UNARY && this != CLIENT_STREAMING) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b<ReqT, RespT> {

        /* renamed from: a  reason: collision with root package name */
        private c<ReqT> f45229a;

        /* renamed from: b  reason: collision with root package name */
        private c<RespT> f45230b;

        /* renamed from: c  reason: collision with root package name */
        private MethodType f45231c;

        /* renamed from: d  reason: collision with root package name */
        private String f45232d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f45233e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f45234f;

        /* renamed from: g  reason: collision with root package name */
        private Object f45235g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f45236h;

        private b() {
        }

        public MethodDescriptor<ReqT, RespT> a() {
            return new MethodDescriptor<>(this.f45231c, this.f45232d, this.f45229a, this.f45230b, this.f45235g, this.f45233e, this.f45234f, this.f45236h);
        }

        public b<ReqT, RespT> b(String str) {
            this.f45232d = str;
            return this;
        }

        public b<ReqT, RespT> c(c<ReqT> cVar) {
            this.f45229a = cVar;
            return this;
        }

        public b<ReqT, RespT> d(c<RespT> cVar) {
            this.f45230b = cVar;
            return this;
        }

        public b<ReqT, RespT> e(boolean z10) {
            this.f45236h = z10;
            return this;
        }

        public b<ReqT, RespT> f(MethodType methodType) {
            this.f45231c = methodType;
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public interface c<T> {
        InputStream a(T t10);

        T b(InputStream inputStream);
    }

    public static String a(String str) {
        int lastIndexOf = ((String) com.google.common.base.o.o(str, "fullMethodName")).lastIndexOf(47);
        if (lastIndexOf == -1) {
            return null;
        }
        return str.substring(0, lastIndexOf);
    }

    public static String b(String str, String str2) {
        return ((String) com.google.common.base.o.o(str, "fullServiceName")) + "/" + ((String) com.google.common.base.o.o(str2, "methodName"));
    }

    public static <ReqT, RespT> b<ReqT, RespT> g() {
        return h(null, null);
    }

    public static <ReqT, RespT> b<ReqT, RespT> h(c<ReqT> cVar, c<RespT> cVar2) {
        return new b().c(cVar).d(cVar2);
    }

    public String c() {
        return this.f45220b;
    }

    public String d() {
        return this.f45221c;
    }

    public MethodType e() {
        return this.f45219a;
    }

    public boolean f() {
        return this.f45226h;
    }

    public RespT i(InputStream inputStream) {
        return this.f45223e.b(inputStream);
    }

    public InputStream j(ReqT reqt) {
        return this.f45222d.a(reqt);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("fullMethodName", this.f45220b).d("type", this.f45219a).e("idempotent", this.f45225g).e("safe", this.f45226h).e("sampledToLocalTracing", this.f45227i).d("requestMarshaller", this.f45222d).d("responseMarshaller", this.f45223e).d("schemaDescriptor", this.f45224f).m().toString();
    }

    private MethodDescriptor(MethodType methodType, String str, c<ReqT> cVar, c<RespT> cVar2, Object obj, boolean z10, boolean z11, boolean z12) {
        this.f45228j = new AtomicReferenceArray<>(2);
        this.f45219a = (MethodType) com.google.common.base.o.o(methodType, "type");
        this.f45220b = (String) com.google.common.base.o.o(str, "fullMethodName");
        this.f45221c = a(str);
        this.f45222d = (c) com.google.common.base.o.o(cVar, "requestMarshaller");
        this.f45223e = (c) com.google.common.base.o.o(cVar2, "responseMarshaller");
        this.f45224f = obj;
        this.f45225g = z10;
        this.f45226h = z11;
        this.f45227i = z12;
    }
}
