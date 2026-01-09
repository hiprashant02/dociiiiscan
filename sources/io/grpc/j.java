package io.grpc;
/* compiled from: ClientStreamTracer.java */
/* loaded from: classes5.dex */
public abstract class j extends x0 {

    /* compiled from: ClientStreamTracer.java */
    /* loaded from: classes5.dex */
    public static abstract class a {
        public j a(b bVar, p0 p0Var) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* compiled from: ClientStreamTracer.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f46241a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46242b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f46243c;

        /* compiled from: ClientStreamTracer.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private c f46244a = c.f45281k;

            /* renamed from: b  reason: collision with root package name */
            private int f46245b;

            /* renamed from: c  reason: collision with root package name */
            private boolean f46246c;

            a() {
            }

            public b a() {
                return new b(this.f46244a, this.f46245b, this.f46246c);
            }

            public a b(c cVar) {
                this.f46244a = (c) com.google.common.base.o.o(cVar, "callOptions cannot be null");
                return this;
            }

            public a c(boolean z10) {
                this.f46246c = z10;
                return this;
            }

            public a d(int i10) {
                this.f46245b = i10;
                return this;
            }
        }

        b(c cVar, int i10, boolean z10) {
            this.f46241a = (c) com.google.common.base.o.o(cVar, "callOptions");
            this.f46242b = i10;
            this.f46243c = z10;
        }

        public static a a() {
            return new a();
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("callOptions", this.f46241a).b("previousAttempts", this.f46242b).e("isTransparentRetry", this.f46243c).toString();
        }
    }

    public void j() {
    }

    public void l() {
    }

    public void k(p0 p0Var) {
    }

    public void m(io.grpc.a aVar, p0 p0Var) {
    }
}
