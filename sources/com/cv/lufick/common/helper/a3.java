package com.cv.lufick.common.helper;

import android.app.Activity;
import android.graphics.Color;
import com.cv.lufick.common.model.WaterMarkDataModel;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import com.google.gson.Gson;
import java.io.FileOutputStream;
/* compiled from: PDFWaterMark.java */
/* loaded from: classes2.dex */
public class a3 {

    /* renamed from: a  reason: collision with root package name */
    com.lowagie.text.d0 f13305a;

    /* renamed from: b  reason: collision with root package name */
    int f13306b;

    /* renamed from: c  reason: collision with root package name */
    WaterMarkDataModel f13307c;

    /* renamed from: d  reason: collision with root package name */
    com.lowagie.text.l f13308d;

    /* renamed from: e  reason: collision with root package name */
    com.lowagie.text.pdf.c f13309e;

    /* renamed from: f  reason: collision with root package name */
    sj.a f13310f;

    /* renamed from: g  reason: collision with root package name */
    com.lowagie.text.pdf.m3 f13311g;

    /* renamed from: h  reason: collision with root package name */
    WatermarkUIHandler.PDFType f13312h;

    public a3(WatermarkUIHandler.PDFType pDFType) {
        this.f13312h = pDFType;
    }

    private void c(com.lowagie.text.pdf.w0 w0Var) {
        try {
            Gson gson = new Gson();
            this.f13307c = (WaterMarkDataModel) gson.o(c.d().f().j(this.f13312h.getWatermarkStorageKey(), gson.y(new WaterMarkDataModel(), WaterMarkDataModel.class)), WaterMarkDataModel.class);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (this.f13307c == null) {
            this.f13307c = new WaterMarkDataModel();
        }
        int e11 = this.f13307c.a().e();
        this.f13310f = new sj.a(Color.red(e11), Color.green(e11), Color.blue(e11), this.f13307c.c());
        try {
            com.lowagie.text.pdf.c e12 = com.lowagie.text.pdf.c.e("assets/" + this.f13307c.b(), "Cp1252", true);
            this.f13309e = e12;
            this.f13308d = new com.lowagie.text.l(e12, this.f13307c.f(), this.f13307c.g(), this.f13310f);
        } catch (Exception unused) {
            this.f13309e = com.lowagie.text.pdf.c.e("Helvetica", "Cp1252", true);
            this.f13308d = com.lowagie.text.m.a("Helvetica", this.f13307c.f(), this.f13307c.g(), this.f13310f);
        }
        this.f13305a = new com.lowagie.text.d0(this.f13307c.h(), this.f13308d);
        this.f13306b = (int) this.f13308d.b().H(this.f13307c.h(), this.f13307c.f());
        this.f13311g = b(w0Var);
    }

    public void a(String str, String str2, Activity activity, k3 k3Var) {
        FileOutputStream fileOutputStream;
        com.lowagie.text.pdf.w2 w2Var;
        com.lowagie.text.pdf.f3 f3Var = null;
        try {
            w2Var = new com.lowagie.text.pdf.w2(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    com.lowagie.text.pdf.f3 f3Var2 = new com.lowagie.text.pdf.f3(w2Var, fileOutputStream);
                    try {
                        int C0 = w2Var.C0();
                        for (int i10 = 1; i10 <= C0; i10++) {
                            if (!e0.N(activity) && (k3Var == null || !k3Var.f13494c)) {
                                d(f3Var2.b(i10), w2Var.e1(i10));
                            }
                        }
                        w4.o(f3Var2);
                    } catch (Throwable th2) {
                        th = th2;
                        f3Var = f3Var2;
                        try {
                            o6.a.h(th);
                            w4.o(f3Var);
                            w4.q(w2Var);
                            w4.q(fileOutputStream);
                        } catch (Throwable th3) {
                            w4.o(f3Var);
                            w4.q(w2Var);
                            w4.q(fileOutputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            w2Var = null;
        }
        w4.q(w2Var);
        w4.q(fileOutputStream);
    }

    public com.lowagie.text.pdf.m3 b(com.lowagie.text.pdf.w0 w0Var) {
        int i10 = this.f13306b;
        com.lowagie.text.pdf.m3 B = w0Var.B(i10, i10);
        int i11 = this.f13306b;
        com.lowagie.text.pdf.t2 z10 = B.z(i11, i11);
        com.lowagie.text.d0 d0Var = this.f13305a;
        int i12 = this.f13306b;
        com.lowagie.text.pdf.l.O(z10, 1, d0Var, i12 / 2.0f, i12 / 2.0f, this.f13307c.e());
        B.r0(new com.lowagie.text.pdf.k0(z10));
        int i13 = this.f13306b;
        B.Z(0.0f, 0.0f, i13, i13);
        B.K();
        return B;
    }

    public void d(com.lowagie.text.pdf.w0 w0Var, com.lowagie.text.e0 e0Var) {
        try {
            if (this.f13307c == null) {
                c(w0Var);
            }
            if (!this.f13307c.d()) {
                float H = e0Var.H();
                float y10 = e0Var.y();
                float z10 = e0Var.z();
                float w10 = e0Var.w();
                if (this.f13307c.i()) {
                    w0Var.j(this.f13311g, (z10 + (H / 2.0f)) - (this.f13311g.p1() / 2.0f), (w10 + (y10 / 2.0f)) - (this.f13311g.j1() / 2.0f));
                    return;
                }
                int i10 = this.f13306b;
                int i11 = ((int) (H / i10)) + 2;
                int i12 = ((int) (y10 / i10)) + 2;
                for (int i13 = 0; i13 < i12; i13++) {
                    float f10 = this.f13306b * i13;
                    for (int i14 = 0; i14 < i11; i14++) {
                        w0Var.j(this.f13311g, (this.f13306b * i14) + z10, w10 + f10);
                    }
                }
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }
}
