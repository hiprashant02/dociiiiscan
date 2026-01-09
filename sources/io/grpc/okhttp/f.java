package io.grpc.okhttp;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.o;
import com.google.common.base.s;
import com.microsoft.identity.common.java.AuthenticationConstants;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.a;
import io.grpc.d0;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.b2;
import io.grpc.internal.e1;
import io.grpc.internal.h2;
import io.grpc.internal.o0;
import io.grpc.internal.r;
import io.grpc.internal.r0;
import io.grpc.internal.s0;
import io.grpc.internal.u;
import io.grpc.internal.w1;
import io.grpc.okhttp.OkHttpChannelBuilder;
import io.grpc.okhttp.OkHttpFrameLogger;
import io.grpc.okhttp.b;
import io.grpc.okhttp.e;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.HeadersMode;
import io.grpc.p0;
import io.grpc.x;
import io.grpc.y;
import io.grpc.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import mj.a;
import nj.a;
import nj.b;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.ws.RealWebSocket;
import okio.e0;
import okio.q;
import zendesk.core.Constants;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OkHttpClientTransport.java */
/* loaded from: classes5.dex */
public class f implements u, b.a {
    private static final Map<ErrorCode, Status> U = P();
    private static final Logger V = Logger.getLogger(f.class.getName());
    private static final io.grpc.okhttp.e[] W = new io.grpc.okhttp.e[0];
    private final SocketFactory A;
    private SSLSocketFactory B;
    private HostnameVerifier C;
    private Socket D;
    private int E;
    private final Deque<io.grpc.okhttp.e> F;
    private final io.grpc.okhttp.internal.a G;
    private KeepAliveManager H;
    private boolean I;
    private long J;
    private long K;
    private boolean L;
    private final Runnable M;
    private final int N;
    private final boolean O;
    private final h2 P;
    private final s0<io.grpc.okhttp.e> Q;
    private z.b R;
    final y S;
    Runnable T;

    /* renamed from: a  reason: collision with root package name */
    private final InetSocketAddress f46373a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46374b;

    /* renamed from: c  reason: collision with root package name */
    private final String f46375c;

    /* renamed from: d  reason: collision with root package name */
    private final Random f46376d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.common.base.u<s> f46377e;

    /* renamed from: f  reason: collision with root package name */
    private final int f46378f;

    /* renamed from: g  reason: collision with root package name */
    private final mj.h f46379g;

    /* renamed from: h  reason: collision with root package name */
    private e1.a f46380h;

    /* renamed from: i  reason: collision with root package name */
    private io.grpc.okhttp.b f46381i;

    /* renamed from: j  reason: collision with root package name */
    private m f46382j;

    /* renamed from: k  reason: collision with root package name */
    private final Object f46383k;

    /* renamed from: l  reason: collision with root package name */
    private final d0 f46384l;

    /* renamed from: m  reason: collision with root package name */
    private int f46385m;

    /* renamed from: n  reason: collision with root package name */
    private final Map<Integer, io.grpc.okhttp.e> f46386n;

    /* renamed from: o  reason: collision with root package name */
    private final Executor f46387o;

    /* renamed from: p  reason: collision with root package name */
    private final w1 f46388p;

    /* renamed from: q  reason: collision with root package name */
    private final ScheduledExecutorService f46389q;

    /* renamed from: r  reason: collision with root package name */
    private final int f46390r;

    /* renamed from: s  reason: collision with root package name */
    private int f46391s;

    /* renamed from: t  reason: collision with root package name */
    private e f46392t;

    /* renamed from: u  reason: collision with root package name */
    private io.grpc.a f46393u;

    /* renamed from: v  reason: collision with root package name */
    private Status f46394v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f46395w;

    /* renamed from: x  reason: collision with root package name */
    private r0 f46396x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f46397y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f46398z;

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes5.dex */
    class a extends s0<io.grpc.okhttp.e> {
        a() {
        }

        @Override // io.grpc.internal.s0
        protected void b() {
            f.this.f46380h.c(true);
        }

