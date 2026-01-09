package androidx.appcompat.widget;
/* compiled from: RtlSpacingHelper.java */
/* loaded from: classes.dex */
class g1 {

    /* renamed from: a  reason: collision with root package name */
    private int f1600a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1601b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1602c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f1603d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f1604e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1605f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1606g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1607h = false;

    public int a() {
        if (this.f1606g) {
            return this.f1600a;
        }
        return this.f1601b;
    }

    public int b() {
        return this.f1600a;
    }

    public int c() {
        return this.f1601b;
    }

    public int d() {
        if (this.f1606g) {
            return this.f1601b;
        }
        return this.f1600a;
    }

    public void e(int i10, int i11) {
        this.f1607h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1604e = i10;
            this.f1600a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1605f = i11;
            this.f1601b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f1606g) {
            return;
        }
        this.f1606g = z10;
        if (this.f1607h) {
            if (z10) {
                int i10 = this.f1603d;
                if (i10 == Integer.MIN_VALUE) {
                    i10 = this.f1604e;
                }
                this.f1600a = i10;
                int i11 = this.f1602c;
                if (i11 == Integer.MIN_VALUE) {
                    i11 = this.f1605f;
                }
                this.f1601b = i11;
                return;
            }
            int i12 = this.f1602c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.f1604e;
            }
            this.f1600a = i12;
            int i13 = this.f1603d;
            if (i13 == Integer.MIN_VALUE) {
                i13 = this.f1605f;
            }
            this.f1601b = i13;
            return;
        }
        this.f1600a = this.f1604e;
        this.f1601b = this.f1605f;
    }

    public void g(int i10, int i11) {
        this.f1602c = i10;
        this.f1603d = i11;
        this.f1607h = true;
        if (this.f1606g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1600a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1601b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1600a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1601b = i11;
        }
    }
}
