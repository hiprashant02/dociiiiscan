package com.github.barteksc.pdfviewer;

import android.os.AsyncTask;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DecodingAsyncTask.java */
/* loaded from: classes2.dex */
public class d extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f16243a = false;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<PDFView> f16244b;

    /* renamed from: c  reason: collision with root package name */
    private PdfiumCore f16245c;

    /* renamed from: d  reason: collision with root package name */
    private String f16246d;

    /* renamed from: e  reason: collision with root package name */
    private v9.a f16247e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f16248f;

    /* renamed from: g  reason: collision with root package name */
    private h f16249g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(v9.a aVar, String str, int[] iArr, PDFView pDFView, PdfiumCore pdfiumCore) {
        this.f16247e = aVar;
        this.f16248f = iArr;
        this.f16244b = new WeakReference<>(pDFView);
        this.f16246d = str;
        this.f16245c = pdfiumCore;
    }

    private Size b(PDFView pDFView) {
        return new Size(pDFView.getWidth(), pDFView.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a */
    public Throwable doInBackground(Void... voidArr) {
        try {
            PDFView pDFView = this.f16244b.get();
            if (pDFView != null) {
                this.f16249g = new h(this.f16245c, this.f16247e.a(pDFView.getContext(), this.f16245c, this.f16246d), pDFView.getPageFitPolicy(), b(pDFView), this.f16248f, pDFView.P(), pDFView.getSpacingPx(), pDFView.I(), pDFView.L(), pDFView.getSpacingTopPx(), pDFView.getSpacingBottomPx());
                return null;
            }
            return new NullPointerException("pdfView == null");
        } catch (Throwable th2) {
            return th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Throwable th2) {
        PDFView pDFView = this.f16244b.get();
        if (pDFView != null) {
            if (th2 != null) {
                pDFView.X(th2);
            } else if (!this.f16243a) {
                pDFView.W(this.f16249g);
            }
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.f16243a = true;
    }
}
