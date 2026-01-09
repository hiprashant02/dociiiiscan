package com.google.firebase.firestore.core;
/* compiled from: ListenerRegistrationImpl.java */
/* loaded from: classes2.dex */
public class d0 implements com.google.firebase.firestore.l {

    /* renamed from: a  reason: collision with root package name */
    private final x f18693a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f18694b;

    /* renamed from: c  reason: collision with root package name */
    private final h<ViewSnapshot> f18695c;

    public d0(x xVar, g0 g0Var, h<ViewSnapshot> hVar) {
        this.f18693a = xVar;
        this.f18694b = g0Var;
        this.f18695c = hVar;
    }

    @Override // com.google.firebase.firestore.l
    public void remove() {
        this.f18695c.d();
        this.f18693a.u(this.f18694b);
    }
}