        @Override // io.grpc.internal.s0
        protected void c() {
            f.this.f46380h.c(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes5.dex */
    public class b implements h2.c {
        b() {
        }
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes5.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = f.this.T;
            if (runnable != null) {
                runnable.run();
            }
            f.this.f46387o.execute(f.this.f46392t);
            synchronized (f.this.f46383k) {
                f.this.E = Integer.MAX_VALUE;
                f.this.l0();
            }
            f.this.getClass();
        }
    }

    public f(OkHttpChannelBuilder.e eVar, InetSocketAddress inetSocketAddress, String str, String str2, io.grpc.a aVar, y yVar, Runnable runnable) {
        this(eVar, inetSocketAddress, str, str2, aVar, GrpcUtil.f45360v, new mj.e(), yVar, runnable);
    }

    static /* synthetic */ int C(f fVar, int i10) {
        int i11 = fVar.f46391s + i10;
        fVar.f46391s = i11;
        return i11;
    }

    private static Map<ErrorCode, Status> P() {
        EnumMap enumMap = new EnumMap(ErrorCode.class);
        ErrorCode errorCode = ErrorCode.NO_ERROR;
        Status status = Status.f45253t;
        enumMap.put((EnumMap) errorCode, (ErrorCode) status.q("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) ErrorCode.PROTOCOL_ERROR, (ErrorCode) status.q("Protocol error"));
        enumMap.put((EnumMap) ErrorCode.INTERNAL_ERROR, (ErrorCode) status.q("Internal error"));
        enumMap.put((EnumMap) ErrorCode.FLOW_CONTROL_ERROR, (ErrorCode) status.q("Flow control error"));
        enumMap.put((EnumMap) ErrorCode.STREAM_CLOSED, (ErrorCode) status.q("Stream closed"));
        enumMap.put((EnumMap) ErrorCode.FRAME_TOO_LARGE, (ErrorCode) status.q("Frame too large"));
        enumMap.put((EnumMap) ErrorCode.REFUSED_STREAM, (ErrorCode) Status.f45254u.q("Refused stream"));
        enumMap.put((EnumMap) ErrorCode.CANCEL, (ErrorCode) Status.f45240g.q("Cancelled"));
        enumMap.put((EnumMap) ErrorCode.COMPRESSION_ERROR, (ErrorCode) status.q("Compression error"));
        enumMap.put((EnumMap) ErrorCode.CONNECT_ERROR, (ErrorCode) status.q("Connect error"));
        enumMap.put((EnumMap) ErrorCode.ENHANCE_YOUR_CALM, (ErrorCode) Status.f45248o.q("Enhance your calm"));
        enumMap.put((EnumMap) ErrorCode.INADEQUATE_SECURITY, (ErrorCode) Status.f45246m.q("Inadequate security"));
        return Collections.unmodifiableMap(enumMap);
    }

    private nj.b Q(InetSocketAddress inetSocketAddress, String str, String str2) {
        nj.a a10 = new a.b().k(AuthenticationConstants.HTTPS_PROTOCOL_STRING).h(inetSocketAddress.getHostName()).j(inetSocketAddress.getPort()).a();
        b.C0644b e10 = new b.C0644b().e(a10);
        b.C0644b d10 = e10.d("Host", a10.c() + ":" + a10.f()).d(Constants.USER_AGENT_HEADER_KEY, this.f46375c);
        if (str != null && str2 != null) {
            d10.d("Proxy-Authorization", io.grpc.okhttp.internal.b.a(str, str2));
        }
        return d10.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Socket R(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        Socket createSocket;
        try {
            if (inetSocketAddress2.getAddress() != null) {
                createSocket = this.A.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort());
            } else {
                createSocket = this.A.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            }
            createSocket.setTcpNoDelay(true);
            okio.d0 m10 = q.m(createSocket);
            okio.f c10 = q.c(q.i(createSocket));
            nj.b Q = Q(inetSocketAddress, str, str2);
            nj.a b10 = Q.b();
            c10.Q(String.format("CONNECT %s:%d HTTP/1.1", b10.c(), Integer.valueOf(b10.f()))).Q("\r\n");
            int b11 = Q.a().b();
            for (int i10 = 0; i10 < b11; i10++) {
                c10.Q(Q.a().a(i10)).Q(": ").Q(Q.a().c(i10)).Q("\r\n");
            }
            c10.Q("\r\n");
            c10.flush();
            io.grpc.okhttp.internal.g a10 = io.grpc.okhttp.internal.g.a(g0(m10));
            while (!g0(m10).equals("")) {
            }
            int i11 = a10.f46476b;
            if (i11 >= 200 && i11 < 300) {
                return createSocket;
            }
            okio.e eVar = new okio.e();
            try {
                createSocket.shutdownOutput();
                m10.read(eVar, RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
            } catch (IOException e10) {
                eVar.Q("Unable to read body: " + e10.toString());
            }
            try {
                createSocket.close();
            } catch (IOException unused) {
            }
            throw Status.f45254u.q(String.format("Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(a10.f46476b), a10.f46477c, eVar.Y0())).c();
        } catch (IOException e11) {
            throw Status.f45254u.q("Failed trying to connect with proxy").p(e11).c();
        }
    }

    private Throwable Y() {
        synchronized (this.f46383k) {
            Status status = this.f46394v;
            if (status != null) {
                return status.c();
            }
            return Status.f45254u.q("Connection closed").c();
        }
    }

    private void a0() {
        synchronized (this.f46383k) {
            this.P.g(new b());
        }
    }

    private void d0(io.grpc.okhttp.e eVar) {
        if (this.f46398z && this.F.isEmpty() && this.f46386n.isEmpty()) {
            this.f46398z = false;
            KeepAliveManager keepAliveManager = this.H;
            if (keepAliveManager != null) {
                keepAliveManager.o();
            }
        }
        if (eVar.x()) {
            this.Q.e(eVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(ErrorCode errorCode, String str) {
        k0(0, errorCode, p0(errorCode).e(str));
    }

    private static String g0(okio.d0 d0Var) {
        okio.e eVar = new okio.e();
        while (d0Var.read(eVar, 1L) != -1) {
            if (eVar.u(eVar.C0() - 1) == 10) {
                return eVar.W();
            }
        }
        throw new EOFException("\\n not found: " + eVar.O0().j());
    }

    private void i0() {
        synchronized (this.f46383k) {
            this.f46381i.connectionPreface();
            mj.g gVar = new mj.g();
            i.c(gVar, 7, this.f46378f);
            this.f46381i.W0(gVar);
            int i10 = this.f46378f;
            if (i10 > 65535) {
                this.f46381i.windowUpdate(0, i10 - Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
        }
    }

    private void j0(io.grpc.okhttp.e eVar) {
        if (!this.f46398z) {
            this.f46398z = true;
            KeepAliveManager keepAliveManager = this.H;
            if (keepAliveManager != null) {
                keepAliveManager.n();
            }
        }
        if (eVar.x()) {
            this.Q.e(eVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(int i10, ErrorCode errorCode, Status status) {
        synchronized (this.f46383k) {
            if (this.f46394v == null) {
                this.f46394v = status;
                this.f46380h.a(status);
            }
            if (errorCode != null && !this.f46395w) {
                this.f46395w = true;
                this.f46381i.q1(0, errorCode, new byte[0]);
            }
            Iterator<Map.Entry<Integer, io.grpc.okhttp.e>> it2 = this.f46386n.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Integer, io.grpc.okhttp.e> next = it2.next();
                if (next.getKey().intValue() > i10) {
                    it2.remove();
                    next.getValue().y().M(status, ClientStreamListener.RpcProgress.REFUSED, false, new p0());
                    d0(next.getValue());
                }
            }
            for (io.grpc.okhttp.e eVar : this.F) {
                eVar.y().M(status, ClientStreamListener.RpcProgress.MISCARRIED, true, new p0());
                d0(eVar);
            }
            this.F.clear();
            n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l0() {
        boolean z10 = false;
        while (!this.F.isEmpty() && this.f46386n.size() < this.E) {
            m0(this.F.poll());
            z10 = true;
        }
        return z10;
    }

    private void m0(io.grpc.okhttp.e eVar) {
        boolean z10;
        if (eVar.P() == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        o.u(z10, "StreamId already assigned");
        this.f46386n.put(Integer.valueOf(this.f46385m), eVar);
        j0(eVar);
        eVar.y().d0(this.f46385m);
        if ((eVar.O() != MethodDescriptor.MethodType.UNARY && eVar.O() != MethodDescriptor.MethodType.SERVER_STREAMING) || eVar.S()) {
            this.f46381i.flush();
        }
        int i10 = this.f46385m;
        if (i10 >= 2147483645) {
            this.f46385m = Integer.MAX_VALUE;
            k0(Integer.MAX_VALUE, ErrorCode.NO_ERROR, Status.f45254u.q("Stream ids exhausted"));
            return;
        }
        this.f46385m = i10 + 2;
    }

    private void n0() {
        if (this.f46394v == null || !this.f46386n.isEmpty() || !this.F.isEmpty() || this.f46397y) {
            return;
        }
        this.f46397y = true;
        KeepAliveManager keepAliveManager = this.H;
        if (keepAliveManager != null) {
            keepAliveManager.q();
        }
        r0 r0Var = this.f46396x;
        if (r0Var != null) {
            r0Var.f(Y());
            this.f46396x = null;
        }
        if (!this.f46395w) {
            this.f46395w = true;
            this.f46381i.q1(0, ErrorCode.NO_ERROR, new byte[0]);
        }
        this.f46381i.close();
    }

    static Status p0(ErrorCode errorCode) {
        Status status = U.get(errorCode);
        if (status == null) {
            Status status2 = Status.f45241h;
            return status2.q("Unknown http2 error code: " + errorCode.httpCode);
        }
        return status;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(boolean z10, long j10, long j11, boolean z11) {
        this.I = z10;
        this.J = j10;
        this.K = j11;
        this.L = z11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(int i10, Status status, ClientStreamListener.RpcProgress rpcProgress, boolean z10, ErrorCode errorCode, p0 p0Var) {
        synchronized (this.f46383k) {
            io.grpc.okhttp.e remove = this.f46386n.remove(Integer.valueOf(i10));
            if (remove != null) {
                if (errorCode != null) {
                    this.f46381i.e(i10, ErrorCode.CANCEL);
                }
                if (status != null) {
                    e.b y10 = remove.y();
                    if (p0Var == null) {
                        p0Var = new p0();
                    }
                    y10.M(status, rpcProgress, z10, p0Var);
                }
                if (!l0()) {
                    n0();
                    d0(remove);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public io.grpc.okhttp.e[] U() {
        io.grpc.okhttp.e[] eVarArr;
        synchronized (this.f46383k) {
            eVarArr = (io.grpc.okhttp.e[]) this.f46386n.values().toArray(W);
        }
        return eVarArr;
    }

    public io.grpc.a V() {
        return this.f46393u;
    }

    String W() {
        URI b10 = GrpcUtil.b(this.f46374b);
        if (b10.getHost() != null) {
            return b10.getHost();
        }
        return this.f46374b;
    }

    int X() {
        URI b10 = GrpcUtil.b(this.f46374b);
        if (b10.getPort() != -1) {
            return b10.getPort();
        }
        return this.f46373a.getPort();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public io.grpc.okhttp.e Z(int i10) {
        io.grpc.okhttp.e eVar;
        synchronized (this.f46383k) {
            eVar = this.f46386n.get(Integer.valueOf(i10));
        }
        return eVar;
    }

    @Override // io.grpc.okhttp.b.a
    public void a(Throwable th2) {
        o.o(th2, "failureCause");
        k0(0, ErrorCode.INTERNAL_ERROR, Status.f45254u.p(th2));
    }

    @Override // io.grpc.internal.e1
    public void b(Status status) {
        f(status);
        synchronized (this.f46383k) {
            Iterator<Map.Entry<Integer, io.grpc.okhttp.e>> it2 = this.f46386n.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Integer, io.grpc.okhttp.e> next = it2.next();
                it2.remove();
                next.getValue().y().N(status, false, new p0());
                d0(next.getValue());
            }
            for (io.grpc.okhttp.e eVar : this.F) {
                eVar.y().M(status, ClientStreamListener.RpcProgress.MISCARRIED, true, new p0());
                d0(eVar);
            }
            this.F.clear();
            n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b0() {
        if (this.B == null) {
            return true;
        }
        return false;
    }

    @Override // io.grpc.i0
    public d0 c() {
        return this.f46384l;
    }

    boolean c0(int i10) {
        boolean z10;
        synchronized (this.f46383k) {
            if (i10 < this.f46385m) {
                z10 = true;
                if ((i10 & 1) == 1) {
                }
            }
            z10 = false;
        }
        return z10;
    }

    @Override // io.grpc.internal.r
    public void d(r.a aVar, Executor executor) {
        boolean z10;
        long nextLong;
        synchronized (this.f46383k) {
            boolean z11 = true;
            if (this.f46381i != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            o.t(z10);
            if (this.f46397y) {
                r0.g(aVar, executor, Y());
                return;
            }
            r0 r0Var = this.f46396x;
            if (r0Var != null) {
                nextLong = 0;
                z11 = false;
            } else {
                nextLong = this.f46376d.nextLong();
                s sVar = this.f46377e.get();
                sVar.g();
                r0 r0Var2 = new r0(nextLong, sVar);
                this.f46396x = r0Var2;
                this.P.b();
                r0Var = r0Var2;
            }
            if (z11) {
                this.f46381i.ping(false, (int) (nextLong >>> 32), (int) nextLong);
            }
            r0Var.a(aVar, executor);
        }
    }

    @Override // io.grpc.internal.r
    /* renamed from: e0 */
    public io.grpc.okhttp.e e(MethodDescriptor<?, ?> methodDescriptor, p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
        o.o(methodDescriptor, "method");
        o.o(p0Var, "headers");
        b2 h10 = b2.h(jVarArr, V(), p0Var);
        synchronized (this.f46383k) {
            try {
                try {
                    return new io.grpc.okhttp.e(methodDescriptor, p0Var, this.f46381i, this, this.f46382j, this.f46383k, this.f46390r, this.f46378f, this.f46374b, this.f46375c, h10, this.P, cVar, this.O);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // io.grpc.internal.e1
    public void f(Status status) {
        synchronized (this.f46383k) {
            if (this.f46394v != null) {
                return;
            }
            this.f46394v = status;
            this.f46380h.a(status);
            n0();
        }
    }

    @Override // io.grpc.internal.e1
    public Runnable g(e1.a aVar) {
        this.f46380h = (e1.a) o.o(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.I) {
            KeepAliveManager keepAliveManager = new KeepAliveManager(new KeepAliveManager.c(this), this.f46389q, this.J, this.K, this.L);
            this.H = keepAliveManager;
            keepAliveManager.p();
        }
        io.grpc.okhttp.a s10 = io.grpc.okhttp.a.s(this.f46388p, this);
        mj.b b10 = this.f46379g.b(q.c(s10), true);
        synchronized (this.f46383k) {
            io.grpc.okhttp.b bVar = new io.grpc.okhttp.b(this, b10);
            this.f46381i = bVar;
            this.f46382j = new m(this, bVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f46388p.execute(new c(countDownLatch, s10));
        try {
            i0();
            countDownLatch.countDown();
            this.f46388p.execute(new d());
            return null;
        } catch (Throwable th2) {
            countDownLatch.countDown();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h0(io.grpc.okhttp.e eVar) {
        this.F.remove(eVar);
        d0(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o0(io.grpc.okhttp.e eVar) {
        if (this.f46394v != null) {
            eVar.y().M(this.f46394v, ClientStreamListener.RpcProgress.MISCARRIED, true, new p0());
        } else if (this.f46386n.size() >= this.E) {
            this.F.add(eVar);
            j0(eVar);
        } else {
            m0(eVar);
        }
    }

    public String toString() {
        return com.google.common.base.i.c(this).c("logId", this.f46384l.d()).d("address", this.f46373a).toString();
    }

    private f(OkHttpChannelBuilder.e eVar, InetSocketAddress inetSocketAddress, String str, String str2, io.grpc.a aVar, com.google.common.base.u<s> uVar, mj.h hVar, y yVar, Runnable runnable) {
        this.f46376d = new Random();
        this.f46383k = new Object();
        this.f46386n = new HashMap();
        this.E = 0;
        this.F = new LinkedList();
        this.Q = new a();
        this.f46373a = (InetSocketAddress) o.o(inetSocketAddress, "address");
        this.f46374b = str;
        this.f46390r = eVar.f46320j;
        this.f46378f = eVar.f46325o;
        this.f46387o = (Executor) o.o(eVar.f46312b, "executor");
        this.f46388p = new w1(eVar.f46312b);
        this.f46389q = (ScheduledExecutorService) o.o(eVar.f46314d, "scheduledExecutorService");
        this.f46385m = 3;
        SocketFactory socketFactory = eVar.f46316f;
        this.A = socketFactory == null ? SocketFactory.getDefault() : socketFactory;
        this.B = eVar.f46317g;
        this.C = eVar.f46318h;
        this.G = (io.grpc.okhttp.internal.a) o.o(eVar.f46319i, "connectionSpec");
        this.f46377e = (com.google.common.base.u) o.o(uVar, "stopwatchFactory");
        this.f46379g = (mj.h) o.o(hVar, "variant");
        this.f46375c = GrpcUtil.g("okhttp", str2);
        this.S = yVar;
        this.M = (Runnable) o.o(runnable, "tooManyPingsRunnable");
        this.N = eVar.f46327q;
        this.P = eVar.f46315e.a();
        this.f46384l = d0.a(getClass(), inetSocketAddress.toString());
        this.f46393u = io.grpc.a.c().d(o0.f45857b, aVar).a();
        this.O = eVar.f46328r;
        a0();
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f46401a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ io.grpc.okhttp.a f46402b;

        c(CountDownLatch countDownLatch, io.grpc.okhttp.a aVar) {
            this.f46401a = countDownLatch;
            this.f46402b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar;
            e eVar;
            Socket R;
            SSLSession sSLSession;
            SSLSocket sSLSocket;
            SecurityLevel securityLevel;
            try {
                this.f46401a.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            okio.g d10 = q.d(new a());
            try {
                try {
                    f fVar2 = f.this;
                    y yVar = fVar2.S;
                    if (yVar == null) {
                        R = fVar2.A.createSocket(f.this.f46373a.getAddress(), f.this.f46373a.getPort());
                    } else if (yVar.b() instanceof InetSocketAddress) {
                        f fVar3 = f.this;
                        R = fVar3.R(fVar3.S.c(), (InetSocketAddress) f.this.S.b(), f.this.S.d(), f.this.S.a());
                    } else {
                        Status status = Status.f45253t;
                        throw status.q("Unsupported SocketAddress implementation " + f.this.S.b().getClass()).c();
                    }
                    Socket socket = R;
                    if (f.this.B != null) {
                        SSLSocket b10 = j.b(f.this.B, f.this.C, socket, f.this.W(), f.this.X(), f.this.G);
                        sSLSession = b10.getSession();
                        sSLSocket = b10;
                    } else {
                        sSLSession = null;
                        sSLSocket = socket;
                    }
                    sSLSocket.setTcpNoDelay(true);
                    okio.g d11 = q.d(q.m(sSLSocket));
                    this.f46402b.r(q.i(sSLSocket), sSLSocket);
                    f fVar4 = f.this;
                    a.b d12 = fVar4.f46393u.d().d(x.f46567a, sSLSocket.getRemoteSocketAddress()).d(x.f46568b, sSLSocket.getLocalSocketAddress()).d(x.f46569c, sSLSession);
                    a.c<SecurityLevel> cVar = o0.f45856a;
                    if (sSLSession == null) {
                        securityLevel = SecurityLevel.NONE;
                    } else {
                        securityLevel = SecurityLevel.PRIVACY_AND_INTEGRITY;
                    }
                    fVar4.f46393u = d12.d(cVar, securityLevel).a();
                    f fVar5 = f.this;
                    fVar5.f46392t = new e(fVar5.f46379g.a(d11, true));
                    synchronized (f.this.f46383k) {
                        f.this.D = (Socket) o.o(sSLSocket, "socket");
                        if (sSLSession != null) {
                            f.this.R = new z.b(new z.c(sSLSession));
                        }
                    }
                } catch (StatusException e10) {
                    f.this.k0(0, ErrorCode.INTERNAL_ERROR, e10.a());
                    fVar = f.this;
                    eVar = new e(fVar.f46379g.a(d10, true));
                    fVar.f46392t = eVar;
                } catch (Exception e11) {
                    f.this.a(e11);
                    fVar = f.this;
                    eVar = new e(fVar.f46379g.a(d10, true));
                    fVar.f46392t = eVar;
                }
            } catch (Throwable th2) {
                f fVar6 = f.this;
                fVar6.f46392t = new e(fVar6.f46379g.a(d10, true));
                throw th2;
            }
        }

        /* compiled from: OkHttpClientTransport.java */
        /* loaded from: classes5.dex */
        class a implements okio.d0 {
            a() {
            }

            @Override // okio.d0
            public long read(okio.e eVar, long j10) {
                return -1L;
            }

            @Override // okio.d0
            public e0 timeout() {
                return e0.NONE;
            }

            @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes5.dex */
    class e implements a.InterfaceC0633a, Runnable {

        /* renamed from: b  reason: collision with root package name */
        mj.a f46407b;

        /* renamed from: a  reason: collision with root package name */
        private final OkHttpFrameLogger f46406a = new OkHttpFrameLogger(Level.FINE, f.class);

        /* renamed from: c  reason: collision with root package name */
        boolean f46408c = true;

        e(mj.a aVar) {
            this.f46407b = aVar;
        }

        private int a(List<mj.c> list) {
            long j10 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                mj.c cVar = list.get(i10);
                j10 += cVar.f48888a.u() + 32 + cVar.f48889b.u();
            }
            return (int) Math.min(j10, 2147483647L);
        }

        @Override // mj.a.InterfaceC0633a
        public void data(boolean z10, int i10, okio.g gVar, int i11) {
            this.f46406a.b(OkHttpFrameLogger.Direction.INBOUND, i10, gVar.z(), i11, z10);
            io.grpc.okhttp.e Z = f.this.Z(i10);
            if (Z == null) {
                if (f.this.c0(i10)) {
                    synchronized (f.this.f46383k) {
                        f.this.f46381i.e(i10, ErrorCode.INVALID_STREAM);
                    }
                    gVar.skip(i11);
                } else {
                    f.this.f0(ErrorCode.PROTOCOL_ERROR, "Received data for unknown stream: " + i10);
                    return;
                }
            } else {
                long j10 = i11;
                gVar.e0(j10);
                okio.e eVar = new okio.e();
                eVar.write(gVar.z(), j10);
                rj.c.c("OkHttpClientTransport$ClientFrameHandler.data", Z.y().f0());
                synchronized (f.this.f46383k) {
                    Z.y().g0(eVar, z10);
                }
            }
            f.C(f.this, i11);
            if (f.this.f46391s >= f.this.f46378f * 0.5f) {
                synchronized (f.this.f46383k) {
                    f.this.f46381i.windowUpdate(0, f.this.f46391s);
                }
                f.this.f46391s = 0;
            }
        }

        @Override // mj.a.InterfaceC0633a
        public void e(int i10, ErrorCode errorCode) {
            boolean z10;
            ClientStreamListener.RpcProgress rpcProgress;
            this.f46406a.h(OkHttpFrameLogger.Direction.INBOUND, i10, errorCode);
            Status e10 = f.p0(errorCode).e("Rst Stream");
            if (e10.m() != Status.Code.CANCELLED && e10.m() != Status.Code.DEADLINE_EXCEEDED) {
                z10 = false;
            } else {
                z10 = true;
            }
            boolean z11 = z10;
            synchronized (f.this.f46383k) {
                io.grpc.okhttp.e eVar = (io.grpc.okhttp.e) f.this.f46386n.get(Integer.valueOf(i10));
                if (eVar != null) {
                    rj.c.c("OkHttpClientTransport$ClientFrameHandler.rstStream", eVar.y().f0());
                    f fVar = f.this;
                    if (errorCode == ErrorCode.REFUSED_STREAM) {
                        rpcProgress = ClientStreamListener.RpcProgress.REFUSED;
                    } else {
                        rpcProgress = ClientStreamListener.RpcProgress.PROCESSED;
                    }
                    fVar.T(i10, e10, rpcProgress, z11, null, null);
                }
            }
        }

        @Override // mj.a.InterfaceC0633a
        public void f(int i10, ErrorCode errorCode, okio.h hVar) {
            this.f46406a.c(OkHttpFrameLogger.Direction.INBOUND, i10, errorCode, hVar);
            if (errorCode == ErrorCode.ENHANCE_YOUR_CALM) {
                String y10 = hVar.y();
                f.V.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, y10));
                if ("too_many_pings".equals(y10)) {
                    f.this.M.run();
                }
            }
            Status e10 = GrpcUtil.Http2Error.statusForCode(errorCode.httpCode).e("Received Goaway");
            if (hVar.u() > 0) {
                e10 = e10.e(hVar.y());
            }
            f.this.k0(i10, null, e10);
        }

        @Override // mj.a.InterfaceC0633a
        public void g(boolean z10, mj.g gVar) {
            boolean z11;
            this.f46406a.i(OkHttpFrameLogger.Direction.INBOUND, gVar);
            synchronized (f.this.f46383k) {
                if (i.b(gVar, 4)) {
                    f.this.E = i.a(gVar, 4);
                }
                if (i.b(gVar, 7)) {
                    z11 = f.this.f46382j.e(i.a(gVar, 7));
                } else {
                    z11 = false;
                }
                if (this.f46408c) {
                    f.this.f46380h.b();
                    this.f46408c = false;
                }
                f.this.f46381i.Z(gVar);
                if (z11) {
                    f.this.f46382j.h();
                }
                f.this.l0();
            }
        }

        @Override // mj.a.InterfaceC0633a
        public void h(boolean z10, boolean z11, int i10, int i11, List<mj.c> list, HeadersMode headersMode) {
            Status status;
            int a10;
            String str;
            this.f46406a.d(OkHttpFrameLogger.Direction.INBOUND, i10, list, z11);
            boolean z12 = true;
            if (f.this.N != Integer.MAX_VALUE && (a10 = a(list)) > f.this.N) {
                Status status2 = Status.f45248o;
                Object[] objArr = new Object[3];
                if (z11) {
                    str = "trailer";
                } else {
                    str = "header";
                }
                objArr[0] = str;
                objArr[1] = Integer.valueOf(f.this.N);
                objArr[2] = Integer.valueOf(a10);
                status = status2.q(String.format("Response %s metadata larger than %d: %d", objArr));
            } else {
                status = null;
            }
            synchronized (f.this.f46383k) {
                io.grpc.okhttp.e eVar = (io.grpc.okhttp.e) f.this.f46386n.get(Integer.valueOf(i10));
                if (eVar == null) {
                    if (f.this.c0(i10)) {
                        f.this.f46381i.e(i10, ErrorCode.INVALID_STREAM);
                    }
                } else if (status == null) {
                    rj.c.c("OkHttpClientTransport$ClientFrameHandler.headers", eVar.y().f0());
                    eVar.y().h0(list, z11);
                } else {
                    if (!z11) {
                        f.this.f46381i.e(i10, ErrorCode.CANCEL);
                    }
                    eVar.y().N(status, false, new p0());
                }
                z12 = false;
            }
            if (z12) {
                f.this.f0(ErrorCode.PROTOCOL_ERROR, "Received header for unknown stream: " + i10);
            }
        }

        @Override // mj.a.InterfaceC0633a
        public void ping(boolean z10, int i10, int i11) {
            r0 r0Var;
            long j10 = (i10 << 32) | (i11 & 4294967295L);
            this.f46406a.e(OkHttpFrameLogger.Direction.INBOUND, j10);
            if (!z10) {
                synchronized (f.this.f46383k) {
                    f.this.f46381i.ping(true, i10, i11);
                }
                return;
            }
            synchronized (f.this.f46383k) {
                r0Var = null;
                if (f.this.f46396x != null) {
                    if (f.this.f46396x.h() == j10) {
                        r0 r0Var2 = f.this.f46396x;
                        f.this.f46396x = null;
                        r0Var = r0Var2;
                    } else {
                        f.V.log(Level.WARNING, String.format("Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(f.this.f46396x.h()), Long.valueOf(j10)));
                    }
                } else {
                    f.V.warning("Received unexpected ping ack. No ping outstanding");
                }
            }
            if (r0Var != null) {
                r0Var.d();
            }
        }

        @Override // mj.a.InterfaceC0633a
        public void pushPromise(int i10, int i11, List<mj.c> list) {
            this.f46406a.g(OkHttpFrameLogger.Direction.INBOUND, i10, i11, list);
            synchronized (f.this.f46383k) {
                f.this.f46381i.e(i10, ErrorCode.PROTOCOL_ERROR);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Status status;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpClientTransport");
            while (this.f46407b.h(this)) {
                try {
                    if (f.this.H != null) {
                        f.this.H.m();
                    }
                } catch (Throwable th2) {
                    try {
                        f.this.k0(0, ErrorCode.PROTOCOL_ERROR, Status.f45253t.q("error in frame handler").p(th2));
                        try {
                            this.f46407b.close();
                        } catch (IOException e10) {
                            e = e10;
                            f.V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                            f.this.f46380h.d();
                            Thread.currentThread().setName(name);
                        }
                    } catch (Throwable th3) {
                        try {
                            this.f46407b.close();
                        } catch (IOException e11) {
                            f.V.log(Level.INFO, "Exception closing frame reader", (Throwable) e11);
                        }
                        f.this.f46380h.d();
                        Thread.currentThread().setName(name);
                        throw th3;
                    }
                }
            }
            synchronized (f.this.f46383k) {
                status = f.this.f46394v;
            }
            if (status == null) {
                status = Status.f45254u.q("End of stream or IOException");
            }
            f.this.k0(0, ErrorCode.INTERNAL_ERROR, status);
            try {
                this.f46407b.close();
            } catch (IOException e12) {
                e = e12;
                f.V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                f.this.f46380h.d();
                Thread.currentThread().setName(name);
            }
            f.this.f46380h.d();
            Thread.currentThread().setName(name);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
        @Override // mj.a.InterfaceC0633a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void windowUpdate(int r8, long r9) {
            /*
                r7 = this;
                io.grpc.okhttp.OkHttpFrameLogger r0 = r7.f46406a
                io.grpc.okhttp.OkHttpFrameLogger$Direction r1 = io.grpc.okhttp.OkHttpFrameLogger.Direction.INBOUND
                r0.k(r1, r8, r9)
                r0 = 0
                int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r0 != 0) goto L2c
                java.lang.String r9 = "Received 0 flow control window increment."
                if (r8 != 0) goto L19
                io.grpc.okhttp.f r8 = io.grpc.okhttp.f.this
                io.grpc.okhttp.internal.framed.ErrorCode r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                io.grpc.okhttp.f.z(r8, r10, r9)
                goto L2b
            L19:
                io.grpc.okhttp.f r0 = io.grpc.okhttp.f.this
                io.grpc.Status r10 = io.grpc.Status.f45253t
                io.grpc.Status r2 = r10.q(r9)
                io.grpc.internal.ClientStreamListener$RpcProgress r3 = io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED
                r4 = 0
                io.grpc.okhttp.internal.framed.ErrorCode r5 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                r6 = 0
                r1 = r8
                r0.T(r1, r2, r3, r4, r5, r6)
            L2b:
                return
            L2c:
                io.grpc.okhttp.f r0 = io.grpc.okhttp.f.this
                java.lang.Object r0 = io.grpc.okhttp.f.i(r0)
                monitor-enter(r0)
                if (r8 != 0) goto L42
                io.grpc.okhttp.f r8 = io.grpc.okhttp.f.this     // Catch: java.lang.Throwable -> L86
                io.grpc.okhttp.m r8 = io.grpc.okhttp.f.v(r8)     // Catch: java.lang.Throwable -> L86
                r1 = 0
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L86
                r8.g(r1, r9)     // Catch: java.lang.Throwable -> L86
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
                return
            L42:
                io.grpc.okhttp.f r1 = io.grpc.okhttp.f.this     // Catch: java.lang.Throwable -> L86
                java.util.Map r1 = io.grpc.okhttp.f.E(r1)     // Catch: java.lang.Throwable -> L86
                java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L86
                io.grpc.okhttp.e r1 = (io.grpc.okhttp.e) r1     // Catch: java.lang.Throwable -> L86
                if (r1 == 0) goto L5f
                io.grpc.okhttp.f r2 = io.grpc.okhttp.f.this     // Catch: java.lang.Throwable -> L86
                io.grpc.okhttp.m r2 = io.grpc.okhttp.f.v(r2)     // Catch: java.lang.Throwable -> L86
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L86
                r2.g(r1, r9)     // Catch: java.lang.Throwable -> L86
                goto L69
            L5f:
                io.grpc.okhttp.f r9 = io.grpc.okhttp.f.this     // Catch: java.lang.Throwable -> L86
                boolean r9 = r9.c0(r8)     // Catch: java.lang.Throwable -> L86
                if (r9 != 0) goto L69
                r9 = 1
                goto L6a
            L69:
                r9 = 0
            L6a:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
                if (r9 == 0) goto L85
                io.grpc.okhttp.f r9 = io.grpc.okhttp.f.this
                io.grpc.okhttp.internal.framed.ErrorCode r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Received window_update for unknown stream: "
                r0.append(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                io.grpc.okhttp.f.z(r9, r10, r8)
            L85:
                return
            L86:
                r8 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.f.e.windowUpdate(int, long):void");
        }

        @Override // mj.a.InterfaceC0633a
        public void ackSettings() {
        }

        @Override // mj.a.InterfaceC0633a
        public void priority(int i10, int i11, int i12, boolean z10) {
        }
    }
}
