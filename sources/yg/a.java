package yg;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.b;
import sg.g;
import sg.l;
import sg.m;
import sg.o;
import sg.p;
/* compiled from: SelectExtension.java */
/* loaded from: classes2.dex */
public class a<Item extends l> implements sg.d<Item> {

    /* renamed from: a  reason: collision with root package name */
    private sg.b<Item> f55204a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f55205b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55206c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f55207d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f55208e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f55209f = false;

    /* renamed from: g  reason: collision with root package name */
    private o<Item> f55210g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* renamed from: yg.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0756a implements zg.a<Item> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Set f55211a;

        C0756a(Set set) {
            this.f55211a = set;
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            if (item.isSelected()) {
                this.f55211a.add(item);
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* loaded from: classes2.dex */
    public class b implements zg.a<Item> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f55213a;

        b(boolean z10) {
            this.f55213a = z10;
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            a.this.B(cVar, item, -1, false, this.f55213a);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* loaded from: classes2.dex */
    public class c implements zg.a<Item> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f55215a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f55216b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f55217c;

        c(long j10, boolean z10, boolean z11) {
            this.f55215a = j10;
            this.f55216b = z10;
            this.f55217c = z11;
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            if (item.getIdentifier() == this.f55215a) {
                a.this.B(cVar, item, i11, this.f55216b, this.f55217c);
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* loaded from: classes2.dex */
    public class d implements zg.a<Item> {
        d() {
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            a.this.s(item);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* loaded from: classes2.dex */
    public class e implements zg.a<Item> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Set f55220a;

        e(Set set) {
            this.f55220a = set;
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            if (this.f55220a.contains(item)) {
                a.this.t(item, i11, null);
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectExtension.java */
    /* loaded from: classes2.dex */
    public class f implements zg.a<Item> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f55222a;

        f(List list) {
            this.f55222a = list;
        }

        @Override // zg.a
        public boolean a(sg.c<Item> cVar, int i10, Item item, int i11) {
            g gVar;
            if (item.isSelected()) {
                if ((item instanceof p) && (gVar = (g) ((p) item).getParent()) != null) {
                    gVar.getSubItems().remove(item);
                }
                if (i11 != -1) {
                    this.f55222a.add(Integer.valueOf(i11));
                    return false;
                }
                return false;
            }
            return false;
        }
    }

    private void x(View view, Item item, int i10) {
        if (!item.isSelectable()) {
            return;
        }
        if (item.isSelected() && !this.f55208e) {
            return;
        }
        boolean isSelected = item.isSelected();
        if (!this.f55205b && view != null) {
            if (!this.f55206c) {
                Set<Item> v10 = v();
                v10.remove(item);
                u(v10);
            }
            item.withSetSelected(!isSelected);
            view.setSelected(!isSelected);
            o<Item> oVar = this.f55210g;
            if (oVar != null) {
                oVar.a(item, !isSelected);
                return;
            }
            return;
        }
        if (!this.f55206c) {
            o();
        }
        if (isSelected) {
            p(i10);
        } else {
            y(i10);
        }
    }

    public void A(int i10, boolean z10, boolean z11) {
        Item item;
        b.e<Item> N = this.f55204a.N(i10);
        if (N != null && (item = N.f52480b) != null) {
            B(N.f52479a, item, i10, z10, z11);
        }
    }

    public void B(sg.c<Item> cVar, Item item, int i10, boolean z10, boolean z11) {
        if (z11 && !item.isSelectable()) {
            return;
        }
        item.withSetSelected(true);
        this.f55204a.notifyItemChanged(i10);
        o<Item> oVar = this.f55210g;
        if (oVar != null) {
            oVar.a(item, true);
        }
        if (this.f55204a.I() != null && z10) {
            this.f55204a.I().k(null, cVar, item, i10);
        }
    }

    public void C(boolean z10) {
        this.f55204a.d0(new b(z10), false);
        this.f55204a.notifyDataSetChanged();
    }

    public void D(long j10, boolean z10, boolean z11) {
        this.f55204a.d0(new c(j10, z10, z11), true);
    }

    public a<Item> E(boolean z10) {
        this.f55208e = z10;
        return this;
    }

    public a<Item> F(boolean z10) {
        this.f55206c = z10;
        return this;
    }

    public a<Item> G(boolean z10) {
        this.f55207d = z10;
        return this;
    }

    public a<Item> H(boolean z10) {
        this.f55205b = z10;
        return this;
    }

    public a<Item> I(boolean z10) {
        this.f55209f = z10;
        return this;
    }

    public a<Item> J(o<Item> oVar) {
        this.f55210g = oVar;
        return this;
    }

    @Override // sg.d
    public boolean b(View view, int i10, sg.b<Item> bVar, Item item) {
        if (!this.f55207d && this.f55209f) {
            x(view, item, i10);
            return false;
        }
        return false;
    }

    @Override // sg.d
    public void d(Bundle bundle, String str) {
        if (bundle == null) {
            return;
        }
        long[] longArray = bundle.getLongArray("bundle_selections" + str);
        if (longArray != null) {
            for (long j10 : longArray) {
                D(j10, false, true);
            }
        }
    }

    @Override // sg.d
    public sg.d<Item> f(sg.b<Item> bVar) {
        this.f55204a = bVar;
        return null;
    }

    @Override // sg.d
    public boolean h(View view, MotionEvent motionEvent, int i10, sg.b<Item> bVar, Item item) {
        return false;
    }

    @Override // sg.d
    public void k(Bundle bundle, String str) {
        if (bundle == null) {
            return;
        }
        Set<Item> P = this.f55204a.P();
        long[] jArr = new long[P.size()];
        int i10 = 0;
        for (Item item : P) {
            jArr[i10] = item.getIdentifier();
            i10++;
        }
        bundle.putLongArray("bundle_selections" + str, jArr);
    }

    @Override // sg.d
    public boolean l(View view, int i10, sg.b<Item> bVar, Item item) {
        if (this.f55207d && this.f55209f) {
            x(view, item, i10);
            return false;
        }
        return false;
    }

    public List<Item> n() {
        sg.c<Item> cVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f55204a.d0(new f(arrayList2), false);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            b.e<Item> N = this.f55204a.N(((Integer) arrayList2.get(size)).intValue());
            Item item = N.f52480b;
            if (item != null && item.isSelected() && (cVar = N.f52479a) != null && (cVar instanceof m)) {
                ((m) cVar).remove(((Integer) arrayList2.get(size)).intValue());
            }
        }
        return arrayList;
    }

    public void o() {
        this.f55204a.d0(new d(), false);
        this.f55204a.notifyDataSetChanged();
    }

    public void p(int i10) {
        q(i10, null);
    }

    public void q(int i10, Iterator<Integer> it2) {
        Item G = this.f55204a.G(i10);
        if (G == null) {
            return;
        }
        t(G, i10, it2);
    }

    public void r(Iterable<Integer> iterable) {
        Iterator<Integer> it2 = iterable.iterator();
        while (it2.hasNext()) {
            q(it2.next().intValue(), it2);
        }
    }

    public void s(Item item) {
        t(item, -1, null);
    }

    public void t(Item item, int i10, Iterator<Integer> it2) {
        item.withSetSelected(false);
        if (it2 != null) {
            it2.remove();
        }
        if (i10 >= 0) {
            this.f55204a.notifyItemChanged(i10);
        }
        o<Item> oVar = this.f55210g;
        if (oVar != null) {
            oVar.a(item, false);
        }
    }

    public void u(Set<Item> set) {
        this.f55204a.d0(new e(set), false);
    }

    public Set<Item> v() {
        androidx.collection.b bVar = new androidx.collection.b();
        this.f55204a.d0(new C0756a(bVar), false);
        return bVar;
    }

    public Set<Integer> w() {
        androidx.collection.b bVar = new androidx.collection.b();
        int itemCount = this.f55204a.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            if (this.f55204a.G(i10).isSelected()) {
                bVar.add(Integer.valueOf(i10));
            }
        }
        return bVar;
    }

    public void y(int i10) {
        z(i10, false);
    }

    public void z(int i10, boolean z10) {
        A(i10, z10, false);
    }

    @Override // sg.d
    public void g() {
    }

    @Override // sg.d
    public void e(CharSequence charSequence) {
    }

    @Override // sg.d
    public void a(int i10, int i11) {
    }

    @Override // sg.d
    public void c(List<Item> list, boolean z10) {
    }

    @Override // sg.d
    public void j(int i10, int i11) {
    }

    @Override // sg.d
    public void m(int i10, int i11) {
    }

    @Override // sg.d
    public void i(int i10, int i11, Object obj) {
    }
}
