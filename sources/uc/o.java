package uc;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* compiled from: SetMutation.java */
/* loaded from: classes2.dex */
public final class o extends f {

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.firestore.model.q f53640d;

    public o(com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.q qVar, m mVar) {
        this(kVar, qVar, mVar, new ArrayList());
    }

    @Override // uc.f
    public d a(MutableDocument mutableDocument, d dVar, com.google.firebase.m mVar) {
        m(mutableDocument);
        if (!g().e(mutableDocument)) {
            return dVar;
        }
        Map<com.google.firebase.firestore.model.p, Value> k10 = k(mVar, mutableDocument);
        com.google.firebase.firestore.model.q clone = this.f53640d.clone();
        clone.k(k10);
        mutableDocument.m(mutableDocument.i(), clone).v();
        return null;
    }

    @Override // uc.f
    public void b(MutableDocument mutableDocument, i iVar) {
        m(mutableDocument);
        com.google.firebase.firestore.model.q clone = this.f53640d.clone();
        clone.k(l(mutableDocument, iVar.a()));
        mutableDocument.m(iVar.b(), clone).u();
    }

    @Override // uc.f
    public d d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (h(oVar) && this.f53640d.equals(oVar.f53640d) && e().equals(oVar.e())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (i() * 31) + this.f53640d.hashCode();
    }

    public com.google.firebase.firestore.model.q n() {
        return this.f53640d;
    }

    public String toString() {
        return "SetMutation{" + j() + ", value=" + this.f53640d + "}";
    }

    public o(com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.q qVar, m mVar, List<e> list) {
        super(kVar, mVar, list);
        this.f53640d = qVar;
    }
}
