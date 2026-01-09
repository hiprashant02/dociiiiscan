package com.google.common.base;
/* loaded from: classes3.dex */
enum Functions$ToStringFunction implements g<Object, String> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }

    @Override // com.google.common.base.g
    public String apply(Object obj) {
        o.n(obj);
        return obj.toString();
    }
}
