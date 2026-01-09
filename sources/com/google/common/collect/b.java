package com.google.common.collect;

import com.ironsource.b9;
import java.util.Map;
/* compiled from: AbstractMapEntry.java */
/* loaded from: classes3.dex */
abstract class b<K, V> implements Map.Entry<K, V> {
    @Override // java.util.Map.Entry
    public abstract K getKey();

    @Override // java.util.Map.Entry
    public abstract V getValue();

    public String toString() {
        return getKey() + b9.i.f23662b + getValue();
    }
}
