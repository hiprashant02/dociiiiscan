package com.google.firebase.database.collection;

import com.google.firebase.database.collection.LLRBNode;
/* compiled from: LLRBRedValueNode.java */
/* loaded from: classes2.dex */
public class g<K, V> extends h<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(K k10, V v10) {
        super(k10, v10, f.i(), f.i());
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean b() {
        return true;
    }

    @Override // com.google.firebase.database.collection.h
    protected h<K, V> k(K k10, V v10, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2) {
        if (k10 == null) {
            k10 = getKey();
        }
        if (v10 == null) {
            v10 = getValue();
        }
        if (lLRBNode == null) {
            lLRBNode = a();
        }
        if (lLRBNode2 == null) {
            lLRBNode2 = e();
        }
        return new g(k10, v10, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.h
    protected LLRBNode.Color m() {
        return LLRBNode.Color.RED;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        return a().size() + 1 + e().size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(K k10, V v10, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2) {
        super(k10, v10, lLRBNode, lLRBNode2);
    }
}
