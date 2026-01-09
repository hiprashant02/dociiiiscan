package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.e;
import java.util.ArrayList;
/* compiled from: FloatKeyframeSet.java */
/* loaded from: classes2.dex */
class c extends f {

    /* renamed from: g  reason: collision with root package name */
    private float f40322g;

    /* renamed from: h  reason: collision with root package name */
    private float f40323h;

    /* renamed from: i  reason: collision with root package name */
    private float f40324i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f40325j;

    public c(e.a... aVarArr) {
        super(aVarArr);
        this.f40325j = true;
    }

    @Override // com.nineoldandroids.animation.f
    public Object b(float f10) {
        return Float.valueOf(f(f10));
    }

    @Override // com.nineoldandroids.animation.f
    /* renamed from: e */
    public c clone() {
        ArrayList<e> arrayList = this.f40335e;
        int size = arrayList.size();
        e.a[] aVarArr = new e.a[size];
        for (int i10 = 0; i10 < size; i10++) {
            aVarArr[i10] = (e.a) arrayList.get(i10).clone();
        }
        return new c(aVarArr);
    }

    public float f(float f10) {
        int i10 = this.f40331a;
        if (i10 == 2) {
            if (this.f40325j) {
                this.f40325j = false;
                this.f40322g = ((e.a) this.f40335e.get(0)).l();
                float l10 = ((e.a) this.f40335e.get(1)).l();
                this.f40323h = l10;
                this.f40324i = l10 - this.f40322g;
            }
            Interpolator interpolator = this.f40334d;
            if (interpolator != null) {
                f10 = interpolator.getInterpolation(f10);
            }
            j jVar = this.f40336f;
            if (jVar == null) {
                return this.f40322g + (f10 * this.f40324i);
            }
            return ((Number) jVar.evaluate(f10, Float.valueOf(this.f40322g), Float.valueOf(this.f40323h))).floatValue();
        } else if (f10 <= 0.0f) {
            e.a aVar = (e.a) this.f40335e.get(0);
            e.a aVar2 = (e.a) this.f40335e.get(1);
            float l11 = aVar.l();
            float l12 = aVar2.l();
            float b10 = aVar.b();
            float b11 = aVar2.b();
            Interpolator c10 = aVar2.c();
            if (c10 != null) {
                f10 = c10.getInterpolation(f10);
            }
            float f11 = (f10 - b10) / (b11 - b10);
            j jVar2 = this.f40336f;
            if (jVar2 == null) {
                return l11 + (f11 * (l12 - l11));
            }
            return ((Number) jVar2.evaluate(f11, Float.valueOf(l11), Float.valueOf(l12))).floatValue();
        } else if (f10 >= 1.0f) {
            e.a aVar3 = (e.a) this.f40335e.get(i10 - 2);
            e.a aVar4 = (e.a) this.f40335e.get(this.f40331a - 1);
            float l13 = aVar3.l();
            float l14 = aVar4.l();
            float b12 = aVar3.b();
            float b13 = aVar4.b();
            Interpolator c11 = aVar4.c();
            if (c11 != null) {
                f10 = c11.getInterpolation(f10);
            }
            float f12 = (f10 - b12) / (b13 - b12);
            j jVar3 = this.f40336f;
            if (jVar3 == null) {
                return l13 + (f12 * (l14 - l13));
            }
            return ((Number) jVar3.evaluate(f12, Float.valueOf(l13), Float.valueOf(l14))).floatValue();
        } else {
            e.a aVar5 = (e.a) this.f40335e.get(0);
            int i11 = 1;
            while (true) {
                int i12 = this.f40331a;
                if (i11 < i12) {
                    e.a aVar6 = (e.a) this.f40335e.get(i11);
                    if (f10 < aVar6.b()) {
                        Interpolator c12 = aVar6.c();
                        if (c12 != null) {
                            f10 = c12.getInterpolation(f10);
                        }
                        float b14 = (f10 - aVar5.b()) / (aVar6.b() - aVar5.b());
                        float l15 = aVar5.l();
                        float l16 = aVar6.l();
                        j jVar4 = this.f40336f;
                        if (jVar4 == null) {
                            return l15 + (b14 * (l16 - l15));
                        }
                        return ((Number) jVar4.evaluate(b14, Float.valueOf(l15), Float.valueOf(l16))).floatValue();
                    }
                    i11++;
                    aVar5 = aVar6;
                } else {
                    return ((Number) this.f40335e.get(i12 - 1).d()).floatValue();
                }
            }
        }
    }
}
