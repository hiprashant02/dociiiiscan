package com.google.firebase.firestore.core;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes2.dex */
public class DocumentViewChange {

    /* renamed from: a  reason: collision with root package name */
    private final Type f18651a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.model.h f18652b;

    /* loaded from: classes2.dex */
    public enum Type {
        REMOVED,
        ADDED,
        MODIFIED,
        METADATA
    }

    private DocumentViewChange(Type type, com.google.firebase.firestore.model.h hVar) {
        this.f18651a = type;
        this.f18652b = hVar;
    }

    public static DocumentViewChange a(Type type, com.google.firebase.firestore.model.h hVar) {
        return new DocumentViewChange(type, hVar);
    }

    public com.google.firebase.firestore.model.h b() {
        return this.f18652b;
    }

    public Type c() {
        return this.f18651a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DocumentViewChange)) {
            return false;
        }
        DocumentViewChange documentViewChange = (DocumentViewChange) obj;
        if (!this.f18651a.equals(documentViewChange.f18651a) || !this.f18652b.equals(documentViewChange.f18652b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((1891 + this.f18651a.hashCode()) * 31) + this.f18652b.getKey().hashCode()) * 31) + this.f18652b.getData().hashCode();
    }

    public String toString() {
        return "DocumentViewChange(" + this.f18652b + SchemaConstants.SEPARATOR_COMMA + this.f18651a + ")";
    }
}
