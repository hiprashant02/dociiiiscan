package com.google.common.base;
/* loaded from: classes3.dex */
enum Functions$IdentityFunction implements g<Object, Object> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }

    @Override // com.google.common.base.g
    public Object apply(Object obj) {
        return obj;
    }
}
