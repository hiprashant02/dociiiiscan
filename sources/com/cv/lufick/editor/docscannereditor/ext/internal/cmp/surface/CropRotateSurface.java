package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import l7.c;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import u6.d0;
import u6.i0;
import u6.o0;
/* loaded from: classes2.dex */
public class CropRotateSurface extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b {
    private static int E;
    private static int F;
    private static int G;
    private static float H;
    private static float I;
    private static float J;
    private static float K;
    private static float L;
    private static float M;
    private static float N;
    private static float O;
    private static float P;
    private static float Q;
    private float A;
    private g7.c B;
    boolean C;
    private g7.c D;

    /* renamed from: h  reason: collision with root package name */
    private float[] f14764h;

    /* renamed from: i  reason: collision with root package name */
    private float[] f14765i;

    /* renamed from: j  reason: collision with root package name */
    private float f14766j;

    /* renamed from: k  reason: collision with root package name */
    private g7.b f14767k;

    /* renamed from: l  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e f14768l;

    /* renamed from: m  reason: collision with root package name */
    private Rect f14769m;

    /* renamed from: n  reason: collision with root package name */
    private RectF f14770n;

    /* renamed from: o  reason: collision with root package name */
    private Paint f14771o;

    /* renamed from: p  reason: collision with root package name */
    private Paint f14772p;

    /* renamed from: q  reason: collision with root package name */
    private Path f14773q;

    /* renamed from: r  reason: collision with root package name */
    private float[] f14774r;

    /* renamed from: s  reason: collision with root package name */
    private float f14775s;

    /* renamed from: t  reason: collision with root package name */
    private float f14776t;

    /* renamed from: u  reason: collision with root package name */
    private g7.c f14777u;

    /* renamed from: v  reason: collision with root package name */
    private CropAdjustEdge f14778v;

    /* renamed from: w  reason: collision with root package name */
    private Rect f14779w;

    /* renamed from: x  reason: collision with root package name */
    private int f14780x;

    /* renamed from: y  reason: collision with root package name */
    private float f14781y;

