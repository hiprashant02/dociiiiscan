package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firestore.v1.Value;
/* compiled from: KeyFieldFilter.java */
/* loaded from: classes2.dex */
public class z extends FieldFilter {

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.firestore.model.k f18817d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(com.google.firebase.firestore.model.p pVar, FieldFilter.Operator operator, Value value) {
        super(pVar, operator, value);
        xc.b.d(com.google.firebase.firestore.model.v.B(value), "KeyFieldFilter expects a ReferenceValue", new Object[0]);
        this.f18817d = com.google.firebase.firestore.model.k.e(i().v());
    }

    @Override // com.google.firebase.firestore.core.FieldFilter, com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        return k(hVar.getKey().compareTo(this.f18817d));
    }
}
