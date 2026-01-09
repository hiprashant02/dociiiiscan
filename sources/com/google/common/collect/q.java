package com.google.common.collect;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NaturalOrdering.java */
/* loaded from: classes3.dex */
public final class q extends s<Comparable<?>> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    static final q f18354a = new q();

    private q() {
    }

    @Override // com.google.common.collect.s
    public <S extends Comparable<?>> s<S> e() {
        return x.f18379a;
    }

    @Override // com.google.common.collect.s, java.util.Comparator
    /* renamed from: g */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.o.n(comparable);
        com.google.common.base.o.n(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
