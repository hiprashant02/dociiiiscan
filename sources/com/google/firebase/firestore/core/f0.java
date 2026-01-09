package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
/* compiled from: NotInFilter.java */
/* loaded from: classes2.dex */
public class f0 extends FieldFilter {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(com.google.firebase.firestore.model.p pVar, Value value) {
        super(pVar, FieldFilter.Operator.NOT_IN, value);
        xc.b.d(com.google.firebase.firestore.model.v.t(value), "NotInFilter expects an ArrayValue", new Object[0]);
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        Value l10;
        if (com.google.firebase.firestore.model.v.p(i().n(), com.google.firebase.firestore.model.v.f19133b) || (l10 = hVar.l(g())) == null || com.google.firebase.firestore.model.v.p(i().n(), l10)) {
            return false;
        }
        return true;
    }
}
