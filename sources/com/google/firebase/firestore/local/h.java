package com.google.firebase.firestore.local;

import com.google.firebase.firestore.local.i;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f18927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i.b f18928b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.core.k0 f18929c;

    public /* synthetic */ h(i iVar, i.b bVar, com.google.firebase.firestore.core.k0 k0Var) {
        this.f18927a = iVar;
        this.f18928b = bVar;
        this.f18929c = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18927a.A(this.f18928b, this.f18929c);
    }
}
