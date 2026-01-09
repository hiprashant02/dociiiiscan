package g7;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge;
/* compiled from: RectFExtended.java */
/* loaded from: classes2.dex */
public class c extends RectF {

    /* renamed from: h  reason: collision with root package name */
    private static final c[] f43727h = new c[40];

    /* renamed from: a  reason: collision with root package name */
    private boolean f43728a;

    /* renamed from: b  reason: collision with root package name */
    private RectF f43729b;

    /* renamed from: c  reason: collision with root package name */
    private float f43730c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f43731d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f43732e;

    /* renamed from: f  reason: collision with root package name */
    private Double f43733f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f43734g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RectFExtended.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f43735a;

        static {
            int[] iArr = new int[CropAdjustEdge.values().length];
            f43735a = iArr;
            try {
                iArr[CropAdjustEdge.T_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43735a[CropAdjustEdge.T_R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43735a[CropAdjustEdge.B_R.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43735a[CropAdjustEdge.B_L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43735a[CropAdjustEdge.T.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43735a[CropAdjustEdge.L.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43735a[CropAdjustEdge.R.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43735a[CropAdjustEdge.B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    protected c() {
        this.f43728a = false;
        this.f43729b = new RectF();
        this.f43730c = 1.0f;
        this.f43731d = false;
        this.f43732e = false;
        this.f43733f = null;
        this.f43734g = false;
    }

    private void D(float f10, float f11) {
        if (this.f43732e) {
            float f12 = this.f43729b.left;
            if (f10 < f12) {
                f10 = f12;
            } else {
                float f13 = this.f43729b.right;
                if (width() + f10 > f13) {
                    f10 = f13 - width();
                }
            }
            float f14 = this.f43729b.top;
            if (f11 < f14) {
                f11 = f14;
            } else {
                float f15 = this.f43729b.bottom;
                if (height() + f11 > f15) {
                    f11 = f15 - height();
                }
            }
        }
        super.offsetTo(f10, f11);
    }

    private void F(CropAdjustEdge cropAdjustEdge, float f10, float f11) {
        float width = width();
        float height = height();
        if (cropAdjustEdge == null) {
            E(f10, f11);
            return;
        }
        switch (a.f43735a[cropAdjustEdge.ordinal()]) {
            case 1:
                D(f10, f11);
                return;
            case 2:
                D(f10 - width, f11);
                return;
            case 3:
                D(f10 - width, f11 - height);
                return;
            case 4:
                D(f10, f11 - height);
                return;
            case 5:
                D(f10 - (width / 2.0f), f11);
                return;
            case 6:
                D(f10, f11 - (height / 2.0f));
                return;
            case 7:
                D(f10 - width, f11 - (height / 2.0f));
                return;
            case 8:
                D(f10 - (width / 2.0f), f11 - height);
                return;
            default:
                throw new RuntimeException("Edge: " + cropAdjustEdge.name() + " not supported by iSetEdgeOffset()");
        }
    }

    private void G(CropAdjustEdge cropAdjustEdge, float f10, float f11) {
        float[] pos = cropAdjustEdge != null ? cropAdjustEdge.getPos(this) : new float[]{centerX(), centerY()};
        ((RectF) this).left = 0.0f;
        ((RectF) this).right = f10;
        ((RectF) this).top = 0.0f;
        ((RectF) this).bottom = f11;
        F(cropAdjustEdge, pos[0], pos[1]);
    }

    public static boolean H(float f10) {
        if (f10 == f10 && Math.abs(f10) <= Float.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public static c I() {
        synchronized (f43727h) {
            for (int i10 = 0; i10 < 40; i10++) {
                c[] cVarArr = f43727h;
                c cVar = cVarArr[i10];
                if (cVar != null) {
                    cVarArr[i10] = null;
                    if (cVar.f43734g) {
                        cVar.O();
                        return cVar;
                    }
                }
            }
            return new c();
        }
    }

    public static c J(float f10, float f11, float f12, float f13) {
        c I = I();
        I.set(f10, f11, f12, f13);
        return I;
    }

    public static c K(RectF rectF) {
        c I = I();
        I.set(rectF);
        return I;
    }

    public static c L(c cVar) {
        c I = I();
        I.U(cVar);
        return I;
    }

    public static c M() {
        c I = I();
        I.f43728a = true;
        return I;
    }

    private void O() {
        this.f43734g = false;
        this.f43730c = 1.0f;
        this.f43732e = false;
        this.f43731d = false;
        this.f43733f = null;
    }

    public static int f(int i10) {
        int i11 = i10 % 8;
        int i12 = (i10 / 8) * 8;
        if (i11 != 0) {
            return i12 + 1;
        }
        return i12;
    }

    public static c g(double d10, double d11, double d12, double d13) {
        return h(I(), d10, d11, d12, d13);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g0(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.c.g0(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge):void");
    }

    public static c h(c cVar, double d10, double d11, double d12, double d13) {
        return i(cVar, d10, d11, d12, d13, true);
    }

    public static c i(c cVar, double d10, double d11, double d12, double d13, boolean z10) {
        boolean z11;
        double d14;
        double d15;
        double d16;
        double d17 = d12 / d10;
        double d18 = d13 / d11;
        if (d17 == Double.POSITIVE_INFINITY && d18 == Double.POSITIVE_INFINITY) {
            d14 = d10;
            d15 = d11;
        } else {
            if (d17 <= d18) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11) {
                d15 = (d11 * d12) / d10;
                d14 = d12;
            } else {
                d14 = (d10 * d13) / d11;
                d15 = d13;
            }
        }
        double d19 = 0.0d;
        if (d14 == d12) {
            d16 = (d13 - d15) / 2.0d;
        } else if (d15 == d13) {
            d16 = 0.0d;
            d19 = (d12 - d14) / 2.0d;
        } else {
            d19 = (d12 - d14) / 2.0d;
            d16 = (d13 - d15) / 2.0d;
        }
        cVar.set((float) d19, (float) d16, (float) (d19 + d14), (float) (d16 + d15));
        return cVar;
    }

    public static void n(RectF rectF, float[] fArr) {
        float f10 = rectF.left;
        fArr[0] = f10;
        float f11 = rectF.top;
        fArr[1] = f11;
        fArr[2] = f10;
        float f12 = rectF.bottom;
        fArr[3] = f12;
        float f13 = rectF.right;
        fArr[4] = f13;
        fArr[5] = f11;
        fArr[6] = f13;
        fArr[7] = f12;
    }

    public Rect A() {
        Rect b10 = f7.b.b();
        super.round(b10);
        return b10;
    }

    public float B() {
        return ((RectF) this).top;
    }

    public boolean C() {
        if (this.f43733f != null) {
            return true;
        }
        return false;
    }

    public c E(float f10, float f11) {
        D(f10 - (width() / 2.0f), f11 - (height() / 2.0f));
        return this;
    }

    public void N() {
        if (this.f43728a) {
            r2.o("IllegalState", "not allowed with recycle" + r2.h());
        }
        if (!this.f43734g) {
            this.f43734g = true;
            synchronized (f43727h) {
                for (int i10 = 0; i10 < 40; i10++) {
                    c[] cVarArr = f43727h;
                    if (cVarArr[i10] == null) {
                        cVarArr[i10] = this;
                        return;
                    }
                }
                return;
            }
        }
        r2.o("IllegalState", "already recycled, " + r2.h());
    }

    public c P(float f10) {
        ((RectF) this).top /= f10;
        ((RectF) this).left /= f10;
        ((RectF) this).right /= f10;
        ((RectF) this).bottom /= f10;
        g0(null);
        return this;
    }

    public c Q(float f10) {
        R(f10, f10);
        g0(null);
        return this;
    }

    public c R(float f10, float f11) {
        float width = (width() / 2.0f) * f10;
        float height = (height() / 2.0f) * f11;
        float centerX = centerX();
        float centerY = centerY();
        ((RectF) this).top = centerY - height;
        ((RectF) this).left = centerX - width;
        ((RectF) this).right = centerX + width;
        ((RectF) this).bottom = centerY + height;
        g0(null);
        return this;
    }

    public c S(float f10) {
        ((RectF) this).top *= f10;
        ((RectF) this).left *= f10;
        ((RectF) this).right *= f10;
        ((RectF) this).bottom *= f10;
        g0(null);
        return this;
    }

    public void U(c cVar) {
        super.set(cVar);
        this.f43730c = cVar.f43730c;
        this.f43732e = cVar.f43732e;
        this.f43729b.set(cVar.f43729b);
        this.f43731d = cVar.f43731d;
        this.f43733f = cVar.f43733f;
        g0(null);
    }

    public void W(double d10) {
        double d11;
        double d12;
        double min = Math.min(width(), height());
        double centerX = centerX();
        double centerY = centerY();
        if (d10 > 1.0d) {
            d12 = min / 2.0d;
            d11 = d10 * d12;
        } else {
            double d13 = min / 2.0d;
            double d14 = d13 / d10;
            d11 = d13;
            d12 = d14;
        }
        set((float) (centerX - d11), (float) (centerY - d12), (float) (centerX + d11), (float) (centerY + d12));
    }

    public c X(float f10, float f11) {
        E(f10, f11);
        g0(null);
        return this;
    }

    public c Y(CropAdjustEdge cropAdjustEdge, float f10, float f11) {
        switch (a.f43735a[cropAdjustEdge.ordinal()]) {
            case 1:
                ((RectF) this).left = f10;
                ((RectF) this).top = f11;
                break;
            case 2:
                ((RectF) this).right = f10;
                ((RectF) this).top = f11;
                break;
            case 3:
                ((RectF) this).right = f10;
                ((RectF) this).bottom = f11;
                break;
            case 4:
                ((RectF) this).left = f10;
                ((RectF) this).bottom = f11;
                break;
            case 5:
                ((RectF) this).top = f11;
                break;
            case 6:
                ((RectF) this).left = f10;
                break;
            case 7:
                ((RectF) this).right = f10;
                break;
            case 8:
                ((RectF) this).bottom = f11;
                break;
        }
        g0(cropAdjustEdge.opposite());
        return this;
    }

    public c Z(CropAdjustEdge cropAdjustEdge, float[] fArr) {
        Y(cropAdjustEdge, fArr[0], fArr[1]);
        return this;
    }

    public c a(float f10) {
        ((RectF) this).top -= f10;
        ((RectF) this).left -= f10;
        ((RectF) this).right += f10;
        ((RectF) this).bottom += f10;
        g0(null);
        return this;
    }

    public c b0(double d10) {
        W(d10);
        this.f43733f = Double.valueOf(d10);
        g0(null);
        return this;
    }

    public c d0(Rect rect) {
        boolean z10;
        if (rect != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f43732e = z10;
        if (z10) {
            this.f43729b.set(rect);
        }
        g0(null);
        return this;
    }

    public double e() {
        if (width() != 0.0f && height() != 0.0f) {
            return width() / height();
        }
        return 1.0d;
    }

    public c e0(RectF rectF) {
        boolean z10;
        if (rectF != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f43732e = z10;
        if (z10) {
            this.f43729b.set(rectF);
        }
        g0(null);
        return this;
    }

    public c f0(float f10) {
        this.f43730c = f10;
        this.f43731d = true;
        g0(null);
        return this;
    }

    @Override // android.graphics.RectF
    public void inset(float f10, float f11) {
        super.inset(f10, f11);
        g0(null);
    }

    @Override // android.graphics.RectF
    public boolean intersect(RectF rectF) {
        boolean intersect = super.intersect(rectF);
        g0(null);
        return intersect;
    }

    public float j() {
        return ((RectF) this).bottom;
    }

    public float[] l(CropAdjustEdge cropAdjustEdge) {
        return cropAdjustEdge.getPos(this);
    }

    public c m(float[] fArr) {
        float f10 = ((RectF) this).left;
        fArr[0] = f10;
        float f11 = ((RectF) this).top;
        fArr[1] = f11;
        fArr[2] = f10;
        float f12 = ((RectF) this).bottom;
        fArr[3] = f12;
        float f13 = ((RectF) this).right;
        fArr[4] = f13;
        fArr[5] = f11;
        fArr[6] = f13;
        fArr[7] = f12;
        return this;
    }

    public float o() {
        return ((RectF) this).left;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        if ((((android.graphics.RectF) r3).left + r4) < r2) goto L5;
     */
    @Override // android.graphics.RectF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void offset(float r4, float r5) {
        /*
            r3 = this;
            boolean r0 = r3.f43732e
            if (r0 == 0) goto L30
            float r0 = r3.right
            float r0 = r0 + r4
            android.graphics.RectF r1 = r3.f43729b
            float r2 = r1.right
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L11
        Lf:
            r4 = r2
            goto L1b
        L11:
            float r0 = r3.left
            float r0 = r0 + r4
            float r2 = r1.left
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L1b
            goto Lf
        L1b:
            float r0 = r3.bottom
            float r0 = r0 + r5
            float r2 = r1.bottom
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L26
            r5 = r2
            goto L30
        L26:
            float r0 = r3.top
            float r0 = r0 + r5
            float r1 = r1.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L30
            r5 = r1
        L30:
            super.offset(r4, r5)
            r4 = 0
            r3.g0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.c.offset(float, float):void");
    }

    @Override // android.graphics.RectF
    public void offsetTo(float f10, float f11) {
        D(f10, f11);
        g0(null);
    }

    public float p() {
        return ((RectF) this).right;
    }

    @Override // android.graphics.RectF
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        g0(null);
    }

    @Override // android.graphics.RectF
    public void set(float f10, float f11, float f12, float f13) {
        super.set(f10, f11, f12, f13);
        g0(null);
    }

    @Override // android.graphics.RectF
    public void setEmpty() {
        super.setEmpty();
        g0(null);
    }

    @Override // android.graphics.RectF
    public boolean setIntersect(RectF rectF, RectF rectF2) {
        boolean intersect = super.setIntersect(rectF, rectF2);
        g0(null);
        return intersect;
    }

    @Override // android.graphics.RectF
    public void sort() {
        super.sort();
        g0(null);
    }

    @Override // android.graphics.RectF
    public void union(float f10, float f11, float f12, float f13) {
        super.union(f10, f11, f12, f13);
        g0(null);
    }

    public Rect z() {
        Rect b10 = f7.b.b();
        super.roundOut(b10);
        return b10;
    }

    @Override // android.graphics.RectF
    public boolean intersect(float f10, float f11, float f12, float f13) {
        boolean intersect = super.intersect(f10, f11, f12, f13);
        g0(null);
        return intersect;
    }

    @Override // android.graphics.RectF
    public void set(RectF rectF) {
        super.set(rectF);
        g0(null);
    }

    @Override // android.graphics.RectF
    public void union(RectF rectF) {
        super.union(rectF);
        g0(null);
    }

    @Override // android.graphics.RectF
    public void set(Rect rect) {
        super.set(rect);
        g0(null);
    }

    @Override // android.graphics.RectF
    public void union(float f10, float f11) {
        super.union(f10, f11);
        g0(null);
    }

    public c(Rect rect) {
        super(rect);
        this.f43728a = false;
        this.f43729b = new RectF();
        this.f43730c = 1.0f;
        this.f43731d = false;
        this.f43732e = false;
        this.f43733f = null;
        this.f43734g = false;
        g0(null);
    }
}
