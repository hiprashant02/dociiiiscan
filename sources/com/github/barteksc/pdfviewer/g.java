package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import com.shockwave.pdfium.util.SizeF;
import java.util.List;
import w9.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PagesLoader.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private PDFView f16280a;

    /* renamed from: b  reason: collision with root package name */
    private int f16281b;

    /* renamed from: c  reason: collision with root package name */
    private float f16282c;

    /* renamed from: d  reason: collision with root package name */
    private float f16283d;

    /* renamed from: e  reason: collision with root package name */
    private float f16284e;

    /* renamed from: f  reason: collision with root package name */
    private float f16285f;

    /* renamed from: g  reason: collision with root package name */
    private float f16286g;

    /* renamed from: h  reason: collision with root package name */
    private float f16287h;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f16288i = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* renamed from: j  reason: collision with root package name */
    private final int f16289j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagesLoader.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        int f16290a;

        /* renamed from: b  reason: collision with root package name */
        int f16291b;

        private b() {
        }

        public String toString() {
            return "GridSize{rows=" + this.f16290a + ", cols=" + this.f16291b + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagesLoader.java */
    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        int f16293a;

        /* renamed from: b  reason: collision with root package name */
        int f16294b;

        private c() {
        }

        public String toString() {
            return "Holder{row=" + this.f16293a + ", col=" + this.f16294b + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagesLoader.java */
    /* loaded from: classes2.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        int f16296a = 0;

        /* renamed from: b  reason: collision with root package name */
        b f16297b;

        /* renamed from: c  reason: collision with root package name */
        c f16298c;

        /* renamed from: d  reason: collision with root package name */
        c f16299d;

        d() {
            this.f16297b = new b();
            this.f16298c = new c();
            this.f16299d = new c();
        }

        public String toString() {
            return "RenderRange{page=" + this.f16296a + ", gridSize=" + this.f16297b + ", leftTop=" + this.f16298c + ", rightBottom=" + this.f16299d + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(PDFView pDFView) {
        this.f16280a = pDFView;
        this.f16289j = w9.d.a(pDFView.getContext(), w9.a.f54166d);
    }

    private void a(b bVar) {
        float f10 = 1.0f / bVar.f16291b;
        this.f16284e = f10;
        float f11 = 1.0f / bVar.f16290a;
        this.f16285f = f11;
        float f12 = w9.a.f54165c;
        this.f16286g = f12 / f10;
        this.f16287h = f12 / f11;
    }

    private void b(b bVar, int i10) {
        SizeF n10 = this.f16280a.I.n(i10);
        float height = (w9.a.f54165c * (1.0f / n10.getHeight())) / this.f16280a.getZoom();
        float width = (w9.a.f54165c * (1.0f / n10.getWidth())) / this.f16280a.getZoom();
        bVar.f16290a = w9.b.a(1.0f / height);
        bVar.f16291b = w9.b.a(1.0f / width);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.github.barteksc.pdfviewer.g.d> c(float r20, float r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.g.c(float, float, float, float):java.util.List");
    }

    private boolean d(int i10, int i11, int i12, float f10, float f11) {
        float f12;
        float f13;
        float f14 = i12 * f10;
        float f15 = i11 * f11;
        float f16 = this.f16286g;
        float f17 = this.f16287h;
        if (f14 + f10 > 1.0f) {
            f12 = 1.0f - f14;
        } else {
            f12 = f10;
        }
        if (f15 + f11 > 1.0f) {
            f13 = 1.0f - f15;
        } else {
            f13 = f11;
        }
        float f18 = f16 * f12;
        float f19 = f17 * f13;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        if (f18 > 0.0f && f19 > 0.0f) {
            if (!this.f16280a.F.k(i10, rectF, this.f16281b)) {
                PDFView pDFView = this.f16280a;
                pDFView.R.b(i10, f18, f19, rectF, false, this.f16281b, pDFView.J(), this.f16280a.H());
            }
            this.f16281b++;
            return true;
        }
        return false;
    }

    private int e(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = 0;
        while (i11 <= i12) {
            for (int i17 = i13; i17 <= i14; i17++) {
                if (d(i10, i11, i17, this.f16284e, this.f16285f)) {
                    i16++;
                }
                if (i16 >= i15) {
                    return i16;
                }
            }
            i11++;
        }
        return i16;
    }

    private void g(int i10) {
        SizeF n10 = this.f16280a.I.n(i10);
        float width = n10.getWidth() * w9.a.f54164b;
        float height = n10.getHeight() * w9.a.f54164b;
        if (!this.f16280a.F.d(i10, this.f16288i)) {
            PDFView pDFView = this.f16280a;
            pDFView.R.b(i10, width, height, this.f16288i, true, 0, pDFView.J(), this.f16280a.H());
        }
    }

    private void h() {
        float f10 = this.f16289j;
        float f11 = this.f16282c;
        float f12 = this.f16283d;
        List<d> c10 = c((-f11) + f10, (-f12) + f10, ((-f11) - this.f16280a.getWidth()) - f10, ((-f12) - this.f16280a.getHeight()) - f10);
        for (d dVar : c10) {
            g(dVar.f16296a);
        }
        int i10 = 0;
        for (d dVar2 : c10) {
            a(dVar2.f16297b);
            int i11 = dVar2.f16296a;
            c cVar = dVar2.f16298c;
            int i12 = cVar.f16293a;
            c cVar2 = dVar2.f16299d;
            i10 += e(i11, i12, cVar2.f16293a, cVar.f16294b, cVar2.f16294b, a.C0737a.f54167a - i10);
            if (i10 >= a.C0737a.f54167a) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f16281b = 1;
        this.f16282c = -w9.b.d(this.f16280a.getCurrentXOffset(), 0.0f);
        this.f16283d = -w9.b.d(this.f16280a.getCurrentYOffset(), 0.0f);
        h();
    }
}
