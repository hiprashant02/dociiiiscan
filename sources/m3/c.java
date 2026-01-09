package m3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;
import m3.g;
import t3.k;
/* compiled from: GifDrawable.java */
/* loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* renamed from: a  reason: collision with root package name */
    private final a f48697a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f48698b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f48699c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f48700d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f48701e;

    /* renamed from: f  reason: collision with root package name */
    private int f48702f;

    /* renamed from: g  reason: collision with root package name */
    private int f48703g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f48704h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f48705i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f48706j;

    /* renamed from: k  reason: collision with root package name */
    private List<androidx.vectordrawable.graphics.drawable.b> f48707k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    public static final class a extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        final g f48708a;

        a(g gVar) {
            this.f48708a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, z2.a aVar, b3.g<Bitmap> gVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.c(context), aVar, i10, i11, gVar, bitmap)));
    }

    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f48706j == null) {
            this.f48706j = new Rect();
        }
        return this.f48706j;
    }

    private Paint h() {
        if (this.f48705i == null) {
            this.f48705i = new Paint(2);
        }
        return this.f48705i;
    }

    private void j() {
        List<androidx.vectordrawable.graphics.drawable.b> list = this.f48707k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f48707k.get(i10).b(this);
            }
        }
    }

    private void l() {
        this.f48702f = 0;
    }

    private void n() {
        k.a(!this.f48700d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f48697a.f48708a.f() == 1) {
            invalidateSelf();
        } else if (!this.f48698b) {
            this.f48698b = true;
            this.f48697a.f48708a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f48698b = false;
        this.f48697a.f48708a.s(this);
    }

    @Override // m3.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f48702f++;
        }
        int i10 = this.f48703g;
        if (i10 != -1 && this.f48702f >= i10) {
            j();
            stop();
        }
    }

    public ByteBuffer c() {
        return this.f48697a.f48708a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f48700d) {
            return;
        }
        if (this.f48704h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f48704h = false;
        }
        canvas.drawBitmap(this.f48697a.f48708a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f48697a.f48708a.e();
    }

    public int f() {
        return this.f48697a.f48708a.f();
    }

    public int g() {
        return this.f48697a.f48708a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f48697a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f48697a.f48708a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f48697a.f48708a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f48697a.f48708a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f48698b;
    }

    public void k() {
        this.f48700d = true;
        this.f48697a.f48708a.a();
    }

    public void m(b3.g<Bitmap> gVar, Bitmap bitmap) {
        this.f48697a.f48708a.o(gVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f48704h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.a(!this.f48700d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f48701e = z10;
        if (!z10) {
            o();
        } else if (this.f48699c) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f48699c = true;
        l();
        if (this.f48701e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f48699c = false;
        o();
    }

    c(a aVar) {
        this.f48701e = true;
        this.f48703g = -1;
        this.f48697a = (a) k.d(aVar);
    }
}
