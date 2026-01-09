package zendesk.classic.messaging.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CellListAdapter.java */
/* loaded from: classes5.dex */
public class f extends androidx.recyclerview.widget.r<p, RecyclerView.e0> {

    /* compiled from: CellListAdapter.java */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.e0 {
        a(View view) {
            super(view);
        }
    }

    /* compiled from: CellListAdapter.java */
    /* loaded from: classes5.dex */
    static class b extends h.f<p> {
        b() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* renamed from: d */
        public boolean a(p pVar, p pVar2) {
            return pVar.a(pVar2);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* renamed from: e */
        public boolean b(p pVar, p pVar2) {
            if (pVar.c().equals(q.f56516h)) {
                return false;
            }
            return pVar.c().equals(pVar2.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f() {
        super(new b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return j(i10).d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        p j10 = j(i10);
        View view = e0Var.itemView;
        if (j10.e().isInstance(view)) {
            j10.b(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false));
    }
}
