package mh;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import sg.g;
import sg.l;
import sg.p;
/* compiled from: IDrawerItem.java */
/* loaded from: classes2.dex */
public interface a<T, VH extends RecyclerView.e0> extends l<T, VH>, g<T, a>, p<a, a> {
    View generateView(Context context, ViewGroup viewGroup);

    @Override // sg.l
    int getLayoutRes();

    @Override // sg.l
    boolean isEnabled();

    @Override // sg.l
    boolean isSelectable();

    @Override // sg.l
    boolean isSelected();
}
