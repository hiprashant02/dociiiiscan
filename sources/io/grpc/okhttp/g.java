package io.grpc.okhttp;

import com.google.common.base.o;
import com.ironsource.ge;
import io.grpc.internal.GrpcUtil;
import io.grpc.okhttp.internal.Platform;
import io.grpc.okhttp.internal.Protocol;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OkHttpProtocolNegotiator.java */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f46410b = Logger.getLogger(g.class.getName());

    /* renamed from: c  reason: collision with root package name */
    private static final Platform f46411c = Platform.e();

    /* renamed from: d  reason: collision with root package name */
    private static g f46412d = d(g.class.getClassLoader());

    /* renamed from: a  reason: collision with root package name */
    protected final Platform f46413a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OkHttpProtocolNegotiator.java */
    /* loaded from: classes5.dex */
    public static final class a extends g {

        /* renamed from: e  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46414e;

        /* renamed from: f  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46415f;

        /* renamed from: g  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46416g;

        /* renamed from: h  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46417h;

        /* renamed from: i  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46418i;

        /* renamed from: j  reason: collision with root package name */
        private static final io.grpc.okhttp.internal.f<Socket> f46419j;

        /* renamed from: k  reason: collision with root package name */
        private static final Method f46420k;

        /* renamed from: l  reason: collision with root package name */
        private static final Method f46421l;

        /* renamed from: m  reason: collision with root package name */
        private static final Method f46422m;

        /* renamed from: n  reason: collision with root package name */
        private static final Method f46423n;

        /* renamed from: o  reason: collision with root package name */
        private static final Method f46424o;

        /* renamed from: p  reason: collision with root package name */
        private static final Method f46425p;

        /* renamed from: q  reason: collision with root package name */
        private static final Constructor<?> f46426q;

        static {
            Method method;
            Method method2;
            Method method3;
            Method method4;
            Method method5;
            Method method6;
            Class<?> cls = Boolean.TYPE;
            Constructor<?> constructor = null;
            f46414e = new io.grpc.okhttp.internal.f<>(null, "setUseSessionTickets", cls);
            f46415f = new io.grpc.okhttp.internal.f<>(null, "setHostname", String.class);
            f46416g = new io.grpc.okhttp.internal.f<>(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            f46417h = new io.grpc.okhttp.internal.f<>(null, "setAlpnProtocols", byte[].class);
            f46418i = new io.grpc.okhttp.internal.f<>(byte[].class, "getNpnSelectedProtocol", new Class[0]);
            f46419j = new io.grpc.okhttp.internal.f<>(null, "setNpnProtocols", byte[].class);
            try {
                method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                try {
                    method2 = SSLParameters.class.getMethod("getApplicationProtocols", new Class[0]);
                } catch (ClassNotFoundException e10) {
                    e = e10;
                    method2 = null;
                    method3 = method2;
                    method4 = method3;
                    g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f46422m = method;
                    f46423n = method2;
                    f46424o = method3;
                    f46420k = method4;
                    f46421l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f46425p = method6;
                    f46426q = constructor;
                } catch (NoSuchMethodException e11) {
                    e = e11;
                    method2 = null;
                    method3 = method2;
                    method4 = method3;
                    g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f46422m = method;
                    f46423n = method2;
                    f46424o = method3;
                    f46420k = method4;
                    f46421l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f46425p = method6;
                    f46426q = constructor;
                }
                try {
                    method3 = SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
                    try {
                        Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                        method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                        try {
                            method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                        } catch (ClassNotFoundException e12) {
                            e = e12;
                            g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                            f46422m = method;
                            f46423n = method2;
                            f46424o = method3;
                            f46420k = method4;
                            f46421l = method5;
                            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                            f46425p = method6;
                            f46426q = constructor;
                        } catch (NoSuchMethodException e13) {
                            e = e13;
                            g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                            f46422m = method;
                            f46423n = method2;
                            f46424o = method3;
                            f46420k = method4;
                            f46421l = method5;
                            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                            f46425p = method6;
                            f46426q = constructor;
                        }
                    } catch (ClassNotFoundException e14) {
                        e = e14;
                        method4 = null;
                    } catch (NoSuchMethodException e15) {
                        e = e15;
                        method4 = null;
                    }
                } catch (ClassNotFoundException e16) {
                    e = e16;
                    method3 = null;
                    method4 = method3;
                    g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f46422m = method;
                    f46423n = method2;
                    f46424o = method3;
                    f46420k = method4;
                    f46421l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f46425p = method6;
                    f46426q = constructor;
                } catch (NoSuchMethodException e17) {
                    e = e17;
                    method3 = null;
                    method4 = method3;
                    g.f46410b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f46422m = method;
                    f46423n = method2;
                    f46424o = method3;
                    f46420k = method4;
                    f46421l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f46425p = method6;
                    f46426q = constructor;
                }
            } catch (ClassNotFoundException e18) {
                e = e18;
                method = null;
                method2 = null;
            } catch (NoSuchMethodException e19) {
                e = e19;
                method = null;
                method2 = null;
            }
            f46422m = method;
            f46423n = method2;
            f46424o = method3;
            f46420k = method4;
            f46421l = method5;
            try {
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            } catch (ClassNotFoundException e20) {
                e = e20;
                method6 = null;
            } catch (NoSuchMethodException e21) {
                e = e21;
                method6 = null;
            }
            try {
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            } catch (ClassNotFoundException e22) {
                e = e22;
                g.f46410b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                f46425p = method6;
                f46426q = constructor;
            } catch (NoSuchMethodException e23) {
                e = e23;
                g.f46410b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                f46425p = method6;
                f46426q = constructor;
            }
            f46425p = method6;
            f46426q = constructor;
        }

        a(Platform platform) {
            super(platform);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
        @Override // io.grpc.okhttp.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected void c(javax.net.ssl.SSLSocket r9, java.lang.String r10, java.util.List<io.grpc.okhttp.internal.Protocol> r11) {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.g.a.c(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
        }

        @Override // io.grpc.okhttp.g
        public String f(SSLSocket sSLSocket) {
            Method method = f46424o;
            if (method != null) {
                try {
                    return (String) method.invoke(sSLSocket, new Object[0]);
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (InvocationTargetException e11) {
                    if (e11.getTargetException() instanceof UnsupportedOperationException) {
                        g.f46410b.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                    } else {
                        throw new RuntimeException(e11);
                    }
                }
            }
            if (this.f46413a.i() == Platform.TlsExtensionType.ALPN_AND_NPN) {
                try {
                    byte[] bArr = (byte[]) f46416g.f(sSLSocket, new Object[0]);
                    if (bArr != null) {
                        return new String(bArr, io.grpc.okhttp.internal.h.f46479b);
                    }
                } catch (Exception e12) {
                    g.f46410b.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e12);
                }
            }
            if (this.f46413a.i() != Platform.TlsExtensionType.NONE) {
                try {
                    byte[] bArr2 = (byte[]) f46418i.f(sSLSocket, new Object[0]);
                    if (bArr2 != null) {
                        return new String(bArr2, io.grpc.okhttp.internal.h.f46479b);
                    }
                    return null;
                } catch (Exception e13) {
                    g.f46410b.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e13);
                    return null;
                }
            }
            return null;
        }

        @Override // io.grpc.okhttp.g
        public String h(SSLSocket sSLSocket, String str, List<Protocol> list) {
            String f10 = f(sSLSocket);
            if (f10 == null) {
                return super.h(sSLSocket, str, list);
            }
            return f10;
        }
    }

    g(Platform platform) {
        this.f46413a = (Platform) o.o(platform, ge.G);
    }

    static g d(ClassLoader classLoader) {
        boolean z10;
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e10) {
            f46410b.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e10);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e11) {
                f46410b.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e11);
                z10 = false;
            }
        }
        z10 = true;
        if (z10) {
            return new a(f46411c);
        }
        return new g(f46411c);
    }

    public static g e() {
        return f46412d;
    }

    static boolean g(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            GrpcUtil.c(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] i(List<Protocol> list) {
        ArrayList arrayList = new ArrayList();
        for (Protocol protocol : list) {
            arrayList.add(protocol.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    protected void c(SSLSocket sSLSocket, String str, List<Protocol> list) {
        this.f46413a.c(sSLSocket, str, list);
    }

    public String f(SSLSocket sSLSocket) {
        return this.f46413a.h(sSLSocket);
    }

    public String h(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (list != null) {
            c(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String f10 = f(sSLSocket);
            if (f10 != null) {
                return f10;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            this.f46413a.a(sSLSocket);
        }
    }
}
