package wm;
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private int f54437a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f54438b;

    /* renamed from: c  reason: collision with root package name */
    private int f54439c;

    public f(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    public int a() {
        return this.f54439c;
    }

    public byte[] b() {
        return oo.a.e(this.f54438b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (fVar.f54439c != this.f54439c) {
            return false;
        }
        return oo.a.a(this.f54438b, fVar.f54438b);
    }

    public int hashCode() {
        return this.f54439c ^ oo.a.p(this.f54438b);
    }

    public f(byte[] bArr, int i10, int i11) {
        this.f54438b = oo.a.e(bArr);
        this.f54439c = i10;
        this.f54437a = i11;
    }
}
