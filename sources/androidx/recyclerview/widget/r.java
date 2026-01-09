package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.List;
/* compiled from: ListAdapter.java */
/* loaded from: classes.dex */
public abstract class r<T, VH extends RecyclerView.e0> extends RecyclerView.Adapter<VH> {

    /* renamed from: d  reason: collision with root package name */
    final d<T> f6504d;

    /* renamed from: e  reason: collision with root package name */
    private final d.b<T> f6505e;

    /* compiled from: ListAdapter.java */
    /* loaded from: classes.dex */
    class a implements d.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(List<T> list, List<T> list2) {
            r.this.k(list, list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public r(h.f<T> fVar) {
        a aVar = new a();
        this.f6505e = aVar;
        d<T> dVar = new d<>(new b(this), new c.a(fVar).a());
        this.f6504d = dVar;
        dVar.a(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f6504d.b().size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T j(int i10) {
        return this.f6504d.b().get(i10);
    }

    public void l(List<T> list) {
        this.f6504d.e(list);
    }

    public void k(List<T> list, List<T> list2) {
    }
}
