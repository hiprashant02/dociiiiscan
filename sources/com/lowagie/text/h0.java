package com.lowagie.text;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
/* compiled from: Section.java */
/* loaded from: classes4.dex */
public class h0 extends ArrayList<j> implements j, w {

    /* renamed from: b  reason: collision with root package name */
    protected String f28897b;

    /* renamed from: e  reason: collision with root package name */
    protected float f28900e;

    /* renamed from: f  reason: collision with root package name */
    protected float f28901f;

    /* renamed from: g  reason: collision with root package name */
    protected float f28902g;

    /* renamed from: d  reason: collision with root package name */
    protected int f28899d = 0;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f28903h = true;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f28904i = false;

    /* renamed from: j  reason: collision with root package name */
    protected int f28905j = 0;

    /* renamed from: k  reason: collision with root package name */
    protected List<Integer> f28906k = null;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f28907l = true;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f28908m = false;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f28909n = true;

    /* renamed from: a  reason: collision with root package name */
    protected c0 f28896a = new c0();

    /* renamed from: c  reason: collision with root package name */
    protected int f28898c = 1;

    protected h0() {
    }

    public static c0 j(c0 c0Var, List<Integer> list, int i10, int i11) {
        if (c0Var == null) {
            return null;
        }
        int min = Math.min(list.size(), i10);
        if (min < 1) {
            return c0Var;
        }
        StringBuilder sb2 = new StringBuilder(TokenAuthenticationScheme.SCHEME_DELIMITER);
        for (int i12 = 0; i12 < min; i12++) {
            sb2.insert(0, ".");
            sb2.insert(0, list.get(i12).intValue());
        }
        if (i11 == 1) {
            sb2.deleteCharAt(sb2.length() - 2);
        }
        c0 c0Var2 = new c0(c0Var);
        c0Var2.add(0, new f(sb2.toString(), c0Var.l()));
        return c0Var2;
    }

    private void y(int i10, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        this.f28906k = arrayList;
        arrayList.add(Integer.valueOf(i10));
        this.f28906k.addAll(list);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: a */
    public void add(int i10, j jVar) {
        if (!r()) {
            try {
                if (jVar.g()) {
                    super.add(i10, jVar);
                    return;
                }
                throw new ClassCastException(p003if.a.c("you.can.t.add.a.1.to.a.section", jVar.getClass().getName()));
            } catch (ClassCastException e10) {
                throw new ClassCastException(p003if.a.c("insertion.of.illegal.element.1", e10.getMessage()));
            }
        }
        throw new IllegalStateException(p003if.a.a("this.largeelement.has.already.been.added.to.the.document"));
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends j> collection) {
        for (j jVar : collection) {
            add(jVar);
        }
        return true;
    }

    @Override // com.lowagie.text.w
    public boolean b() {
        return this.f28907l;
    }

    @Override // com.lowagie.text.w
    public void c() {
        x(false);
        this.f28896a = null;
        Iterator<j> it2 = iterator();
        while (it2.hasNext()) {
            j next = it2.next();
            if (next instanceof h0) {
                h0 h0Var = (h0) next;
                if (!h0Var.b() && size() == 1) {
                    h0Var.c();
                    return;
                }
                h0Var.v(true);
            }
            it2.remove();
        }
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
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

    public boolean g() {
        return false;
    }

    @Override // com.lowagie.text.j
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
        if (!r()) {
            try {
                if (jVar.type() == 13) {
                    h0 h0Var = (h0) jVar;
                    int i10 = this.f28905j + 1;
                    this.f28905j = i10;
                    h0Var.y(i10, this.f28906k);
                    return super.add(h0Var);
                } else if ((jVar instanceof a0) && ((z) jVar).f30210a.type() == 13) {
                    a0 a0Var = (a0) jVar;
                    int i11 = this.f28905j + 1;
                    this.f28905j = i11;
                    ((h0) a0Var.f30210a).y(i11, this.f28906k);
                    return super.add(a0Var);
                } else if (jVar.g()) {
                    return super.add(jVar);
                } else {
                    throw new ClassCastException(p003if.a.c("you.can.t.add.a.1.to.a.section", jVar.getClass().getName()));
                }
            } catch (ClassCastException e10) {
                throw new ClassCastException(p003if.a.c("insertion.of.illegal.element.1", e10.getMessage()));
            }
        }
        throw new IllegalStateException(p003if.a.a("this.largeelement.has.already.been.added.to.the.document"));
    }

    public c0 k() {
        String str = this.f28897b;
        if (str == null) {
            return q();
        }
        return new c0(str);
    }

    public int l() {
        return this.f28906k.size();
    }

    public float m() {
        return this.f28902g;
    }

    public float o() {
        return this.f28900e;
    }

    public float p() {
        return this.f28901f;
    }

    public c0 q() {
        return j(this.f28896a, this.f28906k, this.f28898c, this.f28899d);
    }

    protected boolean r() {
        return this.f28908m;
    }

    public boolean s() {
        return this.f28903h;
    }

    public boolean t() {
        return this.f28909n;
    }

    public int type() {
        return 13;
    }

    public boolean u() {
        if (this.f28904i && this.f28909n) {
            return true;
        }
        return false;
    }

    protected void v(boolean z10) {
        this.f28908m = z10;
    }

    public void w(int i10) {
        List<Integer> list = this.f28906k;
        list.set(list.size() - 1, Integer.valueOf(i10));
        Iterator<j> it2 = iterator();
        while (it2.hasNext()) {
            j next = it2.next();
            if (next instanceof h0) {
                ((h0) next).w(i10);
            }
        }
    }

    public void x(boolean z10) {
        this.f28909n = z10;
    }
}
