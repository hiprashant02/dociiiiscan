package zg;

import java.util.ArrayList;
import java.util.List;
import sg.l;
/* compiled from: DefaultItemListImpl.java */
/* loaded from: classes2.dex */
public class e<Item extends l> extends d<Item> {

    /* renamed from: b  reason: collision with root package name */
    protected List<Item> f56749b;

    public e() {
        this(new ArrayList());
    }

    @Override // sg.n
    public int a(long j10) {
        int size = this.f56749b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f56749b.get(i10).getIdentifier() == j10) {
                return i10;
            }
        }
        return -1;
    }

    @Override // sg.n
    public void b(int i10, int i11, int i12) {
        int i13 = i10 - i12;
        this.f56749b.remove(i13);
        this.f56749b.add(i11 - i12, this.f56749b.get(i13));
        if (l() != null) {
            l().W(i10, i11);
        }
    }

    @Override // sg.n
    public void c(int i10, int i11) {
        this.f56749b.remove(i10 - i11);
        if (l() != null) {
            l().b0(i10);
        }
    }

    @Override // sg.n
    public void d(List<Item> list, int i10, sg.e eVar) {
        int size = list.size();
        int size2 = this.f56749b.size();
        List<Item> list2 = this.f56749b;
        if (list != list2) {
            if (!list2.isEmpty()) {
                this.f56749b.clear();
            }
            this.f56749b.addAll(list);
        }
        if (l() == null) {
            return;
        }
        if (eVar == null) {
            eVar = sg.e.f52482a;
        }
        eVar.a(l(), size, size2, i10);
    }

    @Override // sg.n
    public void e(int i10) {
        int size = this.f56749b.size();
        this.f56749b.clear();
        if (l() != null) {
            l().a0(i10, size);
        }
    }

    @Override // sg.n
    public void f(List<Item> list, boolean z10) {
        this.f56749b = new ArrayList(list);
        if (l() != null && z10) {
            l().T();
        }
    }

    @Override // sg.n
    public void g(int i10, List<Item> list, int i11) {
        this.f56749b.addAll(i10 - i11, list);
        if (l() != null) {
            l().Z(i10, list.size());
        }
    }

    @Override // sg.n
    public void h(List<Item> list, int i10) {
        int size = this.f56749b.size();
        this.f56749b.addAll(list);
        if (l() != null) {
            l().Z(i10 + size, list.size());
        }
    }

    @Override // sg.n
    public List<Item> i() {
        return this.f56749b;
    }

    @Override // sg.n
    public void k(int i10, int i11, int i12) {
        int min = Math.min(i11, (this.f56749b.size() - i10) + i12);
        for (int i13 = 0; i13 < min; i13++) {
            this.f56749b.remove(i10 - i12);
        }
        if (l() != null) {
            l().a0(i10, min);
        }
    }

    @Override // sg.n
    /* renamed from: n */
    public Item get(int i10) {
        return this.f56749b.get(i10);
    }

    @Override // sg.n
    /* renamed from: o */
    public void j(int i10, Item item, int i11) {
        this.f56749b.set(i10 - i11, item);
        if (l() != null) {
            l().U(i10);
        }
    }

    @Override // sg.n
    public int size() {
        return this.f56749b.size();
    }

    public e(List<Item> list) {
        this.f56749b = list;
    }
}
