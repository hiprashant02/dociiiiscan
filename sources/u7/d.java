package u7;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.BlurComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import l7.c;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import u6.d;
import u6.d0;
/* compiled from: BlurSurface.java */
/* loaded from: classes2.dex */
public class d extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b {
    private b.C0295b A;
    private g7.c B;

    /* renamed from: h  reason: collision with root package name */
    private final ValueAnimator f53467h;

    /* renamed from: i  reason: collision with root package name */
    private final Paint f53468i;

    /* renamed from: j  reason: collision with root package name */
    private final float f53469j;

    /* renamed from: k  reason: collision with root package name */
    private final RectF f53470k;

    /* renamed from: l  reason: collision with root package name */
    private final RectF f53471l;

    /* renamed from: m  reason: collision with root package name */
    private Rect f53472m;

    /* renamed from: n  reason: collision with root package name */
    private float f53473n;

    /* renamed from: o  reason: collision with root package name */
    private float f53474o;

    /* renamed from: p  reason: collision with root package name */
    private float f53475p;

    /* renamed from: q  reason: collision with root package name */
    private float f53476q;

    /* renamed from: r  reason: collision with root package name */
    private float f53477r;

    /* renamed from: s  reason: collision with root package name */
    private float f53478s;

    /* renamed from: t  reason: collision with root package name */
    private float f53479t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f53480u;

    /* renamed from: v  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b f53481v;

    /* renamed from: w  reason: collision with root package name */
    private Bitmap f53482w;

    /* renamed from: x  reason: collision with root package name */
    private Bitmap f53483x;

    /* renamed from: y  reason: collision with root package name */
    private Matrix f53484y;

    /* renamed from: z  reason: collision with root package name */
    private RectF f53485z;

