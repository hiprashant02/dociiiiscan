package com.cv.lufick.pdfpreviewcompress.helper;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.github.barteksc.pdfviewer.PDFView;
/* compiled from: CustomScrollHandle.java */
/* loaded from: classes2.dex */
public class a extends RelativeLayout implements u9.a {

    /* renamed from: a  reason: collision with root package name */
    private float f15135a;

    /* renamed from: b  reason: collision with root package name */
    protected TextView f15136b;

    /* renamed from: c  reason: collision with root package name */
    protected Context f15137c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f15138d;

    /* renamed from: e  reason: collision with root package name */
    private PDFView f15139e;

    /* renamed from: f  reason: collision with root package name */
    private float f15140f;

    /* renamed from: g  reason: collision with root package name */
    int f15141g;

    /* renamed from: h  reason: collision with root package name */
    protected View f15142h;

    /* renamed from: i  reason: collision with root package name */
    private Handler f15143i;

    /* renamed from: j  reason: collision with root package name */
    private Runnable f15144j;

    /* compiled from: CustomScrollHandle.java */
    /* renamed from: com.cv.lufick.pdfpreviewcompress.helper.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0304a implements Runnable {
        RunnableC0304a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.e();
        }
    }

    public a(Context context, boolean z10) {
        super(context);
        this.f15135a = 0.0f;
        this.f15141g = 0;
        this.f15143i = new Handler();
        this.f15144j = new RunnableC0304a();
        this.f15137c = context;
        this.f15138d = z10;
        removeAllViews();
        View inflate = View.inflate(context, R.layout.custom_scroll_handle, this);
        this.f15142h = inflate;
        this.f15136b = (TextView) inflate.findViewById(R.id.page_no_textview);
        setLayoutTransition(new LayoutTransition());
        setVisibility(4);
    }

    private void f() {
        float x10;
        float width;
        int width2;
        if (this.f15139e.P()) {
            x10 = getY();
            width = getHeight();
            width2 = this.f15139e.getHeight();
        } else {
            x10 = getX();
            width = getWidth();
            width2 = this.f15139e.getWidth();
        }
        this.f15135a = ((x10 + this.f15135a) / width2) * width;
    }

    private boolean g() {
        PDFView pDFView = this.f15139e;
        if (pDFView != null && pDFView.getPageCount() > 0 && !this.f15139e.r()) {
            return true;
        }
        return false;
    }

    private void setPosition(float f10) {
        int width;
        if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
            if (this.f15139e.P()) {
                width = this.f15139e.getHeight();
            } else {
                width = this.f15139e.getWidth();
            }
            float f11 = width;
            float f12 = f10 - this.f15135a;
            if (f12 < 0.0f) {
                f12 = 0.0f;
            } else if (f12 > f11 - w9.d.a(this.f15137c, 50)) {
                f12 = f11 - w9.d.a(this.f15137c, 50);
            }
            if (this.f15139e.P()) {
                setY(f12);
            } else {
                setX(f12);
            }
            f();
            invalidate();
        }
    }

    @Override // u9.a
    public void a() {
        setVisibility(0);
    }

    @Override // u9.a
    public void b() {
        this.f15143i.postDelayed(this.f15144j, 1000L);
    }

    @Override // u9.a
    public void c() {
        PDFView pDFView = this.f15139e;
        if (pDFView != null) {
            pDFView.removeView(this);
        }
    }

    @Override // u9.a
    public boolean d() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // u9.a
    public void e() {
        setVisibility(4);
    }

    @Override // u9.a
    public View getCurrentView() {
        return this.f15142h;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.g()
            if (r0 != 0) goto Lb
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Lb:
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 == r1) goto L25
            r2 = 2
            if (r0 == r2) goto L59
            r2 = 3
            if (r0 == r2) goto L25
            r2 = 5
            if (r0 == r2) goto L2e
            r2 = 6
            if (r0 == r2) goto L25
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L25:
            r4.b()
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f15139e
            r5.h0()
            return r1
        L2e:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f15139e
            r0.A0()
            android.os.Handler r0 = r4.f15143i
            java.lang.Runnable r2 = r4.f15144j
            r0.removeCallbacks(r2)
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f15139e
            boolean r0 = r0.P()
            if (r0 == 0) goto L4e
            float r0 = r5.getRawY()
            float r2 = r4.getY()
            float r0 = r0 - r2
            r4.f15140f = r0
            goto L59
        L4e:
            float r0 = r5.getRawX()
            float r2 = r4.getX()
            float r0 = r0 - r2
            r4.f15140f = r0
        L59:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f15139e
            boolean r0 = r0.P()
            r2 = 0
            if (r0 == 0) goto L7d
            float r5 = r5.getRawY()
            float r0 = r4.f15140f
            float r5 = r5 - r0
            float r0 = r4.f15135a
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f15139e
            float r0 = r4.f15135a
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.p0(r0, r2)
            goto L97
        L7d:
            float r5 = r5.getRawX()
            float r0 = r4.f15140f
            float r5 = r5 - r0
            float r0 = r4.f15135a
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f15139e
            float r0 = r4.f15135a
            int r3 = r4.getWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.p0(r0, r2)
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.pdfpreviewcompress.helper.a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // u9.a
    public void setPageNum(int i10) {
        String valueOf = String.valueOf(i10 + "/" + this.f15141g);
        if (!this.f15136b.getText().equals(valueOf)) {
            this.f15136b.setText(valueOf);
        }
    }

    @Override // u9.a
    public void setScroll(float f10) {
        int width;
        if (!d()) {
            a();
        } else {
            this.f15143i.removeCallbacks(this.f15144j);
        }
        PDFView pDFView = this.f15139e;
        if (pDFView != null) {
            if (pDFView.P()) {
                width = this.f15139e.getHeight();
            } else {
                width = this.f15139e.getWidth();
            }
            setPosition(width * f10);
        }
    }

    public void setTextColor(int i10) {
        this.f15136b.setTextColor(i10);
    }

    public void setTextSize(int i10) {
        this.f15136b.setTextSize(1, i10);
    }

    @Override // u9.a
    public void setupLayout(PDFView pDFView) {
        int i10;
        c();
        int i11 = 80;
        int i12 = 50;
        if (pDFView.P()) {
            if (this.f15138d) {
                i10 = 9;
            } else {
                i10 = 11;
            }
        } else {
            if (this.f15138d) {
                i10 = 10;
            } else {
                i10 = 12;
            }
            i12 = 80;
            i11 = 50;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w9.d.a(this.f15137c, i11), w9.d.a(this.f15137c, i12));
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.addRule(i10);
        pDFView.addView(this, layoutParams);
        this.f15139e = pDFView;
        this.f15141g = pDFView.getPageCount();
    }
}
