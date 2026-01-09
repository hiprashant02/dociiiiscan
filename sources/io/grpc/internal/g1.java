package io.grpc.internal;

import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.b;
/* compiled from: MetadataApplierImpl.java */
/* loaded from: classes5.dex */
final class g1 extends b.a {

    /* renamed from: a  reason: collision with root package name */
    private final r f45752a;

    /* renamed from: b  reason: collision with root package name */
    private final MethodDescriptor<?, ?> f45753b;

    /* renamed from: c  reason: collision with root package name */
    private final io.grpc.p0 f45754c;

    /* renamed from: d  reason: collision with root package name */
    private final io.grpc.c f45755d;

    /* renamed from: f  reason: collision with root package name */
    private final a f45757f;

    /* renamed from: g  reason: collision with root package name */
    private final io.grpc.j[] f45758g;

    /* renamed from: i  reason: collision with root package name */
    private q f45760i;

    /* renamed from: j  reason: collision with root package name */
    boolean f45761j;

    /* renamed from: k  reason: collision with root package name */
    a0 f45762k;

    /* renamed from: h  reason: collision with root package name */
    private final Object f45759h = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final Context f45756e = Context.e();

    /* compiled from: MetadataApplierImpl.java */
    /* loaded from: classes5.dex */
    public interface a {
        void onComplete();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g1(r rVar, MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, a aVar, io.grpc.j[] jVarArr) {
        this.f45752a = rVar;
        this.f45753b = methodDescriptor;
        this.f45754c = p0Var;
        this.f45755d = cVar;
        this.f45757f = aVar;
        this.f45758g = jVarArr;
    }

    private void c(q qVar) {
        boolean z10;
        boolean z11 = true;
        com.google.common.base.o.u(!this.f45761j, "already finalized");
        this.f45761j = true;
        synchronized (this.f45759h) {
            if (this.f45760i == null) {
                this.f45760i = qVar;
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            this.f45757f.onComplete();
            return;
        }
        if (this.f45762k == null) {
            z11 = false;
        }
        com.google.common.base.o.u(z11, "delayedStream is null");
        Runnable w10 = this.f45762k.w(qVar);
        if (w10 != null) {
            w10.run();
        }
        this.f45757f.onComplete();
    }

    @Override // io.grpc.b.a
    public void a(io.grpc.p0 p0Var) {
        com.google.common.base.o.u(!this.f45761j, "apply() or fail() already called");
        com.google.common.base.o.o(p0Var, "headers");
        this.f45754c.m(p0Var);
        Context b10 = this.f45756e.b();
        try {
            q e10 = this.f45752a.e(this.f45753b, this.f45754c, this.f45755d, this.f45758g);
            this.f45756e.f(b10);
            c(e10);
        } catch (Throwable th2) {
            this.f45756e.f(b10);
            throw th2;
        }
    }

    @Override // io.grpc.b.a
    public void b(Status status) {
        com.google.common.base.o.e(!status.o(), "Cannot fail with OK status");
        com.google.common.base.o.u(!this.f45761j, "apply() or fail() already called");
        c(new d0(status, this.f45758g));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q d() {
        synchronized (this.f45759h) {
            q qVar = this.f45760i;
            if (qVar == null) {
                a0 a0Var = new a0();
                this.f45762k = a0Var;
                this.f45760i = a0Var;
                return a0Var;
            }
            return qVar;
        }
    }
}
