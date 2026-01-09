package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CompoundOrdering.java */
/* loaded from: classes3.dex */
public final class g<T> extends s<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    final Comparator<? super T>[] f18329a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f18329a = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.s, java.util.Comparator
    public int compare(T t10, T t11) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f18329a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i10].compare(t10, t11);
            if (compare != 0) {
                return compare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return Arrays.equals(this.f18329a, ((g) obj).f18329a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f18329a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f18329a) + ")";
    }
}
