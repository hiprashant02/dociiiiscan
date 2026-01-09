package sg;

import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import sg.l;
/* compiled from: FastAdapter.java */
/* loaded from: classes2.dex */
public class b<Item extends l> extends RecyclerView.Adapter<RecyclerView.e0> {

    /* renamed from: e  reason: collision with root package name */
    private q<Item> f52455e;

    /* renamed from: h  reason: collision with root package name */
    private List<xg.c<Item>> f52458h;

    /* renamed from: n  reason: collision with root package name */
    private xg.h<Item> f52464n;

    /* renamed from: o  reason: collision with root package name */
    private xg.h<Item> f52465o;

    /* renamed from: p  reason: collision with root package name */
    private xg.k<Item> f52466p;

    /* renamed from: q  reason: collision with root package name */
    private xg.k<Item> f52467q;

    /* renamed from: r  reason: collision with root package name */
    private xg.l<Item> f52468r;

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<sg.c<Item>> f52454d = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private final SparseArray<sg.c<Item>> f52456f = new SparseArray<>();

    /* renamed from: g  reason: collision with root package name */
    private int f52457g = 0;

    /* renamed from: i  reason: collision with root package name */
    private final Map<Class, sg.d<Item>> f52459i = new androidx.collection.a();

    /* renamed from: j  reason: collision with root package name */
    private yg.a<Item> f52460j = new yg.a<>();

    /* renamed from: k  reason: collision with root package name */
    private boolean f52461k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f52462l = true;

    /* renamed from: m  reason: collision with root package name */
    private boolean f52463m = false;

    /* renamed from: s  reason: collision with root package name */
    private xg.i f52469s = new xg.j();

    /* renamed from: t  reason: collision with root package name */
    private xg.f f52470t = new xg.g();

    /* renamed from: u  reason: collision with root package name */
    private xg.a<Item> f52471u = new a();

    /* renamed from: v  reason: collision with root package name */
    private xg.e<Item> f52472v = new C0702b();

    /* renamed from: w  reason: collision with root package name */
    private xg.m<Item> f52473w = new c();

    /* compiled from: FastAdapter.java */
    /* loaded from: classes2.dex */
    class a extends xg.a<Item> {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
        @Override // xg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void c(android.view.View r6, int r7, sg.b<Item> r8, Item r9) {
            /*
                r5 = this;
                sg.c r0 = r8.y(r7)
                if (r0 == 0) goto L78
                if (r9 == 0) goto L78
                boolean r1 = r9.isEnabled()
                if (r1 == 0) goto L78
                boolean r1 = r9 instanceof sg.f
                if (r1 == 0) goto L24
                r2 = r9
                sg.f r2 = (sg.f) r2
                xg.h r3 = r2.getOnPreItemClickListener()
                if (r3 == 0) goto L24
                xg.h r2 = r2.getOnPreItemClickListener()
                boolean r2 = r2.k(r6, r0, r9, r7)
                goto L25
            L24:
                r2 = 0
            L25:
                if (r2 != 0) goto L35
                xg.h r3 = sg.b.j(r8)
                if (r3 == 0) goto L35
                xg.h r2 = sg.b.j(r8)
                boolean r2 = r2.k(r6, r0, r9, r7)
            L35:
                java.util.Map r3 = sg.b.k(r8)
                java.util.Collection r3 = r3.values()
                java.util.Iterator r3 = r3.iterator()
            L41:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L54
                java.lang.Object r4 = r3.next()
                sg.d r4 = (sg.d) r4
                if (r2 != 0) goto L54
                boolean r2 = r4.b(r6, r7, r8, r9)
                goto L41
            L54:
                if (r2 != 0) goto L69
                if (r1 == 0) goto L69
                r1 = r9
                sg.f r1 = (sg.f) r1
                xg.h r3 = r1.getOnItemClickListener()
                if (r3 == 0) goto L69
                xg.h r1 = r1.getOnItemClickListener()
                boolean r2 = r1.k(r6, r0, r9, r7)
            L69:
                if (r2 != 0) goto L78
                xg.h r1 = sg.b.l(r8)
                if (r1 == 0) goto L78
                xg.h r8 = sg.b.l(r8)
                r8.k(r6, r0, r9, r7)
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.b.a.c(android.view.View, int, sg.b, sg.l):void");
        }
    }

    /* compiled from: FastAdapter.java */
    /* renamed from: sg.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0702b extends xg.e<Item> {
        C0702b() {
        }

        @Override // xg.e
        public boolean c(View view, int i10, b<Item> bVar, Item item) {
            sg.c<Item> y10 = bVar.y(i10);
            boolean z10 = false;
            if (y10 == null || item == null || !item.isEnabled()) {
                return false;
            }
            if (((b) bVar).f52466p != null) {
                z10 = ((b) bVar).f52466p.f(view, y10, item, i10);
            }
            for (sg.d dVar : ((b) bVar).f52459i.values()) {
                if (z10) {
                    break;
                }
                z10 = dVar.l(view, i10, bVar, item);
            }
            if (!z10 && ((b) bVar).f52467q != null) {
                return ((b) bVar).f52467q.f(view, y10, item, i10);
            }
            return z10;
        }
    }

    /* compiled from: FastAdapter.java */
    /* loaded from: classes2.dex */
    class c extends xg.m<Item> {
        c() {
        }

