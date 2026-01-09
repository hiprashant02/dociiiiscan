package com.google.common.collect;

import java.io.Serializable;
/* compiled from: ReverseNaturalOrdering.java */
/* loaded from: classes3.dex */
final class x extends s<Comparable<?>> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    static final x f18379a = new x();

    private x() {
    }

    @Override // com.google.common.collect.s
    public <S extends Comparable<?>> s<S> e() {
        return s.c();
    }

    @Override // com.google.common.collect.s, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.o.n(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
