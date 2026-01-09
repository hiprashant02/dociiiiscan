package com.google.common.hash;
/* loaded from: classes3.dex */
enum Funnels$LongFunnel implements c<Long> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.longFunnel()";
    }

    public void funnel(Long l10, i iVar) {
        iVar.d(l10.longValue());
    }
}
