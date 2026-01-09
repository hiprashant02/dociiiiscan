package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
/* compiled from: PdfFunction.java */
/* loaded from: classes4.dex */
public class o1 {

    /* renamed from: a  reason: collision with root package name */
    protected q3 f29819a;

    /* renamed from: b  reason: collision with root package name */
    protected u1 f29820b;

    /* renamed from: c  reason: collision with root package name */
    protected d1 f29821c;

    protected o1(q3 q3Var) {
        this.f29819a = q3Var;
    }

    public static o1 b(q3 q3Var, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float f10) {
        o1 o1Var = new o1(q3Var);
        d1 d1Var = new d1();
        o1Var.f29821c = d1Var;
        d1Var.D(a2.f29281x5, new d2(2));
        o1Var.f29821c.D(a2.V3, new p0(fArr));
        if (fArr2 != null) {
            o1Var.f29821c.D(a2.f29297y9, new p0(fArr2));
        }
        if (fArr3 != null) {
            o1Var.f29821c.D(a2.f29242u0, new p0(fArr3));
        }
        if (fArr4 != null) {
            o1Var.f29821c.D(a2.f29254v0, new p0(fArr4));
        }
        o1Var.f29821c.D(a2.f29307z7, new d2(f10));
        return o1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 a() {
        try {
            if (this.f29820b == null) {
                this.f29820b = this.f29819a.B(this.f29821c).a();
            }
            return this.f29820b;
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }
}
