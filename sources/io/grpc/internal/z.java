package io.grpc.internal;

import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.e1;
import io.grpc.k0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DelayedClientTransport.java */
/* loaded from: classes5.dex */
public final class z implements e1 {

    /* renamed from: c  reason: collision with root package name */
    private final Executor f46218c;

    /* renamed from: d  reason: collision with root package name */
    private final io.grpc.y0 f46219d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f46220e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f46221f;

    /* renamed from: g  reason: collision with root package name */
    private Runnable f46222g;

    /* renamed from: h  reason: collision with root package name */
    private e1.a f46223h;

    /* renamed from: j  reason: collision with root package name */
    private Status f46225j;

    /* renamed from: k  reason: collision with root package name */
    private k0.i f46226k;

    /* renamed from: l  reason: collision with root package name */
    private long f46227l;

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.d0 f46216a = io.grpc.d0.a(z.class, null);

    /* renamed from: b  reason: collision with root package name */
    private final Object f46217b = new Object();

    /* renamed from: i  reason: collision with root package name */
    private Collection<e> f46224i = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e1.a f46228a;

        a(e1.a aVar) {
            this.f46228a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f46228a.c(true);
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes5.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e1.a f46230a;

        b(e1.a aVar) {
            this.f46230a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f46230a.c(false);
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e1.a f46232a;

        c(e1.a aVar) {
            this.f46232a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f46232a.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes5.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f46234a;

        d(Status status) {
            this.f46234a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.f46223h.a(this.f46234a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes5.dex */
    public class e extends a0 {

        /* renamed from: j  reason: collision with root package name */
        private final k0.f f46236j;

        /* renamed from: k  reason: collision with root package name */
        private final Context f46237k;

        /* renamed from: l  reason: collision with root package name */
        private final io.grpc.j[] f46238l;

        /* synthetic */ e(z zVar, k0.f fVar, io.grpc.j[] jVarArr, a aVar) {
            this(fVar, jVarArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable A(r rVar) {
            Context b10 = this.f46237k.b();
            try {
                q e10 = rVar.e(this.f46236j.c(), this.f46236j.b(), this.f46236j.a(), this.f46238l);
                this.f46237k.f(b10);
                return w(e10);
            } catch (Throwable th2) {
                this.f46237k.f(b10);
                throw th2;
            }
        }

        @Override // io.grpc.internal.a0, io.grpc.internal.q
        public void e(Status status) {
            super.e(status);
            synchronized (z.this.f46217b) {
                if (z.this.f46222g != null) {
                    boolean remove = z.this.f46224i.remove(this);
                    if (!z.this.q() && remove) {
                        z.this.f46219d.b(z.this.f46221f);
                        if (z.this.f46225j != null) {
                            z.this.f46219d.b(z.this.f46222g);
                            z.this.f46222g = null;
                        }
                    }
                }
            }
            z.this.f46219d.a();
        }

        @Override // io.grpc.internal.a0, io.grpc.internal.q
        public void k(t0 t0Var) {
            if (this.f46236j.a().j()) {
                t0Var.a("wait_for_ready");
            }
            super.k(t0Var);
        }

        @Override // io.grpc.internal.a0
        protected void u(Status status) {
            for (io.grpc.j jVar : this.f46238l) {
                jVar.i(status);
            }
        }

        private e(k0.f fVar, io.grpc.j[] jVarArr) {
            this.f46237k = Context.e();
            this.f46236j = fVar;
            this.f46238l = jVarArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(Executor executor, io.grpc.y0 y0Var) {
        this.f46218c = executor;
        this.f46219d = y0Var;
    }

    private e o(k0.f fVar, io.grpc.j[] jVarArr) {
        e eVar = new e(this, fVar, jVarArr, null);
        this.f46224i.add(eVar);
        if (p() == 1) {
            this.f46219d.b(this.f46220e);
        }
        return eVar;
    }

    @Override // io.grpc.internal.e1
    public final void b(Status status) {
        Collection<e> collection;
        Runnable runnable;
        f(status);
        synchronized (this.f46217b) {
            collection = this.f46224i;
            runnable = this.f46222g;
            this.f46222g = null;
            if (!collection.isEmpty()) {
                this.f46224i = Collections.emptyList();
            }
        }
        if (runnable != null) {
            for (e eVar : collection) {
                Runnable w10 = eVar.w(new d0(status, ClientStreamListener.RpcProgress.REFUSED, eVar.f46238l));
                if (w10 != null) {
                    w10.run();
                }
            }
            this.f46219d.execute(runnable);
        }
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        return this.f46216a;
    }

    @Override // io.grpc.internal.r
    public final q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
        q d0Var;
        try {
            m1 m1Var = new m1(methodDescriptor, p0Var, cVar);
            k0.i iVar = null;
            long j10 = -1;
            while (true) {
                synchronized (this.f46217b) {
                    if (this.f46225j != null) {
                        d0Var = new d0(this.f46225j, jVarArr);
                        break;
                    }
                    k0.i iVar2 = this.f46226k;
                    if (iVar2 == null) {
                        d0Var = o(m1Var, jVarArr);
                        break;
                    } else if (iVar != null && j10 == this.f46227l) {
                        d0Var = o(m1Var, jVarArr);
                        break;
                    } else {
                        j10 = this.f46227l;
                        r j11 = GrpcUtil.j(iVar2.a(m1Var), cVar.j());
                        if (j11 != null) {
                            d0Var = j11.e(m1Var.c(), m1Var.b(), m1Var.a(), jVarArr);
                            break;
                        }
                        iVar = iVar2;
                    }
                }
            }
            return d0Var;
        } finally {
            this.f46219d.a();
        }
    }

    @Override // io.grpc.internal.e1
    public final void f(Status status) {
        Runnable runnable;
        synchronized (this.f46217b) {
            if (this.f46225j != null) {
                return;
            }
            this.f46225j = status;
            this.f46219d.b(new d(status));
            if (!q() && (runnable = this.f46222g) != null) {
                this.f46219d.b(runnable);
                this.f46222g = null;
            }
            this.f46219d.a();
        }
    }

    @Override // io.grpc.internal.e1
    public final Runnable g(e1.a aVar) {
        this.f46223h = aVar;
        this.f46220e = new a(aVar);
        this.f46221f = new b(aVar);
        this.f46222g = new c(aVar);
        return null;
    }

    final int p() {
        int size;
        synchronized (this.f46217b) {
            size = this.f46224i.size();
        }
        return size;
    }

    public final boolean q() {
        boolean z10;
        synchronized (this.f46217b) {
            if (!this.f46224i.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r(k0.i iVar) {
        Runnable runnable;
        synchronized (this.f46217b) {
            this.f46226k = iVar;
            this.f46227l++;
            if (iVar != null && q()) {
                ArrayList arrayList = new ArrayList(this.f46224i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    e eVar = (e) it2.next();
                    k0.e a10 = iVar.a(eVar.f46236j);
                    io.grpc.c a11 = eVar.f46236j.a();
                    r j10 = GrpcUtil.j(a10, a11.j());
                    if (j10 != null) {
                        Executor executor = this.f46218c;
                        if (a11.e() != null) {
                            executor = a11.e();
                        }
                        Runnable A = eVar.A(j10);
                        if (A != null) {
                            executor.execute(A);
                        }
                        arrayList2.add(eVar);
                    }
                }
                synchronized (this.f46217b) {
                    if (!q()) {
                        return;
                    }
                    this.f46224i.removeAll(arrayList2);
                    if (this.f46224i.isEmpty()) {
                        this.f46224i = new LinkedHashSet();
                    }
                    if (!q()) {
                        this.f46219d.b(this.f46221f);
                        if (this.f46225j != null && (runnable = this.f46222g) != null) {
                            this.f46219d.b(runnable);
                            this.f46222g = null;
                        }
                    }
                    this.f46219d.a();
                }
            }
        }
    }
}
