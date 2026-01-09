package g0;
/* compiled from: AutoValue_DualOutConfig.java */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final h0.e f42665a;

    /* renamed from: b  reason: collision with root package name */
    private final h0.e f42666b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(h0.e eVar, h0.e eVar2) {
        if (eVar != null) {
            this.f42665a = eVar;
            if (eVar2 != null) {
                this.f42666b = eVar2;
                return;
            }
            throw new NullPointerException("Null secondaryOutConfig");
        }
        throw new NullPointerException("Null primaryOutConfig");
    }

    @Override // g0.d
    public h0.e a() {
        return this.f42665a;
    }

    @Override // g0.d
    public h0.e b() {
        return this.f42666b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f42665a.equals(dVar.a()) && this.f42666b.equals(dVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42665a.hashCode() ^ 1000003) * 1000003) ^ this.f42666b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f42665a + ", secondaryOutConfig=" + this.f42666b + "}";
    }
}
