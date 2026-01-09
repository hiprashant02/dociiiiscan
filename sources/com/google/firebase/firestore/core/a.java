package com.google.firebase.firestore.core;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.l f18682a;

    public /* synthetic */ a(com.google.firebase.firestore.l lVar) {
        this.f18682a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18682a.remove();
    }
}
