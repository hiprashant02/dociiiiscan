package xg;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import sg.l;
/* compiled from: OnCreateViewHolderListenerImpl.java */
/* loaded from: classes2.dex */
public class j<Item extends sg.l> implements i<Item> {
    @Override // xg.i
    public RecyclerView.e0 a(sg.b<Item> bVar, RecyclerView.e0 e0Var) {
        zg.g.b(e0Var, bVar.z());
        return e0Var;
    }

    @Override // xg.i
    public RecyclerView.e0 b(sg.b<Item> bVar, ViewGroup viewGroup, int i10) {
        return bVar.R(i10).getViewHolder(viewGroup);
    }
}
