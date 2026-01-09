package sg;

import sg.l;
/* compiled from: AbstractAdapter.java */
/* loaded from: classes2.dex */
public abstract class a<Item extends l> implements c<Item> {

    /* renamed from: a  reason: collision with root package name */
    protected b<Item> f52452a;

    /* renamed from: b  reason: collision with root package name */
    protected int f52453b = -1;

    @Override // sg.c
    public void e(int i10) {
        this.f52453b = i10;
    }

    @Override // sg.c
    public void g(Iterable<Item> iterable) {
        if (iterable != null && this.f52452a != null) {
            for (Item item : iterable) {
                this.f52452a.f0(item);
            }
        }
    }

    @Override // sg.c
    public int getOrder() {
        return this.f52453b;
    }

    @Override // sg.c
    public b<Item> n() {
        return this.f52452a;
    }

    public a<Item> o(b<Item> bVar) {
        this.f52452a = bVar;
        return this;
    }
}
