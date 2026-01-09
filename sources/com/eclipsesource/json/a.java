package com.eclipsesource.json;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: JsonArray.java */
/* loaded from: classes2.dex */
public class a extends g implements Iterable<g> {

    /* renamed from: d  reason: collision with root package name */
    private final List<g> f15874d = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonArray.java */
    /* renamed from: com.eclipsesource.json.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0311a implements Iterator<g> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f15875a;

        C0311a(Iterator it2) {
            this.f15875a = it2;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public g next() {
            return (g) this.f15875a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15875a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.eclipsesource.json.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15874d.equals(((a) obj).f15874d);
    }

    @Override // com.eclipsesource.json.g
    public int hashCode() {
        return this.f15874d.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<g> iterator() {
        return new C0311a(this.f15874d.iterator());
    }

    @Override // com.eclipsesource.json.g
    public boolean j() {
        return true;
    }

    public int size() {
        return this.f15874d.size();
    }

    @Override // com.eclipsesource.json.g
    protected void v(h hVar) {
        hVar.c(this);
    }

    public a x(g gVar) {
        if (gVar != null) {
            this.f15874d.add(gVar);
            return this;
        }
        throw new NullPointerException("value is null");
    }

    public a y(String str) {
        this.f15874d.add(g.t(str));
        return this;
    }

    @Override // com.eclipsesource.json.g
    public a a() {
        return this;
    }
}
