package io.grpc;

import io.grpc.f;
import java.util.List;
/* compiled from: ClientInterceptors.java */
/* loaded from: classes5.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final f<Object, Object> f45302a = new a();

    /* compiled from: ClientInterceptors.java */
    /* loaded from: classes5.dex */
    private static class b extends d {

        /* renamed from: a  reason: collision with root package name */
        private final d f45303a;

        /* renamed from: b  reason: collision with root package name */
        private final g f45304b;

        /* synthetic */ b(d dVar, g gVar, h hVar) {
            this(dVar, gVar);
        }

        @Override // io.grpc.d
        public String a() {
            return this.f45303a.a();
        }

        @Override // io.grpc.d
        public <ReqT, RespT> f<ReqT, RespT> h(MethodDescriptor<ReqT, RespT> methodDescriptor, c cVar) {
            return this.f45304b.a(methodDescriptor, cVar, this.f45303a);
        }

        private b(d dVar, g gVar) {
            this.f45303a = dVar;
            this.f45304b = (g) com.google.common.base.o.o(gVar, "interceptor");
        }
    }

    public static d a(d dVar, List<? extends g> list) {
        com.google.common.base.o.o(dVar, "channel");
        for (g gVar : list) {
            dVar = new b(dVar, gVar, null);
        }
        return dVar;
    }

    /* compiled from: ClientInterceptors.java */
    /* loaded from: classes5.dex */
    class a extends f<Object, Object> {
        a() {
        }

        @Override // io.grpc.f
        public void b() {
        }

        @Override // io.grpc.f
        public void c(int i10) {
        }

        @Override // io.grpc.f
        public void d(Object obj) {
        }

        @Override // io.grpc.f
        public void a(String str, Throwable th2) {
        }

        @Override // io.grpc.f
        public void e(f.a<Object> aVar, p0 p0Var) {
        }
    }
}
