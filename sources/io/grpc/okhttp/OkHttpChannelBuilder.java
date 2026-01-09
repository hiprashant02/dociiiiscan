package io.grpc.okhttp;

import com.google.common.base.o;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import io.grpc.ChannelLogger;
import io.grpc.TlsChannelCredentials$Feature;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.b1;
import io.grpc.internal.f0;
import io.grpc.internal.h;
import io.grpc.internal.h2;
import io.grpc.internal.i1;
import io.grpc.internal.s;
import io.grpc.internal.u;
import io.grpc.internal.y1;
import io.grpc.internal.z1;
import io.grpc.o0;
import io.grpc.okhttp.internal.CipherSuite;
import io.grpc.okhttp.internal.Platform;
import io.grpc.okhttp.internal.TlsVersion;
import io.grpc.okhttp.internal.a;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.http2.Settings;
/* loaded from: classes5.dex */
public final class OkHttpChannelBuilder extends io.grpc.internal.b<OkHttpChannelBuilder> {

    /* renamed from: r  reason: collision with root package name */
    private static final Logger f46285r = Logger.getLogger(OkHttpChannelBuilder.class.getName());

    /* renamed from: s  reason: collision with root package name */
    static final io.grpc.okhttp.internal.a f46286s = new a.b(io.grpc.okhttp.internal.a.f46450f).f(CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256).i(TlsVersion.TLS_1_2).h(true).e();

    /* renamed from: t  reason: collision with root package name */
    private static final long f46287t = TimeUnit.DAYS.toNanos(1000);

    /* renamed from: u  reason: collision with root package name */
    private static final y1.d<Executor> f46288u;

    /* renamed from: v  reason: collision with root package name */
    private static final i1<Executor> f46289v;

    /* renamed from: w  reason: collision with root package name */
    private static final EnumSet<TlsChannelCredentials$Feature> f46290w;

    /* renamed from: b  reason: collision with root package name */
    private final b1 f46291b;

    /* renamed from: f  reason: collision with root package name */
    private SocketFactory f46295f;

    /* renamed from: g  reason: collision with root package name */
    private SSLSocketFactory f46296g;

    /* renamed from: i  reason: collision with root package name */
    private HostnameVerifier f46298i;

    /* renamed from: o  reason: collision with root package name */
    private boolean f46304o;

    /* renamed from: c  reason: collision with root package name */
    private h2.b f46292c = h2.a();

    /* renamed from: d  reason: collision with root package name */
    private i1<Executor> f46293d = f46289v;

    /* renamed from: e  reason: collision with root package name */
    private i1<ScheduledExecutorService> f46294e = z1.c(GrpcUtil.f45359u);

    /* renamed from: j  reason: collision with root package name */
    private io.grpc.okhttp.internal.a f46299j = f46286s;

    /* renamed from: k  reason: collision with root package name */
    private NegotiationType f46300k = NegotiationType.TLS;

    /* renamed from: l  reason: collision with root package name */
    private long f46301l = Long.MAX_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private long f46302m = GrpcUtil.f45351m;

    /* renamed from: n  reason: collision with root package name */
    private int f46303n = Settings.DEFAULT_INITIAL_WINDOW_SIZE;

