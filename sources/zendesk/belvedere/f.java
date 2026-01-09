package zendesk.belvedere;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import zendesk.belvedere.i;
/* compiled from: ImageStreamAdapter.java */
/* loaded from: classes5.dex */
class f extends RecyclerView.Adapter<RecyclerView.e0> {

    /* renamed from: d  reason: collision with root package name */
    private List<i.b> f55944d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List<i.b> f55945e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<i.b> f55946f = new ArrayList();

    /* compiled from: ImageStreamAdapter.java */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.e0 {
        a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamAdapter.java */
    /* loaded from: classes5.dex */
    public interface b {
        boolean a(i.b bVar);

        void b();
    }

    private void m(List<i.b> list, List<i.b> list2) {
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        this.f55944d = list;
        this.f55945e = list2;
        this.f55946f = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f55946f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f55946f.get(i10).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f55946f.get(i10).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(i.b bVar) {
        m(Collections.singletonList(bVar), this.f55945e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(List<i.b> list) {
        m(this.f55944d, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(List<t> list) {
        ArrayList arrayList = new ArrayList(this.f55945e);
        HashSet hashSet = new HashSet();
        for (t tVar : list) {
            hashSet.add(tVar.j());
        }
        for (i.b bVar : arrayList) {
            bVar.f(hashSet.contains(bVar.d().j()));
        }
        m(this.f55944d, arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        this.f55946f.get(i10).a(e0Var.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false));
    }
}
