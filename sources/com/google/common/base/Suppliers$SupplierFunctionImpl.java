package com.google.common.base;
/* loaded from: classes3.dex */
enum Suppliers$SupplierFunctionImpl implements g {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Suppliers.supplierFunction()";
    }

    @Override // com.google.common.base.g
    public Object apply(u<Object> uVar) {
        return uVar.get();
    }
}
