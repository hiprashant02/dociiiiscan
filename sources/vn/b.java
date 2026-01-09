package vn;
/* loaded from: classes5.dex */
public final class b extends wm.b {

    /* renamed from: b  reason: collision with root package name */
    private int f54002b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f54003c;

    public b(int i10, byte[] bArr) {
        super(false);
        if (bArr.length == c.c(i10)) {
            this.f54002b = i10;
            this.f54003c = oo.a.e(bArr);
            return;
        }
        throw new IllegalArgumentException("invalid key size for security category");
    }

    public byte[] a() {
        return oo.a.e(this.f54003c);
    }

    public int b() {
        return this.f54002b;
    }
}
