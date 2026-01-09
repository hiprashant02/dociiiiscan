package com.google.common.collect;

import java.util.Collection;
/* compiled from: Iterables.java */
/* loaded from: classes3.dex */
public final class m {
    private static <E> Collection<E> a(Iterable<E> iterable) {
        if (iterable instanceof Collection) {
            return (Collection) iterable;
        }
        return n.h(iterable.iterator());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object[] b(Iterable<?> iterable) {
        return a(iterable).toArray();
    }
}
