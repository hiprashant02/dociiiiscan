package bb;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.c;
import androidx.appcompat.view.d;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import kb.g;
/* compiled from: MaterialAlertDialogBuilder.java */
/* loaded from: classes3.dex */
public class b extends c.a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f7623e = R$attr.alertDialogStyle;

    /* renamed from: f  reason: collision with root package name */
    private static final int f7624f = R$style.MaterialAlertDialog_MaterialComponents;

    /* renamed from: g  reason: collision with root package name */
    private static final int f7625g = R$attr.materialAlertDialogTheme;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f7626c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f7627d;

    public b(Context context) {
        this(context, 0);
    }

    private static Context x(Context context) {
        int y10 = y(context);
        Context c10 = nb.a.c(context, null, f7623e, f7624f);
        if (y10 == 0) {
            return c10;
        }
        return new d(c10, y10);
    }

    private static int y(Context context) {
        TypedValue a10 = hb.b.a(context, f7625g);
        if (a10 == null) {
            return 0;
        }
        return a10.data;
    }

    private static int z(Context context, int i10) {
        if (i10 == 0) {
            return y(context);
        }
        return i10;
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: A */
    public b c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (b) super.c(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: B */
    public b d(boolean z10) {
        return (b) super.d(z10);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: C */
    public b e(View view) {
        return (b) super.e(view);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: D */
    public b f(Drawable drawable) {
        return (b) super.f(drawable);
    }

    public b E(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (b) super.g(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: F */
    public b h(int i10) {
        return (b) super.h(i10);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: G */
    public b i(CharSequence charSequence) {
        return (b) super.i(charSequence);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: H */
    public b j(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (b) super.j(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: I */
    public b k(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.k(i10, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: J */
    public b l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.l(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: K */
    public b m(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.m(i10, onClickListener);
    }

    public b L(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.n(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: M */
    public b o(DialogInterface.OnKeyListener onKeyListener) {
        return (b) super.o(onKeyListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: N */
    public b p(int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.p(i10, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: O */
    public b q(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (b) super.q(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: P */
    public b r(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.r(listAdapter, i10, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: Q */
    public b s(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
        return (b) super.s(charSequenceArr, i10, onClickListener);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: R */
    public b t(int i10) {
        return (b) super.t(i10);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: S */
    public b u(CharSequence charSequence) {
        return (b) super.u(charSequence);
    }

    @Override // androidx.appcompat.app.c.a
    /* renamed from: T */
    public b v(View view) {
        return (b) super.v(view);
    }

    @Override // androidx.appcompat.app.c.a
    public androidx.appcompat.app.c a() {
        androidx.appcompat.app.c a10 = super.a();
        Window window = a10.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f7626c;
        if (drawable instanceof g) {
            ((g) drawable).a0(g1.w(decorView));
        }
        window.setBackgroundDrawable(c.b(this.f7626c, this.f7627d));
        decorView.setOnTouchListener(new a(a10, this.f7627d));
        return a10;
    }

    public b(Context context, int i10) {
        super(x(context), z(context, i10));
        Context b10 = b();
        Resources.Theme theme = b10.getTheme();
        int i11 = f7623e;
        int i12 = f7624f;
        this.f7627d = c.a(b10, i11, i12);
        int c10 = ab.a.c(b10, R$attr.colorSurface, getClass().getCanonicalName());
        g gVar = new g(b10, null, i11, i12);
        gVar.Q(b10);
        gVar.b0(ColorStateList.valueOf(c10));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(16844145, typedValue, true);
            float dimension = typedValue.getDimension(b().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                gVar.Y(dimension);
            }
        }
        this.f7626c = gVar;
    }
}
