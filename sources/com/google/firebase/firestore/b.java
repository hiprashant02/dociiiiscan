package com.google.firebase.firestore;

import com.google.firebase.firestore.model.r;
/* compiled from: CollectionReference.java */
/* loaded from: classes2.dex */
public class b extends Query {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(r rVar, FirebaseFirestore firebaseFirestore) {
        super(com.google.firebase.firestore.core.Query.b(rVar), firebaseFirestore);
        if (rVar.j() % 2 == 1) {
            return;
        }
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + rVar.c() + " has " + rVar.j());
    }

    public f a(String str) {
        xc.n.c(str, "Provided document path must not be null.");
        return f.f(this.f18644a.l().a(r.o(str)), this.f18645b);
    }
}
