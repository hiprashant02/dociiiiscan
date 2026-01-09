package com.google.firebase.firestore.core;

import com.google.firebase.firestore.FirebaseFirestoreException;
import java.util.concurrent.Executor;
/* compiled from: AsyncEventListener.java */
/* loaded from: classes2.dex */
public class h<T> implements com.google.firebase.firestore.g<T> {

    /* renamed from: a */
    private final Executor f18706a;

    /* renamed from: b */
    private final com.google.firebase.firestore.g<T> f18707b;

    /* renamed from: c */
    private volatile boolean f18708c = false;

    public h(Executor executor, com.google.firebase.firestore.g<T> gVar) {
        this.f18706a = executor;
        this.f18707b = gVar;
    }

    public /* synthetic */ void c(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        if (!this.f18708c) {
            this.f18707b.a(obj, firebaseFirestoreException);
        }
    }

    @Override // com.google.firebase.firestore.g
    public void a(T t10, FirebaseFirestoreException firebaseFirestoreException) {
        this.f18706a.execute(new g(this, t10, firebaseFirestoreException));
    }

    public void d() {
        this.f18708c = true;
    }
}