        @Override // xg.m
        public boolean c(View view, MotionEvent motionEvent, int i10, b<Item> bVar, Item item) {
            sg.c<Item> y10;
            boolean z10 = false;
            for (sg.d dVar : ((b) bVar).f52459i.values()) {
                if (z10) {
                    break;
                }
                z10 = dVar.h(view, motionEvent, i10, bVar, item);
            }
            if (((b) bVar).f52468r != null && (y10 = bVar.y(i10)) != null) {
                return ((b) bVar).f52468r.a(view, motionEvent, y10, item, i10);
            }
            return z10;
        }
    }

    /* compiled from: FastAdapter.java */
    /* loaded from: classes2.dex */
    class d implements zg.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f52477a;

        d(long j10) {
            this.f52477a = j10;
        }

        @Override // zg.a
        public boolean a(sg.c cVar, int i10, l lVar, int i11) {
            if (lVar.getIdentifier() == this.f52477a) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: FastAdapter.java */
    /* loaded from: classes2.dex */
    public static class e<Item extends l> {

        /* renamed from: a  reason: collision with root package name */
        public sg.c<Item> f52479a = null;

        /* renamed from: b  reason: collision with root package name */
        public Item f52480b = null;

        /* renamed from: c  reason: collision with root package name */
        public int f52481c = -1;
    }

    public b() {
        setHasStableIds(true);
    }

    public static <Item extends l> Item C(RecyclerView.e0 e0Var) {
        b bVar;
        int F;
        if (e0Var != null) {
            Object tag = e0Var.itemView.getTag(R$id.fastadapter_item_adapter);
            if ((tag instanceof b) && (F = (bVar = (b) tag).F(e0Var)) != -1) {
                return (Item) bVar.G(F);
            }
            return null;
        }
        return null;
    }

    public static <Item extends l> Item D(RecyclerView.e0 e0Var, int i10) {
        if (e0Var != null) {
            Object tag = e0Var.itemView.getTag(R$id.fastadapter_item_adapter);
            if (tag instanceof b) {
                return (Item) ((b) tag).G(i10);
            }
            return null;
        }
        return null;
    }

    public static <Item extends l> Item E(RecyclerView.e0 e0Var) {
        if (e0Var != null) {
            Object tag = e0Var.itemView.getTag(R$id.fastadapter_item);
            if (tag instanceof l) {
                return (Item) tag;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <Item extends l> zg.h<Boolean, Item, Integer> e0(sg.c<Item> cVar, int i10, g gVar, zg.a<Item> aVar, boolean z10) {
        if (!gVar.isExpanded() && gVar.getSubItems() != null) {
            for (int i11 = 0; i11 < gVar.getSubItems().size(); i11++) {
                l lVar = (l) gVar.getSubItems().get(i11);
                if (aVar.a(cVar, i10, lVar, -1) && z10) {
                    return new zg.h<>(Boolean.TRUE, lVar, null);
                }
                if (lVar instanceof g) {
                    zg.h<Boolean, Item, Integer> e02 = e0(cVar, i10, (g) lVar, aVar, z10);
                    if (e02.f56757a.booleanValue()) {
                        return e02;
                    }
                }
            }
        }
        return new zg.h<>(Boolean.FALSE, null, null);
    }

    public static <Item extends l, A extends sg.c> b<Item> k0(Collection<A> collection, Collection<sg.d<Item>> collection2) {
        b<Item> bVar = new b<>();
        if (collection == null) {
            ((b) bVar).f52454d.add(tg.a.N());
        } else {
            ((b) bVar).f52454d.addAll(collection);
        }
        for (int i10 = 0; i10 < ((b) bVar).f52454d.size(); i10++) {
            ((b) bVar).f52454d.get(i10).k(bVar).e(i10);
        }
        bVar.s();
        if (collection2 != null) {
            for (sg.d<Item> dVar : collection2) {
                bVar.r(dVar);
            }
        }
        return bVar;
    }

    public static <Item extends l, A extends sg.c> b<Item> l0(A a10) {
        b<Item> bVar = new b<>();
        bVar.q(0, a10);
        return bVar;
    }

    private static int x(SparseArray<?> sparseArray, int i10) {
        int indexOfKey = sparseArray.indexOfKey(i10);
        if (indexOfKey < 0) {
            return (~indexOfKey) - 1;
        }
        return indexOfKey;
    }

    public <T extends sg.d<Item>> T A(Class<? super T> cls) {
        return this.f52459i.get(cls);
    }

    public b<Item> A0(o<Item> oVar) {
        this.f52460j.J(oVar);
        return this;
    }

    public Collection<sg.d<Item>> B() {
        return this.f52459i.values();
    }

    public int F(RecyclerView.e0 e0Var) {
        return e0Var.getAdapterPosition();
    }

    public Item G(int i10) {
        if (i10 >= 0 && i10 < this.f52457g) {
            int x10 = x(this.f52456f, i10);
            return this.f52456f.valueAt(x10).m(i10 - this.f52456f.keyAt(x10));
        }
        return null;
    }

    public androidx.core.util.d<Item, Integer> H(long j10) {
        zg.h<Boolean, Item, Integer> d02;
        Item item;
        if (j10 == -1 || (item = (d02 = d0(new d(j10), true)).f56758b) == null) {
            return null;
        }
        return new androidx.core.util.d<>(item, d02.f56759c);
    }

    public xg.h<Item> I() {
        return this.f52465o;
    }

    public int J(long j10) {
        Iterator<sg.c<Item>> it2 = this.f52454d.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            sg.c<Item> next = it2.next();
            if (next.getOrder() >= 0) {
                int a10 = next.a(j10);
                if (a10 != -1) {
                    return i10 + a10;
                }
                i10 = next.f();
            }
        }
        return -1;
    }

    public int K(Item item) {
        if (item.getIdentifier() == -1) {
            Log.e("FastAdapter", "You have to define an identifier for your item to retrieve the position via this method");
            return -1;
        }
        return J(item.getIdentifier());
    }

    public int L(int i10) {
        if (this.f52457g == 0) {
            return 0;
        }
        SparseArray<sg.c<Item>> sparseArray = this.f52456f;
        return sparseArray.keyAt(x(sparseArray, i10));
    }

    public int M(int i10) {
        if (this.f52457g == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < Math.min(i10, this.f52454d.size()); i12++) {
            i11 += this.f52454d.get(i12).f();
        }
        return i11;
    }

    public e<Item> N(int i10) {
        if (i10 >= 0 && i10 < getItemCount()) {
            e<Item> eVar = new e<>();
            int x10 = x(this.f52456f, i10);
            if (x10 != -1) {
                eVar.f52480b = this.f52456f.valueAt(x10).m(i10 - this.f52456f.keyAt(x10));
                eVar.f52479a = this.f52456f.valueAt(x10);
                eVar.f52481c = i10;
            }
            return eVar;
        }
        return new e<>();
    }

    @Deprecated
    public yg.a<Item> O() {
        return this.f52460j;
    }

    @Deprecated
    public Set<Item> P() {
        return this.f52460j.v();
    }

    @Deprecated
    public Set<Integer> Q() {
        return this.f52460j.w();
    }

    public Item R(int i10) {
        return S().get(i10);
    }

    public q<Item> S() {
        if (this.f52455e == null) {
            this.f52455e = new zg.f();
        }
        return this.f52455e;
    }

    public void T() {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.g();
        }
        s();
        notifyDataSetChanged();
    }

    public void U(int i10) {
        V(i10, null);
    }

    public void V(int i10, Object obj) {
        Y(i10, 1, obj);
    }

    public void W(int i10, int i11) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.m(i10, i11);
        }
        notifyItemMoved(i10, i11);
    }

