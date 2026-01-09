package wn;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f54445a;

    /* renamed from: b  reason: collision with root package name */
    private int f54446b;

    /* renamed from: c  reason: collision with root package name */
    private int f54447c;

    /* renamed from: d  reason: collision with root package name */
    private short[][][] f54448d;

    /* renamed from: e  reason: collision with root package name */
    private short[][][] f54449e;

    /* renamed from: f  reason: collision with root package name */
    private short[][] f54450f;

    /* renamed from: g  reason: collision with root package name */
    private short[] f54451g;

    public a(byte b10, byte b11, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i10 = b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f54445a = i10;
        int i11 = b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f54446b = i11;
        this.f54447c = i11 - i10;
        this.f54448d = sArr;
        this.f54449e = sArr2;
        this.f54450f = sArr3;
        this.f54451g = sArr4;
    }

    public short[][][] a() {
        return this.f54448d;
    }

    public short[][][] b() {
        return this.f54449e;
    }

    public short[] c() {
        return this.f54451g;
    }

    public short[][] d() {
        return this.f54450f;
    }

    public int e() {
        return this.f54447c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f54445a != aVar.f() || this.f54446b != aVar.g() || this.f54447c != aVar.e() || !xn.a.k(this.f54448d, aVar.a()) || !xn.a.k(this.f54449e, aVar.b()) || !xn.a.j(this.f54450f, aVar.d()) || !xn.a.i(this.f54451g, aVar.c())) {
            return false;
        }
        return true;
    }

    public int f() {
        return this.f54445a;
    }

    public int g() {
        return this.f54446b;
    }

    public int hashCode() {
        return (((((((((((this.f54445a * 37) + this.f54446b) * 37) + this.f54447c) * 37) + oo.a.v(this.f54448d)) * 37) + oo.a.v(this.f54449e)) * 37) + oo.a.u(this.f54450f)) * 37) + oo.a.t(this.f54451g);
    }
}
