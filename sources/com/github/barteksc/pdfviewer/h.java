package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseBooleanArray;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PdfFile.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: v  reason: collision with root package name */
    private static final Object f16301v = new Object();

    /* renamed from: a  reason: collision with root package name */
    public PdfDocument f16302a;

    /* renamed from: b  reason: collision with root package name */
    public PdfiumCore f16303b;

    /* renamed from: k  reason: collision with root package name */
    private boolean f16312k;

    /* renamed from: l  reason: collision with root package name */
    private int f16313l;

    /* renamed from: m  reason: collision with root package name */
    private int f16314m;

    /* renamed from: n  reason: collision with root package name */
    private int f16315n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f16316o;

    /* renamed from: s  reason: collision with root package name */
    private final FitPolicy f16320s;

    /* renamed from: t  reason: collision with root package name */
    private final boolean f16321t;

    /* renamed from: u  reason: collision with root package name */
    private int[] f16322u;

    /* renamed from: c  reason: collision with root package name */
    private int f16304c = 0;

    /* renamed from: d  reason: collision with root package name */
    private List<Size> f16305d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List<SizeF> f16306e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private SparseBooleanArray f16307f = new SparseBooleanArray();

    /* renamed from: g  reason: collision with root package name */
    private Size f16308g = new Size(0, 0);

    /* renamed from: h  reason: collision with root package name */
    private Size f16309h = new Size(0, 0);

    /* renamed from: i  reason: collision with root package name */
    private SizeF f16310i = new SizeF(0.0f, 0.0f);

    /* renamed from: j  reason: collision with root package name */
    private SizeF f16311j = new SizeF(0.0f, 0.0f);

    /* renamed from: p  reason: collision with root package name */
    private List<Float> f16317p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private List<Float> f16318q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private float f16319r = 0.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(PdfiumCore pdfiumCore, PdfDocument pdfDocument, FitPolicy fitPolicy, Size size, int[] iArr, boolean z10, int i10, boolean z11, boolean z12, int i11, int i12) {
        this.f16303b = pdfiumCore;
        this.f16302a = pdfDocument;
        this.f16320s = fitPolicy;
        this.f16322u = iArr;
        this.f16312k = z10;
        this.f16313l = i10;
        this.f16316o = z11;
        this.f16321t = z12;
        this.f16314m = i11;
        this.f16315n = i12;
        A(size);
    }

    private void A(Size size) {
        int[] iArr = this.f16322u;
        if (iArr != null) {
            this.f16304c = iArr.length;
        } else {
            this.f16304c = this.f16303b.getPageCount(this.f16302a);
        }
        for (int i10 = 0; i10 < this.f16304c; i10++) {
            Size pageSize = this.f16303b.getPageSize(this.f16302a, c(i10));
            if (pageSize.getWidth() > this.f16308g.getWidth()) {
                this.f16308g = pageSize;
            }
            if (pageSize.getHeight() > this.f16309h.getHeight()) {
                this.f16309h = pageSize;
            }
            this.f16305d.add(pageSize);
        }
        y(size);
    }

    private void v(Size size) {
        float width;
        float width2;
        this.f16318q.clear();
        for (int i10 = 0; i10 < p(); i10++) {
            SizeF sizeF = this.f16306e.get(i10);
            if (this.f16312k) {
                width = size.getHeight();
                width2 = sizeF.getHeight();
            } else {
                width = size.getWidth();
                width2 = sizeF.getWidth();
            }
            float max = Math.max(0.0f, width - width2);
            if (i10 < p() - 1) {
                max += this.f16313l;
            }
            this.f16318q.add(Float.valueOf(max));
        }
    }

    private void w() {
        float width;
        float f10 = 0.0f;
        for (SizeF sizeF : this.f16306e) {
            if (this.f16312k) {
                width = sizeF.getHeight();
            } else {
                width = sizeF.getWidth();
            }
            f10 += width;
        }
        this.f16319r = f10 + (this.f16313l * (this.f16306e.size() - 1)) + this.f16314m + this.f16315n;
    }

    private void x() {
        float width;
        float f10;
        this.f16317p.clear();
        float f11 = this.f16314m;
        for (int i10 = 0; i10 < p(); i10++) {
            SizeF sizeF = this.f16306e.get(i10);
            if (this.f16312k) {
                width = sizeF.getHeight();
            } else {
                width = sizeF.getWidth();
            }
            if (this.f16316o) {
                f11 += this.f16318q.get(i10).floatValue() / 2.0f;
                if (i10 == 0) {
                    f11 -= this.f16313l / 2.0f;
                } else if (i10 == p() - 1) {
                    f11 += this.f16313l / 2.0f;
                }
                this.f16317p.add(Float.valueOf(f11));
                f10 = this.f16318q.get(i10).floatValue() / 2.0f;
            } else {
                this.f16317p.add(Float.valueOf(f11));
                f10 = this.f16313l;
            }
            f11 += width + f10;
        }
    }

    public int a(int i10) {
        int p10;
        if (i10 <= 0) {
            return 0;
        }
        int[] iArr = this.f16322u;
        if (iArr != null) {
            if (i10 >= iArr.length) {
                p10 = iArr.length;
                return p10 - 1;
            }
            return i10;
        }
        if (i10 >= p()) {
            p10 = p();
            return p10 - 1;
        }
        return i10;
    }

    public void b() {
        PdfDocument pdfDocument;
        PdfiumCore pdfiumCore = this.f16303b;
        if (pdfiumCore != null && (pdfDocument = this.f16302a) != null) {
            pdfiumCore.closeDocument(pdfDocument);
        }
        this.f16302a = null;
        this.f16322u = null;
    }

    public int c(int i10) {
        int i11;
        int[] iArr = this.f16322u;
        if (iArr != null) {
            if (i10 < 0 || i10 >= iArr.length) {
                return -1;
            }
            i11 = iArr[i10];
        } else {
            i11 = i10;
        }
        if (i11 < 0 || i10 >= p()) {
            return -1;
        }
        return i11;
    }

    public List<PdfDocument.Bookmark> d() {
        PdfDocument pdfDocument = this.f16302a;
        if (pdfDocument == null) {
            return new ArrayList();
        }
        return this.f16303b.getTableOfContents(pdfDocument);
    }

    public float e(float f10) {
        return this.f16319r * f10;
    }

    public float f() {
        return g().getHeight();
    }

    public SizeF g() {
        if (this.f16312k) {
            return this.f16311j;
        }
        return this.f16310i;
    }

    public float h() {
        return g().getWidth();
    }

    public PdfDocument.Meta i() {
        PdfDocument pdfDocument = this.f16302a;
        if (pdfDocument == null) {
            return null;
        }
        return this.f16303b.getDocumentMeta(pdfDocument);
    }

    public int j(float f10, float f11) {
        int i10 = 0;
        for (int i11 = 0; i11 < p() && (this.f16317p.get(i11).floatValue() * f11) - (o(i11, f11) / 2.0f) < f10; i11++) {
            i10++;
        }
        int i12 = i10 - 1;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    public float k(int i10, float f10) {
        float width;
        SizeF n10 = n(i10);
        if (this.f16312k) {
            width = n10.getHeight();
        } else {
            width = n10.getWidth();
        }
        return width * f10;
    }

    public List<PdfDocument.Link> l(int i10) {
        return this.f16303b.getPageLinks(this.f16302a, c(i10));
    }

    public float m(int i10, float f10) {
        if (c(i10) < 0) {
            return 0.0f;
        }
        return this.f16317p.get(i10).floatValue() * f10;
    }

    public SizeF n(int i10) {
        if (c(i10) < 0) {
            return new SizeF(0.0f, 0.0f);
        }
        return this.f16306e.get(i10);
    }

    public float o(int i10, float f10) {
        float f11;
        if (this.f16316o) {
            f11 = this.f16318q.get(i10).floatValue();
        } else {
            f11 = this.f16313l;
        }
        return f11 * f10;
    }

    public int p() {
        return this.f16304c;
    }

    public SizeF q(int i10, float f10) {
        SizeF n10 = n(i10);
        return new SizeF(n10.getWidth() * f10, n10.getHeight() * f10);
    }

    public float r(int i10, float f10) {
        float f11;
        float height;
        SizeF n10 = n(i10);
        if (this.f16312k) {
            f11 = h();
            height = n10.getWidth();
        } else {
            f11 = f();
            height = n10.getHeight();
        }
        return (f10 * (f11 - height)) / 2.0f;
    }

    public RectF s(int i10, int i11, int i12, int i13, int i14, RectF rectF) {
        return this.f16303b.mapRectToDevice(this.f16302a, c(i10), i11, i12, i13, i14, 0, rectF);
    }

    public boolean t(int i10) {
        int c10 = c(i10);
        if (c10 < 0) {
            return false;
        }
        synchronized (f16301v) {
            if (this.f16307f.indexOfKey(c10) >= 0) {
                return false;
            }
            try {
                this.f16303b.openPage(this.f16302a, c10);
                this.f16307f.put(c10, true);
                return true;
            } catch (Exception e10) {
                this.f16307f.put(c10, false);
                throw new PageRenderingException(i10, e10);
            }
        }
    }

    public boolean u(int i10) {
        return !this.f16307f.get(c(i10), false);
    }

    public void y(Size size) {
        this.f16306e.clear();
        w9.c cVar = new w9.c(this.f16320s, this.f16308g, this.f16309h, size, this.f16321t);
        this.f16311j = cVar.g();
        this.f16310i = cVar.f();
        for (Size size2 : this.f16305d) {
            this.f16306e.add(cVar.a(size2));
        }
        if (this.f16316o) {
            v(size);
        }
        w();
        x();
    }

    public void z(Bitmap bitmap, int i10, Rect rect, boolean z10) {
        this.f16303b.renderPageBitmap(this.f16302a, bitmap, c(i10), rect.left, rect.top, rect.width(), rect.height(), z10);
    }
}
