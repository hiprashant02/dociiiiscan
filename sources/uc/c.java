package uc;

import com.google.firebase.firestore.model.MutableDocument;
/* compiled from: DeleteMutation.java */
/* loaded from: classes2.dex */
public final class c extends f {
    public c(com.google.firebase.firestore.model.k kVar, m mVar) {
        super(kVar, mVar);
    }

    @Override // uc.f
    public d a(MutableDocument mutableDocument, d dVar, com.google.firebase.m mVar) {
        m(mutableDocument);
        if (g().e(mutableDocument)) {
            mutableDocument.n(mutableDocument.i()).v();
            return null;
        }
        return dVar;
    }

    @Override // uc.f
    public void b(MutableDocument mutableDocument, i iVar) {
        m(mutableDocument);
        xc.b.d(iVar.a().isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        mutableDocument.n(iVar.b()).u();
    }

    @Override // uc.f
    public d d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return h((c) obj);
        }
        return false;
    }

    public int hashCode() {
        return i();
    }

    public String toString() {
        return "DeleteMutation{" + j() + "}";
    }
}
