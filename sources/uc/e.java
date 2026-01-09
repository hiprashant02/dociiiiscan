package uc;
/* compiled from: FieldTransform.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.model.p f53617a;

    /* renamed from: b  reason: collision with root package name */
    private final p f53618b;

    public e(com.google.firebase.firestore.model.p pVar, p pVar2) {
        this.f53617a = pVar;
        this.f53618b = pVar2;
    }

    public com.google.firebase.firestore.model.p a() {
        return this.f53617a;
    }

    public p b() {
        return this.f53618b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f53617a.equals(eVar.f53617a)) {
            return false;
        }
        return this.f53618b.equals(eVar.f53618b);
    }

    public int hashCode() {
        return (this.f53617a.hashCode() * 31) + this.f53618b.hashCode();
    }
}
