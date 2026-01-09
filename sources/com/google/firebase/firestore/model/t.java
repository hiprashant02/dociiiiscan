package com.google.firebase.firestore.model;
/* compiled from: SnapshotVersion.java */
/* loaded from: classes2.dex */
public final class t implements Comparable<t> {

    /* renamed from: b  reason: collision with root package name */
    public static final t f19126b = new t(new com.google.firebase.m(0, 0));

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.m f19127a;

    public t(com.google.firebase.m mVar) {
        this.f19127a = mVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(t tVar) {
        return this.f19127a.compareTo(tVar.f19127a);
    }

    public com.google.firebase.m b() {
        return this.f19127a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof t) && compareTo((t) obj) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return "SnapshotVersion(seconds=" + this.f19127a.f() + ", nanos=" + this.f19127a.e() + ")";
    }
}
