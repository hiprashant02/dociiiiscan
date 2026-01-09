package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import java.util.Collection;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RemoteDocumentCache.java */
/* loaded from: classes2.dex */
public interface a0 {
    MutableDocument a(com.google.firebase.firestore.model.k kVar);

    Map<com.google.firebase.firestore.model.k, MutableDocument> b(Iterable<com.google.firebase.firestore.model.k> iterable);

    void c(IndexManager indexManager);

    Map<com.google.firebase.firestore.model.k, MutableDocument> d(String str, FieldIndex.a aVar, int i10);

    Map<com.google.firebase.firestore.model.k, MutableDocument> e(com.google.firebase.firestore.model.r rVar, FieldIndex.a aVar);

    void f(MutableDocument mutableDocument, com.google.firebase.firestore.model.t tVar);

    void removeAll(Collection<com.google.firebase.firestore.model.k> collection);
}