    /* compiled from: BlurSurface.java */
    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f53479t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            d.this.m();
        }
    }

    public d(Context context, t7.a aVar) {
        super(context);
        this.f53470k = new RectF();
        this.f53471l = new RectF();
        this.f53472m = new Rect();
        this.f53473n = 0.0f;
        this.f53474o = 0.0f;
        this.f53475p = 0.0f;
        this.f53476q = 0.0f;
        this.f53477r = 0.0f;
        this.f53478s = 0.0f;
        this.f53479t = 0.0f;
        this.f53480u = false;
        CommunityMaterial.Icon3 icon3 = CommunityMaterial.Icon3.cmd_timer_sand_full;
        this.f53482w = k2.d(icon3, 30, 5).R();
        this.f53483x = k2.d(CommunityMaterial.Icon3.cmd_timelapse, 30, 5).R();
        this.f53484y = new Matrix();
        this.f53485z = new RectF();
        this.B = g7.c.M();
        this.f53469j = getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        this.f53468i = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(1627389951);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f53467h = ofFloat;
        ofFloat.setDuration(500L);
        ofFloat.setStartDelay(1000L);
        this.f53481v = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b) getStateHandler().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b.class);
        ofFloat.addUpdateListener(new a());
        setBackgroundColor(0);
        this.f53482w = k2.d(icon3, 30, 5).R();
        this.f53483x = k2.d(CommunityMaterial.Icon3.cmd_panorama, 30, 5).R();
        setWillNotDraw(false);
        setWillDrawUi(true);
    }

    public static float[] u(Matrix matrix, float f10, float f11, float f12, float[] fArr) {
        matrix.reset();
        matrix.preRotate(f12, f10, f11);
        matrix.mapPoints(fArr);
        return fArr;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b, v7.b
    public boolean b(l7.c cVar) {
        if (!isEnabled()) {
            return false;
        }
        g7.c o10 = this.f14158a.o(this.B);
        if (this.f53481v.h() != BlurComponent.MODE.NO_FOCUS) {
            b.C0295b c0295b = this.A;
            int e10 = cVar.e();
            if (e10 != 0) {
                if (e10 == 1) {
                    t(false);
                }
            } else {
                t(true);
            }
            if (cVar.n()) {
                this.f53473n = c0295b.b();
                this.f53474o = c0295b.f();
                this.f53475p = c0295b.f();
                this.f53476q = c0295b.a();
                this.f53477r = c0295b.d();
                this.f53478s = c0295b.e();
                if (cVar.f() == 1) {
                    this.f53480u = p(cVar.g(0));
                }
            } else if (this.f53480u) {
                c0295b.g(l7.c.d(cVar.g(0), new float[]{this.f53477r, this.f53478s}));
            } else {
                c.a j10 = cVar.j();
                float f10 = this.f53477r + j10.f48336d;
                float f11 = this.f53478s + j10.f48337e;
                float f12 = this.f53476q + j10.f48335c;
                float f13 = this.f53473n + j10.f48334b;
                j10.c();
                float f14 = ((RectF) o10).left;
                if (f14 > f10) {
                    this.f53477r += f14 - f10;
                    f10 = f14;
                }
                float f15 = ((RectF) o10).right;
                if (f15 < f10) {
                    this.f53477r += f15 - f10;
                    f10 = f15;
                }
                float f16 = ((RectF) o10).top;
                if (f16 > f11) {
                    this.f53478s += f16 - f11;
                    f11 = f16;
                }
                float f17 = ((RectF) o10).bottom;
                if (f17 < f11) {
                    this.f53478s += f17 - f11;
                    f11 = f17;
                }
                c0295b.h(f10, f11, f12, f13);
            }
            n();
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

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (isEnabled() && !this.f53481v.h().equals(BlurComponent.MODE.NO_FOCUS)) {
            b.C0295b c0295b = this.A;
            if (this.f53479t > 0.0f) {
                this.f53468i.setStrokeWidth(this.f53469j * 2.0f);
                this.f53468i.setAlpha(Math.round(this.f53479t * 128.0f));
                if (this.f53481v.h().equals(BlurComponent.MODE.RADIAL)) {
                    float[] fArr = {c0295b.d(), c0295b.e()};
                    this.f14842f.mapPoints(fArr);
                    float mapRadius = this.f14842f.mapRadius(c0295b.b());
                    float mapRadius2 = this.f14842f.mapRadius(c0295b.c());
                    RectF rectF = this.f53470k;
                    float f10 = fArr[0];
                    float f11 = fArr[1];
                    rectF.set(f10 - mapRadius, f11 - mapRadius, f10 + mapRadius, f11 + mapRadius);
                    RectF rectF2 = this.f53471l;
                    float f12 = fArr[0];
                    float f13 = fArr[1];
                    rectF2.set(f12 - mapRadius2, f13 - mapRadius2, f12 + mapRadius2, f13 + mapRadius2);
                    canvas.drawOval(this.f53470k, this.f53468i);
                    canvas.drawOval(this.f53471l, this.f53468i);
                    return;
                }
                float[] fArr2 = {c0295b.d(), c0295b.e()};
                float a10 = c0295b.a();
                float b10 = c0295b.b();
                float c10 = c0295b.c();
                Matrix matrix = this.f53484y;
                float f14 = fArr2[0];
                float f15 = fArr2[1];
                float max = Math.max(getWidth(), getHeight()) * 5.0f;
                float f16 = fArr2[0];
                float f17 = fArr2[1];
                float[] u10 = u(matrix, f14, f15, a10, new float[]{f14 - max, f15 - b10, f16 + max, f17 - b10, f16 - max, f17 + b10, f16 + max, f17 + b10});
                this.f14842f.mapPoints(u10);
                canvas.drawLine(u10[0], u10[1], u10[2], u10[3], this.f53468i);
                canvas.drawLine(u10[4], u10[5], u10[6], u10[7], this.f53468i);
                this.f14842f.mapPoints(fArr2);
                float mapRadius3 = this.f14842f.mapRadius(c10);
                float[] fArr3 = {fArr2[0], fArr2[1] - mapRadius3, fArr2[0], fArr2[1] + mapRadius3};
                canvas.save();
                float b11 = a10 + this.f14842f.b();
                if (this.f14842f.g()) {
                    b11 = 360.0f - b11;
                }
                this.f53484y.reset();
                this.f53484y.setRotate(b11, fArr2[0], fArr2[1]);
                canvas.concat(this.f53484y);
                this.f53485z.set(fArr2[0] - Math.min(this.f53482w.getWidth() / 2.0f, b10), fArr2[1] - Math.min(this.f53482w.getHeight() / 2.0f, b10), fArr2[0] + Math.min(this.f53482w.getWidth() / 2.0f, b10), fArr2[1] + Math.min(this.f53482w.getHeight() / 2.0f, b10));
                canvas.drawBitmap(this.f53482w, (Rect) null, this.f53485z, this.f53468i);
                this.f53485z.set(fArr3[0] - (this.f53483x.getWidth() / 2.0f), fArr3[1] - this.f53483x.getHeight(), fArr3[0] + (this.f53483x.getWidth() / 2.0f), fArr3[1]);
                canvas.drawBitmap(this.f53483x, (Rect) null, this.f53485z, this.f53468i);
                canvas.restore();
                canvas.save();
                this.f53484y.reset();
                this.f53484y.setRotate(b11 + 180.0f, fArr2[0], fArr2[1]);
                canvas.concat(this.f53484y);
                canvas.drawBitmap(this.f53483x, (Rect) null, this.f53485z, this.f53468i);
                canvas.restore();
            }
        }
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d.a aVar) {
        s();
    }

    public boolean p(float[] fArr) {
        if (this.f14161d * 20.0f < Math.abs(l7.c.d(fArr, new float[]{this.f53477r, this.f53478s}) - this.f53474o)) {
            return false;
        }
        return true;
    }

    protected void q() {
        boolean z10;
        if (this.f14158a.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14107j) {
            z10 = true;
        } else {
            z10 = false;
        }
        setEnabled(z10);
        m();
    }

    protected void r() {
        n();
    }

    protected void s() {
        if (this.f53481v.h() != BlurComponent.MODE.NO_FOCUS) {
            t(false);
        }
        n();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surfaceabstract.b, v7.b
    public void setImageRect(Rect rect) {
        this.f53472m = rect;
        this.A = this.f53481v.a(rect);
        n();
    }

    public void t(boolean z10) {
        if (z10) {
            this.f53467h.cancel();
            this.f53479t = 1.0f;
        } else {
            this.f53479t = 1.0f;
            this.f53467h.cancel();
            this.f53467h.start();
        }
        m();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d.b bVar) {
        r();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d0 d0Var) {
        q();
    }
}
