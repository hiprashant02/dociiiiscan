package com.google.firebase.database.collection;

import com.google.firebase.database.collection.LLRBNode;
import java.util.Comparator;
/* compiled from: LLRBValueNode.java */
/* loaded from: classes2.dex */
public abstract class h<K, V> implements LLRBNode<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final K f18569a;

    /* renamed from: b  reason: collision with root package name */
    private final V f18570b;

    /* renamed from: c  reason: collision with root package name */
    private LLRBNode<K, V> f18571c;

    /* renamed from: d  reason: collision with root package name */
    private final LLRBNode<K, V> f18572d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(K k10, V v10, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2) {
        this.f18569a = k10;
        this.f18570b = v10;
        this.f18571c = lLRBNode == null ? f.i() : lLRBNode;
        this.f18572d = lLRBNode2 == null ? f.i() : lLRBNode2;
    }

    private h<K, V> i() {
        LLRBNode<K, V> lLRBNode = this.f18571c;
        LLRBNode<K, V> f10 = lLRBNode.f(null, null, p(lLRBNode), null, null);
        LLRBNode<K, V> lLRBNode2 = this.f18572d;
        return f(null, null, p(this), f10, lLRBNode2.f(null, null, p(lLRBNode2), null, null));
    }

    private h<K, V> l() {
        h<K, V> hVar;
        if (this.f18572d.b() && !this.f18571c.b()) {
            hVar = r();
        } else {
            hVar = this;
        }
        if (hVar.f18571c.b() && ((h) hVar.f18571c).f18571c.b()) {
            hVar = hVar.s();
        }
        if (hVar.f18571c.b() && hVar.f18572d.b()) {
            return hVar.i();
        }
        return hVar;
    }

    private h<K, V> n() {
        h<K, V> i10 = i();
        if (i10.e().a().b()) {
            return i10.k(null, null, null, ((h) i10.e()).s()).r().i();
        }
        return i10;
    }

    private h<K, V> o() {
        h<K, V> i10 = i();
        if (i10.a().a().b()) {
            return i10.s().i();
        }
        return i10;
    }

    private static LLRBNode.Color p(LLRBNode lLRBNode) {
        if (lLRBNode.b()) {
            return LLRBNode.Color.BLACK;
        }
        return LLRBNode.Color.RED;
    }

    private LLRBNode<K, V> q() {
        h<K, V> hVar;
        if (this.f18571c.isEmpty()) {
            return f.i();
        }
        if (!a().b() && !a().a().b()) {
            hVar = n();
        } else {
            hVar = this;
        }
        return hVar.k(null, null, ((h) hVar.f18571c).q(), null).l();
    }

    private h<K, V> r() {
        return (h) this.f18572d.f(null, null, m(), f(null, null, LLRBNode.Color.RED, null, ((h) this.f18572d).f18571c), null);
    }

    private h<K, V> s() {
        return (h) this.f18571c.f(null, null, m(), null, f(null, null, LLRBNode.Color.RED, ((h) this.f18571c).f18572d, null));
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> a() {
        return this.f18571c;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> c(K k10, V v10, Comparator<K> comparator) {
        h<K, V> k11;
        int compare = comparator.compare(k10, this.f18569a);
        if (compare < 0) {
            k11 = k(null, null, this.f18571c.c(k10, v10, comparator), null);
        } else if (compare == 0) {
            k11 = k(k10, v10, null, null);
        } else {
            k11 = k(null, null, null, this.f18572d.c(k10, v10, comparator));
        }
        return k11.l();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> d(K k10, Comparator<K> comparator) {
        h<K, V> hVar;
        h<K, V> k11;
        h<K, V> hVar2;
        if (comparator.compare(k10, this.f18569a) < 0) {
            if (!this.f18571c.isEmpty() && !this.f18571c.b() && !((h) this.f18571c).f18571c.b()) {
                hVar2 = n();
            } else {
                hVar2 = this;
            }
            k11 = hVar2.k(null, null, hVar2.f18571c.d(k10, comparator), null);
        } else {
            if (this.f18571c.b()) {
                hVar = s();
            } else {
                hVar = this;
            }
            if (!hVar.f18572d.isEmpty() && !hVar.f18572d.b() && !((h) hVar.f18572d).f18571c.b()) {
                hVar = hVar.o();
            }
            if (comparator.compare(k10, hVar.f18569a) == 0) {
                if (hVar.f18572d.isEmpty()) {
                    return f.i();
                }
                LLRBNode<K, V> g10 = hVar.f18572d.g();
                hVar = hVar.k(g10.getKey(), g10.getValue(), null, ((h) hVar.f18572d).q());
            }
            k11 = hVar.k(null, null, null, hVar.f18572d.d(k10, comparator));
        }
        return k11.l();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> e() {
        return this.f18572d;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> g() {
        if (this.f18571c.isEmpty()) {
            return this;
        }
        return this.f18571c.g();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public K getKey() {
        return this.f18569a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public V getValue() {
        return this.f18570b;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode<K, V> h() {
        if (this.f18572d.isEmpty()) {
            return this;
        }
        return this.f18572d.h();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* renamed from: j */
    public h<K, V> f(K k10, V v10, LLRBNode.Color color, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2) {
        if (k10 == null) {
            k10 = this.f18569a;
        }
        if (v10 == null) {
            v10 = this.f18570b;
        }
        if (lLRBNode == null) {
            lLRBNode = this.f18571c;
        }
        if (lLRBNode2 == null) {
            lLRBNode2 = this.f18572d;
        }
        if (color == LLRBNode.Color.RED) {
            return new g(k10, v10, lLRBNode, lLRBNode2);
        }
        return new e(k10, v10, lLRBNode, lLRBNode2);
    }

    protected abstract h<K, V> k(K k10, V v10, LLRBNode<K, V> lLRBNode, LLRBNode<K, V> lLRBNode2);

    protected abstract LLRBNode.Color m();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(LLRBNode<K, V> lLRBNode) {
        this.f18571c = lLRBNode;
    }
}
