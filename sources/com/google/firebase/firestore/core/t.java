package com.google.firebase.firestore.core;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f18798a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.model.k f18799b;

    public /* synthetic */ t(x xVar, com.google.firebase.firestore.model.k kVar) {
        this.f18798a = xVar;
        this.f18799b = kVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        com.google.firebase.firestore.model.h m10;
        m10 = this.f18798a.m(this.f18799b);
        return m10;
    }
}
