package com.google.firebase.firestore.core;

import java.util.List;
/* compiled from: KeyFieldNotInFilter.java */
/* loaded from: classes2.dex */
public class b0 extends FieldFilter {

    /* renamed from: d  reason: collision with root package name */
    private final List<com.google.firebase.firestore.model.k> f18686d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b0(com.google.firebase.firestore.model.p r2, com.google.firestore.v1.Value r3) {
        /*
            r1 = this;
            com.google.firebase.firestore.core.FieldFilter$Operator r0 = com.google.firebase.firestore.core.FieldFilter.Operator.NOT_IN
            r1.<init>(r2, r0, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f18686d = r2
            java.util.List r3 = com.google.firebase.firestore.core.a0.l(r0, r3)
            r2.addAll(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.core.b0.<init>(com.google.firebase.firestore.model.p, com.google.firestore.v1.Value):void");
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        return !this.f18686d.contains(hVar.getKey());
    }
}
