package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class a extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private int f50501a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50502b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50503c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50504d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50505e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50506f;

    /* renamed from: g  reason: collision with root package name */
    private b f50507g;

    public a(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, b bVar) {
        this.f50501a = i10;
        if (i10 != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f50502b = oo.a.e(bArr);
        this.f50503c = oo.a.e(bArr2);
        this.f50504d = oo.a.e(bArr3);
        this.f50505e = oo.a.e(bArr4);
        this.f50506f = oo.a.e(bArr5);
        this.f50507g = bVar;
    }

    public static a l(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(this.f50501a));
        eVar.a(new k1(this.f50502b));
        eVar.a(new k1(this.f50503c));
        eVar.a(new k1(this.f50504d));
        eVar.a(new k1(this.f50505e));
        eVar.a(new k1(this.f50506f));
        b bVar = this.f50507g;
        if (bVar != null) {
            eVar.a(new b(bVar.i()));
        }
        return new o1(eVar);
    }

    public byte[] h() {
        return oo.a.e(this.f50505e);
    }

    public byte[] i() {
        return oo.a.e(this.f50503c);
    }

    public byte[] j() {
        return oo.a.e(this.f50502b);
    }

    public byte[] k() {
        return oo.a.e(this.f50504d);
    }

    public byte[] m() {
        return oo.a.e(this.f50506f);
    }

    private a(w wVar) {
        int d10 = oo.b.d(org.bouncycastle.asn1.m.s(wVar.v(0)).v());
        this.f50501a = d10;
        if (d10 != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f50502b = oo.a.e(r.s(wVar.v(1)).u());
        this.f50503c = oo.a.e(r.s(wVar.v(2)).u());
        this.f50504d = oo.a.e(r.s(wVar.v(3)).u());
        this.f50505e = oo.a.e(r.s(wVar.v(4)).u());
        this.f50506f = oo.a.e(r.s(wVar.v(5)).u());
        if (wVar.size() == 7) {
            this.f50507g = b.h(wVar.v(6));
        }
    }
}
