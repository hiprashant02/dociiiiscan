package com.github.barteksc.pdfviewer;

import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
import java.util.ArrayList;
import w9.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DragPinchManager.java */
/* loaded from: classes2.dex */
public class e implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* renamed from: u  reason: collision with root package name */
    private static final Object f16250u = new Object();

    /* renamed from: a  reason: collision with root package name */
    float f16251a;

    /* renamed from: b  reason: collision with root package name */
    float f16252b;

    /* renamed from: c  reason: collision with root package name */
    float f16253c;

    /* renamed from: d  reason: collision with root package name */
    float f16254d;

    /* renamed from: e  reason: collision with root package name */
    Drawable f16255e;

    /* renamed from: f  reason: collision with root package name */
    float f16256f;

    /* renamed from: g  reason: collision with root package name */
    float f16257g;

    /* renamed from: h  reason: collision with root package name */
    float f16258h;

    /* renamed from: j  reason: collision with root package name */
    private PDFView f16260j;

    /* renamed from: k  reason: collision with root package name */
    private a f16261k;

    /* renamed from: l  reason: collision with root package name */
    b f16262l;

    /* renamed from: m  reason: collision with root package name */
    String f16263m;

    /* renamed from: n  reason: collision with root package name */
    private GestureDetector f16264n;

    /* renamed from: o  reason: collision with root package name */
    private ScaleGestureDetector f16265o;

    /* renamed from: p  reason: collision with root package name */
    public long f16266p;

    /* renamed from: i  reason: collision with root package name */
    PointF f16259i = new PointF();

    /* renamed from: q  reason: collision with root package name */
    private boolean f16267q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f16268r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f16269s = false;

    /* renamed from: t  reason: collision with root package name */
    float f16270t = 0.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(PDFView pDFView, a aVar) {
        this.f16260j = pDFView;
        this.f16261k = aVar;
        this.f16264n = new GestureDetector(pDFView.getContext(), this);
        this.f16265o = new ScaleGestureDetector(pDFView.getContext(), this);
        pDFView.setOnTouchListener(this);
    }

    private boolean a(float f10, float f11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if (this.f16260j.P()) {
            if (abs2 > abs) {
                return true;
            }
        } else if (abs > abs2) {
            return true;
        }
        return false;
    }

    private boolean b(float f10, float f11) {
        float f12;
        int r10;
        int m10;
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (hVar == null) {
            return false;
        }
        float f13 = (-pDFView.getCurrentXOffset()) + f10;
        float f14 = (-this.f16260j.getCurrentYOffset()) + f11;
        if (this.f16260j.P()) {
            f12 = f14;
        } else {
            f12 = f13;
        }
        int j10 = hVar.j(f12, this.f16260j.getZoom());
        SizeF q10 = hVar.q(j10, this.f16260j.getZoom());
        if (this.f16260j.P()) {
            m10 = (int) hVar.r(j10, this.f16260j.getZoom());
            r10 = (int) hVar.m(j10, this.f16260j.getZoom());
        } else {
            r10 = (int) hVar.r(j10, this.f16260j.getZoom());
            m10 = (int) hVar.m(j10, this.f16260j.getZoom());
        }
        int i10 = m10;
        int i11 = r10;
        for (PdfDocument.Link link : hVar.l(j10)) {
            RectF s10 = hVar.s(j10, i10, i11, (int) q10.getWidth(), (int) q10.getHeight(), link.getBounds());
            s10.sort();
            if (s10.contains(f13, f14)) {
                this.f16260j.T.a(new t9.a(f10, f11, f13, f14, s10, link));
                return true;
            }
        }
        return false;
    }

    private void d(float f10, float f11) {
        float f12;
        boolean z10;
        Drawable drawable = this.f16255e;
        if (drawable != null) {
            PDFView pDFView = this.f16260j;
            pDFView.f16150k = true;
            if (drawable == pDFView.f16162q) {
                f12 = pDFView.f16138e;
            } else {
                f12 = pDFView.f16140f;
            }
            this.f16256f = f12;
            this.f16260j.f16130a.set(this.f16259i.x + ((this.f16251a - this.f16253c) / pDFView.getZoom()), this.f16259i.y + ((this.f16252b - this.f16254d) / this.f16260j.getZoom()));
            Drawable drawable2 = this.f16255e;
            PDFView pDFView2 = this.f16260j;
            if (drawable2 == pDFView2.f16162q) {
                z10 = true;
            } else {
                z10 = false;
            }
            float f13 = (-pDFView2.getCurrentXOffset()) + f10;
            float f14 = (-this.f16260j.getCurrentYOffset()) + f11;
            PDFView pDFView3 = this.f16260j;
            h hVar = pDFView3.I;
            if (pDFView3.P()) {
                f13 = f14;
            }
            int c10 = this.f16260j.I.c(hVar.j(f13, this.f16260j.getZoom()));
            int f15 = f(f10, f11 - this.f16256f, 10);
            this.f16260j.D.f16208a = true;
            Log.e("charIdx", String.valueOf(f15));
            if (f15 >= 0) {
                if (z10) {
                    PDFView pDFView4 = this.f16260j;
                    if (c10 != pDFView4.f16152l || f15 != pDFView4.f16156n) {
                        pDFView4.f16152l = c10;
                        pDFView4.f16156n = f15;
                        pDFView4.D.c();
                    }
                } else {
                    int i10 = f15 + 1;
                    PDFView pDFView5 = this.f16260j;
                    if (c10 != pDFView5.f16154m || i10 != pDFView5.f16158o) {
                        pDFView5.f16154m = c10;
                        pDFView5.f16158o = i10;
                        pDFView5.D.c();
                    }
                }
            }
            this.f16260j.k0();
            this.f16260j.D.f16208a = false;
        }
    }

    private void h() {
        u9.a scrollHandle = this.f16260j.getScrollHandle();
        if (scrollHandle != null && scrollHandle.d()) {
            scrollHandle.b();
        }
    }

    private void k(float f10, float f11) {
        float width;
        float f12;
        int currentXOffset = (int) this.f16260j.getCurrentXOffset();
        int currentYOffset = (int) this.f16260j.getCurrentYOffset();
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        float f13 = (-pDFView.getCurrentXOffset()) + this.f16251a;
        float f14 = (-this.f16260j.getCurrentYOffset()) + this.f16252b;
        if (this.f16260j.P()) {
            f13 = f14;
        }
        int j10 = hVar.j(f13, this.f16260j.getZoom());
        float f15 = -hVar.m(j10, this.f16260j.getZoom());
        float k10 = f15 - hVar.k(j10, this.f16260j.getZoom());
        float f16 = 0.0f;
        if (this.f16260j.P()) {
            width = -(this.f16260j.B0(hVar.h()) - this.f16260j.getWidth());
            f12 = k10 + this.f16260j.getHeight();
            f16 = f15;
            f15 = 0.0f;
        } else {
            float f17 = -(this.f16260j.B0(hVar.f()) - this.f16260j.getHeight());
            width = k10 + this.f16260j.getWidth();
            f12 = f17;
        }
        this.f16261k.g(currentXOffset, currentYOffset, (int) f10, (int) f11, (int) width, (int) f15, (int) f12, (int) f16);
    }

    private void l(MotionEvent motionEvent) {
        View view;
        this.f16260j.Z();
        h();
        if (!this.f16261k.f()) {
            this.f16260j.h0();
        }
        if (this.f16270t <= -10.0f && this.f16260j.getCurrentPage() == 0 && (view = this.f16260j.f16161p0) != null) {
            view.setVisibility(0);
        }
    }

    private void o(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10;
        float x11;
        if (!a(f10, f11)) {
            return;
        }
        int i10 = -1;
        if (!this.f16260j.P() ? f10 <= 0.0f : f11 <= 0.0f) {
            i10 = 1;
        }
        if (this.f16260j.P()) {
            x10 = motionEvent2.getY();
            x11 = motionEvent.getY();
        } else {
            x10 = motionEvent2.getX();
            x11 = motionEvent.getX();
        }
        float f12 = x10 - x11;
        int max = Math.max(0, Math.min(this.f16260j.getPageCount() - 1, this.f16260j.y(this.f16260j.getCurrentXOffset() - (this.f16260j.getZoom() * f12), this.f16260j.getCurrentYOffset() - (f12 * this.f16260j.getZoom())) + i10));
        this.f16261k.h(-this.f16260j.s0(max, this.f16260j.A(max)));
    }

    private boolean p(float f10, float f11, float f12) {
        float f13;
        double d10;
        int charIndexAtCoord;
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (hVar == null) {
            return false;
        }
        try {
            float f14 = (-pDFView.getCurrentXOffset()) + f10;
            float f15 = (-this.f16260j.getCurrentYOffset()) + f11;
            if (this.f16260j.P()) {
                f13 = f15;
            } else {
                f13 = f14;
            }
            int j10 = hVar.j(f13, this.f16260j.getZoom());
            SizeF q10 = hVar.q(j10, this.f16260j.getZoom());
            int c10 = hVar.c(j10);
            if (hVar.f16302a.hasPage(c10) && hVar.f16302a.mNativePagesPtr.size() > 0) {
                long longValue = hVar.f16302a.mNativePagesPtr.get(Integer.valueOf(c10)).longValue();
                long m10 = m();
                this.f16266p = m10;
                if (m10 != 0 && (charIndexAtCoord = hVar.f16303b.getCharIndexAtCoord(longValue, q10.getWidth(), q10.getHeight(), m10, Math.abs(f14 - ((int) hVar.r(j10, this.f16260j.getZoom()))), Math.abs(f15 - ((int) hVar.m(j10, this.f16260j.getZoom()))), (d10 = f12 * 10.0d), d10)) >= 0) {
                    int a10 = this.f16262l.a(charIndexAtCoord);
                    int b10 = this.f16262l.b();
                    try {
                        this.f16263m.substring(b10, a10);
                        this.f16260j.q0(c10, b10, a10);
                        return true;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return false;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f16269s = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.f16269s = true;
    }

    public int f(float f10, float f11, int i10) {
        float f12;
        try {
            PDFView pDFView = this.f16260j;
            h hVar = pDFView.I;
            if (hVar == null) {
                return -1;
            }
            float f13 = (-pDFView.getCurrentXOffset()) + f10;
            float f14 = (-this.f16260j.getCurrentYOffset()) + f11;
            if (this.f16260j.P()) {
                f12 = f14;
            } else {
                f12 = f13;
            }
            int j10 = hVar.j(f12, this.f16260j.getZoom());
            SizeF q10 = hVar.q(j10, this.f16260j.getZoom());
            int c10 = hVar.c(j10);
            long longValue = hVar.f16302a.mNativePagesPtr.get(Integer.valueOf(c10)).longValue();
            Log.e("pageIndex", String.valueOf(c10));
            long m10 = m();
            if (this.f16260j.M(m10) || m10 == 0) {
                return -1;
            }
            int m11 = (int) hVar.m(j10, this.f16260j.getZoom());
            try {
                double d10 = i10 * 10.0d;
                return hVar.f16303b.getCharIndexAtCoord(longValue, q10.getWidth(), q10.getHeight(), m10, Math.abs(f13 - ((int) hVar.r(j10, this.f16260j.getZoom()))), Math.abs(f14 - m11), d10, d10);
            } catch (Exception unused) {
                return -1;
            }
        } catch (Exception unused2) {
            return -1;
        }
    }

    public void g(ArrayList<RectF> arrayList, int i10, int i11) {
        int i12;
        int i13;
        float f10 = (-this.f16260j.getCurrentXOffset()) + this.f16251a;
        float f11 = (-this.f16260j.getCurrentYOffset()) + this.f16252b;
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (pDFView.P()) {
            f10 = f11;
        }
        int j10 = hVar.j(f10, this.f16260j.getZoom());
        long m10 = m();
        if (this.f16260j.M(m10)) {
            return;
        }
        arrayList.clear();
        if (m10 != 0) {
            if (i11 == -1) {
                i12 = this.f16263m.length();
            } else {
                i12 = i11;
            }
            if (i12 < i10) {
                i13 = i12;
                i12 = i10;
            } else {
                i13 = i10;
            }
            int i14 = i12 - i13;
            if (i14 > 0) {
                long longValue = this.f16260j.I.f16302a.mNativePagesPtr.get(Integer.valueOf(j10)).longValue();
                PDFView pDFView2 = this.f16260j;
                pDFView2.I.r(j10, pDFView2.getZoom());
                PDFView pDFView3 = this.f16260j;
                pDFView3.I.m(j10, pDFView3.getZoom());
                PDFView pDFView4 = this.f16260j;
                pDFView4.f16145h0.getPageSize(pDFView4.I.f16302a, j10);
                SizeF n10 = this.f16260j.I.n(j10);
                int textRects = this.f16260j.f16145h0.getTextRects(longValue, 0, 0, new Size((int) n10.getWidth(), (int) n10.getHeight()), arrayList, m10, i13, i14);
                Log.e("getTextRects", i13 + "$" + i14 + "$" + textRects + "$" + arrayList.toString());
                if (textRects >= 0 && arrayList.size() > textRects) {
                    arrayList.subList(textRects, arrayList.size()).clear();
                }
            }
        }
    }

    public Long i() {
        float f10 = (-this.f16260j.getCurrentXOffset()) + this.f16251a;
        float f11 = (-this.f16260j.getCurrentYOffset()) + this.f16252b;
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (hVar == null) {
            return 0L;
        }
        if (pDFView.P()) {
            f10 = f11;
        }
        return j(hVar.j(f10, this.f16260j.getZoom()));
    }

    public Long j(int i10) {
        try {
            if (this.f16260j.I == null) {
                return 0L;
            }
            synchronized (f16250u) {
                if (!this.f16260j.I.f16302a.hasPage(i10)) {
                    try {
                        this.f16260j.I.t(i10);
                    } catch (PageRenderingException e10) {
                        e10.printStackTrace();
                    }
                }
                long longValue = this.f16260j.I.f16302a.mNativePagesPtr.get(Integer.valueOf(i10)).longValue();
                if (!this.f16260j.I.f16302a.hasText(i10)) {
                    this.f16260j.I.f16302a.mNativeTextPtr.put(Integer.valueOf(i10), Long.valueOf(this.f16260j.f16145h0.openText(longValue)));
                }
            }
            return this.f16260j.I.f16302a.mNativeTextPtr.get(Integer.valueOf(i10));
        } catch (Exception unused) {
            return 0L;
        }
    }

    public long m() {
        float f10 = (-this.f16260j.getCurrentXOffset()) + this.f16251a;
        float f11 = (-this.f16260j.getCurrentYOffset()) + this.f16252b;
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (hVar == null) {
            return 0L;
        }
        if (pDFView.P()) {
            f10 = f11;
        }
        return n(hVar.j(f10, this.f16260j.getZoom()));
    }

    public long n(int i10) {
        long longValue = j(i10).longValue();
        if (longValue != -1) {
            this.f16263m = this.f16260j.f16145h0.getText(longValue);
            if (this.f16262l == null) {
                this.f16262l = new b();
            }
            this.f16262l.c(this.f16263m);
        }
        return longValue;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (!this.f16260j.K()) {
            return false;
        }
        if (this.f16260j.getZoom() < this.f16260j.getMidZoom()) {
            this.f16260j.H0(motionEvent.getX(), motionEvent.getY(), this.f16260j.getMidZoom());
            return true;
        } else if (this.f16260j.getZoom() < this.f16260j.getMaxZoom()) {
            this.f16260j.H0(motionEvent.getX(), motionEvent.getY(), this.f16260j.getMaxZoom());
            return true;
        } else {
            this.f16260j.l0();
            return true;
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f16261k.m();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float f12;
        float B0;
        int height;
        if (!this.f16260j.O()) {
            return false;
        }
        if (this.f16260j.N()) {
            if (this.f16260j.g0()) {
                k(f10, f11);
            } else {
                o(motionEvent, motionEvent2, f10, f11);
            }
            return true;
        }
        int currentXOffset = (int) this.f16260j.getCurrentXOffset();
        int currentYOffset = (int) this.f16260j.getCurrentYOffset();
        PDFView pDFView = this.f16260j;
        h hVar = pDFView.I;
        if (pDFView.P()) {
            f12 = -(this.f16260j.B0(hVar.h()) - this.f16260j.getWidth());
            B0 = hVar.e(this.f16260j.getZoom());
            height = this.f16260j.getHeight();
        } else {
            f12 = -(hVar.e(this.f16260j.getZoom()) - this.f16260j.getWidth());
            B0 = this.f16260j.B0(hVar.f());
            height = this.f16260j.getHeight();
        }
        this.f16261k.g(currentXOffset, currentYOffset, (int) f10, (int) f11, (int) f12, 0, (int) (-(B0 - height)), 0);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        PDFView pDFView = this.f16260j;
        if (pDFView.f16146i) {
            pDFView.o();
        }
        if (p(motionEvent.getX(), motionEvent.getY(), 1.5f)) {
            PDFView pDFView2 = this.f16260j;
            pDFView2.f16146i = true;
            PDFView.c cVar = pDFView2.A;
            if (cVar != null) {
                cVar.a(true);
            }
            PDFView pDFView3 = this.f16260j;
            this.f16255e = pDFView3.f16164r;
            PointF pointF = this.f16259i;
            RectF rectF = pDFView3.f16144h;
            pointF.set(rectF.right, rectF.bottom);
        }
        this.f16260j.T.c(motionEvent);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float zoom = this.f16260j.getZoom() * scaleFactor;
        float min = Math.min(a.b.f54170b, this.f16260j.getMinZoom());
        float min2 = Math.min(a.b.f54169a, this.f16260j.getMaxZoom());
        if (zoom < min) {
            scaleFactor = min / this.f16260j.getZoom();
        } else if (zoom > min2) {
            scaleFactor = min2 / this.f16260j.getZoom();
        }
        this.f16260j.D0(scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f16268r = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f16260j.Z();
        h();
        this.f16268r = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        PDFView pDFView = this.f16260j;
        if (pDFView.f16150k) {
            View view = pDFView.f16161p0;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = pDFView.f16161p0;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        PDFView pDFView2 = this.f16260j;
        if (pDFView2.f16150k) {
            return true;
        }
        this.f16267q = true;
        if (pDFView2.Q() || this.f16260j.O()) {
            this.f16260j.a0(-f10, -f11);
        }
        if (!this.f16268r || this.f16260j.q()) {
            this.f16260j.Y();
        }
        this.f16270t = f11;
        Log.e("ScrollY", String.valueOf(f11));
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        boolean h10;
        u9.a scrollHandle;
        PDFView pDFView = this.f16260j;
        if (pDFView.f16146i) {
            pDFView.o();
            h10 = false;
        } else {
            h10 = pDFView.T.h(motionEvent);
        }
        if (this.f16260j.I == null) {
            return true;
        }
        boolean b10 = b(motionEvent.getX(), motionEvent.getY());
        if (!h10 && !b10 && (scrollHandle = this.f16260j.getScrollHandle()) != null && !this.f16260j.r()) {
            if (!scrollHandle.d()) {
                scrollHandle.a();
            } else {
                scrollHandle.e();
            }
        }
        this.f16260j.performClick();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f16269s) {
            return false;
        }
        this.f16265o.onTouchEvent(motionEvent);
        this.f16264n.onTouchEvent(motionEvent);
        this.f16251a = motionEvent.getX();
        this.f16252b = motionEvent.getY();
        this.f16260j.k0();
        if (motionEvent.getAction() == 1) {
            if (this.f16255e != null) {
                this.f16255e = null;
            }
            this.f16260j.f16150k = false;
            if (this.f16267q) {
                this.f16267q = false;
                l(motionEvent);
            }
        } else if (motionEvent.getAction() == 0) {
            float f10 = this.f16251a;
            this.f16257g = f10;
            this.f16253c = f10;
            float f11 = this.f16252b;
            this.f16258h = f11;
            this.f16254d = f11;
            PDFView pDFView = this.f16260j;
            if (pDFView.f16146i) {
                if (pDFView.f16162q.getBounds().contains((int) this.f16253c, (int) this.f16254d)) {
                    PDFView pDFView2 = this.f16260j;
                    this.f16255e = pDFView2.f16162q;
                    PointF pointF = this.f16259i;
                    RectF rectF = pDFView2.f16142g;
                    pointF.set(rectF.left, rectF.bottom);
                } else if (this.f16260j.f16164r.getBounds().contains((int) this.f16253c, (int) this.f16254d)) {
                    PDFView pDFView3 = this.f16260j;
                    this.f16255e = pDFView3.f16164r;
                    PointF pointF2 = this.f16259i;
                    RectF rectF2 = pDFView3.f16144h;
                    pointF2.set(rectF2.right, rectF2.bottom);
                }
            }
        } else if (motionEvent.getAction() == 2) {
            d(motionEvent.getX(), motionEvent.getY());
            this.f16257g = this.f16251a;
            this.f16258h = this.f16252b;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