    public void X(int i10, int i11) {
        Y(i10, i11, null);
    }

    public void Y(int i10, int i11, Object obj) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.i(i10, i11, obj);
        }
        if (obj == null) {
            notifyItemRangeChanged(i10, i11);
        } else {
            notifyItemRangeChanged(i10, i11, obj);
        }
    }

    public void Z(int i10, int i11) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.a(i10, i11);
        }
        s();
        notifyItemRangeInserted(i10, i11);
    }

    public void a0(int i10, int i11) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.j(i10, i11);
        }
        s();
        notifyItemRangeRemoved(i10, i11);
    }

    public void b0(int i10) {
        a0(i10, 1);
    }

    public zg.h<Boolean, Item, Integer> c0(zg.a<Item> aVar, int i10, boolean z10) {
        while (i10 < getItemCount()) {
            e<Item> N = N(i10);
            Item item = N.f52480b;
            if (aVar.a(N.f52479a, i10, item, i10) && z10) {
                return new zg.h<>(Boolean.TRUE, item, Integer.valueOf(i10));
            }
            if (item instanceof g) {
                zg.h<Boolean, Item, Integer> e02 = e0(N.f52479a, i10, (g) item, aVar, z10);
                if (e02.f56757a.booleanValue() && z10) {
                    return e02;
                }
            }
            i10++;
        }
        return new zg.h<>(Boolean.FALSE, null, null);
    }

    public zg.h<Boolean, Item, Integer> d0(zg.a<Item> aVar, boolean z10) {
        return c0(aVar, 0, z10);
    }

    public void f0(Item item) {
        if (S().a(item) && (item instanceof h)) {
            o0(((h) item).a());
        }
    }

    public Bundle g0(Bundle bundle) {
        return h0(bundle, "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f52457g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return G(i10).getIdentifier();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return G(i10).getType();
    }

    public Bundle h0(Bundle bundle, String str) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.k(bundle, str);
        }
        return bundle;
    }

    @Deprecated
    public void i0(int i10) {
        this.f52460j.A(i10, false, false);
    }

    @Deprecated
    public void j0(int i10, boolean z10) {
        this.f52460j.A(i10, z10, false);
    }

    public b<Item> m0(boolean z10) {
        this.f52460j.E(z10);
        return this;
    }

    public b<Item> n0(xg.c<Item> cVar) {
        if (this.f52458h == null) {
            this.f52458h = new LinkedList();
        }
        this.f52458h.add(cVar);
        return this;
    }

    public b<Item> o0(Collection<? extends xg.c<Item>> collection) {
        if (collection == null) {
            return this;
        }
        if (this.f52458h == null) {
            this.f52458h = new LinkedList();
        }
        this.f52458h.addAll(collection);
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onAttachedToRecyclerView");
        }
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        if (this.f52461k) {
            if (this.f52463m) {
                Log.v("FastAdapter", "onBindViewHolderLegacy: " + i10 + "/" + e0Var.getItemViewType() + " isLegacy: true");
            }
            e0Var.itemView.setTag(R$id.fastadapter_item_adapter, this);
            this.f52470t.a(e0Var, i10, Collections.EMPTY_LIST);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onCreateViewHolder: " + i10);
        }
        RecyclerView.e0 b10 = this.f52469s.b(this, viewGroup, i10);
        b10.itemView.setTag(R$id.fastadapter_item_adapter, this);
        if (this.f52462l) {
            zg.g.a(this.f52471u, b10, b10.itemView);
            zg.g.a(this.f52472v, b10, b10.itemView);
            zg.g.a(this.f52473w, b10, b10.itemView);
        }
        return this.f52469s.a(this, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onDetachedFromRecyclerView");
        }
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.e0 e0Var) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onFailedToRecycleView: " + e0Var.getItemViewType());
        }
        if (!this.f52470t.b(e0Var, e0Var.getAdapterPosition()) && !super.onFailedToRecycleView(e0Var)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.e0 e0Var) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onViewAttachedToWindow: " + e0Var.getItemViewType());
        }
        super.onViewAttachedToWindow(e0Var);
        this.f52470t.e(e0Var, e0Var.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.e0 e0Var) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onViewDetachedFromWindow: " + e0Var.getItemViewType());
        }
        super.onViewDetachedFromWindow(e0Var);
        this.f52470t.d(e0Var, e0Var.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.e0 e0Var) {
        if (this.f52463m) {
            Log.v("FastAdapter", "onViewRecycled: " + e0Var.getItemViewType());
        }
        super.onViewRecycled(e0Var);
        this.f52470t.c(e0Var, e0Var.getAdapterPosition());
    }

    public sg.c<Item> p(int i10) {
        if (this.f52454d.size() <= i10) {
            return null;
        }
        return this.f52454d.get(i10);
    }

    public b<Item> p0(boolean z10) {
        this.f52460j.F(z10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <A extends sg.c<Item>> b<Item> q(int i10, A a10) {
        this.f52454d.add(i10, a10);
        a10.k(this);
        a10.g(a10.l());
        for (int i11 = 0; i11 < this.f52454d.size(); i11++) {
            this.f52454d.get(i11).e(i11);
        }
        s();
        return this;
    }

    public b<Item> q0(xg.h<Item> hVar) {
        this.f52465o = hVar;
        return this;
    }

    public <E extends sg.d<Item>> b<Item> r(E e10) {
        if (!this.f52459i.containsKey(e10.getClass())) {
            this.f52459i.put(e10.getClass(), e10);
            e10.f(this);
            return this;
        }
        throw new IllegalStateException("The given extension was already registered with this FastAdapter instance");
    }

    public b<Item> r0(xg.k<Item> kVar) {
        this.f52467q = kVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s() {
        this.f52456f.clear();
        Iterator<sg.c<Item>> it2 = this.f52454d.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            sg.c<Item> next = it2.next();
            if (next.f() > 0) {
                this.f52456f.append(i10, next);
                i10 += next.f();
            }
        }
        if (i10 == 0 && this.f52454d.size() > 0) {
            this.f52456f.append(0, this.f52454d.get(0));
        }
        this.f52457g = i10;
    }

    public b<Item> s0(xg.h<Item> hVar) {
        this.f52464n = hVar;
        return this;
    }

    public void t() {
        S().clear();
    }

    public b<Item> t0(xg.k<Item> kVar) {
        this.f52466p = kVar;
        return this;
    }

    @Deprecated
    public List<Item> u() {
        return this.f52460j.n();
    }

    public b<Item> u0(xg.l<Item> lVar) {
        this.f52468r = lVar;
        return this;
    }

    @Deprecated
    public void v() {
        this.f52460j.o();
    }

    public b<Item> v0(Bundle bundle) {
        return w0(bundle, "");
    }

    @Deprecated
    public void w(int i10) {
        this.f52460j.p(i10);
    }

    public b<Item> w0(Bundle bundle, String str) {
        for (sg.d<Item> dVar : this.f52459i.values()) {
            dVar.d(bundle, str);
        }
        return this;
    }

    public b<Item> x0(boolean z10) {
        this.f52460j.G(z10);
        return this;
    }

    public sg.c<Item> y(int i10) {
        if (i10 >= 0 && i10 < this.f52457g) {
            if (this.f52463m) {
                Log.v("FastAdapter", "getAdapter");
            }
            SparseArray<sg.c<Item>> sparseArray = this.f52456f;
            return sparseArray.valueAt(x(sparseArray, i10));
        }
        return null;
    }

    public b<Item> y0(boolean z10) {
        this.f52460j.H(z10);
        return this;
    }

    public List<xg.c<Item>> z() {
        return this.f52458h;
    }

    public b<Item> z0(boolean z10) {
        if (z10) {
            r(this.f52460j);
        } else {
            this.f52459i.remove(this.f52460j.getClass());
        }
        this.f52460j.I(z10);
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10, List<Object> list) {
        if (!this.f52461k) {
            if (this.f52463m) {
                Log.v("FastAdapter", "onBindViewHolder: " + i10 + "/" + e0Var.getItemViewType() + " isLegacy: false");
            }
            e0Var.itemView.setTag(R$id.fastadapter_item_adapter, this);
            this.f52470t.a(e0Var, i10, list);
        }
        super.onBindViewHolder(e0Var, i10, list);
    }

    /* compiled from: FastAdapter.java */
    /* loaded from: classes2.dex */
    public static abstract class f<Item extends l> extends RecyclerView.e0 {
        public f(View view) {
            super(view);
        }

        public abstract void bindView(Item item, List<Object> list);

        public boolean failedToRecycle(Item item) {
            return false;
        }

        public abstract void unbindView(Item item);

        public void attachToWindow(Item item) {
        }

        public void detachFromWindow(Item item) {
        }
    }
}
