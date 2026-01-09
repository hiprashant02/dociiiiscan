package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.util.HashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EnumerateTTC.java */
/* loaded from: classes4.dex */
public class o extends z3 {
    protected String[] Y;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(String str) {
        this.f30143z = str;
        this.f30142y = new t3(str);
        m0();
    }

    void m0() {
        t3 t3Var;
        boolean z10;
        boolean z11;
        this.f30141x = new HashMap<>();
        try {
            if (k0(4).equals("ttcf")) {
                short readShort = this.f30142y.readShort();
                this.f30142y.skipBytes(2);
                int readInt = this.f30142y.readInt();
                this.Y = new String[readInt];
                int c10 = this.f30142y.c();
                for (int i10 = 0; i10 < readInt; i10++) {
                    this.f30141x.clear();
                    this.f30142y.t(c10);
                    this.f30142y.skipBytes(i10 * 4);
                    int readInt2 = this.f30142y.readInt();
                    this.D = readInt2;
                    this.f30142y.t(readInt2);
                    int readInt3 = this.f30142y.readInt();
                    if (readInt3 == 65536) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (readInt3 == 1330926671 && (readShort == 1 || readShort == 2)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z10 && !z11) {
                        throw new DocumentException(p003if.a.c("1.is.not.a.valid.ttf.file", this.f30143z));
                    }
                    int readUnsignedShort = this.f30142y.readUnsignedShort();
                    this.f30142y.skipBytes(6);
                    for (int i11 = 0; i11 < readUnsignedShort; i11++) {
                        String k02 = k0(4);
                        this.f30142y.skipBytes(4);
                        this.f30141x.put(k02, new int[]{this.f30142y.readInt(), this.f30142y.readInt()});
                    }
                    this.Y[i10] = S();
                }
                if (t3Var != null) {
                    return;
                }
                return;
            }
            throw new DocumentException(p003if.a.c("1.is.not.a.valid.ttc.file", this.f30143z));
        } finally {
            t3Var = this.f30142y;
            if (t3Var != null) {
                t3Var.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String[] n0() {
        return this.Y;
    }
}
