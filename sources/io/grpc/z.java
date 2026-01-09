package io.grpc;

import java.security.cert.Certificate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.Immutable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
/* compiled from: InternalChannelz.java */
/* loaded from: classes5.dex */
public final class z {

    /* renamed from: f  reason: collision with root package name */
    private static final Logger f46589f = Logger.getLogger(z.class.getName());

    /* renamed from: g  reason: collision with root package name */
    private static final z f46590g = new z();

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentNavigableMap<Long, c0<Object>> f46591a = new ConcurrentSkipListMap();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentNavigableMap<Long, c0<Object>> f46592b = new ConcurrentSkipListMap();

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentMap<Long, c0<Object>> f46593c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final ConcurrentMap<Long, c0<Object>> f46594d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private final ConcurrentMap<Long, Object> f46595e = new ConcurrentHashMap();

    /* compiled from: InternalChannelz.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final c f46596a;

        public b(c cVar) {
            this.f46596a = (c) com.google.common.base.o.n(cVar);
        }
    }

    /* compiled from: InternalChannelz.java */
    @Immutable
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f46597a;

        /* renamed from: b  reason: collision with root package name */
        public final Certificate f46598b;

        /* renamed from: c  reason: collision with root package name */
        public final Certificate f46599c;

        public c(SSLSession sSLSession) {
            Certificate certificate;
            String cipherSuite = sSLSession.getCipherSuite();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            Certificate certificate2 = null;
            if (localCertificates != null) {
                certificate = localCertificates[0];
            } else {
                certificate = null;
            }
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                if (peerCertificates != null) {
                    certificate2 = peerCertificates[0];
                }
            } catch (SSLPeerUnverifiedException e10) {
                z.f46589f.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e10);
            }
            this.f46597a = cipherSuite;
            this.f46598b = certificate;
            this.f46599c = certificate2;
        }
    }

    private static <T extends c0<?>> void b(Map<Long, T> map, T t10) {
        map.put(Long.valueOf(t10.c().d()), t10);
    }

    public static long f(i0 i0Var) {
        return i0Var.c().d();
    }

    public static z g() {
        return f46590g;
    }

    private static <T extends c0<?>> void h(Map<Long, T> map, T t10) {
        map.remove(Long.valueOf(f(t10)));
    }

    public void c(c0<Object> c0Var) {
        b(this.f46594d, c0Var);
    }

    public void d(c0<Object> c0Var) {
        b(this.f46592b, c0Var);
    }

    public void e(c0<Object> c0Var) {
        b(this.f46593c, c0Var);
    }

    public void i(c0<Object> c0Var) {
        h(this.f46594d, c0Var);
    }

    public void j(c0<Object> c0Var) {
        h(this.f46592b, c0Var);
    }

    public void k(c0<Object> c0Var) {
        h(this.f46593c, c0Var);
    }
}
