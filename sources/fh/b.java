package fh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import dh.c;
import eh.i;
import java.util.ArrayList;
/* compiled from: IconicsAttrsExtractor.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42614a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f42615b;

    /* renamed from: c  reason: collision with root package name */
    private int f42616c;

    /* renamed from: d  reason: collision with root package name */
    private int f42617d;

    /* renamed from: e  reason: collision with root package name */
    private int f42618e;

    /* renamed from: f  reason: collision with root package name */
    private int f42619f;

    /* renamed from: g  reason: collision with root package name */
    private int f42620g;

    /* renamed from: h  reason: collision with root package name */
    private int f42621h;

    /* renamed from: i  reason: collision with root package name */
    private int f42622i;

    /* renamed from: j  reason: collision with root package name */
    private int f42623j;

    /* renamed from: k  reason: collision with root package name */
    private int f42624k;

    /* renamed from: l  reason: collision with root package name */
    private int f42625l;

    /* renamed from: m  reason: collision with root package name */
    private int f42626m;

    /* renamed from: n  reason: collision with root package name */
    private int f42627n;

    /* renamed from: o  reason: collision with root package name */
    private int f42628o;

    /* renamed from: p  reason: collision with root package name */
    private int f42629p;

    /* renamed from: q  reason: collision with root package name */
    private int f42630q;

    /* renamed from: r  reason: collision with root package name */
    private int f42631r;

    /* renamed from: s  reason: collision with root package name */
    private int f42632s;

    public b(Context context, TypedArray typedArray) {
        this.f42614a = context;
        this.f42615b = typedArray;
    }

    private static c h(c cVar) {
        if (cVar != null) {
            return cVar.clone();
        }
        return null;
    }

    private static c j(c cVar, Context context) {
        if (cVar == null) {
            return new c(context);
        }
        return cVar;
    }

    private c l(c cVar, boolean z10, boolean z11) {
        eh.a h10 = h(cVar);
        String string = this.f42615b.getString(this.f42616c);
        if (!TextUtils.isEmpty(string)) {
            h10 = j(h10, this.f42614a).x(string);
        }
        ColorStateList colorStateList = this.f42615b.getColorStateList(this.f42618e);
        if (colorStateList != null) {
            h10 = j(h10, this.f42614a).l(colorStateList);
        }
        int dimensionPixelSize = this.f42615b.getDimensionPixelSize(this.f42617d, -1);
        if (dimensionPixelSize != -1) {
            h10 = j(h10, this.f42614a).M(dimensionPixelSize);
        }
        int dimensionPixelSize2 = this.f42615b.getDimensionPixelSize(this.f42619f, -1);
        if (dimensionPixelSize2 != -1) {
            h10 = j(h10, this.f42614a).E(dimensionPixelSize2);
        }
        if (z10) {
            int dimensionPixelSize3 = this.f42615b.getDimensionPixelSize(this.f42621h, -1);
            if (dimensionPixelSize3 != -1) {
                h10 = j(h10, this.f42614a).z(dimensionPixelSize3);
            }
            int dimensionPixelSize4 = this.f42615b.getDimensionPixelSize(this.f42620g, -1);
            if (dimensionPixelSize4 != -1) {
                h10 = j(h10, this.f42614a).y(dimensionPixelSize4);
            }
        }
        ColorStateList colorStateList2 = this.f42615b.getColorStateList(this.f42622i);
        if (colorStateList2 != null) {
            h10 = j(h10, this.f42614a).o(colorStateList2);
        }
        int dimensionPixelSize5 = this.f42615b.getDimensionPixelSize(this.f42623j, -1);
        if (dimensionPixelSize5 != -1) {
            h10 = j(h10, this.f42614a).q(dimensionPixelSize5);
        }
        ColorStateList colorStateList3 = this.f42615b.getColorStateList(this.f42624k);
        if (colorStateList3 != null) {
            h10 = j(h10, this.f42614a).d(colorStateList3);
        }
        int dimensionPixelSize6 = this.f42615b.getDimensionPixelSize(this.f42625l, -1);
        if (dimensionPixelSize6 != -1) {
            h10 = j(h10, this.f42614a).G(dimensionPixelSize6);
        }
        ColorStateList colorStateList4 = this.f42615b.getColorStateList(this.f42626m);
        if (colorStateList4 != null) {
            h10 = j(h10, this.f42614a).g(colorStateList4);
        }
        int dimensionPixelSize7 = this.f42615b.getDimensionPixelSize(this.f42627n, -1);
        if (dimensionPixelSize7 != -1) {
            h10 = j(h10, this.f42614a).i(dimensionPixelSize7);
        }
        int dimensionPixelSize8 = this.f42615b.getDimensionPixelSize(this.f42628o, -1);
        int dimensionPixelSize9 = this.f42615b.getDimensionPixelSize(this.f42629p, -1);
        int dimensionPixelSize10 = this.f42615b.getDimensionPixelSize(this.f42630q, -1);
        int color = this.f42615b.getColor(this.f42631r, Integer.MIN_VALUE);
        if (dimensionPixelSize8 != -1 && dimensionPixelSize9 != -1 && dimensionPixelSize10 != -1 && color != Integer.MIN_VALUE) {
            h10 = j(h10, this.f42614a).K(dimensionPixelSize8, dimensionPixelSize9, dimensionPixelSize10, color);
        }
        String string2 = this.f42615b.getString(this.f42632s);
        if (!TextUtils.isEmpty(string2)) {
            ArrayList arrayList = new ArrayList();
            for (String str : string2.split("\\|")) {
                i b10 = dh.a.b(this.f42614a, str);
                if (b10 != null) {
                    arrayList.add(b10);
                }
            }
            h10 = j(h10, this.f42614a).Q().Y((i[]) arrayList.toArray(new i[0]));
        }
        if (z11) {
            return j(h10, this.f42614a);
        }
        return h10;
    }

    public b a(int i10) {
        this.f42632s = i10;
        return this;
    }

    public b b(int i10) {
        this.f42624k = i10;
        return this;
    }

    public b c(int i10) {
        this.f42626m = i10;
        return this;
    }

    public b d(int i10) {
        this.f42627n = i10;
        return this;
    }

    public b e(int i10) {
        this.f42618e = i10;
        return this;
    }

    public b f(int i10) {
        this.f42622i = i10;
        return this;
    }

    public b g(int i10) {
        this.f42623j = i10;
        return this;
    }

    public b i(int i10) {
        this.f42625l = i10;
        return this;
    }

    public c k() {
        return l(null, false, false);
    }

    public c m() {
        return l(null, true, false);
    }

    public b n(int i10) {
        this.f42616c = i10;
        return this;
    }

    public b o(int i10) {
        this.f42620g = i10;
        return this;
    }

    public b p(int i10) {
        this.f42621h = i10;
        return this;
    }

    public b q(int i10) {
        this.f42619f = i10;
        return this;
    }

    public b r(int i10) {
        this.f42631r = i10;
        return this;
    }

    public b s(int i10) {
        this.f42629p = i10;
        return this;
    }

    public b t(int i10) {
        this.f42630q = i10;
        return this;
    }

    public b u(int i10) {
        this.f42628o = i10;
        return this;
    }

    public b v(int i10) {
        this.f42617d = i10;
        return this;
    }
}
