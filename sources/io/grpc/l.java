package io.grpc;

import io.grpc.b;
import java.util.concurrent.Executor;
/* compiled from: CompositeCallCredentials.java */
/* loaded from: classes5.dex */
public final class l extends io.grpc.b {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.b f46266a;

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.b f46267b;

    /* compiled from: CompositeCallCredentials.java */
    /* loaded from: classes5.dex */
    private static final class a extends b.a {

        /* renamed from: a  reason: collision with root package name */
        private final b.a f46268a;

        /* renamed from: b  reason: collision with root package name */
        private final p0 f46269b;

        public a(b.a aVar, p0 p0Var) {
            this.f46268a = aVar;
            this.f46269b = p0Var;
        }

        @Override // io.grpc.b.a
        public void a(p0 p0Var) {
            com.google.common.base.o.o(p0Var, "headers");
            p0 p0Var2 = new p0();
            p0Var2.m(this.f46269b);
            p0Var2.m(p0Var);
            this.f46268a.a(p0Var2);
        }

        @Override // io.grpc.b.a
        public void b(Status status) {
            this.f46268a.b(status);
        }
    }

    /* compiled from: CompositeCallCredentials.java */
    /* loaded from: classes5.dex */
    private final class b extends b.a {

        /* renamed from: a  reason: collision with root package name */
        private final b.AbstractC0582b f46270a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f46271b;

        /* renamed from: c  reason: collision with root package name */
        private final b.a f46272c;

        /* renamed from: d  reason: collision with root package name */
        private final Context f46273d;

        public b(b.AbstractC0582b abstractC0582b, Executor executor, b.a aVar, Context context) {
            this.f46270a = abstractC0582b;
            this.f46271b = executor;
            this.f46272c = (b.a) com.google.common.base.o.o(aVar, "delegate");
            this.f46273d = (Context) com.google.common.base.o.o(context, "context");
        }

        @Override // io.grpc.b.a
        public void a(p0 p0Var) {
            com.google.common.base.o.o(p0Var, "headers");
            Context b10 = this.f46273d.b();
            try {
                l.this.f46267b.a(this.f46270a, this.f46271b, new a(this.f46272c, p0Var));
            } finally {
                this.f46273d.f(b10);
            }
        }

        @Override // io.grpc.b.a
        public void b(Status status) {
            this.f46272c.b(status);
        }
    }

    public l(io.grpc.b bVar, io.grpc.b bVar2) {
        this.f46266a = (io.grpc.b) com.google.common.base.o.o(bVar, "creds1");
        this.f46267b = (io.grpc.b) com.google.common.base.o.o(bVar2, "creds2");
    }

    @Override // io.grpc.b
    public void a(b.AbstractC0582b abstractC0582b, Executor executor, b.a aVar) {
        this.f46266a.a(abstractC0582b, executor, new b(abstractC0582b, executor, aVar, Context.e()));
    }
}
