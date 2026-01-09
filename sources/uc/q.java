package uc;

import com.google.firebase.firestore.model.MutableDocument;
/* compiled from: VerifyMutation.java */
/* loaded from: classes2.dex */
public final class q extends f {
    public q(com.google.firebase.firestore.model.k kVar, m mVar) {
        super(kVar, mVar);
    }

    @Override // uc.f
    public d a(MutableDocument mutableDocument, d dVar, com.google.firebase.m mVar) {
        throw xc.b.a("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    @Override // uc.f
    public void b(MutableDocument mutableDocument, i iVar) {
        throw xc.b.a("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    @Override // uc.f
    public d d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            return h((q) obj);
        }
        return false;
    }

    public int hashCode() {
        return i();
    }

    public String toString() {
        return "VerifyMutation{" + j() + "}";
    }
}
