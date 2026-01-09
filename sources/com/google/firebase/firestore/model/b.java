package com.google.firebase.firestore.model;

import com.google.firebase.firestore.model.FieldIndex;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_FieldIndex_IndexOffset.java */
/* loaded from: classes2.dex */
public final class b extends FieldIndex.a {

    /* renamed from: c  reason: collision with root package name */
    private final t f19102c;

    /* renamed from: d  reason: collision with root package name */
    private final k f19103d;

    /* renamed from: e  reason: collision with root package name */
    private final int f19104e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(t tVar, k kVar, int i10) {
        if (tVar != null) {
            this.f19102c = tVar;
            if (kVar != null) {
                this.f19103d = kVar;
                this.f19104e = i10;
                return;
            }
            throw new NullPointerException("Null documentKey");
        }
        throw new NullPointerException("Null readTime");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldIndex.a)) {
            return false;
        }
        FieldIndex.a aVar = (FieldIndex.a) obj;
        if (this.f19102c.equals(aVar.h()) && this.f19103d.equals(aVar.f()) && this.f19104e == aVar.g()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.a
    public k f() {
        return this.f19103d;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.a
    public int g() {
        return this.f19104e;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.a
    public t h() {
        return this.f19102c;
    }

    public int hashCode() {
        return ((((this.f19102c.hashCode() ^ 1000003) * 1000003) ^ this.f19103d.hashCode()) * 1000003) ^ this.f19104e;
    }

    public String toString() {
        return "IndexOffset{readTime=" + this.f19102c + ", documentKey=" + this.f19103d + ", largestBatchId=" + this.f19104e + "}";
    }
}
