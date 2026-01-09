package xg;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import sg.l;
/* compiled from: TouchEventHook.java */
/* loaded from: classes2.dex */
public abstract class m<Item extends sg.l> implements c<Item> {
    @Override // xg.c
    public View a(RecyclerView.e0 e0Var) {
        return null;
    }

    @Override // xg.c
    public List<View> b(RecyclerView.e0 e0Var) {
        return null;
    }

    public abstract boolean c(View view, MotionEvent motionEvent, int i10, sg.b<Item> bVar, Item item);
}
