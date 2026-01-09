package com.google.common.collect;

import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
enum MultimapBuilder$LinkedListSupplier implements com.google.common.base.u<List<?>> {
    INSTANCE;

    public static <V> com.google.common.base.u<List<V>> instance() {
        return INSTANCE;
    }

    @Override // com.google.common.base.u
    public List<?> get() {
        return new LinkedList();
    }
}
