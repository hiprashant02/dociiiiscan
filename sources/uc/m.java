package uc;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.t;
/* compiled from: Precondition.java */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: c  reason: collision with root package name */
    public static final m f53636c = new m(null, null);

    /* renamed from: a  reason: collision with root package name */
    private final t f53637a;

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f53638b;

    private m(t tVar, Boolean bool) {
        boolean z10;
        if (tVar != null && bool != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        xc.b.d(z10, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.f53637a = tVar;
        this.f53638b = bool;
    }

    public static m a(boolean z10) {
        return new m(null, Boolean.valueOf(z10));
    }

    public static m f(t tVar) {
        return new m(tVar, null);
    }

    public Boolean b() {
        return this.f53638b;
    }

    public t c() {
        return this.f53637a;
    }

    public boolean d() {
        if (this.f53637a == null && this.f53638b == null) {
            return true;
        }
        return false;
    }

    public boolean e(MutableDocument mutableDocument) {
        if (this.f53637a != null) {
            if (mutableDocument.j() && mutableDocument.i().equals(this.f53637a)) {
                return true;
            }
            return false;
        }
        Boolean bool = this.f53638b;
        if (bool != null) {
            if (bool.booleanValue() == mutableDocument.j()) {
                return true;
            }
            return false;
        }
        xc.b.d(d(), "Precondition should be empty", new Object[0]);
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        t tVar = this.f53637a;
        if (tVar == null ? mVar.f53637a != null : !tVar.equals(mVar.f53637a)) {
            return false;
        }
        Boolean bool = this.f53638b;
        Boolean bool2 = mVar.f53638b;
        if (bool != null) {
            return bool.equals(bool2);
        }
        if (bool2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        t tVar = this.f53637a;
        int i11 = 0;
        if (tVar != null) {
            i10 = tVar.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Boolean bool = this.f53638b;
        if (bool != null) {
            i11 = bool.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        if (d()) {
            return "Precondition{<none>}";
        }
        if (this.f53637a != null) {
            return "Precondition{updateTime=" + this.f53637a + "}";
        } else if (this.f53638b != null) {
            return "Precondition{exists=" + this.f53638b + "}";
        } else {
            throw xc.b.a("Invalid Precondition", new Object[0]);
        }
    }
}
