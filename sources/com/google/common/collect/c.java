package com.google.common.collect;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ByFunctionOrdering.java */
/* loaded from: classes3.dex */
public final class c<F, T> extends s<F> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    final com.google.common.base.g<F, ? extends T> f18326a;

    /* renamed from: b  reason: collision with root package name */
    final s<T> f18327b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(com.google.common.base.g<F, ? extends T> gVar, s<T> sVar) {
        this.f18326a = (com.google.common.base.g) com.google.common.base.o.n(gVar);
        this.f18327b = (s) com.google.common.base.o.n(sVar);
    }

    @Override // com.google.common.collect.s, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f18327b.compare(this.f18326a.apply(f10), this.f18326a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f18326a.equals(cVar.f18326a) && this.f18327b.equals(cVar.f18327b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.k.b(this.f18326a, this.f18327b);
    }

    public String toString() {
        return this.f18327b + ".onResultOf(" + this.f18326a + ")";
    }
}
