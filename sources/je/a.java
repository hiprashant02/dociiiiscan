package je;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: GenericGF.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f47130h = new a(4201, 4096, 1);

    /* renamed from: i  reason: collision with root package name */
    public static final a f47131i = new a(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, 1024, 1);

    /* renamed from: j  reason: collision with root package name */
    public static final a f47132j;

    /* renamed from: k  reason: collision with root package name */
    public static final a f47133k;

    /* renamed from: l  reason: collision with root package name */
    public static final a f47134l;

    /* renamed from: m  reason: collision with root package name */
    public static final a f47135m;

    /* renamed from: n  reason: collision with root package name */
    public static final a f47136n;

    /* renamed from: o  reason: collision with root package name */
    public static final a f47137o;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f47138a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f47139b;

    /* renamed from: c  reason: collision with root package name */
    private final b f47140c;

    /* renamed from: d  reason: collision with root package name */
    private final b f47141d;

    /* renamed from: e  reason: collision with root package name */
    private final int f47142e;

    /* renamed from: f  reason: collision with root package name */
    private final int f47143f;

    /* renamed from: g  reason: collision with root package name */
    private final int f47144g;

    static {
        a aVar = new a(67, 64, 1);
        f47132j = aVar;
        f47133k = new a(19, 16, 1);
        f47134l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f47135m = aVar2;
        f47136n = aVar2;
        f47137o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f47143f = i10;
        this.f47142e = i11;
        this.f47144g = i12;
        this.f47138a = new int[i11];
        this.f47139b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f47138a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f47139b[this.f47138a[i15]] = i15;
        }
        this.f47140c = new b(this, new int[]{0});
        this.f47141d = new b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b(int i10, int i11) {
        if (i10 >= 0) {
            if (i11 == 0) {
                return this.f47140c;
            }
            int[] iArr = new int[i10 + 1];
            iArr[0] = i11;
            return new b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i10) {
        return this.f47138a[i10];
    }

    public int d() {
        return this.f47144g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b e() {
        return this.f47141d;
    }

    public int f() {
        return this.f47142e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b g() {
        return this.f47140c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(int i10) {
        if (i10 != 0) {
            return this.f47138a[(this.f47142e - this.f47139b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(int i10) {
        if (i10 != 0) {
            return this.f47139b[i10];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f47138a;
            int[] iArr2 = this.f47139b;
            return iArr[(iArr2[i10] + iArr2[i11]) % (this.f47142e - 1)];
        }
        return 0;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f47143f) + ',' + this.f47142e + ')';
    }
}
