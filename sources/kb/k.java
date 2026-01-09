package kb;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;
/* compiled from: ShapeAppearanceModel.java */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: m  reason: collision with root package name */
    public static final kb.c f47650m = new i(0.5f);

    /* renamed from: a  reason: collision with root package name */
    d f47651a;

    /* renamed from: b  reason: collision with root package name */
    d f47652b;

    /* renamed from: c  reason: collision with root package name */
    d f47653c;

    /* renamed from: d  reason: collision with root package name */
    d f47654d;

    /* renamed from: e  reason: collision with root package name */
    kb.c f47655e;

    /* renamed from: f  reason: collision with root package name */
    kb.c f47656f;

    /* renamed from: g  reason: collision with root package name */
    kb.c f47657g;

    /* renamed from: h  reason: collision with root package name */
    kb.c f47658h;

    /* renamed from: i  reason: collision with root package name */
    f f47659i;

    /* renamed from: j  reason: collision with root package name */
    f f47660j;

    /* renamed from: k  reason: collision with root package name */
    f f47661k;

    /* renamed from: l  reason: collision with root package name */
    f f47662l;

    /* compiled from: ShapeAppearanceModel.java */
    /* loaded from: classes3.dex */
    public interface c {
        kb.c a(kb.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new kb.a(i12));
    }

    private static b d(Context context, int i10, int i11, kb.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance);
        try {
            int i12 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i13 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i12);
            kb.c m10 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, cVar);
            kb.c m11 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, m10);
            kb.c m12 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, m10);
            kb.c m13 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, m10);
            return new b().y(i13, m11).C(i14, m12).u(i15, m13).q(i16, m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, m10));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new kb.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, kb.c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static kb.c m(TypedArray typedArray, int i10, kb.c cVar) {
        TypedValue peekValue = typedArray.peekValue(i10);
        if (peekValue == null) {
            return cVar;
        }
        int i11 = peekValue.type;
        if (i11 == 5) {
            return new kb.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        if (i11 == 6) {
            return new i(peekValue.getFraction(1.0f, 1.0f));
        }
        return cVar;
    }

    public f h() {
        return this.f47661k;
    }

    public d i() {
        return this.f47654d;
    }

    public kb.c j() {
        return this.f47658h;
    }

    public d k() {
        return this.f47653c;
    }

    public kb.c l() {
        return this.f47657g;
    }

    public f n() {
        return this.f47662l;
    }

    public f o() {
        return this.f47660j;
    }

    public f p() {
        return this.f47659i;
    }

    public d q() {
        return this.f47651a;
    }

    public kb.c r() {
        return this.f47655e;
    }

    public d s() {
        return this.f47652b;
    }

    public kb.c t() {
        return this.f47656f;
    }

    public boolean u(RectF rectF) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f47662l.getClass().equals(f.class) && this.f47660j.getClass().equals(f.class) && this.f47659i.getClass().equals(f.class) && this.f47661k.getClass().equals(f.class)) {
            z10 = true;
        } else {
            z10 = false;
        }
        float a10 = this.f47655e.a(rectF);
        if (this.f47656f.a(rectF) == a10 && this.f47658h.a(rectF) == a10 && this.f47657g.a(rectF) == a10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((this.f47652b instanceof j) && (this.f47651a instanceof j) && (this.f47653c instanceof j) && (this.f47654d instanceof j)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z10 && z11 && z12) {
            return true;
        }
        return false;
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(kb.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f47651a = bVar.f47663a;
        this.f47652b = bVar.f47664b;
        this.f47653c = bVar.f47665c;
        this.f47654d = bVar.f47666d;
        this.f47655e = bVar.f47667e;
        this.f47656f = bVar.f47668f;
        this.f47657g = bVar.f47669g;
        this.f47658h = bVar.f47670h;
        this.f47659i = bVar.f47671i;
        this.f47660j = bVar.f47672j;
        this.f47661k = bVar.f47673k;
        this.f47662l = bVar.f47674l;
    }

    /* compiled from: ShapeAppearanceModel.java */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private d f47663a;

        /* renamed from: b  reason: collision with root package name */
        private d f47664b;

        /* renamed from: c  reason: collision with root package name */
        private d f47665c;

        /* renamed from: d  reason: collision with root package name */
        private d f47666d;

        /* renamed from: e  reason: collision with root package name */
        private kb.c f47667e;

        /* renamed from: f  reason: collision with root package name */
        private kb.c f47668f;

        /* renamed from: g  reason: collision with root package name */
        private kb.c f47669g;

        /* renamed from: h  reason: collision with root package name */
        private kb.c f47670h;

        /* renamed from: i  reason: collision with root package name */
        private f f47671i;

        /* renamed from: j  reason: collision with root package name */
        private f f47672j;

        /* renamed from: k  reason: collision with root package name */
        private f f47673k;

        /* renamed from: l  reason: collision with root package name */
        private f f47674l;

        public b() {
            this.f47663a = h.b();
            this.f47664b = h.b();
            this.f47665c = h.b();
            this.f47666d = h.b();
            this.f47667e = new kb.a(0.0f);
            this.f47668f = new kb.a(0.0f);
            this.f47669g = new kb.a(0.0f);
            this.f47670h = new kb.a(0.0f);
            this.f47671i = h.c();
            this.f47672j = h.c();
            this.f47673k = h.c();
            this.f47674l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f47649a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f47597a;
            }
            return -1.0f;
        }

        public b A(float f10) {
            this.f47667e = new kb.a(f10);
            return this;
        }

        public b B(kb.c cVar) {
            this.f47667e = cVar;
            return this;
        }

        public b C(int i10, kb.c cVar) {
            return D(h.a(i10)).F(cVar);
        }

        public b D(d dVar) {
            this.f47664b = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                E(n10);
            }
            return this;
        }

        public b E(float f10) {
            this.f47668f = new kb.a(f10);
            return this;
        }

        public b F(kb.c cVar) {
            this.f47668f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return A(f10).E(f10).w(f10).s(f10);
        }

        public b p(kb.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, kb.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f47666d = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                s(n10);
            }
            return this;
        }

        public b s(float f10) {
            this.f47670h = new kb.a(f10);
            return this;
        }

        public b t(kb.c cVar) {
            this.f47670h = cVar;
            return this;
        }

        public b u(int i10, kb.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f47665c = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                w(n10);
            }
            return this;
        }

        public b w(float f10) {
            this.f47669g = new kb.a(f10);
            return this;
        }

        public b x(kb.c cVar) {
            this.f47669g = cVar;
            return this;
        }

        public b y(int i10, kb.c cVar) {
            return z(h.a(i10)).B(cVar);
        }

        public b z(d dVar) {
            this.f47663a = dVar;
            float n10 = n(dVar);
            if (n10 != -1.0f) {
                A(n10);
            }
            return this;
        }

        public b(k kVar) {
            this.f47663a = h.b();
            this.f47664b = h.b();
            this.f47665c = h.b();
            this.f47666d = h.b();
            this.f47667e = new kb.a(0.0f);
            this.f47668f = new kb.a(0.0f);
            this.f47669g = new kb.a(0.0f);
            this.f47670h = new kb.a(0.0f);
            this.f47671i = h.c();
            this.f47672j = h.c();
            this.f47673k = h.c();
            this.f47674l = h.c();
            this.f47663a = kVar.f47651a;
            this.f47664b = kVar.f47652b;
            this.f47665c = kVar.f47653c;
            this.f47666d = kVar.f47654d;
            this.f47667e = kVar.f47655e;
            this.f47668f = kVar.f47656f;
            this.f47669g = kVar.f47657g;
            this.f47670h = kVar.f47658h;
            this.f47671i = kVar.f47659i;
            this.f47672j = kVar.f47660j;
            this.f47673k = kVar.f47661k;
            this.f47674l = kVar.f47662l;
        }
    }

    public k() {
        this.f47651a = h.b();
        this.f47652b = h.b();
        this.f47653c = h.b();
        this.f47654d = h.b();
        this.f47655e = new kb.a(0.0f);
        this.f47656f = new kb.a(0.0f);
        this.f47657g = new kb.a(0.0f);
        this.f47658h = new kb.a(0.0f);
        this.f47659i = h.c();
        this.f47660j = h.c();
        this.f47661k = h.c();
        this.f47662l = h.c();
    }
}
