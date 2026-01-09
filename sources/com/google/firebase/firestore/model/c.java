package com.google.firebase.firestore.model;

import com.google.firebase.firestore.model.FieldIndex;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_FieldIndex_IndexState.java */
/* loaded from: classes2.dex */
public final class c extends FieldIndex.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f19105a;

    /* renamed from: b  reason: collision with root package name */
    private final FieldIndex.a f19106b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(long j10, FieldIndex.a aVar) {
        this.f19105a = j10;
        if (aVar != null) {
            this.f19106b = aVar;
            return;
        }
        throw new NullPointerException("Null offset");
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.b
    public FieldIndex.a c() {
        return this.f19106b;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex.b
    public long d() {
        return this.f19105a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldIndex.b)) {
            return false;
        }
        FieldIndex.b bVar = (FieldIndex.b) obj;
        if (this.f19105a == bVar.d() && this.f19106b.equals(bVar.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f19105a;
        return ((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f19106b.hashCode();
    }

    public String toString() {
        return "IndexState{sequenceNumber=" + this.f19105a + ", offset=" + this.f19106b + "}";
    }
}
