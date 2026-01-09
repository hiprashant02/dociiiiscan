package wm;
/* loaded from: classes5.dex */
public class a implements org.bouncycastle.crypto.c {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f54419a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f54420b;

    /* renamed from: c  reason: collision with root package name */
    private g f54421c;

    /* renamed from: d  reason: collision with root package name */
    private int f54422d;

    public a(g gVar, int i10, byte[] bArr, byte[] bArr2) {
        this.f54421c = gVar;
        this.f54420b = oo.a.e(bArr);
        this.f54422d = i10;
        this.f54419a = oo.a.e(bArr2);
    }

    public byte[] a() {
        return oo.a.e(this.f54419a);
    }

    public g b() {
        return this.f54421c;
    }

    public int c() {
        return this.f54422d;
    }

    public byte[] d() {
        return oo.a.e(this.f54420b);
    }
}
