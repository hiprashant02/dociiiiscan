package io.grpc;

import com.google.common.base.i;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
/* compiled from: HttpConnectProxiedSocketAddress.java */
/* loaded from: classes5.dex */
public final class y extends u0 {

    /* renamed from: a  reason: collision with root package name */
    private final SocketAddress f46570a;

    /* renamed from: b  reason: collision with root package name */
    private final InetSocketAddress f46571b;

    /* renamed from: c  reason: collision with root package name */
    private final String f46572c;

    /* renamed from: d  reason: collision with root package name */
    private final String f46573d;

    /* compiled from: HttpConnectProxiedSocketAddress.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private SocketAddress f46574a;

        /* renamed from: b  reason: collision with root package name */
        private InetSocketAddress f46575b;

        /* renamed from: c  reason: collision with root package name */
        private String f46576c;

        /* renamed from: d  reason: collision with root package name */
        private String f46577d;

        public y a() {
            return new y(this.f46574a, this.f46575b, this.f46576c, this.f46577d);
        }

        public b b(String str) {
            this.f46577d = str;
            return this;
        }

        public b c(SocketAddress socketAddress) {
            this.f46574a = (SocketAddress) com.google.common.base.o.o(socketAddress, "proxyAddress");
            return this;
        }

        public b d(InetSocketAddress inetSocketAddress) {
            this.f46575b = (InetSocketAddress) com.google.common.base.o.o(inetSocketAddress, "targetAddress");
            return this;
        }

        public b e(String str) {
            this.f46576c = str;
            return this;
        }

        private b() {
        }
    }

    public static b e() {
        return new b();
    }

    public String a() {
        return this.f46573d;
    }

    public SocketAddress b() {
        return this.f46570a;
    }

    public InetSocketAddress c() {
        return this.f46571b;
    }

    public String d() {
        return this.f46572c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (!com.google.common.base.k.a(this.f46570a, yVar.f46570a) || !com.google.common.base.k.a(this.f46571b, yVar.f46571b) || !com.google.common.base.k.a(this.f46572c, yVar.f46572c) || !com.google.common.base.k.a(this.f46573d, yVar.f46573d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return com.google.common.base.k.b(this.f46570a, this.f46571b, this.f46572c, this.f46573d);
    }

    public String toString() {
        boolean z10;
        i.b d10 = com.google.common.base.i.c(this).d("proxyAddr", this.f46570a).d("targetAddr", this.f46571b).d("username", this.f46572c);
        if (this.f46573d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return d10.e("hasPassword", z10).toString();
    }

    private y(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        com.google.common.base.o.o(socketAddress, "proxyAddress");
        com.google.common.base.o.o(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            com.google.common.base.o.w(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.f46570a = socketAddress;
        this.f46571b = inetSocketAddress;
        this.f46572c = str;
        this.f46573d = str2;
    }
}
