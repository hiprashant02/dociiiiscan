package io.grpc;

import io.grpc.a;
import io.grpc.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.concurrent.Immutable;
/* compiled from: LoadBalancer.java */
/* loaded from: classes5.dex */
public abstract class k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a.c<Map<String, ?>> f46248a = a.c.a("internal:health-checking-config");

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<u> f46249a;

        /* renamed from: b  reason: collision with root package name */
        private final io.grpc.a f46250b;

        /* renamed from: c  reason: collision with root package name */
        private final Object[][] f46251c;

        /* compiled from: LoadBalancer.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private List<u> f46252a;

            /* renamed from: b  reason: collision with root package name */
            private io.grpc.a f46253b = io.grpc.a.f45270c;

            /* renamed from: c  reason: collision with root package name */
            private Object[][] f46254c = (Object[][]) Array.newInstance(Object.class, 0, 2);

            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public <T> a c(Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, objArr.length, 2);
                this.f46254c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return this;
            }

            public b b() {
                return new b(this.f46252a, this.f46253b, this.f46254c);
            }

            public a d(u uVar) {
                this.f46252a = Collections.singletonList(uVar);
                return this;
            }

            public a e(List<u> list) {
                com.google.common.base.o.e(!list.isEmpty(), "addrs is empty");
                this.f46252a = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public a f(io.grpc.a aVar) {
                this.f46253b = (io.grpc.a) com.google.common.base.o.o(aVar, "attrs");
                return this;
            }
        }

        public static a c() {
            return new a();
        }

        public List<u> a() {
            return this.f46249a;
        }

        public io.grpc.a b() {
            return this.f46250b;
        }

        public a d() {
            return c().e(this.f46249a).f(this.f46250b).c(this.f46251c);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("addrs", this.f46249a).d("attrs", this.f46250b).d("customOptions", Arrays.deepToString(this.f46251c)).toString();
        }

        private b(List<u> list, io.grpc.a aVar, Object[][] objArr) {
            this.f46249a = (List) com.google.common.base.o.o(list, "addresses are not set");
            this.f46250b = (io.grpc.a) com.google.common.base.o.o(aVar, "attrs");
            this.f46251c = (Object[][]) com.google.common.base.o.o(objArr, "customOptions");
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class c {
        public abstract k0 a(d dVar);
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class d {
        public h a(b bVar) {
            throw new UnsupportedOperationException();
        }

        public ChannelLogger b() {
            throw new UnsupportedOperationException();
        }

        public y0 c() {
            throw new UnsupportedOperationException();
        }

        public void d() {
            throw new UnsupportedOperationException();
        }

        public abstract void e(ConnectivityState connectivityState, i iVar);
    }

    /* compiled from: LoadBalancer.java */
    @Immutable
    /* loaded from: classes5.dex */
    public static final class e {

        /* renamed from: e  reason: collision with root package name */
        private static final e f46255e = new e(null, null, Status.f45239f, false);

        /* renamed from: a  reason: collision with root package name */
        private final h f46256a;

        /* renamed from: b  reason: collision with root package name */
        private final j.a f46257b;

        /* renamed from: c  reason: collision with root package name */
        private final Status f46258c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f46259d;

        private e(h hVar, j.a aVar, Status status, boolean z10) {
            this.f46256a = hVar;
            this.f46257b = aVar;
            this.f46258c = (Status) com.google.common.base.o.o(status, "status");
            this.f46259d = z10;
        }

        public static e e(Status status) {
            com.google.common.base.o.e(!status.o(), "drop status shouldn't be OK");
            return new e(null, null, status, true);
        }

        public static e f(Status status) {
            com.google.common.base.o.e(!status.o(), "error status shouldn't be OK");
            return new e(null, null, status, false);
        }

        public static e g() {
            return f46255e;
        }

        public static e h(h hVar) {
            return i(hVar, null);
        }

        public static e i(h hVar, j.a aVar) {
            return new e((h) com.google.common.base.o.o(hVar, "subchannel"), aVar, Status.f45239f, false);
        }

        public Status a() {
            return this.f46258c;
        }

        public j.a b() {
            return this.f46257b;
        }

        public h c() {
            return this.f46256a;
        }

        public boolean d() {
            return this.f46259d;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (!com.google.common.base.k.a(this.f46256a, eVar.f46256a) || !com.google.common.base.k.a(this.f46258c, eVar.f46258c) || !com.google.common.base.k.a(this.f46257b, eVar.f46257b) || this.f46259d != eVar.f46259d) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46256a, this.f46258c, this.f46257b, Boolean.valueOf(this.f46259d));
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("subchannel", this.f46256a).d("streamTracerFactory", this.f46257b).d("status", this.f46258c).e("drop", this.f46259d).toString();
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class f {
        public abstract io.grpc.c a();

        public abstract p0 b();

        public abstract MethodDescriptor<?, ?> c();
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        private final List<u> f46260a;

        /* renamed from: b  reason: collision with root package name */
        private final io.grpc.a f46261b;

        /* renamed from: c  reason: collision with root package name */
        private final Object f46262c;

        /* compiled from: LoadBalancer.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private List<u> f46263a;

            /* renamed from: b  reason: collision with root package name */
            private io.grpc.a f46264b = io.grpc.a.f45270c;

            /* renamed from: c  reason: collision with root package name */
            private Object f46265c;

            a() {
            }

            public g a() {
                return new g(this.f46263a, this.f46264b, this.f46265c);
            }

            public a b(List<u> list) {
                this.f46263a = list;
                return this;
            }

            public a c(io.grpc.a aVar) {
                this.f46264b = aVar;
                return this;
            }

            public a d(Object obj) {
                this.f46265c = obj;
                return this;
            }
        }

        public static a d() {
            return new a();
        }

        public List<u> a() {
            return this.f46260a;
        }

        public io.grpc.a b() {
            return this.f46261b;
        }

        public Object c() {
            return this.f46262c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (!com.google.common.base.k.a(this.f46260a, gVar.f46260a) || !com.google.common.base.k.a(this.f46261b, gVar.f46261b) || !com.google.common.base.k.a(this.f46262c, gVar.f46262c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46260a, this.f46261b, this.f46262c);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("addresses", this.f46260a).d("attributes", this.f46261b).d("loadBalancingPolicyConfig", this.f46262c).toString();
        }

        private g(List<u> list, io.grpc.a aVar, Object obj) {
            this.f46260a = Collections.unmodifiableList(new ArrayList((Collection) com.google.common.base.o.o(list, "addresses")));
            this.f46261b = (io.grpc.a) com.google.common.base.o.o(aVar, "attributes");
            this.f46262c = obj;
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class h {
        public final u a() {
            List<u> b10 = b();
            boolean z10 = true;
            if (b10.size() != 1) {
                z10 = false;
            }
            com.google.common.base.o.w(z10, "%s does not have exactly one group", b10);
            return b10.get(0);
        }

        public List<u> b() {
            throw new UnsupportedOperationException();
        }

        public abstract io.grpc.a c();

        public Object d() {
            throw new UnsupportedOperationException();
        }

        public abstract void e();

        public abstract void f();

        public void g(j jVar) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public void h(List<u> list) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public interface j {
        void a(o oVar);
    }

    public boolean a() {
        return false;
    }

    public abstract void b(Status status);

    public abstract void c(g gVar);

    public abstract void e();

    /* compiled from: LoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class i {
        public abstract e a(f fVar);

        @Deprecated
        public void b() {
        }
    }

    public void d() {
    }
}
