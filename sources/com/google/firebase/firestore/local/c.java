package com.google.firebase.firestore.local;

import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DocumentReference.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: c */
    static final Comparator<c> f18869c = new a();

    /* renamed from: d */
    static final Comparator<c> f18870d = new b();

    /* renamed from: a */
    private final com.google.firebase.firestore.model.k f18871a;

    /* renamed from: b */
    private final int f18872b;

    public c(com.google.firebase.firestore.model.k kVar, int i10) {
        this.f18871a = kVar;
        this.f18872b = i10;
    }

    public static /* synthetic */ int e(c cVar, c cVar2) {
        int compareTo = cVar.f18871a.compareTo(cVar2.f18871a);
        if (compareTo != 0) {
            return compareTo;
        }
        return xc.w.k(cVar.f18872b, cVar2.f18872b);
    }

    public static /* synthetic */ int f(c cVar, c cVar2) {
        int k10 = xc.w.k(cVar.f18872b, cVar2.f18872b);
        if (k10 != 0) {
            return k10;
        }
        return cVar.f18871a.compareTo(cVar2.f18871a);
    }

    public int c() {
        return this.f18872b;
    }

    public com.google.firebase.firestore.model.k d() {
        return this.f18871a;
    }
}
