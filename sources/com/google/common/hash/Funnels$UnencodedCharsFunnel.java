package com.google.common.hash;
/* loaded from: classes3.dex */
enum Funnels$UnencodedCharsFunnel implements c<CharSequence> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }

    public void funnel(CharSequence charSequence, i iVar) {
        iVar.b(charSequence);
    }
}
