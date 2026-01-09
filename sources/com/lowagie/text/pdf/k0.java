package com.lowagie.text.pdf;
/* compiled from: PatternColor.java */
/* loaded from: classes4.dex */
public class k0 extends p {
    t2 F;

    public k0(t2 t2Var) {
        super(4, 0.5f, 0.5f, 0.5f);
        this.F = t2Var;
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

    public t2 k() {
        return this.F;
    }
}
