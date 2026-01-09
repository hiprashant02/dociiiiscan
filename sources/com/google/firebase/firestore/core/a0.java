package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.List;
/* compiled from: KeyFieldInFilter.java */
/* loaded from: classes2.dex */
public class a0 extends FieldFilter {

    /* renamed from: d  reason: collision with root package name */
    private final List<com.google.firebase.firestore.model.k> f18683d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a0(com.google.firebase.firestore.model.p r2, com.google.firestore.v1.Value r3) {
        /*
            r1 = this;
            com.google.firebase.firestore.core.FieldFilter$Operator r0 = com.google.firebase.firestore.core.FieldFilter.Operator.IN
            r1.<init>(r2, r0, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f18683d = r2
            java.util.List r3 = l(r0, r3)
            r2.addAll(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.core.a0.<init>(com.google.firebase.firestore.model.p, com.google.firestore.v1.Value):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<com.google.firebase.firestore.model.k> l(FieldFilter.Operator operator, Value value) {
        boolean z10;
        if (operator != FieldFilter.Operator.IN && operator != FieldFilter.Operator.NOT_IN) {
            z10 = false;
        } else {
            z10 = true;
        }
        xc.b.d(z10, "extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", new Object[0]);
        xc.b.d(com.google.firebase.firestore.model.v.t(value), "KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (Value value2 : value.n().a()) {
            xc.b.d(com.google.firebase.firestore.model.v.B(value2), "Comparing on key with " + operator.toString() + ", but an array value was not a ReferenceValue", new Object[0]);
            arrayList.add(com.google.firebase.firestore.model.k.e(value2.v()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        return this.f18683d.contains(hVar.getKey());
    }
}
