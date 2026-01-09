package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RenderingHandler.java */
/* loaded from: classes2.dex */
public class i extends Handler {

    /* renamed from: f  reason: collision with root package name */
    private static final String f16323f = "com.github.barteksc.pdfviewer.i";

    /* renamed from: a  reason: collision with root package name */
    private PDFView f16324a;

    /* renamed from: b  reason: collision with root package name */
    private RectF f16325b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f16326c;

    /* renamed from: d  reason: collision with root package name */
    private Matrix f16327d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f16328e;

    /* compiled from: RenderingHandler.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t9.b f16329a;

        a(t9.b bVar) {
            this.f16329a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f16324a.e0(this.f16329a);
        }
    }

    /* compiled from: RenderingHandler.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PageRenderingException f16331a;

        b(PageRenderingException pageRenderingException) {
            this.f16331a = pageRenderingException;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f16324a.f0(this.f16331a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RenderingHandler.java */
    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        float f16333a;

        /* renamed from: b  reason: collision with root package name */
        float f16334b;

        /* renamed from: c  reason: collision with root package name */
        RectF f16335c;

        /* renamed from: d  reason: collision with root package name */
        int f16336d;

        /* renamed from: e  reason: collision with root package name */
        boolean f16337e;

        /* renamed from: f  reason: collision with root package name */
        int f16338f;

        /* renamed from: g  reason: collision with root package name */
        boolean f16339g;

        /* renamed from: h  reason: collision with root package name */
        boolean f16340h;

        c(float f10, float f11, RectF rectF, int i10, boolean z10, int i11, boolean z11, boolean z12) {
            this.f16336d = i10;
            this.f16333a = f10;
            this.f16334b = f11;
            this.f16335c = rectF;
            this.f16337e = z10;
            this.f16338f = i11;
            this.f16339g = z11;
            this.f16340h = z12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Looper looper, PDFView pDFView) {
        super(looper);
        this.f16325b = new RectF();
        this.f16326c = new Rect();
        this.f16327d = new Matrix();
        this.f16328e = false;
        this.f16324a = pDFView;
    }

    private void c(int i10, int i11, RectF rectF) {
        this.f16327d.reset();
        float f10 = i10;
        float f11 = i11;
        this.f16327d.postTranslate((-rectF.left) * f10, (-rectF.top) * f11);
        this.f16327d.postScale(1.0f / rectF.width(), 1.0f / rectF.height());
        this.f16325b.set(0.0f, 0.0f, f10, f11);
        this.f16327d.mapRect(this.f16325b);
        this.f16325b.round(this.f16326c);
    }

    private t9.b d(c cVar) {
        Bitmap.Config config;
        h hVar = this.f16324a.I;
        hVar.t(cVar.f16336d);
        int round = Math.round(cVar.f16333a);
        int round2 = Math.round(cVar.f16334b);
        if (round != 0 && round2 != 0 && !hVar.u(cVar.f16336d)) {
            try {
                if (cVar.f16339g) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap createBitmap = Bitmap.createBitmap(round, round2, config);
                c(round, round2, cVar.f16335c);
                hVar.z(createBitmap, cVar.f16336d, this.f16326c, cVar.f16340h);
                return new t9.b(cVar.f16336d, createBitmap, cVar.f16335c, cVar.f16337e, cVar.f16338f);
            } catch (IllegalArgumentException e10) {
                Log.e(f16323f, "Cannot create bitmap", e10);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i10, float f10, float f11, RectF rectF, boolean z10, int i11, boolean z11, boolean z12) {
        sendMessage(obtainMessage(1, new c(f10, f11, rectF, i10, z10, i11, z11, z12)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.f16328e = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f16328e = false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            t9.b d10 = d((c) message.obj);
            if (d10 != null) {
                if (this.f16328e) {
                    this.f16324a.post(new a(d10));
                } else {
                    d10.d().recycle();
                }
            }
        } catch (PageRenderingException e10) {
            this.f16324a.post(new b(e10));
        }
    }
}
