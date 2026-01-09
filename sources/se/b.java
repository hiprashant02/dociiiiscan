package se;
/* compiled from: ModulusGF.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: f  reason: collision with root package name */
    public static final b f52388f = new b(929, 3);

    /* renamed from: a  reason: collision with root package name */
    private final int[] f52389a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f52390b;

    /* renamed from: c  reason: collision with root package name */
    private final c f52391c;

    /* renamed from: d  reason: collision with root package name */
    private final c f52392d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52393e;

    private b(int i10, int i11) {
        this.f52393e = i10;
        this.f52389a = new int[i10];
        this.f52390b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f52389a[i13] = i12;
            i12 = (i12 * i11) % i10;
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f52390b[this.f52389a[i14]] = i14;
        }
        this.f52391c = new c(this, new int[]{0});
        this.f52392d = new c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i10, int i11) {
        return (i10 + i11) % this.f52393e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b(int i10, int i11) {
        if (i10 >= 0) {
            if (i11 == 0) {
                return this.f52391c;
            }
            int[] iArr = new int[i10 + 1];
            iArr[0] = i11;
            return new c(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i10) {
        return this.f52389a[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c d() {
        return this.f52392d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f52393e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c f() {
        return this.f52391c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g(int i10) {
        if (i10 != 0) {
            return this.f52389a[(this.f52393e - this.f52390b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(int i10) {
        if (i10 != 0) {
            return this.f52390b[i10];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f52389a;
            int[] iArr2 = this.f52390b;
            return iArr[(iArr2[i10] + iArr2[i11]) % (this.f52393e - 1)];
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(int i10, int i11) {
        int i12 = this.f52393e;
        return ((i10 + i12) - i11) % i12;
    }
}
