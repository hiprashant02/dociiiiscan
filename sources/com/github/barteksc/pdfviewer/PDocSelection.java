package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class PDocSelection extends View {

    /* renamed from: a  reason: collision with root package name */
    public boolean f16208a;

    /* renamed from: b  reason: collision with root package name */
    PDFView f16209b;

    /* renamed from: c  reason: collision with root package name */
    float f16210c;

    /* renamed from: d  reason: collision with root package name */
    float f16211d;

    /* renamed from: e  reason: collision with root package name */
    float f16212e;

    /* renamed from: f  reason: collision with root package name */
    Paint f16213f;

    /* renamed from: g  reason: collision with root package name */
    Paint f16214g;

    /* renamed from: h  reason: collision with root package name */
    Paint f16215h;

    /* renamed from: i  reason: collision with root package name */
    float f16216i;

    /* renamed from: j  reason: collision with root package name */
    int f16217j;

    /* renamed from: k  reason: collision with root package name */
    int f16218k;

    /* renamed from: l  reason: collision with root package name */
    private final PointF f16219l;

    /* renamed from: m  reason: collision with root package name */
    private final RectF f16220m;

    /* renamed from: n  reason: collision with root package name */
    int f16221n;

    /* renamed from: o  reason: collision with root package name */
    ArrayList<ArrayList<RectF>> f16222o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<RectF> f16223p;

    public PDocSelection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16210c = 60.0f;
        this.f16211d = 30.0f;
        this.f16212e = 60.0f / 4.0f;
        this.f16216i = 1.5f;
        this.f16217j = 560;
        this.f16218k = 280;
        this.f16219l = new PointF();
        this.f16220m = new RectF();
        this.f16221n = 0;
        this.f16222o = new ArrayList<>();
        this.f16223p = new ArrayList<>();
        a();
    }

    private void a() {
        Paint paint = new Paint();
        this.f16213f = paint;
        paint.setColor(1712364286);
        Paint paint2 = new Paint();
        this.f16215h = paint2;
        paint2.setColor(getResources().getColor(R$color.heightlight_color));
        this.f16213f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
        this.f16215h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
        Paint paint3 = new Paint();
        this.f16214g = paint3;
        paint3.setColor(-859329759);
        this.f16214g.setStyle(Paint.Style.STROKE);
        this.f16214g.setStrokeWidth(0.5f);
    }

    private ArrayList<t9.c> getSearchRecords() {
        ArrayList<t9.c> arrayList = new ArrayList<>();
        int currentPage = this.f16209b.getCurrentPage();
        int i10 = currentPage - 1;
        if (w9.d.b(this.f16209b.getPageCount(), i10) && this.f16209b.B.containsKey(Integer.valueOf(i10))) {
            t9.c cVar = this.f16209b.B.get(Integer.valueOf(i10));
            if (cVar != null) {
                cVar.f52945b = i10;
            }
            arrayList.add(cVar);
        }
        arrayList.add(this.f16209b.B.get(Integer.valueOf(currentPage)));
        int i11 = currentPage + 1;
        if (w9.d.b(this.f16209b.getPageCount(), i11) && this.f16209b.B.containsKey(Integer.valueOf(i11))) {
            t9.c cVar2 = this.f16209b.B.get(Integer.valueOf(i11));
            if (cVar2 != null) {
                cVar2.f52945b = i11;
            }
            arrayList.add(this.f16209b.B.get(Integer.valueOf(i11)));
        }
        return arrayList;
    }

    public void b() {
        float f10;
        int i10;
        int i11;
        PDFView pDFView = this.f16209b;
        if (this.f16209b.M(pDFView.H.m())) {
            return;
        }
        PDFView pDFView2 = this.f16209b;
        float f11 = (-this.f16209b.getCurrentXOffset()) + pDFView2.H.f16251a;
        PDFView pDFView3 = this.f16209b;
        float f12 = (-pDFView2.getCurrentYOffset()) + pDFView3.H.f16252b;
        h hVar = pDFView3.I;
        if (pDFView3.P()) {
            f11 = f12;
        }
        hVar.j(f11, this.f16209b.getZoom());
        PDFView pDFView4 = this.f16209b;
        int i12 = pDFView4.f16156n;
        int i13 = pDFView4.f16158o;
        int i14 = pDFView4.f16154m - pDFView4.f16152l;
        if (i14 == 0) {
            f10 = i13 - i12;
        } else {
            f10 = i14;
        }
        int signum = (int) Math.signum(f10);
        if (signum != 0) {
            String str = pDFView.H.f16263m;
            int length = str.length();
            if (i12 >= 0 && i12 < length) {
                while (true) {
                    char charAt = str.charAt(i12);
                    if ((charAt != '\r' && charAt != '\n') || (i11 = i12 + signum) < 0 || i11 >= length) {
                        break;
                    }
                    i12 = i11;
                }
            }
            pDFView.E(this.f16209b.f16142g, i12);
            PDFView pDFView5 = this.f16209b;
            pDFView5.f16138e = pDFView5.f16142g.height() / 2.0f;
            pDFView.D(this.f16209b.f16142g, i12);
            PDFView pDFView6 = this.f16209b;
            pDFView6.H.m();
            String str2 = pDFView6.H.f16263m;
            int length2 = str2.length();
            int i15 = -1;
            if (i13 >= 0 && i13 < length2) {
                int i16 = signum * (-1);
                while (true) {
                    char charAt2 = str2.charAt(i13);
                    if ((charAt2 != '\r' && charAt2 != '\n') || (i10 = i13 + i16) < 0 || i10 >= length2) {
                        break;
                    }
                    i15 = 0;
                    i13 = i10;
                }
            }
            int i17 = i13 + i15;
            pDFView6.E(this.f16209b.f16144h, i17);
            PDFView pDFView7 = this.f16209b;
            pDFView7.f16140f = pDFView7.f16144h.height() / 2.0f;
            pDFView6.D(this.f16209b.f16144h, i17);
        }
    }

    public void c() {
        boolean z10;
        ArrayList<RectF> arrayList;
        int i10;
        int i11;
        PDFView pDFView = this.f16209b;
        if (pDFView != null && pDFView.I != null && pDFView.f16146i) {
            if (this.f16209b.M(pDFView.H.i().longValue())) {
                return;
            }
            PDFView pDFView2 = this.f16209b;
            int i12 = pDFView2.f16154m;
            int i13 = pDFView2.f16152l;
            if (i12 < i13) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                pDFView2.f16154m = i13;
                pDFView2.f16152l = i13;
            } else {
                pDFView2.f16154m = i12;
                pDFView2.f16152l = i13;
            }
            if (!z10 && (pDFView2.f16154m != pDFView2.f16152l || pDFView2.f16158o >= pDFView2.f16156n)) {
                pDFView2.f16156n = pDFView2.f16156n;
                pDFView2.f16158o = pDFView2.f16158o;
            } else {
                int i14 = pDFView2.f16158o;
                pDFView2.f16156n = i14;
                pDFView2.f16158o = i14;
            }
            int i15 = pDFView2.f16154m - pDFView2.f16152l;
            int size = this.f16222o.size();
            for (int i16 = 0; i16 <= i15; i16++) {
                if (i16 >= size) {
                    ArrayList<ArrayList<RectF>> arrayList2 = this.f16222o;
                    arrayList = new ArrayList<>();
                    arrayList2.add(arrayList);
                } else {
                    arrayList = this.f16222o.get(i16);
                }
                if (i16 == 0) {
                    i10 = this.f16209b.f16156n;
                } else {
                    i10 = 0;
                }
                if (i16 == i15) {
                    i11 = this.f16209b.f16158o;
                } else {
                    i11 = -1;
                }
                this.f16209b.H.g(arrayList, i10, i11);
            }
            b();
            this.f16221n = i15 + 1;
        } else {
            this.f16221n = 0;
        }
        if (!this.f16208a) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        PDFView pDFView = this.f16209b;
        if (pDFView == null) {
            return;
        }
        try {
            RectF rectF = this.f16220m;
            Matrix matrix = pDFView.f16160p;
            if (pDFView.f16148j && pDFView.I != null) {
                Iterator<t9.c> it2 = getSearchRecords().iterator();
                while (it2.hasNext()) {
                    t9.c next = it2.next();
                    if (next != null) {
                        this.f16209b.C(next);
                        int i10 = next.f52945b;
                        if (i10 == -1) {
                            i10 = this.f16209b.J;
                        }
                        int i11 = i10;
                        ArrayList arrayList = (ArrayList) next.f52947d;
                        int size = arrayList.size();
                        int i12 = 0;
                        while (i12 < size) {
                            RectF[] rectFArr = ((t9.d) arrayList.get(i12)).f52950c;
                            if (rectFArr != null) {
                                int i13 = 0;
                                for (int length = rectFArr.length; i13 < length; length = length) {
                                    RectF rectF2 = rectFArr[i13];
                                    this.f16209b.w0(rectF2, rectF, i11);
                                    matrix.reset();
                                    PDFView pDFView2 = this.f16209b;
                                    float width = (int) rectF2.width();
                                    float height = (int) rectF2.height();
                                    pDFView2.o0(pDFView2.f16132b, 0.0f, 0.0f, width, 0.0f, width, height, 0.0f, height);
                                    PDFView pDFView3 = this.f16209b;
                                    float[] fArr = pDFView3.f16134c;
                                    Iterator<t9.c> it3 = it2;
                                    float f10 = rectF.left;
                                    float f11 = rectF.top;
                                    float f12 = rectF.right;
                                    int i14 = i13;
                                    float f13 = rectF.bottom;
                                    pDFView3.o0(fArr, f10, f11, f12, f11, f12, f13, f10, f13);
                                    PDFView pDFView4 = this.f16209b;
                                    matrix.setPolyToPoly(pDFView4.f16132b, 0, pDFView4.f16134c, 0, 4);
                                    matrix.postRotate(0.0f, this.f16209b.getScreenWidth(), this.f16209b.getScreenHeight());
                                    canvas.save();
                                    canvas.concat(matrix);
                                    rectF.set(0.0f, 0.0f, width, height);
                                    canvas.drawRect(rectF, this.f16215h);
                                    canvas.restore();
                                    i13 = i14 + 1;
                                    rectFArr = rectFArr;
                                    i12 = i12;
                                    it2 = it3;
                                }
                            }
                            i12++;
                            it2 = it2;
                        }
                    }
                    it2 = it2;
                }
            }
            PDFView pDFView5 = this.f16209b;
            if (pDFView5.f16146i && pDFView5.I != null) {
                pDFView5.v0(pDFView5.f16142g, rectF);
                float f14 = rectF.left + this.f16212e;
                float f15 = rectF.bottom;
                this.f16209b.f16162q.setBounds((int) (f14 - this.f16210c), (int) f15, (int) f14, (int) (f15 + this.f16211d));
                this.f16209b.f16162q.draw(canvas);
                PDFView pDFView6 = this.f16209b;
                pDFView6.v0(pDFView6.f16144h, rectF);
                float f16 = rectF.right - this.f16212e;
                float f17 = rectF.bottom;
                this.f16209b.f16164r.setBounds((int) f16, (int) f17, (int) (f16 + this.f16210c), (int) (f17 + this.f16211d));
                this.f16209b.f16164r.draw(canvas);
                PDFView pDFView7 = this.f16209b;
                pDFView7.u0(pDFView7.f16130a, this.f16219l);
                for (int i15 = 0; i15 < this.f16221n; i15++) {
                    Iterator<RectF> it4 = this.f16222o.get(i15).iterator();
                    while (it4.hasNext()) {
                        RectF next2 = it4.next();
                        this.f16209b.v0(next2, rectF);
                        matrix.reset();
                        PDFView pDFView8 = this.f16209b;
                        float width2 = (int) next2.width();
                        float height2 = (int) next2.height();
                        pDFView8.o0(pDFView8.f16132b, 0.0f, 0.0f, width2, 0.0f, width2, height2, 0.0f, height2);
                        PDFView pDFView9 = this.f16209b;
                        float[] fArr2 = pDFView9.f16134c;
                        float f18 = rectF.left;
                        float f19 = rectF.top;
                        float f20 = rectF.right;
                        float f21 = rectF.bottom;
                        pDFView9.o0(fArr2, f18, f19, f20, f19, f20, f21, f18, f21);
                        PDFView pDFView10 = this.f16209b;
                        matrix.setPolyToPoly(pDFView10.f16132b, 0, pDFView10.f16134c, 0, 4);
                        matrix.postRotate(0.0f, this.f16209b.getScreenWidth(), this.f16209b.getScreenHeight());
                        canvas.save();
                        canvas.concat(matrix);
                        rectF.set(0.0f, 0.0f, width2, height2);
                        canvas.drawRect(rectF, this.f16213f);
                        canvas.restore();
                    }
                }
            }
        } catch (Exception e10) {
            Log.e("PDF_TEXT_SELECTION", "onDraw: ", e10);
        }
    }
}
