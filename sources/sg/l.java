package sg;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import java.util.List;
/* compiled from: IItem.java */
/* loaded from: classes2.dex */
public interface l<T, VH extends RecyclerView.e0> extends j<T> {
    void attachToWindow(VH vh2);

    void bindView(VH vh2, List<Object> list);

    void detachFromWindow(VH vh2);

    boolean failedToRecycle(VH vh2);

    int getLayoutRes();

    int getType();

    VH getViewHolder(ViewGroup viewGroup);

    boolean isEnabled();

    boolean isSelectable();

    boolean isSelected();

    void unbindView(VH vh2);

    T withSetSelected(boolean z10);
}
