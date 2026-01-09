package hb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.h;
import com.google.android.material.R$styleable;
/* compiled from: TextAppearance.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f44373a;

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f44374b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f44375c;

    /* renamed from: d  reason: collision with root package name */
    public final String f44376d;

    /* renamed from: e  reason: collision with root package name */
    public final int f44377e;

    /* renamed from: f  reason: collision with root package name */
    public final int f44378f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f44379g;

    /* renamed from: h  reason: collision with root package name */
    public final float f44380h;

    /* renamed from: i  reason: collision with root package name */
    public final float f44381i;

    /* renamed from: j  reason: collision with root package name */
    public final float f44382j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f44383k;

    /* renamed from: l  reason: collision with root package name */
    public final float f44384l;

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f44385m;

    /* renamed from: n  reason: collision with root package name */
    private float f44386n;

    /* renamed from: o  reason: collision with root package name */
    private final int f44387o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f44388p = false;

    /* renamed from: q  reason: collision with root package name */
    private Typeface f44389q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextAppearance.java */
    /* loaded from: classes3.dex */
    public class a extends h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f44390a;

        a(f fVar) {
            this.f44390a = fVar;
        }

        @Override // androidx.core.content.res.h.e
        public void h(int i10) {
            d.this.f44388p = true;
            this.f44390a.a(i10);
        }

        @Override // androidx.core.content.res.h.e
        public void i(Typeface typeface) {
            d dVar = d.this;
            dVar.f44389q = Typeface.create(typeface, dVar.f44377e);
            d.this.f44388p = true;
            this.f44390a.b(d.this.f44389q, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextAppearance.java */
    /* loaded from: classes3.dex */
    public class b extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f44392a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextPaint f44393b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f44394c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f44392a = context;
            this.f44393b = textPaint;
            this.f44394c = fVar;
        }

        @Override // hb.f
        public void a(int i10) {
            this.f44394c.a(i10);
        }

        @Override // hb.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f44392a, this.f44393b, typeface);
            this.f44394c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.TextAppearance);
        l(obtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f));
        k(c.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColor));
        this.f44373a = c.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        this.f44374b = c.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f44377e = obtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.f44378f = obtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int f10 = c.f(obtainStyledAttributes, R$styleable.TextAppearance_fontFamily, R$styleable.TextAppearance_android_fontFamily);
        this.f44387o = obtainStyledAttributes.getResourceId(f10, 0);
        this.f44376d = obtainStyledAttributes.getString(f10);
        this.f44379g = obtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f44375c = c.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f44380h = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f44381i = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f44382j = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i10, R$styleable.MaterialTextAppearance);
        int i11 = R$styleable.MaterialTextAppearance_android_letterSpacing;
        this.f44383k = obtainStyledAttributes2.hasValue(i11);
        this.f44384l = obtainStyledAttributes2.getFloat(i11, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f44389q == null && (str = this.f44376d) != null) {
            this.f44389q = Typeface.create(str, this.f44377e);
        }
        if (this.f44389q == null) {
            int i10 = this.f44378f;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        this.f44389q = Typeface.DEFAULT;
                    } else {
                        this.f44389q = Typeface.MONOSPACE;
                    }
                } else {
                    this.f44389q = Typeface.SERIF;
                }
            } else {
                this.f44389q = Typeface.SANS_SERIF;
            }
            this.f44389q = Typeface.create(this.f44389q, this.f44377e);
        }
    }

    private boolean m(Context context) {
        Typeface typeface;
        if (e.a()) {
            return true;
        }
        int i10 = this.f44387o;
        if (i10 != 0) {
            typeface = androidx.core.content.res.h.c(context, i10);
        } else {
            typeface = null;
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public Typeface e() {
        d();
        return this.f44389q;
    }

    public Typeface f(Context context) {
        if (this.f44388p) {
            return this.f44389q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface h10 = androidx.core.content.res.h.h(context, this.f44387o);
                this.f44389q = h10;
                if (h10 != null) {
                    this.f44389q = Typeface.create(h10, this.f44377e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f44376d, e10);
            }
        }
        d();
        this.f44388p = true;
        return this.f44389q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f44387o;
        if (i10 == 0) {
            this.f44388p = true;
        }
        if (this.f44388p) {
            fVar.b(this.f44389q, true);
            return;
        }
        try {
            androidx.core.content.res.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f44388p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f44376d, e10);
            this.f44388p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f44385m;
    }

    public float j() {
        return this.f44386n;
    }

    public void k(ColorStateList colorStateList) {
        this.f44385m = colorStateList;
    }

    public void l(float f10) {
        this.f44386n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        int i10;
        int i11;
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f44385m;
        if (colorStateList != null) {
            i10 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i10 = -16777216;
        }
        textPaint.setColor(i10);
        float f10 = this.f44382j;
        float f11 = this.f44380h;
        float f12 = this.f44381i;
        ColorStateList colorStateList2 = this.f44375c;
        if (colorStateList2 != null) {
            i11 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i11 = 0;
        }
        textPaint.setShadowLayer(f10, f11, f12, i11);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        boolean z10;
        float f10;
        Typeface a10 = i.a(context, typeface);
        if (a10 != null) {
            typeface = a10;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f44377e & (~typeface.getStyle());
        if ((i10 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        textPaint.setFakeBoldText(z10);
        if ((i10 & 2) != 0) {
            f10 = -0.25f;
        } else {
            f10 = 0.0f;
        }
        textPaint.setTextSkewX(f10);
        textPaint.setTextSize(this.f44386n);
        if (this.f44383k) {
            textPaint.setLetterSpacing(this.f44384l);
        }
    }
}
