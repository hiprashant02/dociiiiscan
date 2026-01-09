package com.google.firebase.database.collection;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
/* compiled from: ImmutableSortedMapIterator.java */
/* loaded from: classes2.dex */
public class c<K, V> implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayDeque<h<K, V>> f18563a = new ArrayDeque<>();

    /* renamed from: b  reason: collision with root package name */
    private final boolean f18564b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(LLRBNode<K, V> lLRBNode, K k10, Comparator<K> comparator, boolean z10) {
        int i10;
        this.f18564b = z10;
        while (!lLRBNode.isEmpty()) {
            if (k10 != null) {
                if (z10) {
                    i10 = comparator.compare(k10, lLRBNode.getKey());
                } else {
                    i10 = comparator.compare(lLRBNode.getKey(), k10);
                }
            } else {
                i10 = 1;
            }
            if (i10 < 0) {
                if (z10) {
                    lLRBNode = lLRBNode.a();
                } else {
                    lLRBNode = lLRBNode.e();
                }
            } else if (i10 == 0) {
                this.f18563a.push((h) lLRBNode);
                return;
            } else {
                this.f18563a.push((h) lLRBNode);
                if (z10) {
                    lLRBNode = lLRBNode.e();
                } else {
                    lLRBNode = lLRBNode.a();
                }
            }
        }
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public Map.Entry<K, V> next() {
        try {
            h<K, V> pop = this.f18563a.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(pop.getKey(), pop.getValue());
            if (this.f18564b) {
                for (LLRBNode<K, V> a10 = pop.a(); !a10.isEmpty(); a10 = a10.e()) {
                    this.f18563a.push((h) a10);
                }
            } else {
                for (LLRBNode<K, V> e10 = pop.e(); !e10.isEmpty(); e10 = e10.a()) {
                    this.f18563a.push((h) e10);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f18563a.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
