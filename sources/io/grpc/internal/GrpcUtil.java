package io.grpc.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ironsource.cc;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.c;
import io.grpc.f0;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d2;
import io.grpc.internal.y1;
import io.grpc.j;
import io.grpc.k0;
import io.grpc.p0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public final class GrpcUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f45339a = Logger.getLogger(GrpcUtil.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f45340b = Charset.forName("US-ASCII");

    /* renamed from: c  reason: collision with root package name */
    public static final p0.g<Long> f45341c = p0.g.e("grpc-timeout", new h());

    /* renamed from: d  reason: collision with root package name */
    public static final p0.g<String> f45342d;

    /* renamed from: e  reason: collision with root package name */
    public static final p0.g<byte[]> f45343e;

    /* renamed from: f  reason: collision with root package name */
    public static final p0.g<String> f45344f;

    /* renamed from: g  reason: collision with root package name */
    public static final p0.g<byte[]> f45345g;

    /* renamed from: h  reason: collision with root package name */
    static final p0.g<String> f45346h;

    /* renamed from: i  reason: collision with root package name */
    public static final p0.g<String> f45347i;

    /* renamed from: j  reason: collision with root package name */
    public static final p0.g<String> f45348j;

    /* renamed from: k  reason: collision with root package name */
    public static final p0.g<String> f45349k;

    /* renamed from: l  reason: collision with root package name */
    public static final com.google.common.base.r f45350l;

    /* renamed from: m  reason: collision with root package name */
    public static final long f45351m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f45352n;

    /* renamed from: o  reason: collision with root package name */
    public static final long f45353o;

    /* renamed from: p  reason: collision with root package name */
    public static final io.grpc.v0 f45354p;

    /* renamed from: q  reason: collision with root package name */
    public static final io.grpc.v0 f45355q;

    /* renamed from: r  reason: collision with root package name */
    public static final c.a<Boolean> f45356r;

    /* renamed from: s  reason: collision with root package name */
    private static final io.grpc.j f45357s;

    /* renamed from: t  reason: collision with root package name */
    public static final y1.d<Executor> f45358t;

    /* renamed from: u  reason: collision with root package name */
    public static final y1.d<ScheduledExecutorService> f45359u;

    /* renamed from: v  reason: collision with root package name */
    public static final com.google.common.base.u<com.google.common.base.s> f45360v;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum NO_ERROR uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes5.dex */
    public static final class Http2Error {
        private static final /* synthetic */ Http2Error[] $VALUES;
        public static final Http2Error CANCEL;
        public static final Http2Error COMPRESSION_ERROR;
        public static final Http2Error CONNECT_ERROR;
        public static final Http2Error ENHANCE_YOUR_CALM;
        public static final Http2Error FLOW_CONTROL_ERROR;
        public static final Http2Error FRAME_SIZE_ERROR;
        public static final Http2Error HTTP_1_1_REQUIRED;
        public static final Http2Error INADEQUATE_SECURITY;
        public static final Http2Error INTERNAL_ERROR;
        public static final Http2Error NO_ERROR;
        public static final Http2Error PROTOCOL_ERROR;
        public static final Http2Error REFUSED_STREAM;
        public static final Http2Error SETTINGS_TIMEOUT;
        public static final Http2Error STREAM_CLOSED;
        private static final Http2Error[] codeMap;
        private final int code;
        private final Status status;

        static {
            Status status = Status.f45254u;
            Http2Error http2Error = new Http2Error("NO_ERROR", 0, 0, status);
            NO_ERROR = http2Error;
            Status status2 = Status.f45253t;
            Http2Error http2Error2 = new Http2Error("PROTOCOL_ERROR", 1, 1, status2);
            PROTOCOL_ERROR = http2Error2;
            Http2Error http2Error3 = new Http2Error("INTERNAL_ERROR", 2, 2, status2);
            INTERNAL_ERROR = http2Error3;
            Http2Error http2Error4 = new Http2Error("FLOW_CONTROL_ERROR", 3, 3, status2);
            FLOW_CONTROL_ERROR = http2Error4;
            Http2Error http2Error5 = new Http2Error("SETTINGS_TIMEOUT", 4, 4, status2);
            SETTINGS_TIMEOUT = http2Error5;
            Http2Error http2Error6 = new Http2Error("STREAM_CLOSED", 5, 5, status2);
            STREAM_CLOSED = http2Error6;
            Http2Error http2Error7 = new Http2Error("FRAME_SIZE_ERROR", 6, 6, status2);
            FRAME_SIZE_ERROR = http2Error7;
            Http2Error http2Error8 = new Http2Error("REFUSED_STREAM", 7, 7, status);
            REFUSED_STREAM = http2Error8;
            Http2Error http2Error9 = new Http2Error("CANCEL", 8, 8, Status.f45240g);
            CANCEL = http2Error9;
            Http2Error http2Error10 = new Http2Error("COMPRESSION_ERROR", 9, 9, status2);
            COMPRESSION_ERROR = http2Error10;
            Http2Error http2Error11 = new Http2Error("CONNECT_ERROR", 10, 10, status2);
            CONNECT_ERROR = http2Error11;
            Http2Error http2Error12 = new Http2Error("ENHANCE_YOUR_CALM", 11, 11, Status.f45248o.q("Bandwidth exhausted"));
            ENHANCE_YOUR_CALM = http2Error12;
            Http2Error http2Error13 = new Http2Error("INADEQUATE_SECURITY", 12, 12, Status.f45246m.q("Permission denied as protocol is not secure enough to call"));
            INADEQUATE_SECURITY = http2Error13;
            Http2Error http2Error14 = new Http2Error("HTTP_1_1_REQUIRED", 13, 13, Status.f45241h);
            HTTP_1_1_REQUIRED = http2Error14;
            $VALUES = new Http2Error[]{http2Error, http2Error2, http2Error3, http2Error4, http2Error5, http2Error6, http2Error7, http2Error8, http2Error9, http2Error10, http2Error11, http2Error12, http2Error13, http2Error14};
            codeMap = buildHttp2CodeMap();
        }

        private Http2Error(String str, int i10, int i11, Status status) {
            this.code = i11;
            String str2 = "HTTP/2 error code: " + name();
            if (status.n() != null) {
                str2 = str2 + " (" + status.n() + ")";
            }
            this.status = status.q(str2);
        }

        private static Http2Error[] buildHttp2CodeMap() {
            Http2Error[] values = values();
            Http2Error[] http2ErrorArr = new Http2Error[((int) values[values.length - 1].code()) + 1];
            for (Http2Error http2Error : values) {
                http2ErrorArr[(int) http2Error.code()] = http2Error;
            }
            return http2ErrorArr;
        }

        public static Http2Error forCode(long j10) {
            Http2Error[] http2ErrorArr = codeMap;
            if (j10 < http2ErrorArr.length && j10 >= 0) {
                return http2ErrorArr[(int) j10];
            }
            return null;
        }

        public static Status statusForCode(long j10) {
            Http2Error forCode = forCode(j10);
            if (forCode == null) {
                Status h10 = Status.h(INTERNAL_ERROR.status().m().value());
                return h10.q("Unrecognized HTTP/2 error code: " + j10);
            }
            return forCode.status();
        }

        public static Http2Error valueOf(String str) {
            return (Http2Error) Enum.valueOf(Http2Error.class, str);
        }

        public static Http2Error[] values() {
            return (Http2Error[]) $VALUES.clone();
        }

        public long code() {
            return this.code;
        }

        public Status status() {
            return this.status;
        }
    }

    /* loaded from: classes5.dex */
    class a implements io.grpc.v0 {
        a() {
        }

        @Override // io.grpc.v0
        public io.grpc.u0 a(SocketAddress socketAddress) {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    class b extends io.grpc.j {
        b() {
        }
    }

    /* loaded from: classes5.dex */
    class c implements y1.d<Executor> {
        c() {
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: a */
        public void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: c */
        public Executor create() {
            return Executors.newCachedThreadPool(GrpcUtil.i("grpc-default-executor-%d", true));
        }

        public String toString() {
            return "grpc-default-executor";
        }
    }

    /* loaded from: classes5.dex */
    class d implements y1.d<ScheduledExecutorService> {
        d() {
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: a */
        public void b(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: c */
        public ScheduledExecutorService create() {
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, GrpcUtil.i("grpc-timer-%d", true));
            try {
                newScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(newScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
            return Executors.unconfigurableScheduledExecutorService(newScheduledThreadPool);
        }
    }

    /* loaded from: classes5.dex */
    class e implements com.google.common.base.u<com.google.common.base.s> {
        e() {
        }

        @Override // com.google.common.base.u
        /* renamed from: a */
        public com.google.common.base.s get() {
            return com.google.common.base.s.c();
        }
    }

    /* loaded from: classes5.dex */
    class f implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.a f45361a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f45362b;

        f(j.a aVar, r rVar) {
            this.f45361a = aVar;
            this.f45362b = rVar;
        }

        @Override // io.grpc.i0
        public io.grpc.d0 c() {
            return this.f45362b.c();
        }

        @Override // io.grpc.internal.r
        public q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
            boolean z10;
            io.grpc.j a10 = this.f45361a.a(j.b.a().b(cVar).a(), p0Var);
            if (jVarArr[jVarArr.length - 1] == GrpcUtil.f45357s) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "lb tracer already assigned");
            jVarArr[jVarArr.length - 1] = a10;
            return this.f45362b.e(methodDescriptor, p0Var, cVar, jVarArr);
        }
    }

    /* loaded from: classes5.dex */
    static class h implements p0.d<Long> {
        h() {
        }

        @Override // io.grpc.p0.d
        /* renamed from: c */
        public Long b(String str) {
            boolean z10;
            boolean z11;
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.e(z10, "empty timeout");
            if (str.length() <= 9) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.o.e(z11, "bad timeout format");
            long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
            char charAt = str.charAt(str.length() - 1);
            if (charAt != 'H') {
                if (charAt != 'M') {
                    if (charAt != 'S') {
                        if (charAt != 'u') {
                            if (charAt != 'm') {
                                if (charAt == 'n') {
                                    return Long.valueOf(parseLong);
                                }
                                throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(charAt)));
                            }
                            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(parseLong));
                        }
                        return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(parseLong));
                    }
                    return Long.valueOf(TimeUnit.SECONDS.toNanos(parseLong));
                }
                return Long.valueOf(TimeUnit.MINUTES.toNanos(parseLong));
            }
            return Long.valueOf(TimeUnit.HOURS.toNanos(parseLong));
        }

        @Override // io.grpc.p0.d
        /* renamed from: d */
        public String a(Long l10) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l10.longValue() >= 0) {
                if (l10.longValue() < 100000000) {
                    return l10 + cc.f23844q;
                } else if (l10.longValue() < 100000000000L) {
                    return timeUnit.toMicros(l10.longValue()) + "u";
                } else if (l10.longValue() < 100000000000000L) {
                    return timeUnit.toMillis(l10.longValue()) + "m";
                } else if (l10.longValue() < 100000000000000000L) {
                    return timeUnit.toSeconds(l10.longValue()) + "S";
                } else if (l10.longValue() < 6000000000000000000L) {
                    return timeUnit.toMinutes(l10.longValue()) + "M";
                } else {
                    return timeUnit.toHours(l10.longValue()) + "H";
                }
            }
            throw new IllegalArgumentException("Timeout too small");
        }
    }

    static {
        p0.d<String> dVar = io.grpc.p0.f46499e;
        f45342d = p0.g.e("grpc-encoding", dVar);
        f45343e = io.grpc.f0.b("grpc-accept-encoding", new g(null));
        f45344f = p0.g.e("content-encoding", dVar);
        f45345g = io.grpc.f0.b("accept-encoding", new g(null));
        f45346h = p0.g.e("content-length", dVar);
        f45347i = p0.g.e("content-type", dVar);
        f45348j = p0.g.e("te", dVar);
        f45349k = p0.g.e("user-agent", dVar);
        f45350l = com.google.common.base.r.e(',').i();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f45351m = timeUnit.toNanos(20L);
        f45352n = TimeUnit.HOURS.toNanos(2L);
        f45353o = timeUnit.toNanos(20L);
        f45354p = new n1();
        f45355q = new a();
        f45356r = c.a.b("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        f45357s = new b();
        f45358t = new c();
        f45359u = new d();
        f45360v = new e();
    }

    private GrpcUtil() {
    }

    public static URI b(String str) {
        com.google.common.base.o.o(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e10) {
            throw new IllegalArgumentException("Invalid authority: " + str, e10);
        }
    }

    public static String c(String str) {
        boolean z10;
        URI b10 = b(str);
        boolean z11 = true;
        if (b10.getHost() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.j(z10, "No host in authority '%s'", str);
        if (b10.getUserInfo() != null) {
            z11 = false;
        }
        com.google.common.base.o.j(z11, "Userinfo must not be present on authority: '%s'", str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(d2.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next != null) {
                e(next);
            } else {
                return;
            }
        }
    }

    public static void e(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e10) {
            f45339a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e10);
        }
    }

    public static io.grpc.j[] f(io.grpc.c cVar, io.grpc.p0 p0Var, int i10, boolean z10) {
        List<j.a> i11 = cVar.i();
        int size = i11.size() + 1;
        io.grpc.j[] jVarArr = new io.grpc.j[size];
        j.b a10 = j.b.a().b(cVar).d(i10).c(z10).a();
        for (int i12 = 0; i12 < i11.size(); i12++) {
            jVarArr[i12] = i11.get(i12).a(a10, p0Var);
        }
        jVarArr[size - 1] = f45357s;
        return jVarArr;
    }

    public static String g(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(' ');
        }
        sb2.append("grpc-java-");
        sb2.append(str);
        sb2.append('/');
        sb2.append("1.48.1");
        return sb2.toString();
    }

    public static String h(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static ThreadFactory i(String str, boolean z10) {
        return new com.google.common.util.concurrent.h().e(z10).f(str).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r j(k0.e eVar, boolean z10) {
        r rVar;
        k0.h c10 = eVar.c();
        if (c10 != null) {
            rVar = ((g2) c10.d()).a();
        } else {
            rVar = null;
        }
        if (rVar != null) {
            j.a b10 = eVar.b();
            if (b10 == null) {
                return rVar;
            }
            return new f(b10, rVar);
        }
        if (!eVar.a().o()) {
            if (eVar.d()) {
                return new e0(eVar.a(), ClientStreamListener.RpcProgress.DROPPED);
            }
            if (!z10) {
                return new e0(eVar.a(), ClientStreamListener.RpcProgress.PROCESSED);
            }
        }
        return null;
    }

    private static Status.Code k(int i10) {
        if (i10 >= 100 && i10 < 200) {
            return Status.Code.INTERNAL;
        }
        if (i10 != 400) {
            if (i10 != 401) {
                if (i10 != 403) {
                    if (i10 != 404) {
                        if (i10 != 429) {
                            if (i10 != 431) {
                                switch (i10) {
                                    case 502:
                                    case 503:
                                    case PglCryptUtils.BASE64_FAILED /* 504 */:
                                        break;
                                    default:
                                        return Status.Code.UNKNOWN;
                                }
                            }
                        }
                        return Status.Code.UNAVAILABLE;
                    }
                    return Status.Code.UNIMPLEMENTED;
                }
                return Status.Code.PERMISSION_DENIED;
            }
            return Status.Code.UNAUTHENTICATED;
        }
        return Status.Code.INTERNAL;
    }

    public static Status l(int i10) {
        Status status = k(i10).toStatus();
        return status.q("HTTP status code " + i10);
    }

    public static boolean m(String str) {
        if (str == null || 16 > str.length()) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.startsWith("application/grpc")) {
            return false;
        }
        if (lowerCase.length() == 16) {
            return true;
        }
        char charAt = lowerCase.charAt(16);
        if (charAt != '+' && charAt != ';') {
            return false;
        }
        return true;
    }

    public static boolean n(io.grpc.c cVar) {
        return !Boolean.TRUE.equals(cVar.h(f45356r));
    }

    /* loaded from: classes5.dex */
    private static final class g implements f0.a<byte[]> {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // io.grpc.p0.j
        /* renamed from: c */
        public byte[] b(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.p0.j
        /* renamed from: d */
        public byte[] a(byte[] bArr) {
            return bArr;
        }
    }
}
