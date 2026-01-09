package id;
/* compiled from: AutoValue_LibraryVersion.java */
/* loaded from: classes2.dex */
final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final String f45155a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45156b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        if (str != null) {
            this.f45155a = str;
            if (str2 != null) {
                this.f45156b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // id.f
    public String b() {
        return this.f45155a;
    }

    @Override // id.f
    public String c() {
        return this.f45156b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f45155a.equals(fVar.b()) && this.f45156b.equals(fVar.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f45155a.hashCode() ^ 1000003) * 1000003) ^ this.f45156b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f45155a + ", version=" + this.f45156b + "}";
    }
}
