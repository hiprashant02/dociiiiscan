package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
/* compiled from: CMapAwareDocumentFont.java */
/* loaded from: classes4.dex */
public class j extends n {
    private d1 R;
    private int S;
    private qf.a T;
    private char[] U;

    public j(g0 g0Var) {
        super(g0Var);
        this.R = (d1) w2.v1(g0Var);
        d0();
        if (this.T == null) {
            e0();
        }
        int E = super.E(32);
        this.S = E;
        if (E == 0) {
            this.S = W();
        }
    }

    private int W() {
        int[] iArr;
        int i10 = 0;
        int i11 = 0;
        for (int i12 : this.f29361c) {
            if (i12 != 0) {
                i11 += i12;
                i10++;
            }
        }
        if (i10 == 0) {
            return 0;
        }
        return i11 / i10;
    }

    private String a0(byte[] bArr, int i10, int i11) {
        if (c0()) {
            int i12 = i10 + i11;
            if (i12 <= bArr.length) {
                return this.T.f(bArr, i10, i11);
            }
            throw new ArrayIndexOutOfBoundsException(p003if.a.b("invalid.index.1", i12));
        } else if (i11 == 1) {
            return new String(this.U, bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, 1);
        } else {
            throw new Error("Multi-byte glyphs not implemented yet");
        }
    }

    private void d0() {
        h2 s10 = this.R.s(a2.Cb);
        if (s10 != null) {
            try {
                this.T = new qf.b().f(new ByteArrayInputStream(w2.B1((h0) w2.v1(s10))));
            } catch (IOException e10) {
                throw new Error("Unable to process ToUnicode map - " + e10.getMessage(), e10);
            }
        }
    }

    private void e0() {
        x T = T();
        int[] k10 = T.k();
        this.U = new char[256];
        for (int i10 : k10) {
            int c10 = T.c(i10);
            char[] cArr = this.U;
            if (cArr[c10] == 0) {
                cArr[c10] = (char) i10;
            }
        }
    }

    @Override // com.lowagie.text.pdf.n, com.lowagie.text.pdf.c
    public int E(int i10) {
        if (i10 == 32) {
            return this.S;
        }
        return super.E(i10);
    }

    public String X(char c10) {
        if (c0()) {
            return this.T.e(c10);
        }
        if (c10 <= 255) {
            return new String(this.U, c10 & 255, 1);
        }
        throw new Error("Multi-byte glyphs not implemented yet");
    }

    public String Y(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : str.toCharArray()) {
            String X = X(c10);
            if (X != null) {
                sb2.append(X);
            }
        }
        return sb2.toString();
    }

    public String Z(byte[] bArr, int i10, int i11) {
        int i12;
        StringBuilder sb2 = new StringBuilder();
        int i13 = i10;
        while (true) {
            int i14 = i10 + i11;
            if (i13 < i14) {
                String a02 = a0(bArr, i13, 1);
                if (a02 == null && (i12 = i13 + 1) < i14) {
                    a02 = a0(bArr, i13, 2);
                    i13 = i12;
                }
                if (a02 != null) {
                    sb2.append(a02);
                }
                i13++;
            } else {
                return sb2.toString();
            }
        }
    }

    public boolean b0() {
        qf.a aVar = this.T;
        if (aVar != null && aVar.d()) {
            return true;
        }
        return false;
    }

    public boolean c0() {
        if (this.T != null) {
            return true;
        }
        return false;
    }
}
