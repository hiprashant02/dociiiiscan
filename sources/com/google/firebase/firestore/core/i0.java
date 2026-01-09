package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.j;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.l;
/* compiled from: SQLiteComponentProvider.java */
/* loaded from: classes2.dex */
public class i0 extends e0 {
    @Override // com.google.firebase.firestore.core.e0, com.google.firebase.firestore.core.j
    protected tc.i0 c(j.a aVar) {
        return ((b1) n()).f().b().j(aVar.a(), m());
    }

    @Override // com.google.firebase.firestore.core.e0, com.google.firebase.firestore.core.j
    protected com.google.firebase.firestore.local.e d(j.a aVar) {
        return new com.google.firebase.firestore.local.e(n(), aVar.a(), m());
    }

    @Override // com.google.firebase.firestore.core.e0, com.google.firebase.firestore.core.j
    protected com.google.firebase.firestore.local.w f(j.a aVar) {
        return new b1(aVar.b(), aVar.c().c(), aVar.c().a(), new com.google.firebase.firestore.local.g(new com.google.firebase.firestore.remote.t(aVar.c().a())), l.b.a(aVar.g().a()));
    }
}
