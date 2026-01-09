package ho;

import em.f;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.i1;
import pn.g;
import pn.h;
/* loaded from: classes5.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f44678a;

    /* renamed from: b  reason: collision with root package name */
    private short[] f44679b;

    /* renamed from: c  reason: collision with root package name */
    private short[][] f44680c;

    /* renamed from: d  reason: collision with root package name */
    private short[] f44681d;

    /* renamed from: e  reason: collision with root package name */
    private wn.a[] f44682e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f44683f;

    public a(mo.a aVar) {
        this(aVar.c(), aVar.a(), aVar.d(), aVar.b(), aVar.f(), aVar.e());
    }

    public short[] a() {
        return this.f44679b;
    }

    public short[] b() {
        return this.f44681d;
    }

    public short[][] c() {
        return this.f44678a;
    }

    public short[][] d() {
        return this.f44680c;
    }

    public wn.a[] e() {
        return this.f44682e;
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (xn.a.j(this.f44678a, aVar.c())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && xn.a.j(this.f44680c, aVar.d())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && xn.a.i(this.f44679b, aVar.a())) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 && xn.a.i(this.f44681d, aVar.b())) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13 && Arrays.equals(this.f44683f, aVar.f())) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (this.f44682e.length != aVar.e().length) {
            return false;
        }
        for (int length = this.f44682e.length - 1; length >= 0; length--) {
            z14 &= this.f44682e[length].equals(aVar.e()[length]);
        }
        return z14;
    }

    public int[] f() {
        return this.f44683f;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new f(new km.a(g.f50529a, i1.f49764b), new h(this.f44678a, this.f44679b, this.f44680c, this.f44681d, this.f44683f, this.f44682e)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        int length = (((((((((this.f44682e.length * 37) + oo.a.u(this.f44678a)) * 37) + oo.a.t(this.f44679b)) * 37) + oo.a.u(this.f44680c)) * 37) + oo.a.t(this.f44681d)) * 37) + oo.a.s(this.f44683f);
        for (int length2 = this.f44682e.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.f44682e[length2].hashCode();
        }
        return length;
    }

    public a(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, wn.a[] aVarArr) {
        this.f44678a = sArr;
        this.f44679b = sArr2;
        this.f44680c = sArr3;
        this.f44681d = sArr4;
        this.f44683f = iArr;
        this.f44682e = aVarArr;
    }
}
