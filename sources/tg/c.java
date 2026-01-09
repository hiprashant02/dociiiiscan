package tg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sg.d;
import sg.i;
import sg.k;
import sg.l;
import sg.m;
import sg.n;
import zg.e;
/* compiled from: ModelAdapter.java */
/* loaded from: classes2.dex */
public class c<Model, Item extends l> extends sg.a<Item> implements m<Model, Item> {

    /* renamed from: c  reason: collision with root package name */
    private final n<Item> f53068c;

    /* renamed from: d  reason: collision with root package name */
    private k<Model, Item> f53069d;

    /* renamed from: e  reason: collision with root package name */
    private i<Item> f53070e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f53071f;

    /* renamed from: g  reason: collision with root package name */
    private b<Model, Item> f53072g;

    public c(k<Model, Item> kVar) {
        this(new e(), kVar);
    }

    public List<Item> A(List<Model> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Model model : list) {
            Item B = B(model);
            if (B != null) {
                arrayList.add(B);
            }
        }
        return arrayList;
    }

    public Item B(Model model) {
        return this.f53069d.a(model);
    }

    public c<Model, Item> C(int i10, int i11) {
        this.f53068c.b(i10, i11, n().L(i10));
        return this;
    }

    @Override // sg.m
    /* renamed from: D */
    public c<Model, Item> remove(int i10) {
        this.f53068c.c(i10, n().L(i10));
        return this;
    }

    @Override // sg.m
    /* renamed from: E */
    public c<Model, Item> j(int i10, int i11) {
        this.f53068c.k(i10, i11, n().L(i10));
        return this;
    }

    public c<Model, Item> F(int i10, Model model) {
        Item B = B(model);
        if (B == null) {
            return this;
        }
        return I(i10, B);
    }

    @Override // sg.m
    /* renamed from: G */
    public c<Model, Item> b(List<Model> list) {
        return H(list, true);
    }

    protected c<Model, Item> H(List<Model> list, boolean z10) {
        return J(A(list), z10, null);
    }

    public c<Model, Item> I(int i10, Item item) {
        if (this.f53071f) {
            y().a(item);
        }
        this.f53068c.j(i10, item, n().L(i10));
        this.f52452a.f0(item);
        return this;
    }

    public c<Model, Item> J(List<Item> list, boolean z10, sg.e eVar) {
        if (this.f53071f) {
            y().b(list);
        }
        if (z10 && z().a() != null) {
            z().performFiltering(null);
        }
        for (d<Item> dVar : n().B()) {
            dVar.c(list, z10);
        }
        g(list);
        this.f53068c.d(list, n().M(getOrder()), eVar);
        return this;
    }

    @Override // sg.m
    /* renamed from: K */
    public c<Model, Item> c(List<Model> list) {
        return L(list, false);
    }

    public c<Model, Item> L(List<Model> list, boolean z10) {
        boolean z11;
        List<Item> A = A(list);
        if (this.f53071f) {
            y().b(A);
        }
        CharSequence charSequence = null;
        if (z().a() != null) {
            CharSequence a10 = z().a();
            z().performFiltering(null);
            charSequence = a10;
        }
        g(A);
        if (charSequence != null && z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            z().publishResults(charSequence, z().performFiltering(charSequence));
        }
        this.f53068c.f(A, !z11);
        return this;
    }

    public c<Model, Item> M(i<Item> iVar) {
        this.f53070e = iVar;
        return this;
    }

    @Override // sg.c
    public int a(long j10) {
        return this.f53068c.a(j10);
    }

    @Override // sg.c
    public int f() {
        return this.f53068c.size();
    }

    @Override // sg.c
    public List<Item> l() {
        return this.f53068c.i();
    }

    @Override // sg.c
    public Item m(int i10) {
        return this.f53068c.get(i10);
    }

    @Override // sg.c
    /* renamed from: o */
    public sg.a<Item> k(sg.b<Item> bVar) {
        n<Item> nVar = this.f53068c;
        if (nVar instanceof zg.d) {
            ((zg.d) nVar).m(bVar);
        }
        return super.o(bVar);
    }

    @Override // sg.m
    /* renamed from: p */
    public c<Model, Item> h(int i10, List<Model> list) {
        return i(i10, A(list));
    }

    @SafeVarargs
    public final c<Model, Item> q(int i10, Model... modelArr) {
        return h(i10, Arrays.asList(modelArr));
    }

    public c<Model, Item> r(List<Model> list) {
        return u(A(list));
    }

    @Override // sg.m
    @SafeVarargs
    /* renamed from: s */
    public final c<Model, Item> d(Model... modelArr) {
        return r(Arrays.asList(modelArr));
    }

    @Override // sg.m
    /* renamed from: t */
    public c<Model, Item> i(int i10, List<Item> list) {
        if (this.f53071f) {
            y().b(list);
        }
        if (list.size() > 0) {
            this.f53068c.g(i10, list, n().M(getOrder()));
            g(list);
        }
        return this;
    }

    public c<Model, Item> u(List<Item> list) {
        if (this.f53071f) {
            y().b(list);
        }
        sg.b<Item> n10 = n();
        if (n10 != null) {
            this.f53068c.h(list, n10.M(getOrder()));
        } else {
            this.f53068c.h(list, 0);
        }
        g(list);
        return this;
    }

    @Override // sg.m
    /* renamed from: v */
    public c<Model, Item> clear() {
        this.f53068c.e(n().M(getOrder()));
        return this;
    }

    public void w(CharSequence charSequence) {
        this.f53072g.filter(charSequence);
    }

    public int x(Item item) {
        return a(item.getIdentifier());
    }

    public i<Item> y() {
        i<Item> iVar = this.f53070e;
        if (iVar == null) {
            return (i<Item>) i.f52484a;
        }
        return iVar;
    }

    public b<Model, Item> z() {
        return this.f53072g;
    }

    public c(n<Item> nVar, k<Model, Item> kVar) {
        this.f53071f = true;
        this.f53072g = new b<>(this);
        this.f53069d = kVar;
        this.f53068c = nVar;
    }
}
