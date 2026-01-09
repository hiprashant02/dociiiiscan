package pm;
/* loaded from: classes5.dex */
public class l extends z {

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50479b;

    public l(byte[] bArr) {
        super(1);
        this.f50479b = bArr;
    }

    public Object clone() {
        return new l(this.f50479b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        return oo.a.a(this.f50479b, ((l) obj).f50479b);
    }

    public int hashCode() {
        return oo.a.p(this.f50479b);
    }

    @Override // oo.i
    public boolean n(Object obj) {
        if (obj instanceof byte[]) {
            return oo.a.a(this.f50479b, (byte[]) obj);
        }
        if (obj instanceof m) {
            return ((m) obj).c().equals(this);
        }
        return false;
    }
}
