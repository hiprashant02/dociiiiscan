package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.local.h2;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firestore.v1.ListenRequest;
import com.google.firestore.v1.ListenResponse;
import java.util.Map;
/* compiled from: WatchStream.java */
/* loaded from: classes2.dex */
public class y extends c<ListenRequest, ListenResponse, a> {

    /* renamed from: t  reason: collision with root package name */
    public static final com.google.protobuf.k f19291t = com.google.protobuf.k.EMPTY;

    /* renamed from: s  reason: collision with root package name */
    private final t f19292s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WatchStream.java */
    /* loaded from: classes2.dex */
    public interface a extends wc.o {
        void d(com.google.firebase.firestore.model.t tVar, WatchChange watchChange);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(o oVar, AsyncQueue asyncQueue, t tVar, a aVar) {
        super(oVar, ld.b.a(), asyncQueue, AsyncQueue.TimerId.LISTEN_STREAM_CONNECTION_BACKOFF, AsyncQueue.TimerId.LISTEN_STREAM_IDLE, AsyncQueue.TimerId.HEALTH_CHECK_TIMEOUT, aVar);
        this.f19292s = tVar;
    }

    public void A(h2 h2Var) {
        xc.b.d(m(), "Watching queries requires an open stream", new Object[0]);
        ListenRequest.b c10 = ListenRequest.j().d(this.f19292s.a()).c(this.f19292s.R(h2Var));
        Map<String, String> K = this.f19292s.K(h2Var);
        if (K != null) {
            c10.b(K);
        }
        x(c10.build());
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
    public /* bridge */ /* synthetic */ void u() {
        super.u();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void v() {
        super.v();
    }

    @Override // com.google.firebase.firestore.remote.c
    /* renamed from: y */
    public void r(ListenResponse listenResponse) {
        this.f19174l.f();
        WatchChange x10 = this.f19292s.x(listenResponse);
        ((a) this.f19175m).d(this.f19292s.w(listenResponse), x10);
    }

    public void z(int i10) {
        xc.b.d(m(), "Unwatching targets requires an open stream", new Object[0]);
        x(ListenRequest.j().d(this.f19292s.a()).e(i10).build());
    }
}