    /* renamed from: p  reason: collision with root package name */
    private int f46305p = Integer.MAX_VALUE;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f46306q = false;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f46297h = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum NegotiationType {
        TLS,
        PLAINTEXT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements y1.d<Executor> {
        a() {
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: a */
        public void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.y1.d
        /* renamed from: c */
        public Executor create() {
            return Executors.newCachedThreadPool(GrpcUtil.i("grpc-okhttp-%d", true));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f46307a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f46308b;

        static {
            int[] iArr = new int[NegotiationType.values().length];
            f46308b = iArr;
            try {
                iArr[NegotiationType.PLAINTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46308b[NegotiationType.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[io.grpc.okhttp.NegotiationType.values().length];
            f46307a = iArr2;
            try {
                iArr2[io.grpc.okhttp.NegotiationType.TLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46307a[io.grpc.okhttp.NegotiationType.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes5.dex */
    private final class c implements b1.b {
        private c() {
        }

        @Override // io.grpc.internal.b1.b
        public int a() {
            return OkHttpChannelBuilder.this.h();
        }

        /* synthetic */ c(OkHttpChannelBuilder okHttpChannelBuilder, a aVar) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    private final class d implements b1.c {
        private d() {
        }

        @Override // io.grpc.internal.b1.c
        public s a() {
            return OkHttpChannelBuilder.this.f();
        }

        /* synthetic */ d(OkHttpChannelBuilder okHttpChannelBuilder, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static final class e implements s {

        /* renamed from: a  reason: collision with root package name */
        private final i1<Executor> f46311a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f46312b;

        /* renamed from: c  reason: collision with root package name */
        private final i1<ScheduledExecutorService> f46313c;

        /* renamed from: d  reason: collision with root package name */
        final ScheduledExecutorService f46314d;

        /* renamed from: e  reason: collision with root package name */
        final h2.b f46315e;

        /* renamed from: f  reason: collision with root package name */
        final SocketFactory f46316f;

        /* renamed from: g  reason: collision with root package name */
        final SSLSocketFactory f46317g;

        /* renamed from: h  reason: collision with root package name */
        final HostnameVerifier f46318h;

        /* renamed from: i  reason: collision with root package name */
        final io.grpc.okhttp.internal.a f46319i;

        /* renamed from: j  reason: collision with root package name */
        final int f46320j;

        /* renamed from: k  reason: collision with root package name */
        private final boolean f46321k;

        /* renamed from: l  reason: collision with root package name */
        private final long f46322l;

        /* renamed from: m  reason: collision with root package name */
        private final io.grpc.internal.h f46323m;

        /* renamed from: n  reason: collision with root package name */
        private final long f46324n;

        /* renamed from: o  reason: collision with root package name */
        final int f46325o;

        /* renamed from: p  reason: collision with root package name */
        private final boolean f46326p;

        /* renamed from: q  reason: collision with root package name */
        final int f46327q;

        /* renamed from: r  reason: collision with root package name */
        final boolean f46328r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f46329s;

        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.b f46330a;

            a(h.b bVar) {
                this.f46330a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f46330a.a();
            }
        }

        /* synthetic */ e(i1 i1Var, i1 i1Var2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, io.grpc.okhttp.internal.a aVar, int i10, boolean z10, long j10, long j11, int i11, boolean z11, int i12, h2.b bVar, boolean z12, a aVar2) {
            this(i1Var, i1Var2, socketFactory, sSLSocketFactory, hostnameVerifier, aVar, i10, z10, j10, j11, i11, z11, i12, bVar, z12);
        }

        @Override // io.grpc.internal.s
        public u M0(SocketAddress socketAddress, s.a aVar, ChannelLogger channelLogger) {
            if (!this.f46329s) {
                h.b d10 = this.f46323m.d();
                f fVar = new f(this, (InetSocketAddress) socketAddress, aVar.a(), aVar.d(), aVar.b(), aVar.c(), new a(d10));
                if (this.f46321k) {
                    fVar.S(true, d10.b(), this.f46324n, this.f46326p);
                }
                return fVar;
            }
            throw new IllegalStateException("The transport factory is closed.");
        }

        @Override // io.grpc.internal.s
        public ScheduledExecutorService b0() {
            return this.f46314d;
        }

        @Override // io.grpc.internal.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f46329s) {
                return;
            }
            this.f46329s = true;
            this.f46311a.b(this.f46312b);
            this.f46313c.b(this.f46314d);
        }

        private e(i1<Executor> i1Var, i1<ScheduledExecutorService> i1Var2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, io.grpc.okhttp.internal.a aVar, int i10, boolean z10, long j10, long j11, int i11, boolean z11, int i12, h2.b bVar, boolean z12) {
            this.f46311a = i1Var;
            this.f46312b = i1Var.a();
            this.f46313c = i1Var2;
            this.f46314d = i1Var2.a();
            this.f46316f = socketFactory;
            this.f46317g = sSLSocketFactory;
            this.f46318h = hostnameVerifier;
            this.f46319i = aVar;
            this.f46320j = i10;
            this.f46321k = z10;
            this.f46322l = j10;
            this.f46323m = new io.grpc.internal.h("keepalive time nanos", j10);
            this.f46324n = j11;
            this.f46325o = i11;
            this.f46326p = z11;
            this.f46327q = i12;
            this.f46328r = z12;
            this.f46315e = (h2.b) o.o(bVar, "transportTracerFactory");
        }
    }

    static {
        a aVar = new a();
        f46288u = aVar;
        f46289v = z1.c(aVar);
        f46290w = EnumSet.of(TlsChannelCredentials$Feature.MTLS, TlsChannelCredentials$Feature.CUSTOM_MANAGERS);
    }

    private OkHttpChannelBuilder(String str) {
        this.f46291b = new b1(str, new d(this, null), new c(this, null));
    }

    public static OkHttpChannelBuilder forTarget(String str) {
        return new OkHttpChannelBuilder(str);
    }

    @Override // io.grpc.internal.b
    protected o0<?> e() {
        return this.f46291b;
    }

    e f() {
        boolean z10;
        if (this.f46301l != Long.MAX_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new e(this.f46293d, this.f46294e, this.f46295f, g(), this.f46298i, this.f46299j, this.f45628a, z10, this.f46301l, this.f46302m, this.f46303n, this.f46304o, this.f46305p, this.f46292c, false, null);
    }

    SSLSocketFactory g() {
        int i10 = b.f46308b[this.f46300k.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                try {
                    if (this.f46296g == null) {
                        this.f46296g = SSLContext.getInstance(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME, Platform.e().g()).getSocketFactory();
                    }
                    return this.f46296g;
                } catch (GeneralSecurityException e10) {
                    throw new RuntimeException("TLS Provider failure", e10);
                }
            }
            throw new RuntimeException("Unknown negotiation type: " + this.f46300k);
        }
        return null;
    }

    int h() {
        int i10 = b.f46308b[this.f46300k.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return 443;
            }
            throw new AssertionError(this.f46300k + " not handled");
        }
        return 80;
    }

    @Override // io.grpc.o0
    /* renamed from: i */
    public OkHttpChannelBuilder c(long j10, TimeUnit timeUnit) {
        boolean z10;
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        o.e(z10, "keepalive time must be positive");
        long nanos = timeUnit.toNanos(j10);
        this.f46301l = nanos;
        long l10 = KeepAliveManager.l(nanos);
        this.f46301l = l10;
        if (l10 >= f46287t) {
            this.f46301l = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // io.grpc.o0
    /* renamed from: j */
    public OkHttpChannelBuilder d() {
        o.u(!this.f46297h, "Cannot change security when using ChannelCredentials");
        this.f46300k = NegotiationType.PLAINTEXT;
        return this;
    }

    public OkHttpChannelBuilder scheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this.f46294e = new f0((ScheduledExecutorService) o.o(scheduledExecutorService, "scheduledExecutorService"));
        return this;
    }

    public OkHttpChannelBuilder sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        o.u(!this.f46297h, "Cannot change security when using ChannelCredentials");
        this.f46296g = sSLSocketFactory;
        this.f46300k = NegotiationType.TLS;
        return this;
    }

    public OkHttpChannelBuilder transportExecutor(Executor executor) {
        if (executor == null) {
            this.f46293d = f46289v;
        } else {
            this.f46293d = new f0(executor);
        }
        return this;
    }
}
