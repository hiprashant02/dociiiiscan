package androidx.collection;
/* compiled from: CircularIntArray.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private int[] f3625a;

    /* renamed from: b  reason: collision with root package name */
    private int f3626b;

    /* renamed from: c  reason: collision with root package name */
    private int f3627c;

    /* renamed from: d  reason: collision with root package name */
    private int f3628d;

    public c() {
        this(8);
    }

    private void c() {
        int[] iArr = this.f3625a;
        int length = iArr.length;
        int i10 = this.f3626b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 >= 0) {
            int[] iArr2 = new int[i12];
            System.arraycopy(iArr, i10, iArr2, 0, i11);
            System.arraycopy(this.f3625a, 0, iArr2, i11, this.f3626b);
            this.f3625a = iArr2;
            this.f3626b = 0;
            this.f3627c = length;
            this.f3628d = i12 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(int i10) {
        int[] iArr = this.f3625a;
        int i11 = this.f3627c;
        iArr[i11] = i10;
        int i12 = this.f3628d & (i11 + 1);
        this.f3627c = i12;
        if (i12 == this.f3626b) {
            c();
        }
    }

    public void b() {
        this.f3627c = this.f3626b;
    }

    public boolean d() {
        if (this.f3626b == this.f3627c) {
            return true;
        }
        return false;
    }

    public int e() {
        int i10 = this.f3626b;
        if (i10 != this.f3627c) {
            int i11 = this.f3625a[i10];
            this.f3626b = (i10 + 1) & this.f3628d;
            return i11;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public c(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i10 <= 1073741824) {
            i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
            this.f3628d = i10 - 1;
            this.f3625a = new int[i10];
            return;
        }
        throw new IllegalArgumentException("capacity must be <= 2^30");
    }
}
