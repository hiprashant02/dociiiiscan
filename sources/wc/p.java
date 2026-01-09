package wc;
/* compiled from: TargetChange.java */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.protobuf.k f54224a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f54225b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f54226c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f54227d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f54228e;

    public p(com.google.protobuf.k kVar, boolean z10, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar2, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar3) {
        this.f54224a = kVar;
        this.f54225b = z10;
        this.f54226c = dVar;
        this.f54227d = dVar2;
        this.f54228e = dVar3;
    }

    public static p a(boolean z10) {
        return new p(com.google.protobuf.k.EMPTY, z10, com.google.firebase.firestore.model.k.d(), com.google.firebase.firestore.model.k.d(), com.google.firebase.firestore.model.k.d());
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b() {
        return this.f54226c;
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> c() {
        return this.f54227d;
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d() {
        return this.f54228e;
    }

    public com.google.protobuf.k e() {
        return this.f54224a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f54225b != pVar.f54225b || !this.f54224a.equals(pVar.f54224a) || !this.f54226c.equals(pVar.f54226c) || !this.f54227d.equals(pVar.f54227d)) {
            return false;
        }
        return this.f54228e.equals(pVar.f54228e);
    }

    public boolean f() {
        return this.f54225b;
    }

    public int hashCode() {
        return (((((((this.f54224a.hashCode() * 31) + (this.f54225b ? 1 : 0)) * 31) + this.f54226c.hashCode()) * 31) + this.f54227d.hashCode()) * 31) + this.f54228e.hashCode();
    }
}
