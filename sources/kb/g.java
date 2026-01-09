package kb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.material.R$attr;
import java.util.BitSet;
import kb.k;
import kb.l;
import kb.m;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: MaterialShapeDrawable.java */
/* loaded from: classes3.dex */
public class g extends Drawable implements n {

    /* renamed from: x  reason: collision with root package name */
    private static final String f47598x = "g";

    /* renamed from: y  reason: collision with root package name */
    private static final Paint f47599y;

    /* renamed from: a  reason: collision with root package name */
    private c f47600a;

    /* renamed from: b  reason: collision with root package name */
    private final m.g[] f47601b;

    /* renamed from: c  reason: collision with root package name */
    private final m.g[] f47602c;

    /* renamed from: d  reason: collision with root package name */
    private final BitSet f47603d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f47604e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f47605f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f47606g;

    /* renamed from: h  reason: collision with root package name */
    private final Path f47607h;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f47608i;

    /* renamed from: j  reason: collision with root package name */
    private final RectF f47609j;

    /* renamed from: k  reason: collision with root package name */
    private final Region f47610k;

    /* renamed from: l  reason: collision with root package name */
    private final Region f47611l;

    /* renamed from: m  reason: collision with root package name */
    private k f47612m;

    /* renamed from: n  reason: collision with root package name */
    private final Paint f47613n;

    /* renamed from: o  reason: collision with root package name */
    private final Paint f47614o;

    /* renamed from: p  reason: collision with root package name */
    private final jb.a f47615p;

    /* renamed from: q  reason: collision with root package name */
    private final l.b f47616q;

    /* renamed from: r  reason: collision with root package name */
    private final l f47617r;

    /* renamed from: s  reason: collision with root package name */
    private PorterDuffColorFilter f47618s;

    /* renamed from: t  reason: collision with root package name */
    private PorterDuffColorFilter f47619t;

    /* renamed from: u  reason: collision with root package name */
    private int f47620u;

    /* renamed from: v  reason: collision with root package name */
    private final RectF f47621v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f47622w;

    /* compiled from: MaterialShapeDrawable.java */
    /* loaded from: classes3.dex */
    class a implements l.b {
        a() {
        }

        @Override // kb.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f47603d.set(i10, mVar.e());
            g.this.f47601b[i10] = mVar.f(matrix);
        }

        @Override // kb.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f47603d.set(i10 + 4, mVar.e());
            g.this.f47602c[i10] = mVar.f(matrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialShapeDrawable.java */
    /* loaded from: classes3.dex */
    public class b implements k.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f47624a;

        b(float f10) {
            this.f47624a = f10;
        }

        @Override // kb.k.c
        public kb.c a(kb.c cVar) {
            if (!(cVar instanceof i)) {
                return new kb.b(this.f47624a, cVar);
            }
            return cVar;
        }
    }

