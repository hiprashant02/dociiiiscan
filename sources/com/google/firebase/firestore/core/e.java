package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
/* compiled from: ArrayContainsAnyFilter.java */
/* loaded from: classes2.dex */
public class e extends FieldFilter {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e(com.google.firebase.firestore.model.p pVar, Value value) {
        super(pVar, FieldFilter.Operator.ARRAY_CONTAINS_ANY, value);
        xc.b.d(com.google.firebase.firestore.model.v.t(value), "ArrayContainsAnyFilter expects an ArrayValue", new Object[0]);
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        Value l10 = hVar.l(g());
        if (!com.google.firebase.firestore.model.v.t(l10)) {
            return false;
        }
        for (Value value : l10.n().a()) {
            if (com.google.firebase.firestore.model.v.p(i().n(), value)) {
                return true;
            }
        }
        return false;
    }
}
