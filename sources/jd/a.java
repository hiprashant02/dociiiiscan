package jd;

import java.util.Set;
/* compiled from: AutoValue_ConfigUpdate.java */
/* loaded from: classes2.dex */
final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f47116a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Set<String> set) {
        if (set != null) {
            this.f47116a = set;
            return;
        }
        throw new NullPointerException("Null updatedKeys");
    }

    @Override // jd.b
    public Set<String> b() {
        return this.f47116a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f47116a.equals(((b) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f47116a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f47116a + "}";
    }
}
