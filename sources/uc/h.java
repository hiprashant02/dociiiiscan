package uc;

import com.google.firebase.firestore.model.t;
import java.util.List;
/* compiled from: MutationBatchResult.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final g f53626a;

    /* renamed from: b  reason: collision with root package name */
    private final t f53627b;

    /* renamed from: c  reason: collision with root package name */
    private final List<i> f53628c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.protobuf.k f53629d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, t> f53630e;

    private h(g gVar, t tVar, List<i> list, com.google.protobuf.k kVar, com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, t> bVar) {
        this.f53626a = gVar;
        this.f53627b = tVar;
        this.f53628c = list;
        this.f53629d = kVar;
        this.f53630e = bVar;
    }

    public static h a(g gVar, t tVar, List<i> list, com.google.protobuf.k kVar) {
        boolean z10;
        if (gVar.e().size() == list.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Mutations sent %d must equal results received %d", Integer.valueOf(gVar.e().size()), Integer.valueOf(list.size()));
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, t> b10 = com.google.firebase.firestore.model.i.b();
        List<f> e10 = gVar.e();
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, t> bVar = b10;
        for (int i10 = 0; i10 < e10.size(); i10++) {
            bVar = bVar.f(e10.get(i10).f(), list.get(i10).b());
        }
        return new h(gVar, tVar, list, kVar, bVar);
    }

    public g b() {
        return this.f53626a;
    }

    public t c() {
        return this.f53627b;
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, t> d() {
        return this.f53630e;
    }

    public List<i> e() {
        return this.f53628c;
    }

    public com.google.protobuf.k f() {
        return this.f53629d;
    }
}
