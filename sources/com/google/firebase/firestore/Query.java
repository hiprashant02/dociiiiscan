package com.google.firebase.firestore;
/* loaded from: classes2.dex */
public class Query {

    /* renamed from: a  reason: collision with root package name */
    final com.google.firebase.firestore.core.Query f18644a;

    /* renamed from: b  reason: collision with root package name */
    final FirebaseFirestore f18645b;

    /* loaded from: classes2.dex */
    public enum Direction {
        ASCENDING,
        DESCENDING
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Query(com.google.firebase.firestore.core.Query query, FirebaseFirestore firebaseFirestore) {
        this.f18644a = (com.google.firebase.firestore.core.Query) xc.n.b(query);
        this.f18645b = (FirebaseFirestore) xc.n.b(firebaseFirestore);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Query)) {
            return false;
        }
        Query query = (Query) obj;
        if (this.f18644a.equals(query.f18644a) && this.f18645b.equals(query.f18645b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f18644a.hashCode() * 31) + this.f18645b.hashCode();
    }
}
