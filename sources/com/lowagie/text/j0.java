package com.lowagie.text;

import com.lowagie.text.pdf.m2;
import com.lowagie.text.pdf.n2;
import com.lowagie.text.pdf.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: SimpleTable.java */
/* loaded from: classes4.dex */
public class j0 extends e0 implements n2 {

    /* renamed from: t  reason: collision with root package name */
    private List<j> f28938t;

    /* renamed from: u  reason: collision with root package name */
    private float f28939u;

    /* renamed from: v  reason: collision with root package name */
    private float f28940v;

    /* renamed from: w  reason: collision with root package name */
    private float f28941w;

    /* renamed from: x  reason: collision with root package name */
    private float f28942x;

    /* renamed from: y  reason: collision with root package name */
    private int f28943y;

    public j0() {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        this.f28938t = new ArrayList();
        this.f28939u = 0.0f;
        this.f28940v = 0.0f;
        P(15);
        R(2.0f);
    }

    @Override // com.lowagie.text.e0
    public float H() {
        return this.f28939u;
    }

    public m2 Y() {
        if (!this.f28938t.isEmpty()) {
            int i10 = 0;
            Iterator<j> it2 = ((i0) this.f28938t.get(0)).a0().iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                i11 += ((i0) it2.next()).Z();
            }
            float[] fArr = new float[i11];
            float[] fArr2 = new float[i11];
            m2 m2Var = new m2(i11);
            m2Var.a0(this);
            m2Var.T(this.f28943y);
            Iterator<j> it3 = this.f28938t.iterator();
            while (it3.hasNext()) {
                i0 i0Var = (i0) it3.next();
                Iterator<j> it4 = i0Var.a0().iterator();
                int i12 = 0;
                while (it4.hasNext()) {
                    i0 i0Var2 = (i0) it4.next();
                    if (Float.isNaN(i0Var2.c0())) {
                        i0Var2.n0(this.f28941w / 2.0f);
                    }
                    if (Float.isNaN(i0Var2.d0())) {
                        i0Var2.o0(this.f28941w / 2.0f);
                    }
                    if (Float.isNaN(i0Var2.e0())) {
                        i0Var2.p0(this.f28941w / 2.0f);
                    }
                    if (Float.isNaN(i0Var2.b0())) {
                        i0Var2.m0(this.f28941w / 2.0f);
                    }
                    i0Var2.g0(this.f28942x);
                    m2Var.a(i0Var2.Y(i0Var));
                    if (i0Var2.Z() == 1) {
                        if (i0Var2.H() > 0.0f) {
                            fArr[i12] = i0Var2.H();
                        }
                        if (i0Var2.f0() > 0.0f) {
                            fArr2[i12] = i0Var2.f0();
                        }
                    }
                    i12 += i0Var2.Z();
                }
            }
            int i13 = 0;
            float f10 = 0.0f;
            while (true) {
                if (i13 >= i11) {
                    break;
                }
                float f11 = fArr[i13];
                if (f11 == 0.0f) {
                    f10 = 0.0f;
                    break;
                }
                f10 += f11;
                i13++;
            }
            if (f10 > 0.0f) {
                m2Var.b0(f10);
                m2Var.d0(fArr);
            } else {
                while (true) {
                    if (i10 >= i11) {
                        break;
                    }
                    float f12 = fArr2[i10];
                    if (f12 == 0.0f) {
                        f10 = 0.0f;
                        break;
                    }
                    f10 += f12;
                    i10++;
                }
                if (f10 > 0.0f) {
                    m2Var.d0(fArr2);
                }
            }
            float f13 = this.f28939u;
            if (f13 > 0.0f) {
                m2Var.b0(f13);
            }
            float f14 = this.f28940v;
            if (f14 > 0.0f) {
                m2Var.c0(f14);
            }
            return m2Var;
        }
        throw new BadElementException(p003if.a.a("trying.to.create.a.table.without.rows"));
    }

    public void Z(float f10) {
        this.f28941w = f10;
    }

    @Override // com.lowagie.text.pdf.n2
    public void f(m2 m2Var, float[][] fArr, float[] fArr2, int i10, int i11, w0[] w0VarArr) {
        float[] fArr3 = fArr[0];
        e0 e0Var = new e0(fArr3[0], fArr2[fArr2.length - 1], fArr3[fArr3.length - 1], fArr2[0]);
        e0Var.i(this);
        int l10 = e0Var.l();
        e0Var.P(0);
        w0VarArr[1].a0(e0Var);
        e0Var.P(l10);
        e0Var.O(null);
        w0VarArr[2].a0(e0Var);
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public int type() {
        return 22;
    }
}
