package io.grpc.internal;

import io.grpc.ChannelLogger;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: ClientTransportFactory.java */
/* loaded from: classes5.dex */
public interface s extends Closeable {

    /* compiled from: ClientTransportFactory.java */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f45944a = "unknown-authority";

        /* renamed from: b  reason: collision with root package name */
        private io.grpc.a f45945b = io.grpc.a.f45270c;

        /* renamed from: c  reason: collision with root package name */
        private String f45946c;

        /* renamed from: d  reason: collision with root package name */
        private io.grpc.y f45947d;

        public String a() {
            return this.f45944a;
        }

        public io.grpc.a b() {
            return this.f45945b;
        }

        public io.grpc.y c() {
            return this.f45947d;
        }

        public String d() {
            return this.f45946c;
        }

        public a e(String str) {
            this.f45944a = (String) com.google.common.base.o.o(str, "authority");
            return this;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f45944a.equals(aVar.f45944a) || !this.f45945b.equals(aVar.f45945b) || !com.google.common.base.k.a(this.f45946c, aVar.f45946c) || !com.google.common.base.k.a(this.f45947d, aVar.f45947d)) {
                return false;
            }
            return true;
        }

        public a f(io.grpc.a aVar) {
            com.google.common.base.o.o(aVar, "eagAttributes");
            this.f45945b = aVar;
            return this;
        }

        public a g(io.grpc.y yVar) {
            this.f45947d = yVar;
            return this;
        }

        public a h(String str) {
            this.f45946c = str;
            return this;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f45944a, this.f45945b, this.f45946c, this.f45947d);
        }
    }

    u M0(SocketAddress socketAddress, a aVar, ChannelLogger channelLogger);

    ScheduledExecutorService b0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();
}
