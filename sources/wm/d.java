package wm;
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f54431a;

    /* renamed from: b  reason: collision with root package name */
    private int f54432b;

    public d(byte[] bArr, int i10) {
        this.f54431a = oo.a.e(bArr);
        this.f54432b = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f54432b != this.f54432b) {
            return false;
        }
        return oo.a.a(this.f54431a, dVar.f54431a);
    }

    public int hashCode() {
        return this.f54432b ^ oo.a.p(this.f54431a);
    }
}
