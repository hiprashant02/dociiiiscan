package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
/* compiled from: ArrayContainsFilter.java */
/* loaded from: classes2.dex */
public class f extends FieldFilter {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(com.google.firebase.firestore.model.p pVar, Value value) {
        super(pVar, FieldFilter.Operator.ARRAY_CONTAINS, value);
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        Value l10 = hVar.l(g());
        if (com.google.firebase.firestore.model.v.t(l10) && com.google.firebase.firestore.model.v.p(l10.n(), i())) {
            return true;
        }
        return false;
    }
}
