package tc;

import java.util.Map;
/* compiled from: LocalDocumentsResult.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final int f53012a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> f53013b;

    g(int i10, com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar) {
        this.f53012a = i10;
        this.f53013b = bVar;
    }

    public static g a(int i10, Map<com.google.firebase.firestore.model.k, com.google.firebase.firestore.local.v> map) {
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        for (Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.local.v> entry : map.entrySet()) {
            a10 = a10.f(entry.getKey(), entry.getValue().a());
        }
        return new g(i10, a10);
    }

    public int b() {
        return this.f53012a;
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> c() {
        return this.f53013b;
    }
}
