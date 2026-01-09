package com.github.barteksc.pdfviewer;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.shockwave.pdfium.PdfiumCore;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PDocSearchTask.java */
/* loaded from: classes2.dex */
public class f implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<PDFView> f16273b;

    /* renamed from: d  reason: collision with root package name */
    public final String f16275d;

    /* renamed from: e  reason: collision with root package name */
    private Thread f16276e;

    /* renamed from: g  reason: collision with root package name */
    private long f16278g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f16279h;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<t9.c> f16272a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f16274c = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    public final int f16277f = 0;

    public f(PDFView pDFView, String str) {
        this.f16273b = new WeakReference<>(pDFView);
        if (str.endsWith(TokenAuthenticationScheme.SCHEME_DELIMITER) && str.length() >= 2) {
            this.f16275d = str.trim() + "\u0000";
            return;
        }
        this.f16275d = str + "\u0000";
    }

    public void a() {
        this.f16274c.set(true);
    }

    public long b() {
        if (this.f16278g == 0) {
            this.f16278g = PdfiumCore.getStringChars(this.f16275d);
        }
        return this.f16278g;
    }

    public void c() {
        if (!this.f16279h && this.f16276e == null) {
            PDFView pDFView = this.f16273b.get();
            if (pDFView != null) {
                pDFView.z0(this.f16272a, this.f16275d, 0);
            }
            Thread thread = new Thread(this);
            this.f16276e = thread;
            thread.start();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PDFView pDFView = this.f16273b.get();
        if (pDFView == null) {
            return;
        }
        if (this.f16279h) {
            pDFView.x(this.f16272a);
            return;
        }
        for (int i10 = 0; i10 < pDFView.getPageCount() && !this.f16274c.get(); i10++) {
            t9.c z10 = pDFView.z(this.f16275d, i10, 0);
            if (z10 != null) {
                pDFView.d0(this, this.f16272a, z10, i10);
            }
        }
        this.f16279h = true;
        this.f16276e = null;
        pDFView.post(this);
    }
}
