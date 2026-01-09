package xg;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import sg.l;
/* compiled from: ClickEventHook.java */
/* loaded from: classes2.dex */
public abstract class a<Item extends sg.l> implements c<Item> {
    @Override // xg.c
    public View a(RecyclerView.e0 e0Var) {
        return null;
    }

    @Override // xg.c
    public List<View> b(RecyclerView.e0 e0Var) {
        return null;
    }

    public abstract void c(View view, int i10, sg.b<Item> bVar, Item item);
}
