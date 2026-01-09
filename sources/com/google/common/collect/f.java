package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ComparatorOrdering.java */
/* loaded from: classes3.dex */
public final class f<T> extends s<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    final Comparator<T> f18328a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Comparator<T> comparator) {
        this.f18328a = (Comparator) com.google.common.base.o.n(comparator);
    }

    @Override // com.google.common.collect.s, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f18328a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f18328a.equals(((f) obj).f18328a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18328a.hashCode();
    }

    public String toString() {
        return this.f18328a.toString();
    }
}
