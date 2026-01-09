package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.core.content.res.h;
import java.lang.ref.WeakReference;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppCompatTextHelper.java */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1495a;

    /* renamed from: b  reason: collision with root package name */
    private n1 f1496b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f1497c;

    /* renamed from: d  reason: collision with root package name */
    private n1 f1498d;

    /* renamed from: e  reason: collision with root package name */
    private n1 f1499e;

    /* renamed from: f  reason: collision with root package name */
    private n1 f1500f;

    /* renamed from: g  reason: collision with root package name */
    private n1 f1501g;

    /* renamed from: h  reason: collision with root package name */
    private n1 f1502h;

    /* renamed from: i  reason: collision with root package name */
    private final g0 f1503i;

    /* renamed from: j  reason: collision with root package name */
    private int f1504j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f1505k = -1;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f1506l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1507m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f1512a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f1513b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f1514c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1512a = textView;
            this.f1513b = typeface;
            this.f1514c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1512a.setTypeface(this.f1513b, this.f1514c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    static class d {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    static class e {
        static int a(TextView textView) {
            int autoSizeStepGranularity;
            autoSizeStepGranularity = textView.getAutoSizeStepGranularity();
            return autoSizeStepGranularity;
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            boolean fontVariationSettings;
            fontVariationSettings = textView.setFontVariationSettings(str);
            return fontVariationSettings;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public static class f {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            Typeface create;
            create = Typeface.create(typeface, i10, z10);
            return create;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(TextView textView) {
        this.f1495a = textView;
        this.f1503i = new g0(textView);
    }

    private void B(int i10, float f10) {
        this.f1503i.t(i10, f10);
    }

    private void C(Context context, p1 p1Var) {
        String o10;
        boolean z10;
        boolean z11;
        this.f1504j = p1Var.k(R$styleable.TextAppearance_android_textStyle, this.f1504j);
        int i10 = Build.VERSION.SDK_INT;
        boolean z12 = false;
        if (i10 >= 28) {
            int k10 = p1Var.k(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.f1505k = k10;
            if (k10 != -1) {
                this.f1504j = (this.f1504j & 2) | 0;
            }
        }
        int i11 = R$styleable.TextAppearance_android_fontFamily;
        if (!p1Var.s(i11) && !p1Var.s(R$styleable.TextAppearance_fontFamily)) {
            int i12 = R$styleable.TextAppearance_android_typeface;
            if (p1Var.s(i12)) {
                this.f1507m = false;
                int k11 = p1Var.k(i12, 1);
                if (k11 != 1) {
                    if (k11 != 2) {
                        if (k11 == 3) {
                            this.f1506l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f1506l = Typeface.SERIF;
                    return;
                }
                this.f1506l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f1506l = null;
        int i13 = R$styleable.TextAppearance_fontFamily;
        if (p1Var.s(i13)) {
            i11 = i13;
        }
        int i14 = this.f1505k;
        int i15 = this.f1504j;
        if (!context.isRestricted()) {
            try {
                Typeface j10 = p1Var.j(i11, this.f1504j, new a(i14, i15, new WeakReference(this.f1495a)));
                if (j10 != null) {
                    if (i10 >= 28 && this.f1505k != -1) {
                        Typeface create = Typeface.create(j10, 0);
                        int i16 = this.f1505k;
                        if ((this.f1504j & 2) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.f1506l = f.a(create, i16, z11);
                    } else {
                        this.f1506l = j10;
                    }
                }
                if (this.f1506l == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f1507m = z10;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1506l == null && (o10 = p1Var.o(i11)) != null) {
            if (Build.VERSION.SDK_INT >= 28 && this.f1505k != -1) {
                Typeface create2 = Typeface.create(o10, 0);
                int i17 = this.f1505k;
                if ((this.f1504j & 2) != 0) {
                    z12 = true;
                }
                this.f1506l = f.a(create2, i17, z12);
                return;
            }
            this.f1506l = Typeface.create(o10, this.f1504j);
        }
    }

    private void a(Drawable drawable, n1 n1Var) {
        if (drawable != null && n1Var != null) {
            j.i(drawable, n1Var, this.f1495a.getDrawableState());
        }
    }

    private static n1 d(Context context, j jVar, int i10) {
        ColorStateList f10 = jVar.f(context, i10);
        if (f10 != null) {
            n1 n1Var = new n1();
            n1Var.f1699d = true;
            n1Var.f1696a = f10;
            return n1Var;
        }
        return null;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 == null && drawable6 == null) {
            if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                Drawable[] a10 = c.a(this.f1495a);
                Drawable drawable7 = a10[0];
                if (drawable7 == null && a10[2] == null) {
                    Drawable[] compoundDrawables = this.f1495a.getCompoundDrawables();
                    TextView textView = this.f1495a;
                    if (drawable == null) {
                        drawable = compoundDrawables[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawables[1];
                    }
                    if (drawable3 == null) {
                        drawable3 = compoundDrawables[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawables[3];
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                    return;
                }
                TextView textView2 = this.f1495a;
                if (drawable2 == null) {
                    drawable2 = a10[1];
                }
                Drawable drawable8 = a10[2];
                if (drawable4 == null) {
                    drawable4 = a10[3];
                }
                c.b(textView2, drawable7, drawable2, drawable8, drawable4);
                return;
            }
            return;
        }
        Drawable[] a11 = c.a(this.f1495a);
        TextView textView3 = this.f1495a;
        if (drawable5 == null) {
            drawable5 = a11[0];
        }
        if (drawable2 == null) {
            drawable2 = a11[1];
        }
        if (drawable6 == null) {
            drawable6 = a11[2];
        }
        if (drawable4 == null) {
            drawable4 = a11[3];
        }
        c.b(textView3, drawable5, drawable2, drawable6, drawable4);
    }

    private void z() {
        n1 n1Var = this.f1502h;
        this.f1496b = n1Var;
        this.f1497c = n1Var;
        this.f1498d = n1Var;
        this.f1499e = n1Var;
        this.f1500f = n1Var;
        this.f1501g = n1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i10, float f10) {
        if (!b2.f1524b && !l()) {
            B(i10, f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1496b != null || this.f1497c != null || this.f1498d != null || this.f1499e != null) {
            Drawable[] compoundDrawables = this.f1495a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1496b);
            a(compoundDrawables[1], this.f1497c);
            a(compoundDrawables[2], this.f1498d);
            a(compoundDrawables[3], this.f1499e);
        }
        if (this.f1500f != null || this.f1501g != null) {
            Drawable[] a10 = c.a(this.f1495a);
            a(a10[0], this.f1500f);
            a(a10[2], this.f1501g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f1503i.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f1503i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f1503i.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f1503i.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] h() {
        return this.f1503i.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f1503i.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        n1 n1Var = this.f1502h;
        if (n1Var != null) {
            return n1Var.f1696a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode k() {
        n1 n1Var = this.f1502h;
        if (n1Var != null) {
            return n1Var.f1697b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.f1503i.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(android.util.AttributeSet r20, int r21) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a0.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1507m) {
            this.f1506l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (androidx.core.view.g1.S(textView)) {
                    textView.post(new b(textView, typeface, this.f1504j));
                } else {
                    textView.setTypeface(typeface, this.f1504j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (!b2.f1524b) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Context context, int i10) {
        String o10;
        p1 t10 = p1.t(context, i10, R$styleable.TextAppearance);
        int i11 = R$styleable.TextAppearance_textAllCaps;
        if (t10.s(i11)) {
            s(t10.a(i11, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        int i13 = R$styleable.TextAppearance_android_textSize;
        if (t10.s(i13) && t10.f(i13, -1) == 0) {
            this.f1495a.setTextSize(0, 0.0f);
        }
        C(context, t10);
        if (i12 >= 26) {
            int i14 = R$styleable.TextAppearance_fontVariationSettings;
            if (t10.s(i14) && (o10 = t10.o(i14)) != null) {
                e.d(this.f1495a, o10);
            }
        }
        t10.w();
        Typeface typeface = this.f1506l;
        if (typeface != null) {
            this.f1495a.setTypeface(typeface, this.f1504j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            x0.d.f(editorInfo, textView.getText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f1495a.setAllCaps(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i10, int i11, int i12, int i13) {
        this.f1503i.p(i10, i11, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int[] iArr, int i10) {
        this.f1503i.q(iArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i10) {
        this.f1503i.r(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        boolean z10;
        if (this.f1502h == null) {
            this.f1502h = new n1();
        }
        n1 n1Var = this.f1502h;
        n1Var.f1696a = colorStateList;
        if (colorStateList != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        n1Var.f1699d = z10;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        boolean z10;
        if (this.f1502h == null) {
            this.f1502h = new n1();
        }
        n1 n1Var = this.f1502h;
        n1Var.f1697b = mode;
        if (mode != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        n1Var.f1698c = z10;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatTextHelper.java */
    /* loaded from: classes.dex */
    public class a extends h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1508a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1509b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference f1510c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1508a = i10;
            this.f1509b = i11;
            this.f1510c = weakReference;
        }

        @Override // androidx.core.content.res.h.e
        public void i(Typeface typeface) {
            int i10;
            boolean z10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1508a) != -1) {
                if ((this.f1509b & 2) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                typeface = f.a(typeface, i10, z10);
            }
            a0.this.n(this.f1510c, typeface);
        }

        @Override // androidx.core.content.res.h.e
        public void h(int i10) {
        }
    }
}
