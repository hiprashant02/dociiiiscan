package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firestore.v1.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: WriteStream.java */
/* loaded from: classes2.dex */
public class z extends c<com.google.firestore.v1.j, com.google.firestore.v1.k, a> {

    /* renamed from: v  reason: collision with root package name */
    public static final com.google.protobuf.k f19293v = com.google.protobuf.k.EMPTY;

    /* renamed from: s  reason: collision with root package name */
    private final t f19294s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f19295t;

    /* renamed from: u  reason: collision with root package name */
    private com.google.protobuf.k f19296u;

    /* compiled from: WriteStream.java */
    /* loaded from: classes2.dex */
    public interface a extends wc.o {
        void c(com.google.firebase.firestore.model.t tVar, List<uc.i> list);

        void e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(o oVar, AsyncQueue asyncQueue, t tVar, a aVar) {
        super(oVar, ld.b.b(), asyncQueue, AsyncQueue.TimerId.WRITE_STREAM_CONNECTION_BACKOFF, AsyncQueue.TimerId.WRITE_STREAM_IDLE, AsyncQueue.TimerId.HEALTH_CHECK_TIMEOUT, aVar);
        this.f19295t = false;
        this.f19296u = f19293v;
        this.f19294s = tVar;
    }

    @Override // com.google.firebase.firestore.remote.c
    /* renamed from: A */
    public void r(com.google.firestore.v1.k kVar) {
        this.f19296u = kVar.e();
        if (!this.f19295t) {
            this.f19295t = true;
            ((a) this.f19175m).e();
            return;
        }
        this.f19174l.f();
        com.google.firebase.firestore.model.t v10 = this.f19294s.v(kVar.c());
        int g10 = kVar.g();
        ArrayList arrayList = new ArrayList(g10);
        for (int i10 = 0; i10 < g10; i10++) {
            arrayList.add(this.f19294s.m(kVar.f(i10), v10));
        }
        ((a) this.f19175m).c(v10, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(com.google.protobuf.k kVar) {
        this.f19296u = (com.google.protobuf.k) xc.n.b(kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        xc.b.d(m(), "Writing handshake requires an opened stream", new Object[0]);
        xc.b.d(!this.f19295t, "Handshake already completed", new Object[0]);
        x(com.google.firestore.v1.j.i().c(this.f19294s.a()).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(List<uc.f> list) {
        xc.b.d(m(), "Writing mutations requires an opened stream", new Object[0]);
        xc.b.d(this.f19295t, "Handshake must be complete before writing mutations", new Object[0]);
        j.b i10 = com.google.firestore.v1.j.i();
        for (uc.f fVar : list) {
            i10.b(this.f19294s.L(fVar));
        }
        i10.d(this.f19296u);
        x(i10.build());
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void l() {
        super.l();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    @Override // com.google.firebase.firestore.remote.c
    public void u() {
        this.f19295t = false;
        super.u();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void v() {
        super.v();
    }

    @Override // com.google.firebase.firestore.remote.c
    protected void w() {
        if (this.f19295t) {
            D(Collections.emptyList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.protobuf.k y() {
        return this.f19296u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        return this.f19295t;
    }
}
