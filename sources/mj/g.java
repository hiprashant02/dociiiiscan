package mj;
/* compiled from: Settings.java */
/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private int f48940a;

    /* renamed from: b  reason: collision with root package name */
    private int f48941b;

    /* renamed from: c  reason: collision with root package name */
    private int f48942c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f48943d = new int[10];

    public int a(int i10) {
        return this.f48943d[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        if ((this.f48940a & 2) != 0) {
            return this.f48943d[1];
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i10) {
        if ((this.f48940a & 32) != 0) {
            return this.f48943d[5];
        }
        return i10;
    }

    public boolean d(int i10) {
        if (((1 << i10) & this.f48940a) != 0) {
            return true;
        }
        return false;
    }

    public g e(int i10, int i11, int i12) {
        int[] iArr = this.f48943d;
        if (i10 >= iArr.length) {
            return this;
        }
        int i13 = 1 << i10;
        this.f48940a |= i13;
        if ((i11 & 1) != 0) {
            this.f48941b |= i13;
        } else {
            this.f48941b &= ~i13;
        }
        if ((i11 & 2) != 0) {
            this.f48942c |= i13;
        } else {
            this.f48942c &= ~i13;
        }
        iArr[i10] = i12;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return Integer.bitCount(this.f48940a);
    }
}
