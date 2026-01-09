package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
/* compiled from: InFilter.java */
/* loaded from: classes2.dex */
public class y extends FieldFilter {
    /* JADX INFO: Access modifiers changed from: package-private */
    public y(com.google.firebase.firestore.model.p pVar, Value value) {
        super(pVar, FieldFilter.Operator.IN, value);
        xc.b.d(com.google.firebase.firestore.model.v.t(value), "InFilter expects an ArrayValue", new Object[0]);
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        Value l10 = hVar.l(g());
        if (l10 != null && com.google.firebase.firestore.model.v.p(i().n(), l10)) {
            return true;
        }
        return false;
    }
}
