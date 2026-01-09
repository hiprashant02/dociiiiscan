package com.google.firebase.database.collection;

import com.google.firebase.database.collection.LLRBNode;
/* compiled from: LLRBBlackValueNode.java */
/* loaded from: classes2.dex */
public class e<K, V> extends h<K, V> {

    /* renamed from: e  reason: collision with root package name */
    private int f18567e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(K k10, V v10, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2) {
        super(k10, v10, lLRBNode, lLRBNode2);
        this.f18567e = -1;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean b() {
        return false;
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
        return new e(k10, v10, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.h
    protected LLRBNode.Color m() {
        return LLRBNode.Color.BLACK;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        if (this.f18567e == -1) {
            this.f18567e = a().size() + 1 + e().size();
        }
        return this.f18567e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.database.collection.h
    public void t(LLRBNode<K, V> lLRBNode) {
        if (this.f18567e == -1) {
            super.t(lLRBNode);
            return;
        }
        throw new IllegalStateException("Can't set left after using size");
    }
}
