package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
/* compiled from: PdfString.java */
/* loaded from: classes4.dex */
public class i3 extends h2 {

    /* renamed from: d  reason: collision with root package name */
    protected String f29679d;

    /* renamed from: e  reason: collision with root package name */
    protected String f29680e;

    /* renamed from: f  reason: collision with root package name */
    protected String f29681f;

    /* renamed from: g  reason: collision with root package name */
    protected int f29682g;

    /* renamed from: h  reason: collision with root package name */
    protected int f29683h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f29684i;

    public i3() {
        super(3);
        this.f29679d = "";
        this.f29680e = null;
        this.f29681f = "PDF";
        this.f29682g = 0;
        this.f29683h = 0;
        this.f29684i = false;
    }

    @Override // com.lowagie.text.pdf.h2
    public byte[] d() {
        if (this.f29624a == null) {
            String str = this.f29681f;
            if (str != null && str.equals("UnicodeBig") && h1.e(this.f29679d)) {
                this.f29624a = h1.c(this.f29679d, "PDF");
            } else {
                this.f29624a = h1.c(this.f29679d, this.f29681f);
            }
        }
        return this.f29624a;
    }

    @Override // com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        i1 i1Var;
        byte[] d10 = d();
        if (q3Var != null) {
            i1Var = q3Var.R();
        } else {
            i1Var = null;
        }
        if (i1Var != null && !i1Var.q()) {
            d10 = i1Var.k(d10);
        }
        if (this.f29684i) {
            e eVar = new e();
            eVar.c('<');
            int length = d10.length;
            for (byte b10 : d10) {
                eVar.t(b10);
            }
            eVar.c('>');
            outputStream.write(eVar.V());
            return;
        }
        outputStream.write(w0.J(d10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(w2 w2Var) {
        i1 s02 = w2Var.s0();
        if (s02 != null) {
            this.f29680e = this.f29679d;
            s02.u(this.f29682g, this.f29683h);
            byte[] c10 = h1.c(this.f29679d, null);
            this.f29624a = c10;
            byte[] j10 = s02.j(c10);
            this.f29624a = j10;
            this.f29679d = h1.d(j10, null);
        }
    }

    public byte[] s() {
        String str = this.f29680e;
        if (str == null) {
            return d();
        }
        return h1.c(str, null);
    }

    public char[] t() {
        String str = this.f29681f;
        int i10 = 0;
        if (str != null && str.length() != 0) {
            if (this.f29681f.equals("IDENTITY_H2")) {
                byte[] bytes = this.f29679d.getBytes(StandardCharsets.ISO_8859_1);
                char[] cArr = new char[bytes.length / 2];
                while (i10 < bytes.length / 2) {
                    int i11 = i10 * 2;
                    cArr[i10] = (char) (((bytes[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) + (bytes[i11 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    i10++;
                }
                return cArr;
            } else if (this.f29681f.equals("IDENTITY_H1")) {
                byte[] bytes2 = this.f29679d.getBytes(StandardCharsets.ISO_8859_1);
                char[] cArr2 = new char[bytes2.length];
                while (i10 < bytes2.length) {
                    cArr2[i10] = (char) (bytes2[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    i10++;
                }
                return cArr2;
            } else {
                return new char[0];
            }
        }
        byte[] s10 = s();
        char[] cArr3 = new char[s10.length];
        while (i10 < s10.length) {
            cArr3[i10] = (char) (s10[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            i10++;
        }
        return cArr3;
    }

    @Override // com.lowagie.text.pdf.h2
    public String toString() {
        return this.f29679d;
    }

    public boolean u() {
        return this.f29684i;
    }

    public i3 v(boolean z10) {
        this.f29684i = z10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(int i10, int i11) {
        this.f29682g = i10;
        this.f29683h = i11;
    }

    public String x() {
        String str = this.f29681f;
        if (str != null && str.length() != 0) {
            return this.f29679d;
        }
        d();
        byte[] bArr = this.f29624a;
        if (bArr.length >= 2 && bArr[0] == -2 && bArr[1] == -1) {
            return h1.d(bArr, "UnicodeBig");
        }
        return h1.d(bArr, "PDF");
    }

    public i3(String str) {
        super(3);
        this.f29680e = null;
        this.f29681f = "PDF";
        this.f29682g = 0;
        this.f29683h = 0;
        this.f29684i = false;
        this.f29679d = str;
    }

    public i3(String str, String str2) {
        super(3);
        this.f29680e = null;
        this.f29682g = 0;
        this.f29683h = 0;
        this.f29684i = false;
        this.f29679d = str;
        this.f29681f = str2;
    }
}