    /* renamed from: z  reason: collision with root package name */
    private float[] f14782z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static abstract class SIDE {
        public static final SIDE TOP = new AnonymousClass1("TOP", 0);
        public static final SIDE BOTTOM = new AnonymousClass2("BOTTOM", 1);
        public static final SIDE LEFT = new AnonymousClass3("LEFT", 2);
        public static final SIDE RIGHT = new AnonymousClass4("RIGHT", 3);
        private static final /* synthetic */ SIDE[] $VALUES = $values();

        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface$SIDE$1  reason: invalid class name */
        /* loaded from: classes2.dex */
        enum AnonymousClass1 extends SIDE {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            boolean isOverLimit(float[] fArr, Rect rect) {
                if (fArr[1] < rect.top) {
                    return true;
                }
                return false;
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            void setLimit(float[] fArr, Rect rect) {
                fArr[0] = CropRotateSurface.o(fArr, rect.top);
                fArr[1] = rect.top;
            }
        }

        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface$SIDE$2  reason: invalid class name */
        /* loaded from: classes2.dex */
        enum AnonymousClass2 extends SIDE {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            boolean isOverLimit(float[] fArr, Rect rect) {
                if (fArr[1] > rect.bottom) {
                    return true;
                }
                return false;
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            void setLimit(float[] fArr, Rect rect) {
                fArr[0] = CropRotateSurface.o(fArr, rect.bottom);
                fArr[1] = rect.bottom;
            }
        }

        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface$SIDE$3  reason: invalid class name */
        /* loaded from: classes2.dex */
        enum AnonymousClass3 extends SIDE {
            AnonymousClass3(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            boolean isOverLimit(float[] fArr, Rect rect) {
                if (fArr[0] >= rect.left) {
                    return false;
                }
                return true;
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            void setLimit(float[] fArr, Rect rect) {
                fArr[1] = CropRotateSurface.p(fArr, rect.left);
                fArr[0] = rect.left;
            }
        }

        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface$SIDE$4  reason: invalid class name */
        /* loaded from: classes2.dex */
        enum AnonymousClass4 extends SIDE {
            AnonymousClass4(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            boolean isOverLimit(float[] fArr, Rect rect) {
                if (fArr[0] <= rect.right) {
                    return false;
                }
                return true;
            }

            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface.SIDE
            void setLimit(float[] fArr, Rect rect) {
                fArr[1] = CropRotateSurface.p(fArr, rect.right);
                fArr[0] = rect.right;
            }
        }

        private static /* synthetic */ SIDE[] $values() {
            return new SIDE[]{TOP, BOTTOM, LEFT, RIGHT};
        }

        private SIDE(String str, int i10) {
        }

        public static SIDE valueOf(String str) {
            return (SIDE) Enum.valueOf(SIDE.class, str);
        }

        public static SIDE[] values() {
            return (SIDE[]) $VALUES.clone();
        }

        abstract boolean isOverLimit(float[] fArr, Rect rect);

        abstract void setLimit(float[] fArr, Rect rect);

        /* synthetic */ SIDE(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14783a;

        static {
            int[] iArr = new int[CropAdjustEdge.values().length];
            f14783a = iArr;
            try {
                iArr[CropAdjustEdge.T_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14783a[CropAdjustEdge.T_R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14783a[CropAdjustEdge.B_R.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14783a[CropAdjustEdge.B_L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14783a[CropAdjustEdge.T.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14783a[CropAdjustEdge.B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14783a[CropAdjustEdge.L.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14783a[CropAdjustEdge.R.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public CropRotateSurface(Context context) {
        super(context);
        y();
        this.f14764h = new float[2];
        this.f14765i = new float[2];
        this.f14766j = 1.0f;
        this.f14767k = new g7.b();
        this.f14777u = g7.c.M();
        this.f14778v = null;
        this.f14779w = new Rect();
        this.f14780x = 0;
        this.f14781y = 1.0f;
        this.f14782z = new float[]{0.0f, 0.0f};
        this.A = 1.0f;
        this.B = g7.c.M();
        this.C = true;
        this.D = g7.c.M();
        this.f14773q = new Path();
        Paint paint = new Paint();
        this.f14771o = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f14772p = paint2;
        paint2.setAntiAlias(true);
        this.f14772p.setColor(1711276032);
        this.f14772p.setStyle(Paint.Style.STROKE);
        this.f14772p.setStrokeWidth(this.f14161d);
    }

    private boolean F(g7.b bVar, g7.c cVar, float[] fArr, boolean z10) {
        boolean D;
        SIDE[] values;
        this.D.U(cVar);
        if (z10) {
            g7.b a10 = bVar.a();
            float[] fArr2 = new float[4];
            D = false;
            for (SIDE side : SIDE.values()) {
                fArr2[0] = fArr[0];
                fArr2[1] = fArr[1];
                a10.mapPoints(fArr2);
                if (side.isOverLimit(fArr2, this.f14769m)) {
                    float[] l10 = this.D.l(this.f14778v);
                    float[] l11 = this.D.l(this.f14778v.opposite());
                    fArr2[0] = l10[0];
                    fArr2[1] = l10[1];
                    fArr2[2] = l11[0];
                    fArr2[3] = l11[1];
                    a10.mapPoints(fArr2);
                    side.setLimit(fArr2, this.f14769m);
                    if (z(fArr2[0]) && z(fArr2[1])) {
                        bVar.mapPoints(fArr2);
                        this.D.Y(this.f14778v, fArr2[0], fArr2[1]);
                        D = true;
                    }
                }
            }
            if (!D) {
                this.D.Z(this.f14778v, fArr);
            }
        } else {
            this.D.Z(this.f14778v, fArr);
            boolean D2 = D(bVar, this.f14778v.horizontalNeighborEdge(), this.f14778v.horizontalNeighborEdge().verticalNeighborEdge(), this.D) | D(bVar, this.f14778v.verticalNeighborEdge(), this.f14778v.verticalNeighborEdge().horizontalNeighborEdge(), this.D);
            CropAdjustEdge cropAdjustEdge = this.f14778v;
            D = D2 | D(bVar, cropAdjustEdge, cropAdjustEdge.opposite(), this.D);
        }
        float[] l12 = this.D.l(this.f14778v);
        if (!z(l12[0]) || !z(l12[1])) {
            return false;
        }
        cVar.Z(this.f14778v, l12);
        return D;
    }

    private void G(boolean z10, boolean z11) {
        if (this.f14769m.width() > 0 && this.f14769m.height() > 0 && this.f14843g.width() > 0 && this.f14843g.height() > 0) {
            this.f14781y = 1.0f;
            float[] fArr = this.f14782z;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            g7.c cropRect = getCropRect();
            v(cropRect, z10, z11);
            cropRect.N();
            this.f14768l.E();
        }
    }

    public static float o(float[] fArr, float f10) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        return f11 + (((f10 - f12) / (fArr[3] - f12)) * (f13 - f11));
    }

    public static float p(float[] fArr, float f10) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        return f12 + (((f10 - f11) / (fArr[2] - f11)) * (fArr[3] - f12));
    }

    private float q(float[] fArr, float[] fArr2) {
        float f10 = fArr[0] - fArr2[0];
        float f11 = fArr[1] - fArr2[1];
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    private void r(Canvas canvas, RectF rectF) {
        this.f14771o.setColor(E);
        this.f14771o.setStyle(Paint.Style.STROKE);
        this.f14771o.setStrokeWidth(this.f14161d * I);
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        canvas.drawLines(new float[]{f10 + 0.0f, f11, f12 - 0.0f, f11, f10, f11 + 0.0f, f10, f13 - 0.0f, f12, f11 + 0.0f, f12, f13 - 0.0f, f10 + 0.0f, f13, f12 - 0.0f, f13}, this.f14771o);
    }

    private void s(Canvas canvas, RectF rectF) {
        this.f14771o.setColor(E);
        this.f14771o.setStyle(Paint.Style.STROKE);
        this.f14771o.setStrokeWidth(this.f14161d * J);
        canvas.drawLines(new float[]{rectF.left, rectF.top + ((rectF.height() * 1.0f) / 3.0f), rectF.right, rectF.top + ((rectF.height() * 1.0f) / 3.0f), rectF.left, rectF.top + ((rectF.height() * 2.0f) / 3.0f), rectF.right, rectF.top + ((rectF.height() * 2.0f) / 3.0f), rectF.left + ((rectF.width() * 1.0f) / 3.0f), rectF.top, rectF.left + ((rectF.width() * 1.0f) / 3.0f), rectF.bottom, rectF.left + ((rectF.width() * 2.0f) / 3.0f), rectF.top, rectF.left + ((rectF.width() * 2.0f) / 3.0f), rectF.bottom}, this.f14771o);
    }

    private void t(Canvas canvas, RectF rectF) {
        this.f14771o.setColor(F);
        this.f14771o.setStyle(Paint.Style.FILL);
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        float f10 = width;
        canvas.drawRect(0.0f, 0.0f, f10, rectF.top, this.f14771o);
        canvas.drawRect(0.0f, rectF.top, rectF.left, rectF.bottom, this.f14771o);
        canvas.drawRect(rectF.right, rectF.top, f10, rectF.bottom, this.f14771o);
        canvas.drawRect(0.0f, rectF.bottom, f10, height, this.f14771o);
    }

    private void u(Canvas canvas, g7.c cVar, CropAdjustEdge cropAdjustEdge) {
        this.f14771o.setColor(G);
        this.f14771o.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f14771o.setStrokeWidth(this.f14161d * H);
        float f10 = this.f14161d * f.f14809q0;
        this.f14773q.reset();
        switch (a.f14783a[cropAdjustEdge.ordinal()]) {
            case 1:
                float f11 = f10 / 2.0f;
                this.f14773q.addCircle(f11, f11, f10, Path.Direction.CCW);
                break;
            case 2:
                this.f14773q.addCircle((-f10) / 2.0f, f10 / 2.0f, f10, Path.Direction.CCW);
                break;
            case 3:
                float f12 = (-f10) / 2.0f;
                this.f14773q.addCircle(f12, f12, f10, Path.Direction.CCW);
                break;
            case 4:
                this.f14773q.addCircle(f10 / 2.0f, (-f10) / 2.0f, f10, Path.Direction.CCW);
                break;
            case 5:
                this.f14773q.moveTo(((-this.f14161d) * K) / 1.5f, 0.0f);
                this.f14773q.lineTo((this.f14161d * K) / 1.5f, 0.0f);
                break;
            case 6:
                this.f14773q.moveTo(((-this.f14161d) * K) / 1.5f, 0.0f);
                this.f14773q.lineTo((this.f14161d * K) / 1.5f, 0.0f);
                break;
            case 7:
                this.f14773q.moveTo(0.0f, ((-this.f14161d) * K) / 1.5f);
                this.f14773q.lineTo(0.0f, (this.f14161d * K) / 1.5f);
                break;
            case 8:
                this.f14773q.moveTo(0.0f, ((-this.f14161d) * K) / 1.5f);
                this.f14773q.lineTo(0.0f, (this.f14161d * K) / 1.5f);
                break;
            default:
                throw new RuntimeException("bad corner");
        }
        float[] l10 = cVar.l(cropAdjustEdge);
        this.f14773q.offset(l10[0], l10[1]);
        canvas.drawPath(this.f14773q, this.f14771o);
    }

    private void v(g7.c cVar, boolean z10, boolean z11) {
        float f10;
        n nVar = this.f14158a;
        if (z10) {
            f10 = nVar.p();
        } else {
            f10 = 1.0f;
        }
        nVar.i(cVar, f10, z11);
    }

    private g7.c w(g7.b bVar) {
        g7.c j10 = this.f14768l.j(g7.c.I(), bVar);
        if (this.f14768l.C()) {
            j10.W(this.f14768l.g());
            j10.b0(this.f14768l.g());
        }
        j10.f0(P * this.f14161d);
        return j10;
    }

    private void y() {
        E = w4.q0();
        F = androidx.core.content.b.getColor(com.cv.lufick.common.helper.c.d(), R.color.crop_color_second);
        G = w4.P();
        H = 4.0f;
        I = 2.0f;
        J = 1.0f;
        K = 18.0f;
        L = 18.0f;
        M = 18.0f;
        N = 18.0f;
        O = 42.0f;
        P = 62.0f;
        Q = 10.2f;
    }

    public static boolean z(float f10) {
        if (f10 == f10 && Math.abs(f10) <= Float.MAX_VALUE) {
            return true;
        }
        return false;
    }

    protected void A() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a z10 = this.f14158a.z();
        boolean z11 = false;
        if (z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14103f && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14104g && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14106i && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14105h && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14107j && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14102e && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14109l) {
            if (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c == z10) {
                z11 = true;
            }
            setEnabled(z11);
        } else if (isEnabled()) {
            setEnabled(false);
        }
        n();
    }

    protected void B() {
        if (this.C) {
            this.C = false;
            G(isEnabled(), false);
        } else {
            G(isEnabled(), true);
        }
        n();
    }

    protected void C() {
        n();
    }

    public boolean D(g7.b bVar, CropAdjustEdge cropAdjustEdge, CropAdjustEdge cropAdjustEdge2, g7.c cVar) {
        SIDE[] values;
        g7.b a10 = bVar.a();
        float[] fArr = new float[4];
        boolean z10 = false;
        for (SIDE side : SIDE.values()) {
            float[] l10 = cVar.l(cropAdjustEdge);
            float[] l11 = cVar.l(cropAdjustEdge2);
            fArr[0] = l10[0];
            fArr[1] = l10[1];
            fArr[2] = l11[0];
            fArr[3] = l11[1];
            a10.mapPoints(fArr);
            if (side.isOverLimit(fArr, this.f14769m)) {
                side.setLimit(fArr, this.f14769m);
                if (z(fArr[0]) && z(fArr[1])) {
                    bVar.mapPoints(fArr);
                    cVar.Y(cropAdjustEdge, fArr[0], fArr[1]);
                    z10 = true;
                }
            }
        }
        return z10;
    }

    protected void E(g7.b bVar, g7.c cVar) {
        this.f14768l.I(bVar, cVar);
    }

    protected void H() {
        int E2 = this.f14158a.E();
        if (E2 < 0) {
            this.f14780x = 0;
        } else {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            int height = iArr[1] + this.f14843g.height();
            this.f14780x = height - Math.min(E2, height);
        }
        if (this.f14781y < 1.01f) {
            G(isEnabled(), true);
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b, v7.b
    public boolean b(l7.c cVar) {
        CropAdjustEdge cropAdjustEdge;
        super.b(cVar);
        l7.c i10 = cVar.i();
        if (isEnabled()) {
            g7.c cropRect = getCropRect();
            if (cVar.o()) {
                g7.c cropRect2 = getCropRect();
                v(cropRect2, true, true);
                cropRect2.N();
            } else if (cVar.n()) {
                this.f14767k.set(this.f14842f);
                g7.c w10 = w(this.f14767k);
                if (cVar.f() == 1) {
                    cropAdjustEdge = x(w10, i10.g(0));
                } else {
                    cropAdjustEdge = null;
                }
                this.f14778v = cropAdjustEdge;
                if (cropAdjustEdge != null) {
                    float[] l10 = w10.l(cropAdjustEdge);
                    this.f14775s = l10[0];
                    this.f14776t = l10[1];
                    this.f14766j = this.f14158a.C();
                    this.f14774r = w10.l(this.f14778v.opposite());
                    this.f14767k.a().mapPoints(this.f14774r);
                    this.f14767k.set(this.f14842f);
                    this.f14777u.U(cropRect);
                } else {
                    this.f14775s = cropRect.centerX();
                    this.f14776t = cropRect.centerY();
                    this.f14777u.U(cropRect);
                }
                w10.N();
            } else {
                g7.c w11 = w(this.f14767k);
                if (this.f14778v != null) {
                    c.a j10 = i10.j();
                    float[] fArr = {this.f14775s + j10.f48336d, this.f14776t + j10.f48337e};
                    j10.c();
                    boolean F2 = F(this.f14767k, w11, fArr, this.f14768l.C());
                    if (!this.f14768l.C() || F2) {
                        float[] l11 = w11.l(this.f14778v);
                        this.f14767k.a().mapPoints(l11);
                        this.f14158a.Y(this.f14766j, l11, fArr);
                    }
                    E(this.f14767k, w11);
                } else {
                    c.a j11 = cVar.j();
                    cropRect.U(this.f14777u);
                    cropRect.Q(1.0f / j11.f48338f);
                    cropRect.X(this.f14775s - j11.f48336d, this.f14776t - j11.f48337e);
                    j11.c();
                    setCropRect(cropRect);
                    g7.c cropRect3 = getCropRect();
                    v(cropRect3, true, false);
                    cropRect3.N();
                }
                w11.N();
            }
            cropRect.N();
            n();
        } else if (this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14108k || ((this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14103f || this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14106i || this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14104g || this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14105h || this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14109l || this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14110m) && cVar.f() == 2)) {
            if (cVar.n()) {
                float[] fArr2 = this.f14782z;
                this.f14775s = fArr2[0];
                this.f14776t = fArr2[1];
                this.A = this.f14781y;
            } else {
                c.a j12 = cVar.j();
                this.f14781y = Math.min(Math.max(this.A * j12.f48338f, 1.0f), Q);
                j12.c();
                Rect rect = this.f14779w;
                Rect rect2 = this.f14843g;
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom - this.f14780x);
                g7.c cropRect4 = getCropRect();
                this.B.U(cropRect4);
                float max = Math.max(Math.min(this.f14779w.width() / this.B.width(), this.f14779w.height() / this.B.height()), 0.1f);
                this.B.S(max);
                float f10 = max * this.f14781y;
                this.f14764h[0] = cropRect4.centerX();
                this.f14764h[1] = cropRect4.centerY();
                this.f14765i[0] = this.f14779w.centerX();
                this.f14765i[1] = this.f14779w.centerY();
                float max2 = Math.max(((this.B.width() * this.f14781y) - this.f14779w.width()) / 2.0f, 0.0f);
                float max3 = Math.max(((this.B.height() * this.f14781y) - this.f14779w.height()) / 2.0f, 0.0f);
                c.a j13 = i10.j();
                this.f14782z[0] = Math.max(-max2, Math.min(this.f14775s - j13.f48336d, max2));
                this.f14782z[1] = Math.max(-max3, Math.min(this.f14776t - j13.f48337e, max3));
                j13.c();
                float[] fArr3 = this.f14765i;
                float f11 = fArr3[0];
                float[] fArr4 = this.f14782z;
                fArr3[0] = f11 - fArr4[0];
                fArr3[1] = fArr3[1] - fArr4[1];
                this.f14158a.Y(f10, this.f14764h, fArr3);
                cropRect4.N();
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            return true;
        }
        return false;
    }

    @Override // v7.b
    public boolean f(l7.c cVar) {
        return false;
    }

    protected g7.c getCropRect() {
        return this.f14768l.h(g7.c.I());
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c == this.f14158a.z()) {
            if (this.f14158a.K()) {
                canvas.save();
                canvas.concat(this.f14842f);
                canvas.drawRect(this.f14769m, this.f14772p);
                canvas.restore();
            }
            g7.c w10 = w(this.f14842f);
            t(canvas, w10);
            s(canvas, w10);
            r(canvas, w10);
            u(canvas, w10, CropAdjustEdge.T_L);
            u(canvas, w10, CropAdjustEdge.T_R);
            u(canvas, w10, CropAdjustEdge.B_R);
            u(canvas, w10, CropAdjustEdge.B_L);
            if (!this.f14768l.C()) {
                u(canvas, w10, CropAdjustEdge.T);
                u(canvas, w10, CropAdjustEdge.B);
                u(canvas, w10, CropAdjustEdge.R);
                u(canvas, w10, CropAdjustEdge.L);
            }
            w10.N();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void k(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.k(bVar);
        this.f14768l = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void l(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.l(bVar);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d0 d0Var) {
        A();
    }

    protected void setCropRect(g7.c cVar) {
        this.f14768l.H(cVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (isEnabled() != z10) {
            super.setEnabled(z10);
            G(z10, true);
            if (!z10) {
                this.f14768l.E();
            }
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b, v7.b
    public void setImageRect(Rect rect) {
        this.f14769m = rect;
        this.f14770n = new RectF(rect);
    }

    public CropAdjustEdge x(g7.c cVar, float[] fArr) {
        float f10 = O * this.f14161d;
        CropAdjustEdge[] cropAdjustEdgeArr = CropAdjustEdge.EDGES;
        if (!this.f14768l.C()) {
            cropAdjustEdgeArr = CropAdjustEdge.EDGES_AND_SIDES;
        }
        CropAdjustEdge cropAdjustEdge = null;
        for (CropAdjustEdge cropAdjustEdge2 : cropAdjustEdgeArr) {
            float q10 = q(fArr, cVar.l(cropAdjustEdge2));
            if (q10 < f10) {
                cropAdjustEdge = cropAdjustEdge2;
                f10 = q10;
            }
        }
        return cropAdjustEdge;
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(i0 i0Var) {
        H();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.a aVar) {
        this.C = true;
        B();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.f fVar) {
        C();
    }
}
