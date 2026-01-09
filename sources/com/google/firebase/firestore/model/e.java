package com.google.firebase.firestore.model;

import com.google.firebase.firestore.model.e;
import java.util.ArrayList;
import java.util.List;
import xc.w;
/* compiled from: BasePath.java */
/* loaded from: classes2.dex */
public abstract class e<B extends e<B>> implements Comparable<B> {

    /* renamed from: a  reason: collision with root package name */
    final List<String> f19109a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(List<String> list) {
        this.f19109a = list;
    }

    public B a(B b10) {
        ArrayList arrayList = new ArrayList(this.f19109a);
        arrayList.addAll(b10.f19109a);
        return e(arrayList);
    }

    public B b(String str) {
        ArrayList arrayList = new ArrayList(this.f19109a);
        arrayList.add(str);
        return e(arrayList);
    }

    public abstract String c();

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(B b10) {
        int j10 = j();
        int j11 = b10.j();
        for (int i10 = 0; i10 < j10 && i10 < j11; i10++) {
            int compareTo = g(i10).compareTo(b10.g(i10));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return w.k(j10, j11);
    }

    abstract B e(List<String> list);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e) && compareTo((e) obj) == 0) {
            return true;
        }
        return false;
    }

    public String f() {
        return this.f19109a.get(j() - 1);
    }

    public String g(int i10) {
        return this.f19109a.get(i10);
    }

    public boolean h() {
        if (j() == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((getClass().hashCode() + 37) * 37) + this.f19109a.hashCode();
    }

    public boolean i(B b10) {
        if (j() > b10.j()) {
            return false;
        }
        for (int i10 = 0; i10 < j(); i10++) {
            if (!g(i10).equals(b10.g(i10))) {
                return false;
            }
        }
        return true;
    }

    public int j() {
        return this.f19109a.size();
    }

    public B k(int i10) {
        boolean z10;
        int j10 = j();
        if (j10 >= i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Can't call popFirst with count > length() (%d > %d)", Integer.valueOf(i10), Integer.valueOf(j10));
        return e(this.f19109a.subList(i10, j10));
    }

    public B l() {
        return e(this.f19109a.subList(0, j() - 1));
    }

    public String toString() {
        return c();
    }
}
