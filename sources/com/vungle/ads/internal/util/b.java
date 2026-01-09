package com.vungle.ads.internal.util;

import java.util.HashSet;
/* compiled from: CollectionsConcurrencyUtil.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final b INSTANCE = new b();

    private b() {
    }

    public static final synchronized void addToSet(HashSet<String> hashset, String set) {
        synchronized (b.class) {
            kotlin.jvm.internal.r.g(hashset, "hashset");
            kotlin.jvm.internal.r.g(set, "set");
            hashset.add(set);
        }
    }

    public static final synchronized HashSet<String> getNewHashSet(HashSet<String> hashSet) {
        HashSet<String> hashSet2;
        synchronized (b.class) {
            hashSet2 = new HashSet<>(hashSet);
        }
        return hashSet2;
    }
}
