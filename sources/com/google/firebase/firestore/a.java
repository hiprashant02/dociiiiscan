package com.google.firebase.firestore;

import xc.w;
/* compiled from: Blob.java */
/* loaded from: classes2.dex */
public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.protobuf.k f18646a;

    private a(com.google.protobuf.k kVar) {
        this.f18646a = kVar;
    }

    public static a b(com.google.protobuf.k kVar) {
        xc.n.c(kVar, "Provided ByteString must not be null.");
        return new a(kVar);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(a aVar) {
        return w.i(this.f18646a, aVar.f18646a);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof a) && this.f18646a.equals(((a) obj).f18646a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f18646a.hashCode();
    }

    public String toString() {
        return "Blob { bytes=" + w.y(this.f18646a) + " }";
    }
}
