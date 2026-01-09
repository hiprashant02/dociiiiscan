package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.core.content.res.l;
import androidx.core.graphics.e;
import com.box.androidsdk.content.models.BoxGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.opencv.android.LoaderCallbackInterface;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: VectorDrawableCompat.java */
/* loaded from: classes.dex */
public class f extends androidx.vectordrawable.graphics.drawable.e {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f6708k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    private h f6709b;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuffColorFilter f6710c;

    /* renamed from: d  reason: collision with root package name */
    private ColorFilter f6711d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6712e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6713f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable.ConstantState f6714g;

    /* renamed from: h  reason: collision with root package name */
    private final float[] f6715h;

    /* renamed from: i  reason: collision with root package name */
    private final Matrix f6716i;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f6717j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends AbstractC0098f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6744b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f6743a = androidx.core.graphics.e.d(string2);
            }
            this.f6745c = l.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.AbstractC0098f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (!l.p(xmlPullParser, "pathData")) {
                return;
            }
            TypedArray q10 = l.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f6681d);
            f(q10, xmlPullParser);
            q10.recycle();
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f6764a;

        /* renamed from: b  reason: collision with root package name */
        g f6765b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f6766c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f6767d;

        /* renamed from: e  reason: collision with root package name */
        boolean f6768e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f6769f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f6770g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f6771h;

        /* renamed from: i  reason: collision with root package name */
        int f6772i;

        /* renamed from: j  reason: collision with root package name */
        boolean f6773j;

        /* renamed from: k  reason: collision with root package name */
        boolean f6774k;

        /* renamed from: l  reason: collision with root package name */
        Paint f6775l;

        public h(h hVar) {
            this.f6766c = null;
            this.f6767d = f.f6708k;
            if (hVar != null) {
                this.f6764a = hVar.f6764a;
                g gVar = new g(hVar.f6765b);
                this.f6765b = gVar;
                if (hVar.f6765b.f6752e != null) {
                    gVar.f6752e = new Paint(hVar.f6765b.f6752e);
                }
                if (hVar.f6765b.f6751d != null) {
                    this.f6765b.f6751d = new Paint(hVar.f6765b.f6751d);
                }
                this.f6766c = hVar.f6766c;
                this.f6767d = hVar.f6767d;
                this.f6768e = hVar.f6768e;
            }
        }

        public boolean a(int i10, int i11) {
            if (i10 == this.f6769f.getWidth() && i11 == this.f6769f.getHeight()) {
                return true;
            }
            return false;
        }

        public boolean b() {
            if (!this.f6774k && this.f6770g == this.f6766c && this.f6771h == this.f6767d && this.f6773j == this.f6768e && this.f6772i == this.f6765b.getRootAlpha()) {
                return true;
            }
            return false;
        }

        public void c(int i10, int i11) {
            if (this.f6769f == null || !a(i10, i11)) {
                this.f6769f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f6774k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f6769f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f6775l == null) {
                Paint paint = new Paint();
                this.f6775l = paint;
                paint.setFilterBitmap(true);
            }
            this.f6775l.setAlpha(this.f6765b.getRootAlpha());
            this.f6775l.setColorFilter(colorFilter);
            return this.f6775l;
        }

        public boolean f() {
            if (this.f6765b.getRootAlpha() < 255) {
                return true;
            }
            return false;
        }

        public boolean g() {
            return this.f6765b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6764a;
        }

        public boolean h(int[] iArr) {
            boolean g10 = this.f6765b.g(iArr);
            this.f6774k |= g10;
            return g10;
        }

        public void i() {
            this.f6770g = this.f6766c;
            this.f6771h = this.f6767d;
            this.f6772i = this.f6765b.getRootAlpha();
            this.f6773j = this.f6768e;
            this.f6774k = false;
        }

        public void j(int i10, int i11) {
            this.f6769f.eraseColor(0);
            this.f6765b.b(new Canvas(this.f6769f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }

        public h() {
            this.f6766c = null;
            this.f6767d = f.f6708k;
            this.f6765b = new g();
        }
    }

    f() {
        this.f6713f = true;
        this.f6715h = new float[9];
        this.f6716i = new Matrix();
        this.f6717j = new Rect();
        this.f6709b = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static f b(Resources resources, int i10, Resources.Theme theme) {
        f fVar = new f();
        fVar.f6707a = androidx.core.content.res.h.f(resources, i10, theme);
        fVar.f6714g = new i(fVar.f6707a.getConstantState());
        return fVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = this.f6709b;
        g gVar = hVar.f6765b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f6755h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f6731b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f6763p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f6764a = cVar.f6746d | hVar.f6764a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f6731b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f6763p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f6764a = bVar.f6746d | hVar.f6764a;
                } else if (BoxGroup.TYPE.equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f6731b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f6763p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f6764a = dVar2.f6740k | hVar.f6764a;
                }
            } else if (eventType == 3 && BoxGroup.TYPE.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (!z10) {
            return;
        }
        throw new XmlPullParserException("no path defined");
    }

    private boolean e() {
        if (isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1) {
            return true;
        }
        return false;
    }

    private static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 9) {
                    switch (i10) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f6709b;
        g gVar = hVar.f6765b;
        hVar.f6767d = f(l.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList g10 = l.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (g10 != null) {
            hVar.f6766c = g10;
        }
        hVar.f6768e = l.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f6768e);
        gVar.f6758k = l.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f6758k);
        float j10 = l.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f6759l);
        gVar.f6759l = j10;
        if (gVar.f6758k > 0.0f) {
            if (j10 > 0.0f) {
                gVar.f6756i = typedArray.getDimension(3, gVar.f6756i);
                float dimension = typedArray.getDimension(2, gVar.f6757j);
                gVar.f6757j = dimension;
                if (gVar.f6756i > 0.0f) {
                    if (dimension > 0.0f) {
                        gVar.setAlpha(l.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                        String string = typedArray.getString(0);
                        if (string != null) {
                            gVar.f6761n = string;
                            gVar.f6763p.put(string, gVar);
                            return;
                        }
                        return;
                    }
                    throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
                }
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            }
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object c(String str) {
        return this.f6709b.f6765b.f6763p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.b(drawable);
            return false;
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f6717j);
        if (this.f6717j.width() > 0 && this.f6717j.height() > 0) {
            ColorFilter colorFilter = this.f6711d;
            if (colorFilter == null) {
                colorFilter = this.f6710c;
            }
            canvas.getMatrix(this.f6716i);
            this.f6716i.getValues(this.f6715h);
            float abs = Math.abs(this.f6715h[0]);
            float abs2 = Math.abs(this.f6715h[4]);
            float abs3 = Math.abs(this.f6715h[1]);
            float abs4 = Math.abs(this.f6715h[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f6717j.width() * abs));
            int min2 = Math.min(2048, (int) (this.f6717j.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f6717j;
                canvas.translate(rect.left, rect.top);
                if (e()) {
                    canvas.translate(this.f6717j.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f6717j.offsetTo(0, 0);
                this.f6709b.c(min, min2);
                if (!this.f6713f) {
                    this.f6709b.j(min, min2);
                } else if (!this.f6709b.b()) {
                    this.f6709b.j(min, min2);
                    this.f6709b.i();
                }
                this.f6709b.d(canvas, colorFilter, this.f6717j);
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f6713f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.f6709b.f6765b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f6709b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.e(drawable);
        }
        return this.f6711d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6707a != null) {
            return new i(this.f6707a.getConstantState());
        }
        this.f6709b.f6764a = getChangingConfigurations();
        return this.f6709b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f6709b.f6765b.f6757j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f6709b.f6765b.f6756i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return this.f6709b.f6768e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful() && ((hVar = this.f6709b) == null || (!hVar.g() && ((colorStateList = this.f6709b.f6766c) == null || !colorStateList.isStateful())))) {
            return false;
        }
        return true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6712e && super.mutate() == this) {
            this.f6709b = new h(this.f6709b);
            this.f6712e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f6709b;
        ColorStateList colorStateList = hVar.f6766c;
        if (colorStateList != null && (mode = hVar.f6767d) != null) {
            this.f6710c = i(this.f6710c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        } else {
            z10 = false;
        }
        if (hVar.g() && hVar.h(iArr)) {
            invalidateSelf();
            return true;
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f6709b.f6765b.getRootAlpha() != i10) {
            this.f6709b.f6765b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z10);
        } else {
            this.f6709b.f6768e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f6709b;
        if (hVar.f6766c != colorStateList) {
            hVar.f6766c = colorStateList;
            this.f6710c = i(this.f6710c, colorStateList, hVar.f6767d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.f6709b;
        if (hVar.f6767d != mode) {
            hVar.f6767d = mode;
            this.f6710c = i(this.f6710c, hVar.f6766c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    private static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f6776a;

        public i(Drawable.ConstantState constantState) {
            this.f6776a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6776a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6776a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f6707a = (VectorDrawable) this.f6776a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f6707a = (VectorDrawable) this.f6776a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f6707a = (VectorDrawable) this.f6776a.newDrawable(resources, theme);
            return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6711d = colorFilter;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.graphics.drawable.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0098f extends e {

        /* renamed from: a  reason: collision with root package name */
        protected e.b[] f6743a;

        /* renamed from: b  reason: collision with root package name */
        String f6744b;

        /* renamed from: c  reason: collision with root package name */
        int f6745c;

        /* renamed from: d  reason: collision with root package name */
        int f6746d;

        public AbstractC0098f() {
            super();
            this.f6743a = null;
            this.f6745c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            e.b[] bVarArr = this.f6743a;
            if (bVarArr != null) {
                e.b.d(bVarArr, path);
            }
        }

        public e.b[] getPathData() {
            return this.f6743a;
        }

        public String getPathName() {
            return this.f6744b;
        }

        public void setPathData(e.b[] bVarArr) {
            if (!androidx.core.graphics.e.b(this.f6743a, bVarArr)) {
                this.f6743a = androidx.core.graphics.e.f(bVarArr);
            } else {
                androidx.core.graphics.e.j(this.f6743a, bVarArr);
            }
        }

        public AbstractC0098f(AbstractC0098f abstractC0098f) {
            super();
            this.f6743a = null;
            this.f6745c = 0;
            this.f6744b = abstractC0098f.f6744b;
            this.f6746d = abstractC0098f.f6746d;
            this.f6743a = androidx.core.graphics.e.f(abstractC0098f.f6743a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f6707a;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f6709b;
        hVar.f6765b = new g();
        TypedArray q10 = l.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f6678a);
        h(q10, xmlPullParser, theme);
        q10.recycle();
        hVar.f6764a = getChangingConfigurations();
        hVar.f6774k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f6710c = i(this.f6710c, hVar.f6766c, hVar.f6767d);
    }

    f(h hVar) {
        this.f6713f = true;
        this.f6715h = new float[9];
        this.f6716i = new Matrix();
        this.f6717j = new Rect();
        this.f6709b = hVar;
        this.f6710c = i(this.f6710c, hVar.f6766c, hVar.f6767d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends AbstractC0098f {

        /* renamed from: e  reason: collision with root package name */
        private int[] f6718e;

        /* renamed from: f  reason: collision with root package name */
        androidx.core.content.res.d f6719f;

        /* renamed from: g  reason: collision with root package name */
        float f6720g;

        /* renamed from: h  reason: collision with root package name */
        androidx.core.content.res.d f6721h;

        /* renamed from: i  reason: collision with root package name */
        float f6722i;

        /* renamed from: j  reason: collision with root package name */
        float f6723j;

        /* renamed from: k  reason: collision with root package name */
        float f6724k;

        /* renamed from: l  reason: collision with root package name */
        float f6725l;

        /* renamed from: m  reason: collision with root package name */
        float f6726m;

        /* renamed from: n  reason: collision with root package name */
        Paint.Cap f6727n;

        /* renamed from: o  reason: collision with root package name */
        Paint.Join f6728o;

        /* renamed from: p  reason: collision with root package name */
        float f6729p;

        c() {
            this.f6720g = 0.0f;
            this.f6722i = 1.0f;
            this.f6723j = 1.0f;
            this.f6724k = 0.0f;
            this.f6725l = 1.0f;
            this.f6726m = 0.0f;
            this.f6727n = Paint.Cap.BUTT;
            this.f6728o = Paint.Join.MITER;
            this.f6729p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return cap;
                    }
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return join;
                    }
                    return Paint.Join.BEVEL;
                }
                return Paint.Join.ROUND;
            }
            return Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f6718e = null;
            if (!l.p(xmlPullParser, "pathData")) {
                return;
            }
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6744b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f6743a = androidx.core.graphics.e.d(string2);
            }
            this.f6721h = l.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.f6723j = l.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f6723j);
            this.f6727n = e(l.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f6727n);
            this.f6728o = f(l.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f6728o);
            this.f6729p = l.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f6729p);
            this.f6719f = l.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.f6722i = l.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f6722i);
            this.f6720g = l.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f6720g);
            this.f6725l = l.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f6725l);
            this.f6726m = l.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f6726m);
            this.f6724k = l.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f6724k);
            this.f6745c = l.k(typedArray, xmlPullParser, "fillType", 13, this.f6745c);
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            if (!this.f6721h.i() && !this.f6719f.i()) {
                return false;
            }
            return true;
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            return this.f6719f.j(iArr) | this.f6721h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray q10 = l.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f6680c);
            h(q10, xmlPullParser, theme);
            q10.recycle();
        }

        float getFillAlpha() {
            return this.f6723j;
        }

        int getFillColor() {
            return this.f6721h.e();
        }

        float getStrokeAlpha() {
            return this.f6722i;
        }

        int getStrokeColor() {
            return this.f6719f.e();
        }

        float getStrokeWidth() {
            return this.f6720g;
        }

        float getTrimPathEnd() {
            return this.f6725l;
        }

        float getTrimPathOffset() {
            return this.f6726m;
        }

        float getTrimPathStart() {
            return this.f6724k;
        }

        void setFillAlpha(float f10) {
            this.f6723j = f10;
        }

        void setFillColor(int i10) {
            this.f6721h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f6722i = f10;
        }

        void setStrokeColor(int i10) {
            this.f6719f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f6720g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f6725l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f6726m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f6724k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f6720g = 0.0f;
            this.f6722i = 1.0f;
            this.f6723j = 1.0f;
            this.f6724k = 0.0f;
            this.f6725l = 1.0f;
            this.f6726m = 0.0f;
            this.f6727n = Paint.Cap.BUTT;
            this.f6728o = Paint.Join.MITER;
            this.f6729p = 4.0f;
            this.f6718e = cVar.f6718e;
            this.f6719f = cVar.f6719f;
            this.f6720g = cVar.f6720g;
            this.f6722i = cVar.f6722i;
            this.f6721h = cVar.f6721h;
            this.f6745c = cVar.f6745c;
            this.f6723j = cVar.f6723j;
            this.f6724k = cVar.f6724k;
            this.f6725l = cVar.f6725l;
            this.f6726m = cVar.f6726m;
            this.f6727n = cVar.f6727n;
            this.f6728o = cVar.f6728o;
            this.f6729p = cVar.f6729p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: q  reason: collision with root package name */
        private static final Matrix f6747q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f6748a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f6749b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f6750c;

        /* renamed from: d  reason: collision with root package name */
        Paint f6751d;

        /* renamed from: e  reason: collision with root package name */
        Paint f6752e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f6753f;

        /* renamed from: g  reason: collision with root package name */
        private int f6754g;

        /* renamed from: h  reason: collision with root package name */
        final d f6755h;

        /* renamed from: i  reason: collision with root package name */
        float f6756i;

        /* renamed from: j  reason: collision with root package name */
        float f6757j;

        /* renamed from: k  reason: collision with root package name */
        float f6758k;

        /* renamed from: l  reason: collision with root package name */
        float f6759l;

        /* renamed from: m  reason: collision with root package name */
        int f6760m;

        /* renamed from: n  reason: collision with root package name */
        String f6761n;

        /* renamed from: o  reason: collision with root package name */
        Boolean f6762o;

        /* renamed from: p  reason: collision with root package name */
        final androidx.collection.a<String, Object> f6763p;

        public g() {
            this.f6750c = new Matrix();
            this.f6756i = 0.0f;
            this.f6757j = 0.0f;
            this.f6758k = 0.0f;
            this.f6759l = 0.0f;
            this.f6760m = LoaderCallbackInterface.INIT_FAILED;
            this.f6761n = null;
            this.f6762o = null;
            this.f6763p = new androidx.collection.a<>();
            this.f6755h = new d();
            this.f6748a = new Path();
            this.f6749b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f6730a.set(matrix);
            dVar.f6730a.preConcat(dVar.f6739j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f6731b.size(); i12++) {
                e eVar = dVar.f6731b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f6730a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof AbstractC0098f) {
                    d(dVar, (AbstractC0098f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, AbstractC0098f abstractC0098f, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            Path.FillType fillType;
            Path.FillType fillType2;
            float f10 = i10 / this.f6758k;
            float f11 = i11 / this.f6759l;
            float min = Math.min(f10, f11);
            Matrix matrix = dVar.f6730a;
            this.f6750c.set(matrix);
            this.f6750c.postScale(f10, f11);
            float e10 = e(matrix);
            if (e10 == 0.0f) {
                return;
            }
            abstractC0098f.d(this.f6748a);
            Path path = this.f6748a;
            this.f6749b.reset();
            if (abstractC0098f.c()) {
                Path path2 = this.f6749b;
                if (abstractC0098f.f6745c == 0) {
                    fillType2 = Path.FillType.WINDING;
                } else {
                    fillType2 = Path.FillType.EVEN_ODD;
                }
                path2.setFillType(fillType2);
                this.f6749b.addPath(path, this.f6750c);
                canvas.clipPath(this.f6749b);
                return;
            }
            c cVar = (c) abstractC0098f;
            float f12 = cVar.f6724k;
            if (f12 != 0.0f || cVar.f6725l != 1.0f) {
                float f13 = cVar.f6726m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f6725l + f13) % 1.0f;
                if (this.f6753f == null) {
                    this.f6753f = new PathMeasure();
                }
                this.f6753f.setPath(this.f6748a, false);
                float length = this.f6753f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f6753f.getSegment(f16, length, path, true);
                    this.f6753f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f6753f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f6749b.addPath(path, this.f6750c);
            if (cVar.f6721h.l()) {
                androidx.core.content.res.d dVar2 = cVar.f6721h;
                if (this.f6752e == null) {
                    Paint paint = new Paint(1);
                    this.f6752e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f6752e;
                if (dVar2.h()) {
                    Shader f18 = dVar2.f();
                    f18.setLocalMatrix(this.f6750c);
                    paint2.setShader(f18);
                    paint2.setAlpha(Math.round(cVar.f6723j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                    paint2.setColor(f.a(dVar2.e(), cVar.f6723j));
                }
                paint2.setColorFilter(colorFilter);
                Path path3 = this.f6749b;
                if (cVar.f6745c == 0) {
                    fillType = Path.FillType.WINDING;
                } else {
                    fillType = Path.FillType.EVEN_ODD;
                }
                path3.setFillType(fillType);
                canvas.drawPath(this.f6749b, paint2);
            }
            if (cVar.f6719f.l()) {
                androidx.core.content.res.d dVar3 = cVar.f6719f;
                if (this.f6751d == null) {
                    Paint paint3 = new Paint(1);
                    this.f6751d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f6751d;
                Paint.Join join = cVar.f6728o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f6727n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f6729p);
                if (dVar3.h()) {
                    Shader f19 = dVar3.f();
                    f19.setLocalMatrix(this.f6750c);
                    paint4.setShader(f19);
                    paint4.setAlpha(Math.round(cVar.f6722i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                    paint4.setColor(f.a(dVar3.e(), cVar.f6722i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f6720g * min * e10);
                canvas.drawPath(this.f6749b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a10 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max <= 0.0f) {
                return 0.0f;
            }
            return Math.abs(a10) / max;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f6755h, f6747q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f6762o == null) {
                this.f6762o = Boolean.valueOf(this.f6755h.a());
            }
            return this.f6762o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f6755h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f6760m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f6760m = i10;
        }

        public g(g gVar) {
            this.f6750c = new Matrix();
            this.f6756i = 0.0f;
            this.f6757j = 0.0f;
            this.f6758k = 0.0f;
            this.f6759l = 0.0f;
            this.f6760m = LoaderCallbackInterface.INIT_FAILED;
            this.f6761n = null;
            this.f6762o = null;
            androidx.collection.a<String, Object> aVar = new androidx.collection.a<>();
            this.f6763p = aVar;
            this.f6755h = new d(gVar.f6755h, aVar);
            this.f6748a = new Path(gVar.f6748a);
            this.f6749b = new Path(gVar.f6749b);
            this.f6756i = gVar.f6756i;
            this.f6757j = gVar.f6757j;
            this.f6758k = gVar.f6758k;
            this.f6759l = gVar.f6759l;
            this.f6754g = gVar.f6754g;
            this.f6760m = gVar.f6760m;
            this.f6761n = gVar.f6761n;
            String str = gVar.f6761n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f6762o = gVar.f6762o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f6730a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f6731b;

        /* renamed from: c  reason: collision with root package name */
        float f6732c;

        /* renamed from: d  reason: collision with root package name */
        private float f6733d;

        /* renamed from: e  reason: collision with root package name */
        private float f6734e;

        /* renamed from: f  reason: collision with root package name */
        private float f6735f;

        /* renamed from: g  reason: collision with root package name */
        private float f6736g;

        /* renamed from: h  reason: collision with root package name */
        private float f6737h;

        /* renamed from: i  reason: collision with root package name */
        private float f6738i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f6739j;

        /* renamed from: k  reason: collision with root package name */
        int f6740k;

        /* renamed from: l  reason: collision with root package name */
        private int[] f6741l;

        /* renamed from: m  reason: collision with root package name */
        private String f6742m;

        public d(d dVar, androidx.collection.a<String, Object> aVar) {
            super();
            AbstractC0098f bVar;
            this.f6730a = new Matrix();
            this.f6731b = new ArrayList<>();
            this.f6732c = 0.0f;
            this.f6733d = 0.0f;
            this.f6734e = 0.0f;
            this.f6735f = 1.0f;
            this.f6736g = 1.0f;
            this.f6737h = 0.0f;
            this.f6738i = 0.0f;
            Matrix matrix = new Matrix();
            this.f6739j = matrix;
            this.f6742m = null;
            this.f6732c = dVar.f6732c;
            this.f6733d = dVar.f6733d;
            this.f6734e = dVar.f6734e;
            this.f6735f = dVar.f6735f;
            this.f6736g = dVar.f6736g;
            this.f6737h = dVar.f6737h;
            this.f6738i = dVar.f6738i;
            this.f6741l = dVar.f6741l;
            String str = dVar.f6742m;
            this.f6742m = str;
            this.f6740k = dVar.f6740k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f6739j);
            ArrayList<e> arrayList = dVar.f6731b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f6731b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        bVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f6731b.add(bVar);
                    String str2 = bVar.f6744b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f6739j.reset();
            this.f6739j.postTranslate(-this.f6733d, -this.f6734e);
            this.f6739j.postScale(this.f6735f, this.f6736g);
            this.f6739j.postRotate(this.f6732c, 0.0f, 0.0f);
            this.f6739j.postTranslate(this.f6737h + this.f6733d, this.f6738i + this.f6734e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f6741l = null;
            this.f6732c = l.j(typedArray, xmlPullParser, "rotation", 5, this.f6732c);
            this.f6733d = typedArray.getFloat(1, this.f6733d);
            this.f6734e = typedArray.getFloat(2, this.f6734e);
            this.f6735f = l.j(typedArray, xmlPullParser, "scaleX", 3, this.f6735f);
            this.f6736g = l.j(typedArray, xmlPullParser, "scaleY", 4, this.f6736g);
            this.f6737h = l.j(typedArray, xmlPullParser, "translateX", 6, this.f6737h);
            this.f6738i = l.j(typedArray, xmlPullParser, "translateY", 7, this.f6738i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6742m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f6731b.size(); i10++) {
                if (this.f6731b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            boolean z10 = false;
            for (int i10 = 0; i10 < this.f6731b.size(); i10++) {
                z10 |= this.f6731b.get(i10).b(iArr);
            }
            return z10;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray q10 = l.q(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f6679b);
            e(q10, xmlPullParser);
            q10.recycle();
        }

        public String getGroupName() {
            return this.f6742m;
        }

        public Matrix getLocalMatrix() {
            return this.f6739j;
        }

        public float getPivotX() {
            return this.f6733d;
        }

        public float getPivotY() {
            return this.f6734e;
        }

        public float getRotation() {
            return this.f6732c;
        }

        public float getScaleX() {
            return this.f6735f;
        }

        public float getScaleY() {
            return this.f6736g;
        }

        public float getTranslateX() {
            return this.f6737h;
        }

        public float getTranslateY() {
            return this.f6738i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f6733d) {
                this.f6733d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f6734e) {
                this.f6734e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f6732c) {
                this.f6732c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f6735f) {
                this.f6735f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f6736g) {
                this.f6736g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f6737h) {
                this.f6737h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f6738i) {
                this.f6738i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f6730a = new Matrix();
            this.f6731b = new ArrayList<>();
            this.f6732c = 0.0f;
            this.f6733d = 0.0f;
            this.f6734e = 0.0f;
            this.f6735f = 1.0f;
            this.f6736g = 1.0f;
            this.f6737h = 0.0f;
            this.f6738i = 0.0f;
            this.f6739j = new Matrix();
            this.f6742m = null;
        }
    }
}
