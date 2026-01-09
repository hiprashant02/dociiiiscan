package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MultiColumnText.java */
/* loaded from: classes4.dex */
public class d0 implements com.lowagie.text.j {

    /* renamed from: a  reason: collision with root package name */
    private float f29411a;

    /* renamed from: b  reason: collision with root package name */
    private float f29412b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f29413c;

    /* renamed from: d  reason: collision with root package name */
    private float f29414d;

    /* renamed from: e  reason: collision with root package name */
    private l f29415e;

    /* renamed from: f  reason: collision with root package name */
    private List<a> f29416f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f29417g;

    /* renamed from: h  reason: collision with root package name */
    private int f29418h;

    /* renamed from: i  reason: collision with root package name */
    private float f29419i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f29420j;

    /* renamed from: k  reason: collision with root package name */
    private e1 f29421k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiColumnText.java */
    /* loaded from: classes4.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private float[] f29422a;

        /* renamed from: b  reason: collision with root package name */
        private float[] f29423b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d0 f29424c;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            float[] fArr = this.f29422a;
            if (fArr.length != 4) {
                return false;
            }
            float[] fArr2 = this.f29423b;
            if (fArr2.length != 4 || fArr[0] != fArr[2] || fArr2[0] != fArr2[2]) {
                return false;
            }
            return true;
        }

        private float[] d(float[] fArr) {
            if (!b()) {
                fArr[1] = this.f29424c.f29414d;
                return fArr;
            } else if (this.f29424c.f29414d != -1.0f) {
                fArr[1] = this.f29424c.f29414d;
                fArr[3] = this.f29424c.i();
                return fArr;
            } else {
                throw new RuntimeException("resolvePositions called with top=AUTOMATIC (-1).  Top position must be set befure lines can be resolved");
            }
        }

        float[] c(int i10) {
            if (i10 == 4) {
                return d(this.f29422a);
            }
            return d(this.f29423b);
        }
    }

    public d0() {
        this(-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float i() {
        float f10 = this.f29411a;
        if (f10 == -1.0f) {
            return this.f29421k.t();
        }
        return Math.max(this.f29414d - (f10 - this.f29412b), this.f29421k.t());
    }

    private float k(float[] fArr, float[] fArr2) {
        float f10 = Float.MIN_VALUE;
        float f11 = Float.MAX_VALUE;
        for (int i10 = 0; i10 < fArr.length; i10 += 2) {
            int i11 = i10 + 1;
            if (fArr.length > i11) {
                f11 = Math.min(f11, fArr[i11]);
                f10 = Math.max(f10, fArr[i11]);
            }
        }
        for (int i12 = 0; i12 < fArr2.length; i12 += 2) {
            int i13 = i12 + 1;
            if (fArr2.length > i13) {
                float min = Math.min(f11, fArr2[i13]);
                f10 = Math.max(f10, fArr2[i13]);
                f11 = min;
            }
        }
        return f10 - f11;
    }

    private void l() {
        m();
        if (this.f29411a == -1.0f) {
            this.f29419i = -1.0f;
            this.f29414d = -1.0f;
        } else {
            this.f29414d = this.f29419i;
        }
        this.f29412b = 0.0f;
        e1 e1Var = this.f29421k;
        if (e1Var != null) {
            e1Var.d();
        }
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(com.lowagie.text.k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return false;
    }

    @Override // com.lowagie.text.j
    public ArrayList<com.lowagie.text.j> h() {
        return null;
    }

    public int j() {
        if (this.f29420j) {
            return (this.f29416f.size() - this.f29418h) - 1;
        }
        return this.f29418h;
    }

    public void m() {
        this.f29418h = 0;
    }

    public boolean n() {
        if (this.f29418h + 1 < this.f29416f.size()) {
            this.f29418h++;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
        r5 = r12.f29412b + r2;
        r12.f29412b = r5;
        r6 = r12.f29411a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d7, code lost:
        if (r6 == (-1.0f)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
        if (r5 < r6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
        r12.f29413c = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float o(com.lowagie.text.pdf.w0 r13, com.lowagie.text.pdf.e1 r14, float r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.d0.o(com.lowagie.text.pdf.w0, com.lowagie.text.pdf.e1, float):float");
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 40;
    }

    public d0(float f10) {
        this.f29417g = true;
        this.f29418h = 0;
        this.f29419i = -1.0f;
        this.f29420j = false;
        this.f29416f = new ArrayList();
        this.f29411a = f10;
        this.f29414d = -1.0f;
        this.f29415e = new l(null);
        this.f29412b = 0.0f;
    }
}
