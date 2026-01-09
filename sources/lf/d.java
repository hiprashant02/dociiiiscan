package lf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.i;
import com.lowagie.text.m;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
/* compiled from: MetaFont.java */
/* loaded from: classes4.dex */
public class d extends e {

    /* renamed from: l  reason: collision with root package name */
    static final String[] f48481l = {"Courier", "Courier-Bold", "Courier-Oblique", "Courier-BoldOblique", "Helvetica", "Helvetica-Bold", "Helvetica-Oblique", "Helvetica-BoldOblique", "Times-Roman", "Times-Bold", "Times-Italic", "Times-BoldItalic", "Symbol", "ZapfDingbats"};

    /* renamed from: b  reason: collision with root package name */
    int f48482b;

    /* renamed from: c  reason: collision with root package name */
    float f48483c;

    /* renamed from: d  reason: collision with root package name */
    int f48484d;

    /* renamed from: e  reason: collision with root package name */
    int f48485e;

    /* renamed from: f  reason: collision with root package name */
    boolean f48486f;

    /* renamed from: g  reason: collision with root package name */
    boolean f48487g;

    /* renamed from: h  reason: collision with root package name */
    int f48488h;

    /* renamed from: i  reason: collision with root package name */
    int f48489i;

    /* renamed from: j  reason: collision with root package name */
    String f48490j = "arial";

    /* renamed from: k  reason: collision with root package name */
    com.lowagie.text.pdf.c f48491k = null;

    public d() {
        this.f48492a = 3;
    }

    public float b() {
        return this.f48483c;
    }

    public com.lowagie.text.pdf.c c() {
        int i10;
        int i11;
        String str;
        com.lowagie.text.pdf.c cVar = this.f48491k;
        if (cVar != null) {
            return cVar;
        }
        String str2 = this.f48490j;
        if (this.f48485e != 0) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        if (this.f48484d != 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        com.lowagie.text.pdf.c b10 = m.c(str2, "Cp1252", true, 10.0f, i10 | i11).b();
        this.f48491k = b10;
        if (b10 != null) {
            return b10;
        }
        if (!this.f48490j.contains("courier") && !this.f48490j.contains("terminal") && !this.f48490j.contains("fixedsys")) {
            if (!this.f48490j.contains("ms sans serif") && !this.f48490j.contains("arial") && !this.f48490j.contains("system")) {
                if (this.f48490j.contains("arial black")) {
                    str = f48481l[this.f48485e + 4 + 1];
                } else if (!this.f48490j.contains("times") && !this.f48490j.contains("ms serif") && !this.f48490j.contains("roman")) {
                    if (this.f48490j.contains("symbol")) {
                        str = f48481l[12];
                    } else {
                        int i12 = this.f48489i;
                        int i13 = i12 & 3;
                        int i14 = (i12 >> 4) & 7;
                        if (i14 != 1) {
                            if (i14 != 2) {
                                if (i14 != 3) {
                                    if (i14 != 4 && i14 != 5) {
                                        if (i13 != 1) {
                                            str = f48481l[this.f48485e + 4 + this.f48484d];
                                        } else {
                                            str = f48481l[this.f48485e + 0 + this.f48484d];
                                        }
                                    }
                                } else {
                                    str = f48481l[this.f48485e + 0 + this.f48484d];
                                }
                            }
                            str = f48481l[this.f48485e + 4 + this.f48484d];
                        } else {
                            str = f48481l[this.f48485e + 8 + this.f48484d];
                        }
                    }
                } else {
                    str = f48481l[this.f48485e + 8 + this.f48484d];
                }
            } else {
                str = f48481l[this.f48485e + 4 + this.f48484d];
            }
        } else {
            str = f48481l[this.f48485e + 0 + this.f48484d];
        }
        try {
            com.lowagie.text.pdf.c e10 = com.lowagie.text.pdf.c.e(str, "Cp1252", false);
            this.f48491k = e10;
            return e10;
        } catch (Exception e11) {
            throw new ExceptionConverter(e11);
        }
    }

    public float d(g gVar) {
        return Math.abs(gVar.H(this.f48482b) - gVar.H(0)) * i.f28914u;
    }

    public void e(a aVar) {
        int i10;
        boolean z10;
        this.f48482b = Math.abs(aVar.e());
        int i11 = 2;
        aVar.g(2);
        this.f48483c = (float) ((aVar.e() / 1800.0d) * 3.141592653589793d);
        aVar.g(2);
        boolean z11 = true;
        if (aVar.e() >= 600) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        this.f48484d = i10;
        if (aVar.b() == 0) {
            i11 = 0;
        }
        this.f48485e = i11;
        if (aVar.b() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f48486f = z10;
        if (aVar.b() == 0) {
            z11 = false;
        }
        this.f48487g = z11;
        this.f48488h = aVar.b();
        aVar.g(3);
        this.f48489i = aVar.b();
        byte[] bArr = new byte[32];
        int i12 = 0;
        while (i12 < 32) {
            int b10 = aVar.b();
            if (b10 != 0) {
                bArr[i12] = (byte) b10;
                i12++;
            }
        }
        try {
            this.f48490j = new String(bArr, 0, i12, "Cp1252");
        } catch (UnsupportedEncodingException unused) {
            this.f48490j = new String(bArr, 0, i12);
        }
        this.f48490j = this.f48490j.toLowerCase(Locale.ROOT);
    }

    public boolean f() {
        return this.f48487g;
    }

    public boolean g() {
        return this.f48486f;
    }
}
