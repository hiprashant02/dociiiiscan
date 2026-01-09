package com.google.firebase.firestore.core;
/* loaded from: classes2.dex */
public class LimboDocumentChange {

    /* renamed from: a  reason: collision with root package name */
    private final Type f18657a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.model.k f18658b;

    /* loaded from: classes2.dex */
    public enum Type {
        ADDED,
        REMOVED
    }

    public LimboDocumentChange(Type type, com.google.firebase.firestore.model.k kVar) {
        this.f18657a = type;
        this.f18658b = kVar;
    }

    public com.google.firebase.firestore.model.k a() {
        return this.f18658b;
    }

    public Type b() {
        return this.f18657a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LimboDocumentChange)) {
            return false;
        }
        LimboDocumentChange limboDocumentChange = (LimboDocumentChange) obj;
        if (!this.f18657a.equals(limboDocumentChange.b()) || !this.f18658b.equals(limboDocumentChange.a())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2077 + this.f18657a.hashCode()) * 31) + this.f18658b.hashCode();
    }
}
