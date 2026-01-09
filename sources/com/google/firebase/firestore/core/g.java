package com.google.firebase.firestore.core;

import com.google.firebase.firestore.FirebaseFirestoreException;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f18697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18698b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestoreException f18699c;

    public /* synthetic */ g(h hVar, Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        this.f18697a = hVar;
        this.f18698b = obj;
        this.f18699c = firebaseFirestoreException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b(this.f18697a, this.f18698b, this.f18699c);
    }
}
