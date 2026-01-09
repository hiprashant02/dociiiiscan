package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.VerifyException;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import io.grpc.Status;
import io.grpc.internal.y1;
import io.grpc.q0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public class DnsNameResolver extends io.grpc.q0 {
    private static final f A;
    private static String B;

    /* renamed from: s  reason: collision with root package name */
    private static final Logger f45305s = Logger.getLogger(DnsNameResolver.class.getName());

    /* renamed from: t  reason: collision with root package name */
    private static final Set<String> f45306t = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));

    /* renamed from: u  reason: collision with root package name */
    private static final String f45307u;

    /* renamed from: v  reason: collision with root package name */
    private static final String f45308v;

    /* renamed from: w  reason: collision with root package name */
    private static final String f45309w;

    /* renamed from: x  reason: collision with root package name */
    static boolean f45310x;

    /* renamed from: y  reason: collision with root package name */
    static boolean f45311y;

    /* renamed from: z  reason: collision with root package name */
    protected static boolean f45312z;

    /* renamed from: a  reason: collision with root package name */
    final io.grpc.v0 f45313a;

    /* renamed from: b  reason: collision with root package name */
    private final Random f45314b = new Random();

    /* renamed from: c  reason: collision with root package name */
    protected volatile b f45315c = JdkAddressResolver.INSTANCE;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference<e> f45316d = new AtomicReference<>();

    /* renamed from: e  reason: collision with root package name */
    private final String f45317e;

    /* renamed from: f  reason: collision with root package name */
    private final String f45318f;

    /* renamed from: g  reason: collision with root package name */
    private final int f45319g;

    /* renamed from: h  reason: collision with root package name */
    private final y1.d<Executor> f45320h;

    /* renamed from: i  reason: collision with root package name */
    private final long f45321i;

    /* renamed from: j  reason: collision with root package name */
    private final io.grpc.y0 f45322j;

    /* renamed from: k  reason: collision with root package name */
    private final com.google.common.base.s f45323k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f45324l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f45325m;

    /* renamed from: n  reason: collision with root package name */
    private Executor f45326n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f45327o;

    /* renamed from: p  reason: collision with root package name */
    private final q0.h f45328p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f45329q;

    /* renamed from: r  reason: collision with root package name */
    private q0.e f45330r;

    /* loaded from: classes5.dex */
    private enum JdkAddressResolver implements b {
        INSTANCE;

        @Override // io.grpc.internal.DnsNameResolver.b
        public List<InetAddress> resolveAddress(String str) {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
        List<InetAddress> resolveAddress(String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private Status f45331a;

        /* renamed from: b  reason: collision with root package name */
        private List<io.grpc.u> f45332b;

        /* renamed from: c  reason: collision with root package name */
        private q0.c f45333c;

        /* renamed from: d  reason: collision with root package name */
        public io.grpc.a f45334d;

        private c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final q0.e f45335a;

        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ boolean f45337a;

            a(boolean z10) {
                this.f45337a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f45337a) {
                    DnsNameResolver dnsNameResolver = DnsNameResolver.this;
                    dnsNameResolver.f45324l = true;
                    if (dnsNameResolver.f45321i > 0) {
                        DnsNameResolver.this.f45323k.f().g();
                    }
                }
                DnsNameResolver.this.f45329q = false;
            }
        }

        d(q0.e eVar) {
            this.f45335a = (q0.e) com.google.common.base.o.o(eVar, "savedListener");
        }

        @Override // java.lang.Runnable
        public void run() {
            io.grpc.y0 y0Var;
            a aVar;
            Logger logger = DnsNameResolver.f45305s;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                DnsNameResolver.f45305s.finer("Attempting DNS resolution of " + DnsNameResolver.this.f45318f);
            }
            boolean z10 = true;
            c cVar = null;
            try {
                try {
                    io.grpc.u n10 = DnsNameResolver.this.n();
                    q0.g.a d10 = q0.g.d();
                    if (n10 != null) {
                        if (DnsNameResolver.f45305s.isLoggable(level)) {
                            DnsNameResolver.f45305s.finer("Using proxy address " + n10);
                        }
                        d10.b(Collections.singletonList(n10));
                    } else {
                        cVar = DnsNameResolver.this.o(false);
                        if (cVar.f45331a != null) {
                            this.f45335a.a(cVar.f45331a);
                            return;
                        }
                        if (cVar.f45332b != null) {
                            d10.b(cVar.f45332b);
                        }
                        if (cVar.f45333c != null) {
                            d10.d(cVar.f45333c);
                        }
                        io.grpc.a aVar2 = cVar.f45334d;
                        if (aVar2 != null) {
                            d10.c(aVar2);
                        }
                    }
                    this.f45335a.c(d10.a());
                    if (cVar == null || cVar.f45331a != null) {
                        z10 = false;
                    }
                    y0Var = DnsNameResolver.this.f45322j;
                    aVar = new a(z10);
                } catch (IOException e10) {
                    this.f45335a.a(Status.f45254u.q("Unable to resolve host " + DnsNameResolver.this.f45318f).p(e10));
                    if (0 == 0 || null.f45331a != null) {
                        z10 = false;
                    }
                    y0Var = DnsNameResolver.this.f45322j;
                    aVar = new a(z10);
                }
                y0Var.execute(aVar);
            } finally {
                if (0 == 0 || null.f45331a != null) {
                    z10 = false;
                }
                DnsNameResolver.this.f45322j.execute(new a(z10));
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface e {
        List<String> a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface f {
        e a();

        Throwable b();
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        f45307u = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", TelemetryEventStrings.Value.FALSE);
        f45308v = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", TelemetryEventStrings.Value.FALSE);
        f45309w = property3;
        f45310x = Boolean.parseBoolean(property);
        f45311y = Boolean.parseBoolean(property2);
        f45312z = Boolean.parseBoolean(property3);
        A = v(DnsNameResolver.class.getClassLoader());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DnsNameResolver(String str, String str2, q0.b bVar, y1.d<Executor> dVar, com.google.common.base.s sVar, boolean z10) {
        boolean z11;
        com.google.common.base.o.o(bVar, "args");
        this.f45320h = dVar;
        URI create = URI.create("//" + ((String) com.google.common.base.o.o(str2, "name")));
        if (create.getHost() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.common.base.o.j(z11, "Invalid DNS name: %s", str2);
        this.f45317e = (String) com.google.common.base.o.p(create.getAuthority(), "nameUri (%s) doesn't have an authority", create);
        this.f45318f = create.getHost();
        if (create.getPort() == -1) {
            this.f45319g = bVar.a();
        } else {
            this.f45319g = create.getPort();
        }
        this.f45313a = (io.grpc.v0) com.google.common.base.o.o(bVar.c(), "proxyDetector");
        this.f45321i = s(z10);
        this.f45323k = (com.google.common.base.s) com.google.common.base.o.o(sVar, "stopwatch");
        this.f45322j = (io.grpc.y0) com.google.common.base.o.o(bVar.e(), "syncContext");
        Executor b10 = bVar.b();
        this.f45326n = b10;
        this.f45327o = b10 == null;
        this.f45328p = (q0.h) com.google.common.base.o.o(bVar.d(), "serviceConfigParser");
    }

    private List<io.grpc.u> A() {
        Exception e10 = null;
        try {
            try {
                List<InetAddress> resolveAddress = this.f45315c.resolveAddress(this.f45318f);
                ArrayList arrayList = new ArrayList(resolveAddress.size());
                for (InetAddress inetAddress : resolveAddress) {
                    arrayList.add(new io.grpc.u(new InetSocketAddress(inetAddress, this.f45319g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e11) {
                e10 = e11;
                com.google.common.base.v.f(e10);
                throw new RuntimeException(e10);
            }
        } catch (Throwable th2) {
            if (e10 != null) {
                f45305s.log(Level.FINE, "Address resolution failure", (Throwable) e10);
            }
            throw th2;
        }
    }

    private q0.c B() {
        List<String> emptyList = Collections.emptyList();
        e u10 = u();
        if (u10 != null) {
            try {
                emptyList = u10.a("_grpc_config." + this.f45318f);
            } catch (Exception e10) {
                f45305s.log(Level.FINE, "ServiceConfig resolution failure", (Throwable) e10);
            }
        }
        if (!emptyList.isEmpty()) {
            q0.c x10 = x(emptyList, this.f45314b, r());
            if (x10 != null) {
                if (x10.d() != null) {
                    return q0.c.b(x10.d());
                }
                return this.f45328p.a((Map) x10.c());
            }
            return null;
        }
        f45305s.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.f45318f});
        return null;
    }

    protected static boolean C(boolean z10, boolean z11, String str) {
        boolean z12;
        if (!z10) {
            return false;
        }
        if ("localhost".equalsIgnoreCase(str)) {
            return z11;
        }
        if (str.contains(":")) {
            return false;
        }
        boolean z13 = true;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt != '.') {
                if (charAt >= '0' && charAt <= '9') {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 &= z12;
            }
        }
        return true ^ z13;
    }

    private boolean m() {
        if (this.f45324l) {
            long j10 = this.f45321i;
            if (j10 != 0 && (j10 <= 0 || this.f45323k.d(TimeUnit.NANOSECONDS) <= this.f45321i)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.grpc.u n() {
        io.grpc.u0 a10 = this.f45313a.a(InetSocketAddress.createUnresolved(this.f45318f, this.f45319g));
        if (a10 != null) {
            return new io.grpc.u(a10);
        }
        return null;
    }

    private static final List<String> p(Map<String, ?> map) {
        return x0.g(map, "clientLanguage");
    }

    private static final List<String> q(Map<String, ?> map) {
        return x0.g(map, "clientHostname");
    }

    private static String r() {
        if (B == null) {
            try {
                B = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e10) {
                throw new RuntimeException(e10);
            }
        }
        return B;
    }

    private static long s(boolean z10) {
        if (z10) {
            return 0L;
        }
        String property = System.getProperty("networkaddress.cache.ttl");
        long j10 = 30;
        if (property != null) {
            try {
                j10 = Long.parseLong(property);
            } catch (NumberFormatException unused) {
                f45305s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
            }
        }
        if (j10 > 0) {
            return TimeUnit.SECONDS.toNanos(j10);
        }
        return j10;
    }

    private static final Double t(Map<String, ?> map) {
        return x0.h(map, "percentage");
    }

    static f v(ClassLoader classLoader) {
        try {
            try {
                try {
                    f fVar = (f) Class.forName("io.grpc.internal.v0", true, classLoader).asSubclass(f.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (fVar.b() != null) {
                        f45305s.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", fVar.b());
                        return null;
                    }
                    return fVar;
                } catch (Exception e10) {
                    f45305s.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e10);
                    return null;
                }
            } catch (Exception e11) {
                f45305s.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e11);
                return null;
            }
        } catch (ClassCastException e12) {
            f45305s.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e12);
            return null;
        } catch (ClassNotFoundException e13) {
            f45305s.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e13);
            return null;
        }
    }

    static Map<String, ?> w(Map<String, ?> map, Random random, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            com.google.common.base.x.a(f45306t.contains(entry.getKey()), "Bad key: %s", entry);
        }
        List<String> p10 = p(map);
        if (p10 != null && !p10.isEmpty()) {
            Iterator<String> it2 = p10.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if ("java".equalsIgnoreCase(it2.next())) {
                        z12 = true;
                        break;
                    }
                } else {
                    z12 = false;
                    break;
                }
            }
            if (!z12) {
                return null;
            }
        }
        Double t10 = t(map);
        if (t10 != null) {
            int intValue = t10.intValue();
            if (intValue >= 0 && intValue <= 100) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.x.a(z11, "Bad percentage: %s", t10);
            if (random.nextInt(100) >= intValue) {
                return null;
            }
        }
        List<String> q10 = q(map);
        if (q10 != null && !q10.isEmpty()) {
            Iterator<String> it3 = q10.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().equals(str)) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                return null;
            }
        }
        Map<String, ?> j10 = x0.j(map, "serviceConfig");
        if (j10 != null) {
            return j10;
        }
        throw new VerifyException(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    static q0.c x(List<String> list, Random random, String str) {
        try {
            Map<String, ?> map = null;
            for (Map<String, ?> map2 : y(list)) {
                try {
                    map = w(map2, random, str);
                    if (map != null) {
                        break;
                    }
                } catch (RuntimeException e10) {
                    return q0.c.b(Status.f45241h.q("failed to pick service config choice").p(e10));
                }
            }
            if (map == null) {
                return null;
            }
            return q0.c.a(map);
        } catch (IOException | RuntimeException e11) {
            return q0.c.b(Status.f45241h.q("failed to parse TXT records").p(e11));
        }
    }

    static List<Map<String, ?>> y(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.startsWith("grpc_config=")) {
                f45305s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            } else {
                Object a10 = w0.a(str.substring(12));
                if (a10 instanceof List) {
                    arrayList.addAll(x0.a((List) a10));
                } else {
                    throw new ClassCastException("wrong type " + a10);
                }
            }
        }
        return arrayList;
    }

    private void z() {
        if (!this.f45329q && !this.f45325m && m()) {
            this.f45329q = true;
            this.f45326n.execute(new d(this.f45330r));
        }
    }

    @Override // io.grpc.q0
    public String a() {
        return this.f45317e;
    }

    @Override // io.grpc.q0
    public void b() {
        boolean z10;
        if (this.f45330r != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "not started");
        z();
    }

    @Override // io.grpc.q0
    public void c() {
        if (this.f45325m) {
            return;
        }
        this.f45325m = true;
        Executor executor = this.f45326n;
        if (executor != null && this.f45327o) {
            this.f45326n = (Executor) y1.f(this.f45320h, executor);
        }
    }

    @Override // io.grpc.q0
    public void d(q0.e eVar) {
        boolean z10;
        if (this.f45330r == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "already started");
        if (this.f45327o) {
            this.f45326n = (Executor) y1.d(this.f45320h);
        }
        this.f45330r = (q0.e) com.google.common.base.o.o(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        z();
    }

    protected c o(boolean z10) {
        c cVar = new c();
        try {
            cVar.f45332b = A();
        } catch (Exception e10) {
            if (!z10) {
                Status status = Status.f45254u;
                cVar.f45331a = status.q("Unable to resolve host " + this.f45318f).p(e10);
                return cVar;
            }
        }
        if (f45312z) {
            cVar.f45333c = B();
        }
        return cVar;
    }

    protected e u() {
        f fVar;
        if (!C(f45310x, f45311y, this.f45318f)) {
            return null;
        }
        e eVar = this.f45316d.get();
        if (eVar == null && (fVar = A) != null) {
            return fVar.a();
        }
        return eVar;
    }
}
