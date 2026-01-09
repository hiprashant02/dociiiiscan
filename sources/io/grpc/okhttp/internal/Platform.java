package io.grpc.okhttp.internal;

import com.google.android.gms.security.ProviderInstaller;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public class Platform {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f46428b = Logger.getLogger(Platform.class.getName());

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f46429c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};

    /* renamed from: d  reason: collision with root package name */
    private static final Platform f46430d = d();

    /* renamed from: a  reason: collision with root package name */
    private final Provider f46431a;

    /* loaded from: classes5.dex */
    public enum TlsExtensionType {
        ALPN_AND_NPN,
        NPN,
        NONE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements PrivilegedExceptionAction<Method> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a */
        public Method run() {
            return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class b implements PrivilegedExceptionAction<Method> {
        b() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a */
        public Method run() {
            return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class c implements PrivilegedExceptionAction<Method> {
        c() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a */
        public Method run() {
            return SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class d extends Platform {

        /* renamed from: e  reason: collision with root package name */
        private final io.grpc.okhttp.internal.f<Socket> f46432e;

        /* renamed from: f  reason: collision with root package name */
        private final io.grpc.okhttp.internal.f<Socket> f46433f;

        /* renamed from: g  reason: collision with root package name */
        private final Method f46434g;

        /* renamed from: h  reason: collision with root package name */
        private final Method f46435h;

        /* renamed from: i  reason: collision with root package name */
        private final io.grpc.okhttp.internal.f<Socket> f46436i;

        /* renamed from: j  reason: collision with root package name */
        private final io.grpc.okhttp.internal.f<Socket> f46437j;

        /* renamed from: k  reason: collision with root package name */
        private final TlsExtensionType f46438k;

        public d(io.grpc.okhttp.internal.f<Socket> fVar, io.grpc.okhttp.internal.f<Socket> fVar2, Method method, Method method2, io.grpc.okhttp.internal.f<Socket> fVar3, io.grpc.okhttp.internal.f<Socket> fVar4, Provider provider, TlsExtensionType tlsExtensionType) {
            super(provider);
            this.f46432e = fVar;
            this.f46433f = fVar2;
            this.f46434g = method;
            this.f46435h = method2;
            this.f46436i = fVar3;
            this.f46437j = fVar4;
            this.f46438k = tlsExtensionType;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public void c(SSLSocket sSLSocket, String str, List<Protocol> list) {
            if (str != null) {
                this.f46432e.e(sSLSocket, Boolean.TRUE);
                this.f46433f.e(sSLSocket, str);
            }
            if (this.f46437j.g(sSLSocket)) {
                this.f46437j.f(sSLSocket, Platform.b(list));
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public String h(SSLSocket sSLSocket) {
            byte[] bArr;
            if (!this.f46436i.g(sSLSocket) || (bArr = (byte[]) this.f46436i.f(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, h.f46479b);
        }

        @Override // io.grpc.okhttp.internal.Platform
        public TlsExtensionType i() {
            return this.f46438k;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class e extends Platform {

        /* renamed from: e  reason: collision with root package name */
        private final Method f46439e;

        /* renamed from: f  reason: collision with root package name */
        private final Method f46440f;

        /* synthetic */ e(Provider provider, Method method, Method method2, a aVar) {
            this(provider, method, method2);
        }

        @Override // io.grpc.okhttp.internal.Platform
        public void c(SSLSocket sSLSocket, String str, List<Protocol> list) {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            for (Protocol protocol : list) {
                if (protocol != Protocol.HTTP_1_0) {
                    arrayList.add(protocol.toString());
                }
            }
            try {
                this.f46439e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
                sSLSocket.setSSLParameters(sSLParameters);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public String h(SSLSocket sSLSocket) {
            try {
                return (String) this.f46440f.invoke(sSLSocket, new Object[0]);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public TlsExtensionType i() {
            return TlsExtensionType.ALPN_AND_NPN;
        }

        private e(Provider provider, Method method, Method method2) {
            super(provider);
            this.f46439e = method;
            this.f46440f = method2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class f extends Platform {

        /* renamed from: e  reason: collision with root package name */
        private final Method f46441e;

        /* renamed from: f  reason: collision with root package name */
        private final Method f46442f;

        /* renamed from: g  reason: collision with root package name */
        private final Method f46443g;

        /* renamed from: h  reason: collision with root package name */
        private final Class<?> f46444h;

        /* renamed from: i  reason: collision with root package name */
        private final Class<?> f46445i;

        public f(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2, Provider provider) {
            super(provider);
            this.f46441e = method;
            this.f46442f = method2;
            this.f46443g = method3;
            this.f46444h = cls;
            this.f46445i = cls2;
        }

        @Override // io.grpc.okhttp.internal.Platform
        public void a(SSLSocket sSLSocket) {
            try {
                this.f46443g.invoke(null, sSLSocket);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e10) {
                Platform.f46428b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e10);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public void c(SSLSocket sSLSocket, String str, List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Protocol protocol = list.get(i10);
                if (protocol != Protocol.HTTP_1_0) {
                    arrayList.add(protocol.toString());
                }
            }
            try {
                this.f46441e.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f46444h, this.f46445i}, new g(arrayList)));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public String h(SSLSocket sSLSocket) {
            try {
                g gVar = (g) Proxy.getInvocationHandler(this.f46442f.invoke(null, sSLSocket));
                if (!gVar.f46447b && gVar.f46448c == null) {
                    Platform.f46428b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                } else if (!gVar.f46447b) {
                    return gVar.f46448c;
                } else {
                    return null;
                }
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                throw new AssertionError();
            }
        }

        @Override // io.grpc.okhttp.internal.Platform
        public TlsExtensionType i() {
            return TlsExtensionType.ALPN_AND_NPN;
        }
    }

    /* loaded from: classes5.dex */
    private static class g implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f46446a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f46447b;

        /* renamed from: c  reason: collision with root package name */
        private String f46448c;

        public g(List<String> list) {
            this.f46446a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = h.f46478a;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f46447b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f46446a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof List) {
                        List list = (List) obj2;
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            if (this.f46446a.contains(list.get(i10))) {
                                String str = (String) list.get(i10);
                                this.f46448c = str;
                                return str;
                            }
                        }
                        String str2 = this.f46446a.get(0);
                        this.f46448c = str2;
                        return str2;
                    }
                }
                if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                    this.f46448c = (String) objArr[0];
                    return null;
                }
                return method.invoke(this, objArr);
            }
        }
    }

    public Platform(Provider provider) {
        this.f46431a = provider;
    }

    public static byte[] b(List<Protocol> list) {
        okio.e eVar = new okio.e();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Protocol protocol = list.get(i10);
            if (protocol != Protocol.HTTP_1_0) {
                eVar.writeByte(protocol.toString().length());
                eVar.Q(protocol.toString());
            }
        }
        return eVar.t0();
    }

    private static Platform d() {
        Method method;
        Method method2;
        TlsExtensionType tlsExtensionType;
        Class<?> cls;
        Provider f10 = f();
        if (f10 != null) {
            io.grpc.okhttp.internal.f fVar = new io.grpc.okhttp.internal.f(null, "setUseSessionTickets", Boolean.TYPE);
            io.grpc.okhttp.internal.f fVar2 = new io.grpc.okhttp.internal.f(null, "setHostname", String.class);
            io.grpc.okhttp.internal.f fVar3 = new io.grpc.okhttp.internal.f(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            io.grpc.okhttp.internal.f fVar4 = new io.grpc.okhttp.internal.f(null, "setAlpnProtocols", byte[].class);
            try {
                cls = Class.forName("android.net.TrafficStats");
                method = cls.getMethod("tagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                method = null;
            }
            try {
                method2 = cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method2 = null;
                if (f10.getName().equals(ProviderInstaller.PROVIDER_NAME)) {
                }
                tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
                return new d(fVar, fVar2, method, method2, fVar3, fVar4, f10, tlsExtensionType);
            }
            if (f10.getName().equals(ProviderInstaller.PROVIDER_NAME) && !f10.getName().equals("Conscrypt") && !f10.getName().equals("Ssl_Guard")) {
                if (k()) {
                    tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
                } else if (j()) {
                    tlsExtensionType = TlsExtensionType.NPN;
                } else {
                    tlsExtensionType = TlsExtensionType.NONE;
                }
            } else {
                tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
            }
            return new d(fVar, fVar2, method, method2, fVar3, fVar4, f10, tlsExtensionType);
        }
        try {
            Provider provider = SSLContext.getDefault().getProvider();
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS", provider);
                sSLContext.init(null, null, null);
                ((Method) AccessController.doPrivileged(new a())).invoke(sSLContext.createSSLEngine(), new Object[0]);
                return new e(provider, (Method) AccessController.doPrivileged(new b()), (Method) AccessController.doPrivileged(new c()), null);
            } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused3) {
                try {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
                    return new f(cls2.getMethod("put", SSLSocket.class, cls3), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider);
                } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    return new Platform(provider);
                }
            }
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static Platform e() {
        return f46430d;
    }

    private static Provider f() {
        Provider[] providers;
        String[] strArr;
        for (Provider provider : Security.getProviders()) {
            for (String str : f46429c) {
                if (str.equals(provider.getClass().getName())) {
                    f46428b.log(Level.FINE, "Found registered provider {0}", str);
                    return provider;
                }
            }
        }
        f46428b.log(Level.WARNING, "Unable to find Conscrypt");
        return null;
    }

    private static boolean j() {
        try {
            Platform.class.getClassLoader().loadClass("android.app.ActivityOptions");
            return true;
        } catch (ClassNotFoundException e10) {
            f46428b.log(Level.FINE, "Can't find class", (Throwable) e10);
            return false;
        }
    }

    private static boolean k() {
        try {
            Platform.class.getClassLoader().loadClass("android.net.Network");
            return true;
        } catch (ClassNotFoundException e10) {
            f46428b.log(Level.FINE, "Can't find class", (Throwable) e10);
            return false;
        }
    }

    public Provider g() {
        return this.f46431a;
    }

    public String h(SSLSocket sSLSocket) {
        return null;
    }

    public TlsExtensionType i() {
        return TlsExtensionType.NONE;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List<Protocol> list) {
    }
}
