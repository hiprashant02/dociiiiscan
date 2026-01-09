package to;
/* compiled from: Subscription.java */
/* loaded from: classes5.dex */
final class p {

    /* renamed from: a  reason: collision with root package name */
    final Object f53249a;

    /* renamed from: b  reason: collision with root package name */
    final n f53250b;

    /* renamed from: c  reason: collision with root package name */
    volatile boolean f53251c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Object obj, n nVar) {
        this.f53249a = obj;
        this.f53250b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f53249a != pVar.f53249a || !this.f53250b.equals(pVar.f53250b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f53249a.hashCode() + this.f53250b.f53236f.hashCode();
    }
}
