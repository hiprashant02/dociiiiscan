package hn;
/* loaded from: classes5.dex */
class c implements e {

    /* renamed from: a  reason: collision with root package name */
    protected final int[] f44674a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int[] iArr) {
        this.f44674a = oo.a.f(iArr);
    }

    @Override // hn.e
    public int a() {
        int[] iArr = this.f44674a;
        return iArr[iArr.length - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return oo.a.c(this.f44674a, ((c) obj).f44674a);
    }

    public int hashCode() {
        return oo.a.s(this.f44674a);
    }
}
