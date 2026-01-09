package com.lowagie.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
/* compiled from: Phrase.java */
/* loaded from: classes4.dex */
public class d0 extends ArrayList<j> implements j {

    /* renamed from: a  reason: collision with root package name */
    protected float f28858a;

    /* renamed from: b  reason: collision with root package name */
    protected l f28859b;

    /* renamed from: c  reason: collision with root package name */
    protected com.lowagie.text.pdf.w f28860c;

    public d0() {
        this(16.0f);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: a */
    public void add(int i10, j jVar) {
        if (jVar == null) {
            return;
        }
        try {
            if (jVar.type() == 10) {
                f fVar = (f) jVar;
                if (!this.f28859b.m()) {
                    fVar.q(this.f28859b.a(fVar.j()));
                }
                if (this.f28860c != null && fVar.k() == null && !fVar.m()) {
                    fVar.r(this.f28860c);
                }
                super.add(i10, fVar);
                return;
            }
            if (jVar.type() != 11 && jVar.type() != 17 && jVar.type() != 29 && jVar.type() != 22 && jVar.type() != 55 && jVar.type() != 50) {
                throw new ClassCastException(String.valueOf(jVar.type()));
            }
            super.add(i10, jVar);
        } catch (ClassCastException e10) {
            throw new ClassCastException(p003if.a.c("insertion.of.illegal.element.1", e10.getMessage()));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends j> collection) {
        for (j jVar : collection) {
            add(jVar);
        }
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    public boolean e(k kVar) {
        try {
            Iterator<j> it2 = iterator();
            while (it2.hasNext()) {
                kVar.f(it2.next());
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    public ArrayList<j> h() {
        ArrayList<j> arrayList = new ArrayList<>();
        Iterator<j> it2 = iterator();
        while (it2.hasNext()) {
            arrayList.addAll(it2.next().h());
        }
        return arrayList;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: i */
    public boolean add(j jVar) {
        boolean add;
        if (jVar == null) {
            return false;
        }
        try {
            int type = jVar.type();
            if (type != 14 && type != 17 && type != 29 && type != 50 && type != 22 && type != 23 && type != 55 && type != 56) {
                switch (type) {
                    case 10:
                        return j((f) jVar);
                    case 11:
                    case 12:
                        Iterator<j> it2 = ((d0) jVar).iterator();
                        boolean z10 = true;
                        while (it2.hasNext()) {
                            j next = it2.next();
                            if (next instanceof f) {
                                add = j((f) next);
                            } else {
                                add = add(next);
                            }
                            z10 &= add;
                        }
                        return z10;
                    default:
                        throw new ClassCastException(String.valueOf(jVar.type()));
                }
            }
            return super.add(jVar);
        } catch (ClassCastException e10) {
            throw new ClassCastException(p003if.a.c("insertion.of.illegal.element.1", e10.getMessage()));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        int size = size();
        if (size == 0) {
            return true;
        }
        if (size != 1) {
            return false;
        }
        j jVar = get(0);
        if (jVar.type() == 10 && ((f) jVar).m()) {
            return true;
        }
        return false;
    }

    protected boolean j(f fVar) {
        l j10 = fVar.j();
        String i10 = fVar.i();
        l lVar = this.f28859b;
        if (lVar != null && !lVar.m()) {
            j10 = this.f28859b.a(fVar.j());
        }
        if (size() > 0 && !fVar.l()) {
            try {
                f fVar2 = (f) get(size() - 1);
                if (!fVar2.l() && ((j10 == null || j10.compareTo(fVar2.j()) == 0) && !"".equals(fVar2.i().trim()) && !"".equals(i10.trim()))) {
                    fVar2.a(i10);
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        f fVar3 = new f(i10, j10);
        fVar3.p(fVar.f());
        if (this.f28860c != null && fVar3.k() == null && !fVar3.m()) {
            fVar3.r(this.f28860c);
        }
        return super.add(fVar3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(Object obj) {
        super.add((j) obj);
    }

    public l l() {
        return this.f28859b;
    }

    public com.lowagie.text.pdf.w m() {
        return this.f28860c;
    }

    public float o() {
        l lVar;
        if (Float.isNaN(this.f28858a) && (lVar = this.f28859b) != null) {
            return lVar.d(1.5f);
        }
        return this.f28858a;
    }

    public boolean p() {
        return !Float.isNaN(this.f28858a);
    }

    public void q(com.lowagie.text.pdf.w wVar) {
        this.f28860c = wVar;
    }

    public int type() {
        return 11;
    }

    public d0(d0 d0Var) {
        this.f28858a = Float.NaN;
        this.f28860c = null;
        addAll(d0Var);
        this.f28858a = d0Var.o();
        this.f28859b = d0Var.l();
        q(d0Var.m());
    }

    public d0(float f10) {
        this.f28860c = null;
        this.f28858a = f10;
        this.f28859b = new l();
    }

    public d0(f fVar) {
        this.f28858a = Float.NaN;
        this.f28860c = null;
        super.add(fVar);
        this.f28859b = fVar.j();
        q(fVar.k());
    }

    public d0(String str) {
        this(Float.NaN, str, new l());
    }

    public d0(String str, l lVar) {
        this(Float.NaN, str, lVar);
    }

    public d0(float f10, String str, l lVar) {
        this.f28860c = null;
        this.f28858a = f10;
        this.f28859b = lVar;
        if (str == null || str.length() == 0) {
            return;
        }
        super.add(new f(str, lVar));
    }
}
