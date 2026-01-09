package com.google.firebase.firestore.model;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* compiled from: DocumentKey.java */
/* loaded from: classes2.dex */
public final class k implements Comparable<k> {

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator<k> f19115b;

    /* renamed from: c  reason: collision with root package name */
    private static final com.google.firebase.database.collection.d<k> f19116c;

    /* renamed from: a  reason: collision with root package name */
    private final r f19117a;

    static {
        j jVar = new j();
        f19115b = jVar;
        f19116c = new com.google.firebase.database.collection.d<>(Collections.emptyList(), jVar);
    }

    private k(r rVar) {
        xc.b.d(m(rVar), "Not a document key path: %s", rVar);
        this.f19117a = rVar;
    }

    public static Comparator<k> a() {
        return f19115b;
    }

    public static k c() {
        return g(Collections.emptyList());
    }

    public static com.google.firebase.database.collection.d<k> d() {
        return f19116c;
    }

    public static k e(String str) {
        boolean z10;
        r o10 = r.o(str);
        if (o10.j() > 4 && o10.g(0).equals("projects") && o10.g(2).equals("databases") && o10.g(4).equals("documents")) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Tried to parse an invalid key: %s", o10);
        return f(o10.k(5));
    }

    public static k f(r rVar) {
        return new k(rVar);
    }

    public static k g(List<String> list) {
        return new k(r.n(list));
    }

    public static boolean m(r rVar) {
        if (rVar.j() % 2 == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(k kVar) {
        return this.f19117a.compareTo(kVar.f19117a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            return this.f19117a.equals(((k) obj).f19117a);
        }
        return false;
    }

    public String h() {
        r rVar = this.f19117a;
        return rVar.g(rVar.j() - 2);
    }

    public int hashCode() {
        return this.f19117a.hashCode();
    }

    public r i() {
        return this.f19117a.l();
    }

    public String j() {
        return this.f19117a.f();
    }

    public r k() {
        return this.f19117a;
    }

    public boolean l(String str) {
        if (this.f19117a.j() >= 2) {
            r rVar = this.f19117a;
            if (rVar.f19109a.get(rVar.j() - 2).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.f19117a.toString();
    }
}
