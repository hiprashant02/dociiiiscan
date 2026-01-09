package mo;

import java.security.spec.KeySpec;
/* loaded from: classes5.dex */
public class b implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f48974a;

    /* renamed from: b  reason: collision with root package name */
    private short[][] f48975b;

    /* renamed from: c  reason: collision with root package name */
    private short[] f48976c;

    /* renamed from: d  reason: collision with root package name */
    private int f48977d;

    public b(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f48977d = i10;
        this.f48974a = sArr;
        this.f48975b = sArr2;
        this.f48976c = sArr3;
    }

    public short[][] a() {
        return this.f48974a;
    }

    public short[] b() {
        return this.f48976c;
    }

    public short[][] c() {
        return this.f48975b;
    }

    public int d() {
        return this.f48977d;
    }
}
