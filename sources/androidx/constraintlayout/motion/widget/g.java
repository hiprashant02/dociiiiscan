package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import u0.b;
import u0.c;
import u0.d;
/* compiled from: MotionController.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    boolean f4067a;

    /* renamed from: b  reason: collision with root package name */
    private j f4068b;

    /* renamed from: c  reason: collision with root package name */
    private j f4069c;

    /* renamed from: d  reason: collision with root package name */
    private f f4070d;

    /* renamed from: e  reason: collision with root package name */
    private f f4071e;

    /* renamed from: f  reason: collision with root package name */
    private r0.a[] f4072f;

    /* renamed from: g  reason: collision with root package name */
    private r0.a f4073g;

    /* renamed from: h  reason: collision with root package name */
    float f4074h;

    /* renamed from: i  reason: collision with root package name */
    float f4075i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f4076j;

    /* renamed from: k  reason: collision with root package name */
    private double[] f4077k;

    /* renamed from: l  reason: collision with root package name */
    private double[] f4078l;

    /* renamed from: m  reason: collision with root package name */
    private String[] f4079m;

    /* renamed from: n  reason: collision with root package name */
    private float[] f4080n;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<j> f4081o;

    /* renamed from: p  reason: collision with root package name */
    private HashMap<String, u0.d> f4082p;

    /* renamed from: q  reason: collision with root package name */
    private HashMap<String, u0.c> f4083q;

    /* renamed from: r  reason: collision with root package name */
    private HashMap<String, u0.b> f4084r;

    /* renamed from: s  reason: collision with root package name */
    private e[] f4085s;

    /* renamed from: t  reason: collision with root package name */
    private int f4086t;

    /* renamed from: u  reason: collision with root package name */
    private View f4087u;

    /* renamed from: v  reason: collision with root package name */
    private int f4088v;

    /* renamed from: w  reason: collision with root package name */
    private float f4089w;

    /* renamed from: x  reason: collision with root package name */
    private Interpolator f4090x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f4091y;

    private float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f4075i;
            if (f13 != 1.0d) {
                float f14 = this.f4074h;
                if (f10 < f14) {
                    f10 = 0.0f;
                }
                if (f10 > f14 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f14) * f13, 1.0f);
                }
            }
        }
        r0.b bVar = this.f4068b.f4097a;
        Iterator<j> it2 = this.f4081o.iterator();
        float f15 = Float.NaN;
        while (it2.hasNext()) {
            j next = it2.next();
            r0.b bVar2 = next.f4097a;
            if (bVar2 != null) {
                float f16 = next.f4099c;
                if (f16 < f10) {
                    bVar = bVar2;
                    f11 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = next.f4099c;
                }
            }
        }
        if (bVar != null) {
            if (!Float.isNaN(f15)) {
                f12 = f15;
            }
            float f17 = f12 - f11;
            double d10 = (f10 - f11) / f17;
            f10 = (((float) bVar.a(d10)) * f17) + f11;
            if (fArr != null) {
                fArr[0] = (float) bVar.b(d10);
            }
        }
        return f10;
    }

    public void b(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f4072f[0].b(d10, dArr);
        this.f4072f[0].d(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f4068b.b(d10, this.f4076j, dArr, fArr, dArr2, fArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(View view, float f10, long j10, r0.c cVar) {
        d.a aVar;
        boolean z10;
        int i10;
        double d10;
        View view2;
        float f11;
        float a10 = a(f10, null);
        int i11 = this.f4088v;
        if (i11 != d.f4064a) {
            float f12 = 1.0f / i11;
            float floor = ((float) Math.floor(a10 / f12)) * f12;
            float f13 = (a10 % f12) / f12;
            if (!Float.isNaN(this.f4089w)) {
                f13 = (f13 + this.f4089w) % 1.0f;
            }
            Interpolator interpolator = this.f4090x;
            if (interpolator != null) {
                f11 = interpolator.getInterpolation(f13);
            } else if (f13 > 0.5d) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            a10 = (f11 * f12) + floor;
        }
        float f14 = a10;
        HashMap<String, u0.c> hashMap = this.f4083q;
        if (hashMap != null) {
            for (u0.c cVar2 : hashMap.values()) {
                cVar2.b(view, f14);
            }
        }
        HashMap<String, u0.d> hashMap2 = this.f4082p;
        if (hashMap2 != null) {
            d.a aVar2 = null;
            boolean z11 = false;
            for (u0.d dVar : hashMap2.values()) {
                if (dVar instanceof d.a) {
                    aVar2 = (d.a) dVar;
                } else {
                    z11 |= dVar.b(view, f14, j10, cVar);
                }
            }
            z10 = z11;
            aVar = aVar2;
        } else {
            aVar = null;
            z10 = false;
        }
        r0.a[] aVarArr = this.f4072f;
        if (aVarArr != null) {
            double d11 = f14;
            aVarArr[0].b(d11, this.f4077k);
            this.f4072f[0].d(d11, this.f4078l);
            r0.a aVar3 = this.f4073g;
            if (aVar3 != null) {
                double[] dArr = this.f4077k;
                if (dArr.length > 0) {
                    aVar3.b(d11, dArr);
                    this.f4073g.d(d11, this.f4078l);
                }
            }
            if (!this.f4091y) {
                d10 = d11;
                this.f4068b.c(f14, view, this.f4076j, this.f4077k, this.f4078l, null, this.f4067a);
                this.f4067a = false;
            } else {
                d10 = d11;
            }
            if (this.f4086t != d.f4064a) {
                if (this.f4087u == null) {
                    this.f4087u = ((View) view.getParent()).findViewById(this.f4086t);
                }
                if (this.f4087u != null) {
                    float top = (view2.getTop() + this.f4087u.getBottom()) / 2.0f;
                    float left = (this.f4087u.getLeft() + this.f4087u.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top - view.getTop());
                    }
                }
            }
            HashMap<String, u0.c> hashMap3 = this.f4083q;
            if (hashMap3 != null) {
                for (u0.c cVar3 : hashMap3.values()) {
                    if (cVar3 instanceof c.a) {
                        double[] dArr2 = this.f4078l;
                        if (dArr2.length > 1) {
                            ((c.a) cVar3).c(view, f14, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (aVar != null) {
                double[] dArr3 = this.f4078l;
                i10 = 1;
                z10 |= aVar.c(view, cVar, f14, j10, dArr3[0], dArr3[1]);
            } else {
                i10 = 1;
            }
            int i12 = i10;
            while (true) {
                r0.a[] aVarArr2 = this.f4072f;
                if (i12 >= aVarArr2.length) {
                    break;
                }
                aVarArr2[i12].c(d10, this.f4080n);
                u0.a.b(this.f4068b.f4111o.get(this.f4079m[i12 - 1]), view, this.f4080n);
                i12++;
            }
            f fVar = this.f4070d;
            if (fVar.f4065a == 0) {
                if (f14 <= 0.0f) {
                    view.setVisibility(fVar.f4066b);
                } else if (f14 >= 1.0f) {
                    view.setVisibility(this.f4071e.f4066b);
                } else if (this.f4071e.f4066b != fVar.f4066b) {
                    view.setVisibility(0);
                }
            }
            if (this.f4085s != null) {
                int i13 = 0;
                while (true) {
                    e[] eVarArr = this.f4085s;
                    if (i13 >= eVarArr.length) {
                        break;
                    }
                    eVarArr[i13].a(f14, view);
                    i13++;
                }
            }
        } else {
            i10 = 1;
            j jVar = this.f4068b;
            float f15 = jVar.f4101e;
            j jVar2 = this.f4069c;
            float f16 = f15 + ((jVar2.f4101e - f15) * f14);
            float f17 = jVar.f4102f;
            float f18 = f17 + ((jVar2.f4102f - f17) * f14);
            float f19 = jVar.f4103g;
            float f20 = jVar2.f4103g;
            float f21 = jVar.f4104h;
            float f22 = jVar2.f4104h;
            float f23 = f16 + 0.5f;
            int i14 = (int) f23;
            float f24 = f18 + 0.5f;
            int i15 = (int) f24;
            int i16 = (int) (f23 + ((f20 - f19) * f14) + f19);
            int i17 = (int) (f24 + ((f22 - f21) * f14) + f21);
            int i18 = i16 - i14;
            int i19 = i17 - i15;
            if (f20 != f19 || f22 != f21 || this.f4067a) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
                this.f4067a = false;
            }
            view.layout(i14, i15, i16, i17);
        }
        HashMap<String, u0.b> hashMap4 = this.f4084r;
        if (hashMap4 != null) {
            for (u0.b bVar : hashMap4.values()) {
                if (bVar instanceof b.a) {
                    double[] dArr4 = this.f4078l;
                    ((b.a) bVar).c(view, f14, dArr4[0], dArr4[i10]);
                } else {
                    bVar.b(view, f14);
                }
            }
        }
        return z10;
    }

    public String toString() {
        return " start: x: " + this.f4068b.f4101e + " y: " + this.f4068b.f4102f + " end: x: " + this.f4069c.f4101e + " y: " + this.f4069c.f4102f;
    }
}
