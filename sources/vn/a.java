package vn;
/* loaded from: classes5.dex */
public final class a extends wm.b {

    /* renamed from: b  reason: collision with root package name */
    private int f54000b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f54001c;

    public a(int i10, byte[] bArr) {
        super(true);
        if (bArr.length == c.b(i10)) {
            this.f54000b = i10;
            this.f54001c = oo.a.e(bArr);
            return;
        }
        throw new IllegalArgumentException("invalid key size for security category");
    }

    public byte[] a() {
        return oo.a.e(this.f54001c);
    }

    public int b() {
        return this.f54000b;
    }
}
