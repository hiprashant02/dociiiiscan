package com.google.common.hash;
/* loaded from: classes3.dex */
enum Funnels$IntegerFunnel implements c<Integer> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.integerFunnel()";
    }

    public void funnel(Integer num, i iVar) {
        iVar.c(num.intValue());
    }
}