    static {
        Paint paint = new Paint(1);
        f47599y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float G() {
        if (P()) {
            return this.f47614o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean N() {
        c cVar = this.f47600a;
        int i10 = cVar.f47642q;
        if (i10 != 1 && cVar.f47643r > 0 && (i10 == 2 || X())) {
            return true;
        }
        return false;
    }

    private boolean O() {
        Paint.Style style = this.f47600a.f47647v;
        if (style != Paint.Style.FILL_AND_STROKE && style != Paint.Style.FILL) {
            return false;
        }
        return true;
    }

    private boolean P() {
        Paint.Style style = this.f47600a.f47647v;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f47614o.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    private void R() {
        super.invalidateSelf();
    }

    private void U(Canvas canvas) {
        if (!N()) {
            return;
        }
        canvas.save();
        W(canvas);
        if (!this.f47622w) {
            n(canvas);
            canvas.restore();
            return;
        }
        int width = (int) (this.f47621v.width() - getBounds().width());
        int height = (int) (this.f47621v.height() - getBounds().height());
        if (width >= 0 && height >= 0) {
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f47621v.width()) + (this.f47600a.f47643r * 2) + width, ((int) this.f47621v.height()) + (this.f47600a.f47643r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f10 = (getBounds().left - this.f47600a.f47643r) - width;
            float f11 = (getBounds().top - this.f47600a.f47643r) - height;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(createBitmap, f10, f11, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
            return;
        }
        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
    }

    private static int V(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void W(Canvas canvas) {
        canvas.translate(B(), C());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (z10) {
            int color = paint.getColor();
            int l10 = l(color);
            this.f47620u = l10;
            if (l10 != color) {
                return new PorterDuffColorFilter(l10, PorterDuff.Mode.SRC_IN);
            }
            return null;
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f47600a.f47635j != 1.0f) {
            this.f47605f.reset();
            Matrix matrix = this.f47605f;
            float f10 = this.f47600a.f47635j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f47605f);
        }
        path.computeBounds(this.f47621v, true);
    }

    private void i() {
        k y10 = E().y(new b(-G()));
        this.f47612m = y10;
        this.f47617r.d(y10, this.f47600a.f47636k, v(), this.f47607h);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f47620u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        if (colorStateList != null && mode != null) {
            return j(colorStateList, mode, z10);
        }
        return f(paint, z10);
    }

    private boolean l0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f47600a.f47629d != null && color2 != (colorForState2 = this.f47600a.f47629d.getColorForState(iArr, (color2 = this.f47613n.getColor())))) {
            this.f47613n.setColor(colorForState2);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f47600a.f47630e != null && color != (colorForState = this.f47600a.f47630e.getColorForState(iArr, (color = this.f47614o.getColor())))) {
            this.f47614o.setColor(colorForState);
            return true;
        }
        return z10;
    }

    public static g m(Context context, float f10) {
        int c10 = ab.a.c(context, R$attr.colorSurface, g.class.getSimpleName());
        g gVar = new g();
        gVar.Q(context);
        gVar.b0(ColorStateList.valueOf(c10));
        gVar.a0(f10);
        return gVar;
    }

    private boolean m0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f47618s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f47619t;
        c cVar = this.f47600a;
        this.f47618s = k(cVar.f47632g, cVar.f47633h, this.f47613n, true);
        c cVar2 = this.f47600a;
        this.f47619t = k(cVar2.f47631f, cVar2.f47633h, this.f47614o, false);
        c cVar3 = this.f47600a;
        if (cVar3.f47646u) {
            this.f47615p.d(cVar3.f47632g.getColorForState(getState(), 0));
        }
        if (!androidx.core.util.c.a(porterDuffColorFilter, this.f47618s) || !androidx.core.util.c.a(porterDuffColorFilter2, this.f47619t)) {
            return true;
        }
        return false;
    }

    private void n(Canvas canvas) {
        if (this.f47603d.cardinality() > 0) {
            Log.w(f47598x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f47600a.f47644s != 0) {
            canvas.drawPath(this.f47606g, this.f47615p.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f47601b[i10].b(this.f47615p, this.f47600a.f47643r, canvas);
            this.f47602c[i10].b(this.f47615p, this.f47600a.f47643r, canvas);
        }
        if (this.f47622w) {
            int B = B();
            int C = C();
            canvas.translate(-B, -C);
            canvas.drawPath(this.f47606g, f47599y);
            canvas.translate(B, C);
        }
    }

    private void n0() {
        float M = M();
        this.f47600a.f47643r = (int) Math.ceil(0.75f * M);
        this.f47600a.f47644s = (int) Math.ceil(M * 0.25f);
        m0();
        R();
    }

    private void o(Canvas canvas) {
        q(canvas, this.f47613n, this.f47606g, this.f47600a.f47626a, u());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (kVar.u(rectF)) {
            float a10 = kVar.t().a(rectF) * this.f47600a.f47636k;
            canvas.drawRoundRect(rectF, a10, a10, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    private RectF v() {
        this.f47609j.set(u());
        float G = G();
        this.f47609j.inset(G, G);
        return this.f47609j;
    }

    public int A() {
        return this.f47620u;
    }

    public int B() {
        c cVar = this.f47600a;
        return (int) (cVar.f47644s * Math.sin(Math.toRadians(cVar.f47645t)));
    }

    public int C() {
        c cVar = this.f47600a;
        return (int) (cVar.f47644s * Math.cos(Math.toRadians(cVar.f47645t)));
    }

    public int D() {
        return this.f47600a.f47643r;
    }

    public k E() {
        return this.f47600a.f47626a;
    }

    public ColorStateList F() {
        return this.f47600a.f47630e;
    }

    public float H() {
        return this.f47600a.f47637l;
    }

    public ColorStateList I() {
        return this.f47600a.f47632g;
    }

    public float J() {
        return this.f47600a.f47626a.r().a(u());
    }

    public float K() {
        return this.f47600a.f47626a.t().a(u());
    }

    public float L() {
        return this.f47600a.f47641p;
    }

    public float M() {
        return w() + L();
    }

    public void Q(Context context) {
        this.f47600a.f47627b = new db.a(context);
        n0();
    }

    public boolean S() {
        db.a aVar = this.f47600a.f47627b;
        if (aVar != null && aVar.e()) {
            return true;
        }
        return false;
    }

    public boolean T() {
        return this.f47600a.f47626a.u(u());
    }

    public boolean X() {
        int i10 = Build.VERSION.SDK_INT;
        if (!T() && !this.f47606g.isConvex() && i10 < 29) {
            return true;
        }
        return false;
    }

    public void Y(float f10) {
        setShapeAppearanceModel(this.f47600a.f47626a.w(f10));
    }

    public void Z(kb.c cVar) {
        setShapeAppearanceModel(this.f47600a.f47626a.x(cVar));
    }

    public void a0(float f10) {
        c cVar = this.f47600a;
        if (cVar.f47640o != f10) {
            cVar.f47640o = f10;
            n0();
        }
    }

    public void b0(ColorStateList colorStateList) {
        c cVar = this.f47600a;
        if (cVar.f47629d != colorStateList) {
            cVar.f47629d = colorStateList;
            onStateChange(getState());
        }
    }

    public void c0(float f10) {
        c cVar = this.f47600a;
        if (cVar.f47636k != f10) {
            cVar.f47636k = f10;
            this.f47604e = true;
            invalidateSelf();
        }
    }

    public void d0(int i10, int i11, int i12, int i13) {
        c cVar = this.f47600a;
        if (cVar.f47634i == null) {
            cVar.f47634i = new Rect();
        }
        this.f47600a.f47634i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f47613n.setColorFilter(this.f47618s);
        int alpha = this.f47613n.getAlpha();
        this.f47613n.setAlpha(V(alpha, this.f47600a.f47638m));
        this.f47614o.setColorFilter(this.f47619t);
        this.f47614o.setStrokeWidth(this.f47600a.f47637l);
        int alpha2 = this.f47614o.getAlpha();
        this.f47614o.setAlpha(V(alpha2, this.f47600a.f47638m));
        if (this.f47604e) {
            i();
            g(u(), this.f47606g);
            this.f47604e = false;
        }
        U(canvas);
        if (O()) {
            o(canvas);
        }
        if (P()) {
            r(canvas);
        }
        this.f47613n.setAlpha(alpha);
        this.f47614o.setAlpha(alpha2);
    }

    public void e0(float f10) {
        c cVar = this.f47600a;
        if (cVar.f47639n != f10) {
            cVar.f47639n = f10;
            n0();
        }
    }

    public void f0(boolean z10) {
        this.f47622w = z10;
    }

    public void g0(int i10) {
        this.f47615p.d(i10);
        this.f47600a.f47646u = false;
        R();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f47600a.f47638m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f47600a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f47600a.f47642q == 2) {
            return;
        }
        if (T()) {
            outline.setRoundRect(getBounds(), J() * this.f47600a.f47636k);
            return;
        }
        g(u(), this.f47606g);
        cb.b.f(outline, this.f47606g);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f47600a.f47634i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f47610k.set(getBounds());
        g(u(), this.f47606g);
        this.f47611l.setPath(this.f47606g, this.f47610k);
        this.f47610k.op(this.f47611l, Region.Op.DIFFERENCE);
        return this.f47610k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h(RectF rectF, Path path) {
        l lVar = this.f47617r;
        c cVar = this.f47600a;
        lVar.e(cVar.f47626a, cVar.f47636k, rectF, this.f47616q, path);
    }

    public void h0(float f10, int i10) {
        k0(f10);
        j0(ColorStateList.valueOf(i10));
    }

    public void i0(float f10, ColorStateList colorStateList) {
        k0(f10);
        j0(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f47604e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        if (!super.isStateful() && (((colorStateList = this.f47600a.f47632g) == null || !colorStateList.isStateful()) && (((colorStateList2 = this.f47600a.f47631f) == null || !colorStateList2.isStateful()) && (((colorStateList3 = this.f47600a.f47630e) == null || !colorStateList3.isStateful()) && ((colorStateList4 = this.f47600a.f47629d) == null || !colorStateList4.isStateful()))))) {
            return false;
        }
        return true;
    }

    public void j0(ColorStateList colorStateList) {
        c cVar = this.f47600a;
        if (cVar.f47630e != colorStateList) {
            cVar.f47630e = colorStateList;
            onStateChange(getState());
        }
    }

    public void k0(float f10) {
        this.f47600a.f47637l = f10;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int l(int i10) {
        float M = M() + z();
        db.a aVar = this.f47600a.f47627b;
        if (aVar != null) {
            return aVar.c(i10, M);
        }
        return i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f47600a = new c(this.f47600a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f47604e = true;
        super.onBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.p.b
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        boolean l02 = l0(iArr);
        boolean m02 = m0();
        if (!l02 && !m02) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f47600a.f47626a, rectF);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(Canvas canvas) {
        q(canvas, this.f47614o, this.f47607h, this.f47612m, v());
    }

    public float s() {
        return this.f47600a.f47626a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f47600a;
        if (cVar.f47638m != i10) {
            cVar.f47638m = i10;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f47600a.f47628c = colorFilter;
        R();
    }

    @Override // kb.n
    public void setShapeAppearanceModel(k kVar) {
        this.f47600a.f47626a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f47600a.f47632g = colorStateList;
        m0();
        R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f47600a;
        if (cVar.f47633h != mode) {
            cVar.f47633h = mode;
            m0();
            R();
        }
    }

    public float t() {
        return this.f47600a.f47626a.l().a(u());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public RectF u() {
        this.f47608i.set(getBounds());
        return this.f47608i;
    }

    public float w() {
        return this.f47600a.f47640o;
    }

    public ColorStateList x() {
        return this.f47600a.f47629d;
    }

    public float y() {
        return this.f47600a.f47636k;
    }

    public float z() {
        return this.f47600a.f47639n;
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g(c cVar) {
        l lVar;
        this.f47601b = new m.g[4];
        this.f47602c = new m.g[4];
        this.f47603d = new BitSet(8);
        this.f47605f = new Matrix();
        this.f47606g = new Path();
        this.f47607h = new Path();
        this.f47608i = new RectF();
        this.f47609j = new RectF();
        this.f47610k = new Region();
        this.f47611l = new Region();
        Paint paint = new Paint(1);
        this.f47613n = paint;
        Paint paint2 = new Paint(1);
        this.f47614o = paint2;
        this.f47615p = new jb.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f47617r = lVar;
        this.f47621v = new RectF();
        this.f47622w = true;
        this.f47600a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m0();
        l0(getState());
        this.f47616q = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MaterialShapeDrawable.java */
    /* loaded from: classes3.dex */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        k f47626a;

        /* renamed from: b  reason: collision with root package name */
        db.a f47627b;

        /* renamed from: c  reason: collision with root package name */
        ColorFilter f47628c;

        /* renamed from: d  reason: collision with root package name */
        ColorStateList f47629d;

        /* renamed from: e  reason: collision with root package name */
        ColorStateList f47630e;

        /* renamed from: f  reason: collision with root package name */
        ColorStateList f47631f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f47632g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f47633h;

        /* renamed from: i  reason: collision with root package name */
        Rect f47634i;

        /* renamed from: j  reason: collision with root package name */
        float f47635j;

        /* renamed from: k  reason: collision with root package name */
        float f47636k;

        /* renamed from: l  reason: collision with root package name */
        float f47637l;

        /* renamed from: m  reason: collision with root package name */
        int f47638m;

        /* renamed from: n  reason: collision with root package name */
        float f47639n;

        /* renamed from: o  reason: collision with root package name */
        float f47640o;

        /* renamed from: p  reason: collision with root package name */
        float f47641p;

        /* renamed from: q  reason: collision with root package name */
        int f47642q;

        /* renamed from: r  reason: collision with root package name */
        int f47643r;

        /* renamed from: s  reason: collision with root package name */
        int f47644s;

        /* renamed from: t  reason: collision with root package name */
        int f47645t;

        /* renamed from: u  reason: collision with root package name */
        boolean f47646u;

        /* renamed from: v  reason: collision with root package name */
        Paint.Style f47647v;

        public c(k kVar, db.a aVar) {
            this.f47629d = null;
            this.f47630e = null;
            this.f47631f = null;
            this.f47632g = null;
            this.f47633h = PorterDuff.Mode.SRC_IN;
            this.f47634i = null;
            this.f47635j = 1.0f;
            this.f47636k = 1.0f;
            this.f47638m = LoaderCallbackInterface.INIT_FAILED;
            this.f47639n = 0.0f;
            this.f47640o = 0.0f;
            this.f47641p = 0.0f;
            this.f47642q = 0;
            this.f47643r = 0;
            this.f47644s = 0;
            this.f47645t = 0;
            this.f47646u = false;
            this.f47647v = Paint.Style.FILL_AND_STROKE;
            this.f47626a = kVar;
            this.f47627b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f47604e = true;
            return gVar;
        }

        public c(c cVar) {
            this.f47629d = null;
            this.f47630e = null;
            this.f47631f = null;
            this.f47632g = null;
            this.f47633h = PorterDuff.Mode.SRC_IN;
            this.f47634i = null;
            this.f47635j = 1.0f;
            this.f47636k = 1.0f;
            this.f47638m = LoaderCallbackInterface.INIT_FAILED;
            this.f47639n = 0.0f;
            this.f47640o = 0.0f;
            this.f47641p = 0.0f;
            this.f47642q = 0;
            this.f47643r = 0;
            this.f47644s = 0;
            this.f47645t = 0;
            this.f47646u = false;
            this.f47647v = Paint.Style.FILL_AND_STROKE;
            this.f47626a = cVar.f47626a;
            this.f47627b = cVar.f47627b;
            this.f47637l = cVar.f47637l;
            this.f47628c = cVar.f47628c;
            this.f47629d = cVar.f47629d;
            this.f47630e = cVar.f47630e;
            this.f47633h = cVar.f47633h;
            this.f47632g = cVar.f47632g;
            this.f47638m = cVar.f47638m;
            this.f47635j = cVar.f47635j;
            this.f47644s = cVar.f47644s;
            this.f47642q = cVar.f47642q;
            this.f47646u = cVar.f47646u;
            this.f47636k = cVar.f47636k;
            this.f47639n = cVar.f47639n;
            this.f47640o = cVar.f47640o;
            this.f47641p = cVar.f47641p;
            this.f47643r = cVar.f47643r;
            this.f47645t = cVar.f47645t;
            this.f47631f = cVar.f47631f;
            this.f47647v = cVar.f47647v;
            if (cVar.f47634i != null) {
                this.f47634i = new Rect(cVar.f47634i);
            }
        }
    }
}
