package ua;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import hb.d;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import kb.g;
import kb.k;
import ua.b;
/* compiled from: BadgeDrawable.java */
/* loaded from: classes3.dex */
public class a extends Drawable implements p.b {

    /* renamed from: n  reason: collision with root package name */
    private static final int f53527n = R$style.Widget_MaterialComponents_Badge;

    /* renamed from: o  reason: collision with root package name */
    private static final int f53528o = R$attr.badgeStyle;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f53529a;

    /* renamed from: b  reason: collision with root package name */
    private final g f53530b;

    /* renamed from: c  reason: collision with root package name */
    private final p f53531c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f53532d;

    /* renamed from: e  reason: collision with root package name */
    private final b f53533e;

    /* renamed from: f  reason: collision with root package name */
    private float f53534f;

    /* renamed from: g  reason: collision with root package name */
    private float f53535g;

    /* renamed from: h  reason: collision with root package name */
    private int f53536h;

    /* renamed from: i  reason: collision with root package name */
    private float f53537i;

    /* renamed from: j  reason: collision with root package name */
    private float f53538j;

    /* renamed from: k  reason: collision with root package name */
    private float f53539k;

    /* renamed from: l  reason: collision with root package name */
    private WeakReference<View> f53540l;

    /* renamed from: m  reason: collision with root package name */
    private WeakReference<FrameLayout> f53541m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BadgeDrawable.java */
    /* renamed from: ua.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0719a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f53542a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f53543b;

        RunnableC0719a(View view, FrameLayout frameLayout) {
            this.f53542a = view;
            this.f53543b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.B(this.f53542a, this.f53543b);
        }
    }

    private a(Context context, int i10, int i11, int i12, b.a aVar) {
        int h10;
        int g10;
        this.f53529a = new WeakReference<>(context);
        s.c(context);
        this.f53532d = new Rect();
        p pVar = new p(this);
        this.f53531c = pVar;
        pVar.e().setTextAlign(Paint.Align.CENTER);
        b bVar = new b(context, i10, i11, i12, aVar);
        this.f53533e = bVar;
        if (bVar.x()) {
            h10 = bVar.k();
        } else {
            h10 = bVar.h();
        }
        if (bVar.x()) {
            g10 = bVar.j();
        } else {
            g10 = bVar.g();
        }
        this.f53530b = new g(k.b(context, h10, g10).m());
        y();
    }

    private static void A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void C() {
        View view;
        Context context = this.f53529a.get();
        WeakReference<View> weakReference = this.f53540l;
        FrameLayout frameLayout = null;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.f53532d);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.f53541m;
            if (weakReference2 != null) {
                frameLayout = weakReference2.get();
            }
            if (frameLayout != null || c.f53580a) {
                if (frameLayout == null) {
                    frameLayout = (ViewGroup) view.getParent();
                }
                frameLayout.offsetDescendantRectToMyCoords(view, rect2);
            }
            b(rect2, view);
            c.f(this.f53532d, this.f53534f, this.f53535g, this.f53538j, this.f53539k);
            float f10 = this.f53537i;
            if (f10 != -1.0f) {
                this.f53530b.Y(f10);
            }
            if (!rect.equals(this.f53532d)) {
                this.f53530b.setBounds(this.f53532d);
            }
        }
    }

    private void D() {
        this.f53536h = ((int) Math.pow(10.0d, j() - 1.0d)) - 1;
    }

    private void b(Rect rect, View view) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        if (!o()) {
            f10 = this.f53533e.f53547c;
        } else {
            f10 = this.f53533e.f53548d;
        }
        this.f53537i = f10;
        if (f10 != -1.0f) {
            this.f53539k = f10;
            this.f53538j = f10;
        } else {
            if (!o()) {
                f11 = this.f53533e.f53550f;
            } else {
                f11 = this.f53533e.f53552h;
            }
            this.f53539k = Math.round(f11 / 2.0f);
            if (!o()) {
                f12 = this.f53533e.f53549e;
            } else {
                f12 = this.f53533e.f53551g;
            }
            this.f53538j = Math.round(f12 / 2.0f);
        }
        if (k() > 9) {
            this.f53538j = Math.max(this.f53538j, (this.f53531c.f(f()) / 2.0f) + this.f53533e.f53553i);
        }
        int n10 = n();
        int f15 = this.f53533e.f();
        if (f15 != 8388691 && f15 != 8388693) {
            this.f53535g = rect.top + n10;
        } else {
            this.f53535g = rect.bottom - n10;
        }
        int m10 = m();
        int f16 = this.f53533e.f();
        if (f16 != 8388659 && f16 != 8388691) {
            if (g1.B(view) == 0) {
                f14 = (rect.right + this.f53538j) - m10;
            } else {
                f14 = (rect.left - this.f53538j) + m10;
            }
            this.f53534f = f14;
            return;
        }
        if (g1.B(view) == 0) {
            f13 = (rect.left - this.f53538j) + m10;
        } else {
            f13 = (rect.right + this.f53538j) - m10;
        }
        this.f53534f = f13;
    }

    public static a c(Context context) {
        return new a(context, 0, f53528o, f53527n, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(Context context, b.a aVar) {
        return new a(context, 0, f53528o, f53527n, aVar);
    }

    private void e(Canvas canvas) {
        Rect rect = new Rect();
        String f10 = f();
        this.f53531c.e().getTextBounds(f10, 0, f10.length(), rect);
        canvas.drawText(f10, this.f53534f, this.f53535g + (rect.height() / 2), this.f53531c.e());
    }

    private String f() {
        if (k() <= this.f53536h) {
            return NumberFormat.getInstance(this.f53533e.s()).format(k());
        }
        Context context = this.f53529a.get();
        if (context == null) {
            return "";
        }
        return String.format(this.f53533e.s(), context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f53536h), "+");
    }

    private int m() {
        int p10;
        int i10;
        if (o()) {
            p10 = this.f53533e.o();
        } else {
            p10 = this.f53533e.p();
        }
        if (this.f53533e.f53556l == 1) {
            if (o()) {
                i10 = this.f53533e.f53555k;
            } else {
                i10 = this.f53533e.f53554j;
            }
            p10 += i10;
        }
        return p10 + this.f53533e.b();
    }

    private int n() {
        int w10;
        if (o()) {
            w10 = this.f53533e.v();
        } else {
            w10 = this.f53533e.w();
        }
        if (this.f53533e.f53556l == 0) {
            w10 -= Math.round(this.f53539k);
        }
        return w10 + this.f53533e.c();
    }

    private void p() {
        this.f53531c.e().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void q() {
        ColorStateList valueOf = ColorStateList.valueOf(this.f53533e.e());
        if (this.f53530b.x() != valueOf) {
            this.f53530b.b0(valueOf);
            invalidateSelf();
        }
    }

    private void r() {
        FrameLayout frameLayout;
        WeakReference<View> weakReference = this.f53540l;
        if (weakReference != null && weakReference.get() != null) {
            View view = this.f53540l.get();
            WeakReference<FrameLayout> weakReference2 = this.f53541m;
            if (weakReference2 != null) {
                frameLayout = weakReference2.get();
            } else {
                frameLayout = null;
            }
            B(view, frameLayout);
        }
    }

    private void s() {
        int h10;
        int g10;
        Context context = this.f53529a.get();
        if (context == null) {
            return;
        }
        g gVar = this.f53530b;
        if (this.f53533e.x()) {
            h10 = this.f53533e.k();
        } else {
            h10 = this.f53533e.h();
        }
        if (this.f53533e.x()) {
            g10 = this.f53533e.j();
        } else {
            g10 = this.f53533e.g();
        }
        gVar.setShapeAppearanceModel(k.b(context, h10, g10).m());
        invalidateSelf();
    }

    private void t() {
        d dVar;
        Context context = this.f53529a.get();
        if (context == null || this.f53531c.d() == (dVar = new d(context, this.f53533e.u()))) {
            return;
        }
        this.f53531c.h(dVar, context);
        u();
        C();
        invalidateSelf();
    }

    private void u() {
        this.f53531c.e().setColor(this.f53533e.i());
        invalidateSelf();
    }

    private void v() {
        D();
        this.f53531c.i(true);
        C();
        invalidateSelf();
    }

    private void w() {
        this.f53531c.i(true);
        s();
        C();
        invalidateSelf();
    }

    private void x() {
        boolean y10 = this.f53533e.y();
        setVisible(y10, false);
        if (c.f53580a && h() != null && !y10) {
            ((ViewGroup) h().getParent()).invalidate();
        }
    }

    private void y() {
        s();
        t();
        v();
        w();
        p();
        q();
        u();
        r();
        C();
        x();
    }

    private void z(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f53541m;
            if (weakReference != null && weakReference.get() == viewGroup) {
                return;
            }
            A(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setId(R$id.mtrl_anchor_parent);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.setLayoutParams(view.getLayoutParams());
            frameLayout.setMinimumWidth(view.getWidth());
            frameLayout.setMinimumHeight(view.getHeight());
            int indexOfChild = viewGroup.indexOfChild(view);
            viewGroup.removeViewAt(indexOfChild);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(view);
            viewGroup.addView(frameLayout, indexOfChild);
            this.f53541m = new WeakReference<>(frameLayout);
            frameLayout.post(new RunnableC0719a(view, frameLayout));
        }
    }

    public void B(View view, FrameLayout frameLayout) {
        this.f53540l = new WeakReference<>(view);
        boolean z10 = c.f53580a;
        if (z10 && frameLayout == null) {
            z(view);
        } else {
            this.f53541m = new WeakReference<>(frameLayout);
        }
        if (!z10) {
            A(view);
        }
        C();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.p.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f53530b.draw(canvas);
            if (o()) {
                e(canvas);
            }
        }
    }

    public CharSequence g() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (o()) {
            if (this.f53533e.n() == 0 || (context = this.f53529a.get()) == null) {
                return null;
            }
            if (k() <= this.f53536h) {
                return context.getResources().getQuantityString(this.f53533e.n(), k(), Integer.valueOf(k()));
            }
            return context.getString(this.f53533e.l(), Integer.valueOf(this.f53536h));
        }
        return this.f53533e.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f53533e.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f53532d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f53532d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FrameLayout h() {
        WeakReference<FrameLayout> weakReference = this.f53541m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int i() {
        return this.f53533e.p();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public int j() {
        return this.f53533e.q();
    }

    public int k() {
        if (o()) {
            return this.f53533e.r();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b.a l() {
        return this.f53533e.t();
    }

    public boolean o() {
        return this.f53533e.x();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.p.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f53533e.A(i10);
        p();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
