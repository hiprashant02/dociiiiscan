package com.google.firebase.firestore;
/* compiled from: SnapshotMetadata.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f19086a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f19087b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(boolean z10, boolean z11) {
        this.f19086a = z10;
        this.f19087b = z11;
    }

    public boolean a() {
        return this.f19087b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f19086a == mVar.f19086a && this.f19087b == mVar.f19087b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19086a ? 1 : 0) * 31) + (this.f19087b ? 1 : 0);
    }

    public String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f19086a + ", isFromCache=" + this.f19087b + '}';
    }
}
