package com.google.firebase.firestore.model;

import com.google.firebase.firestore.model.FieldIndex;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_FieldIndex_Segment.java */
/* loaded from: classes2.dex */
public final class d extends FieldIndex.Segment {

    /* renamed from: a  reason: collision with root package name */
    private final p f19107a;

    /* renamed from: b  reason: collision with root package name */
    private final FieldIndex.Segment.Kind f19108b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(p pVar, FieldIndex.Segment.Kind kind) {
        if (pVar != null) {
            this.f19107a = pVar;
            if (kind != null) {
                this.f19108b = kind;
                return;
            }
            throw new NullPointerException("Null kind");
        }
        throw new NullPointerException("Null fieldPath");
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.Segment
    public p c() {
        return this.f19107a;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.Segment
    public FieldIndex.Segment.Kind d() {
        return this.f19108b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldIndex.Segment)) {
            return false;
        }
        FieldIndex.Segment segment = (FieldIndex.Segment) obj;
        if (this.f19107a.equals(segment.c()) && this.f19108b.equals(segment.d())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19107a.hashCode() ^ 1000003) * 1000003) ^ this.f19108b.hashCode();
    }

    public String toString() {
        return "Segment{fieldPath=" + this.f19107a + ", kind=" + this.f19108b + "}";
    }
}
