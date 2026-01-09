package com.google.firebase.firestore.remote;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.util.AsyncQueue;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.f;
import io.grpc.p0;
/* compiled from: FirestoreChannel.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: g */
    private static final p0.g<String> f19219g;

    /* renamed from: h */
    private static final p0.g<String> f19220h;

    /* renamed from: i */
    private static final p0.g<String> f19221i;

    /* renamed from: j */
    private static volatile String f19222j;

    /* renamed from: a */
    private final AsyncQueue f19223a;

    /* renamed from: b */
    private final qc.a<qc.j> f19224b;

    /* renamed from: c */
    private final qc.a<String> f19225c;

    /* renamed from: d */
    private final p f19226d;

    /* renamed from: e */
    private final String f19227e;

    /* renamed from: f */
    private final wc.k f19228f;

    /* compiled from: FirestoreChannel.java */
    /* loaded from: classes2.dex */
    public class b<ReqT, RespT> extends io.grpc.w<ReqT, RespT> {

        /* renamed from: a */
        final /* synthetic */ io.grpc.f[] f19232a;

        /* renamed from: b */
        final /* synthetic */ Task f19233b;

        b(io.grpc.f[] fVarArr, Task task) {
            o.this = r1;
            this.f19232a = fVarArr;
            this.f19233b = task;
        }

        @Override // io.grpc.w, io.grpc.t0, io.grpc.f
        public void b() {
            if (this.f19232a[0] == null) {
                this.f19233b.addOnSuccessListener(o.this.f19223a.j(), new wc.c());
            } else {
                super.b();
            }
        }

        @Override // io.grpc.w, io.grpc.t0
        protected io.grpc.f<ReqT, RespT> f() {
            boolean z10;
            if (this.f19232a[0] != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "ClientCall used before onOpen() callback", new Object[0]);
            return this.f19232a[0];
        }
    }

    static {
        p0.d<String> dVar = p0.f46499e;
        f19219g = p0.g.e("x-goog-api-client", dVar);
        f19220h = p0.g.e("google-cloud-resource-prefix", dVar);
        f19221i = p0.g.e("x-goog-request-params", dVar);
        f19222j = "gl-java/";
    }

    public o(AsyncQueue asyncQueue, Context context, qc.a<qc.j> aVar, qc.a<String> aVar2, com.google.firebase.firestore.core.l lVar, wc.k kVar) {
        this.f19223a = asyncQueue;
        this.f19228f = kVar;
        this.f19224b = aVar;
        this.f19225c = aVar2;
        this.f19226d = new p(asyncQueue, context, lVar, new m(aVar, aVar2));
        com.google.firebase.firestore.model.f a10 = lVar.a();
        this.f19227e = String.format("projects/%s/databases/%s", a10.e(), a10.d());
    }

    private String c() {
        return String.format("%s fire/%s grpc/", f19222j, "24.3.1");
    }

    public /* synthetic */ void e(io.grpc.f[] fVarArr, q qVar, Task task) {
        io.grpc.f fVar = (io.grpc.f) task.getResult();
        fVarArr[0] = fVar;
        fVar.e(new a(qVar, fVarArr), f());
        qVar.b();
        fVarArr[0].c(1);
    }

    private p0 f() {
        p0 p0Var = new p0();
        p0Var.p(f19219g, c());
        p0Var.p(f19220h, this.f19227e);
        p0Var.p(f19221i, this.f19227e);
        wc.k kVar = this.f19228f;
        if (kVar != null) {
            kVar.a(p0Var);
        }
        return p0Var;
    }

    public static void h(String str) {
        f19222j = str;
    }

    public void d() {
        this.f19224b.b();
        this.f19225c.b();
    }

    public <ReqT, RespT> io.grpc.f<ReqT, RespT> g(MethodDescriptor<ReqT, RespT> methodDescriptor, q<RespT> qVar) {
        io.grpc.f[] fVarArr = {null};
        Task<io.grpc.f<ReqT, RespT>> i10 = this.f19226d.i(methodDescriptor);
        i10.addOnCompleteListener(this.f19223a.j(), new n(this, fVarArr, qVar));
        return new b(fVarArr, i10);
    }

    /* compiled from: FirestoreChannel.java */
    /* loaded from: classes2.dex */
    public class a extends f.a {

        /* renamed from: a */
        final /* synthetic */ q f19229a;

        /* renamed from: b */
        final /* synthetic */ io.grpc.f[] f19230b;

        a(q qVar, io.grpc.f[] fVarArr) {
            o.this = r1;
            this.f19229a = qVar;
            this.f19230b = fVarArr;
        }

        @Override // io.grpc.f.a
        public void a(Status status, p0 p0Var) {
            try {
                this.f19229a.a(status);
            } catch (Throwable th2) {
                o.this.f19223a.n(th2);
            }
        }

        @Override // io.grpc.f.a
        public void b(p0 p0Var) {
            try {
                this.f19229a.c(p0Var);
            } catch (Throwable th2) {
                o.this.f19223a.n(th2);
            }
        }

        @Override // io.grpc.f.a
        public void c(Object obj) {
            try {
                this.f19229a.d(obj);
                this.f19230b[0].c(1);
            } catch (Throwable th2) {
                o.this.f19223a.n(th2);
            }
        }

        @Override // io.grpc.f.a
        public void d() {
        }
    }
}
