package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.DocumentViewChange;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
/* compiled from: DocumentViewChangeSet.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final TreeMap<com.google.firebase.firestore.model.k, DocumentViewChange> f18762a = new TreeMap<>();

    public void a(DocumentViewChange documentViewChange) {
        com.google.firebase.firestore.model.k key = documentViewChange.b().getKey();
        DocumentViewChange documentViewChange2 = this.f18762a.get(key);
        if (documentViewChange2 == null) {
            this.f18762a.put(key, documentViewChange);
            return;
        }
        DocumentViewChange.Type c10 = documentViewChange2.c();
        DocumentViewChange.Type c11 = documentViewChange.c();
        DocumentViewChange.Type type = DocumentViewChange.Type.ADDED;
        if (c11 != type && c10 == DocumentViewChange.Type.METADATA) {
            this.f18762a.put(key, documentViewChange);
        } else if (c11 == DocumentViewChange.Type.METADATA && c10 != DocumentViewChange.Type.REMOVED) {
            this.f18762a.put(key, DocumentViewChange.a(c10, documentViewChange.b()));
        } else {
            DocumentViewChange.Type type2 = DocumentViewChange.Type.MODIFIED;
            if (c11 == type2 && c10 == type2) {
                this.f18762a.put(key, DocumentViewChange.a(type2, documentViewChange.b()));
            } else if (c11 == type2 && c10 == type) {
                this.f18762a.put(key, DocumentViewChange.a(type, documentViewChange.b()));
            } else {
                DocumentViewChange.Type type3 = DocumentViewChange.Type.REMOVED;
                if (c11 == type3 && c10 == type) {
                    this.f18762a.remove(key);
                } else if (c11 == type3 && c10 == type2) {
                    this.f18762a.put(key, DocumentViewChange.a(type3, documentViewChange2.b()));
                } else if (c11 == type && c10 == type3) {
                    this.f18762a.put(key, DocumentViewChange.a(type2, documentViewChange.b()));
                } else {
                    throw xc.b.a("Unsupported combination of changes %s after %s", c11, c10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<DocumentViewChange> b() {
        return new ArrayList(this.f18762a.values());
    }
}
