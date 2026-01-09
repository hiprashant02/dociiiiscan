package com.lowagie.text.pdf;
/* compiled from: ShadingColor.java */
/* loaded from: classes4.dex */
public class u3 extends p {
    c3 F;

    public u3(c3 c3Var) {
        super(5, 0.5f, 0.5f, 0.5f);
        this.F = c3Var;
    }

    @Override // sj.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    @Override // sj.a
    public int hashCode() {
        return this.F.hashCode();
    }

    public c3 k() {
        return this.F;
    }
}
