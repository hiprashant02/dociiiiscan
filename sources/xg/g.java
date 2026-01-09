package xg;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.List;
import sg.b;
/* compiled from: OnBindViewHolderListenerImpl.java */
/* loaded from: classes2.dex */
public class g implements f {
    @Override // xg.f
    public void a(RecyclerView.e0 e0Var, int i10, List<Object> list) {
        sg.l G;
        Object tag = e0Var.itemView.getTag(R$id.fastadapter_item_adapter);
        if ((tag instanceof sg.b) && (G = ((sg.b) tag).G(i10)) != null) {
            G.bindView(e0Var, list);
            if (e0Var instanceof b.f) {
                ((b.f) e0Var).bindView(G, list);
            }
            e0Var.itemView.setTag(R$id.fastadapter_item, G);
        }
    }

    @Override // xg.f
    public boolean b(RecyclerView.e0 e0Var, int i10) {
        sg.l lVar = (sg.l) e0Var.itemView.getTag(R$id.fastadapter_item);
        boolean z10 = false;
        if (lVar == null) {
            return false;
        }
        boolean failedToRecycle = lVar.failedToRecycle(e0Var);
        if (e0Var instanceof b.f) {
            return (failedToRecycle || ((b.f) e0Var).failedToRecycle(lVar)) ? true : true;
        }
        return failedToRecycle;
    }

    @Override // xg.f
    public void c(RecyclerView.e0 e0Var, int i10) {
        sg.l E = sg.b.E(e0Var);
        if (E != null) {
            E.unbindView(e0Var);
            if (e0Var instanceof b.f) {
                ((b.f) e0Var).unbindView(E);
            }
            e0Var.itemView.setTag(R$id.fastadapter_item, null);
            e0Var.itemView.setTag(R$id.fastadapter_item_adapter, null);
            return;
        }
        Log.e("FastAdapter", "The bindView method of this item should set the `Tag` on its itemView (https://github.com/mikepenz/FastAdapter/blob/develop/library-core/src/main/java/com/mikepenz/fastadapter/items/AbstractItem.java#L189)");
    }

    @Override // xg.f
    public void d(RecyclerView.e0 e0Var, int i10) {
        sg.l E = sg.b.E(e0Var);
        if (E != null) {
            E.detachFromWindow(e0Var);
            if (e0Var instanceof b.f) {
                ((b.f) e0Var).detachFromWindow(E);
            }
        }
    }

    @Override // xg.f
    public void e(RecyclerView.e0 e0Var, int i10) {
        sg.l D = sg.b.D(e0Var, i10);
        if (D != null) {
            try {
                D.attachToWindow(e0Var);
                if (e0Var instanceof b.f) {
                    ((b.f) e0Var).attachToWindow(D);
                }
            } catch (AbstractMethodError e10) {
                Log.e("FastAdapter", e10.toString());
            }
        }
    }
}
