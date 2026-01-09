package androidx.work.impl;

import androidx.work.q;
/* compiled from: OperationImpl.java */
/* loaded from: classes.dex */
public class q implements androidx.work.q {

    /* renamed from: c  reason: collision with root package name */
    private final androidx.lifecycle.t<q.b> f7191c = new androidx.lifecycle.t<>();

    /* renamed from: d  reason: collision with root package name */
    private final androidx.work.impl.utils.futures.b<q.b.c> f7192d = androidx.work.impl.utils.futures.b.s();

    public q() {
        a(androidx.work.q.f7329b);
    }

    public void a(q.b bVar) {
        this.f7191c.m(bVar);
        if (bVar instanceof q.b.c) {
            this.f7192d.o((q.b.c) bVar);
        } else if (bVar instanceof q.b.a) {
            this.f7192d.p(((q.b.a) bVar).a());
        }
    }
}
