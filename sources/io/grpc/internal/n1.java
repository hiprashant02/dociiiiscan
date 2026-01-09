package io.grpc.internal;

import com.microsoft.identity.common.java.AuthenticationConstants;
import io.grpc.y;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: ProxyDetectorImpl.java */
/* loaded from: classes5.dex */
class n1 implements io.grpc.v0 {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f45841d = Logger.getLogger(n1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    private static final c f45842e = new a();

    /* renamed from: f  reason: collision with root package name */
    private static final com.google.common.base.u<ProxySelector> f45843f = new b();

    /* renamed from: a  reason: collision with root package name */
    private final com.google.common.base.u<ProxySelector> f45844a;

    /* renamed from: b  reason: collision with root package name */
    private final c f45845b;

    /* renamed from: c  reason: collision with root package name */
    private final InetSocketAddress f45846c;

    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes5.dex */
    class a implements c {
        a() {
        }

        @Override // io.grpc.internal.n1.c
        public PasswordAuthentication a(String str, InetAddress inetAddress, int i10, String str2, String str3, String str4) {
            URL url;
            try {
                url = new URL(str2, str, i10, "");
            } catch (MalformedURLException unused) {
                n1.f45841d.log(Level.WARNING, String.format("failed to create URL for Authenticator: %s %s", str2, str));
                url = null;
            }
            return Authenticator.requestPasswordAuthentication(str, inetAddress, i10, str2, str3, str4, url, Authenticator.RequestorType.PROXY);
        }
    }

    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes5.dex */
    class b implements com.google.common.base.u<ProxySelector> {
        b() {
        }

        @Override // com.google.common.base.u
        /* renamed from: a */
        public ProxySelector get() {
            return ProxySelector.getDefault();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProxyDetectorImpl.java */
    /* loaded from: classes5.dex */
    public interface c {
        PasswordAuthentication a(String str, InetAddress inetAddress, int i10, String str2, String str3, String str4);
    }

    public n1() {
        this(f45843f, f45842e, System.getenv("GRPC_PROXY_EXP"));
    }

    private io.grpc.u0 c(InetSocketAddress inetSocketAddress) {
        String str = null;
        try {
            try {
                URI uri = new URI(AuthenticationConstants.HTTPS_PROTOCOL_STRING, null, GrpcUtil.h(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = this.f45844a.get();
                if (proxySelector == null) {
                    f45841d.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> select = proxySelector.select(uri);
                if (select.size() > 1) {
                    f45841d.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = select.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                PasswordAuthentication a10 = this.f45845b.a(GrpcUtil.h(inetSocketAddress2), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), AuthenticationConstants.HTTPS_PROTOCOL_STRING, "", null);
                if (inetSocketAddress2.isUnresolved()) {
                    inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                }
                y.b c10 = io.grpc.y.e().d(inetSocketAddress).c(inetSocketAddress2);
                if (a10 == null) {
                    return c10.a();
                }
                y.b e10 = c10.e(a10.getUserName());
                if (a10.getPassword() != null) {
                    str = new String(a10.getPassword());
                }
                return e10.b(str).a();
            } catch (URISyntaxException e11) {
                f45841d.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e11);
                return null;
            }
        } catch (Throwable th2) {
            f45841d.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th2);
            return null;
        }
    }

    private static InetSocketAddress d(String str) {
        int i10;
        if (str == null) {
            return null;
        }
        String[] split = str.split(":", 2);
        if (split.length > 1) {
            i10 = Integer.parseInt(split[1]);
        } else {
            i10 = 80;
        }
        f45841d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        return new InetSocketAddress(split[0], i10);
    }

    @Override // io.grpc.v0
    public io.grpc.u0 a(SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return null;
        }
        if (this.f45846c != null) {
            return io.grpc.y.e().c(this.f45846c).d((InetSocketAddress) socketAddress).a();
        }
        return c((InetSocketAddress) socketAddress);
    }

    n1(com.google.common.base.u<ProxySelector> uVar, c cVar, String str) {
        this.f45844a = (com.google.common.base.u) com.google.common.base.o.n(uVar);
        this.f45845b = (c) com.google.common.base.o.n(cVar);
        if (str != null) {
            this.f45846c = d(str);
        } else {
            this.f45846c = null;
        }
    }
}
