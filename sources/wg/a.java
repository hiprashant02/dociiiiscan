package wg;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import java.util.List;
import sg.f;
import sg.g;
import sg.l;
import sg.p;
/* compiled from: AbstractExpandableItem.java */
/* loaded from: classes2.dex */
public abstract class a<Parent extends l & g & p & f, VH extends RecyclerView.e0, SubItem extends l & p> extends com.mikepenz.fastadapter.items.a<Parent, VH> implements g<a, SubItem>, p<a, Parent> {
    private boolean mExpanded = false;
    private Parent mParent;
    private List<SubItem> mSubItems;

    @Override // sg.p
    public Parent getParent() {
        return this.mParent;
    }

    @Override // sg.g
    public List<SubItem> getSubItems() {
        return this.mSubItems;
    }

    @Override // sg.g
    public boolean isAutoExpanding() {
        return true;
    }

    @Override // sg.g
    public boolean isExpanded() {
        return this.mExpanded;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        if (getSubItems() == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.p
    public /* bridge */ /* synthetic */ a withParent(l lVar) {
        return withParent2((a<Parent, VH, SubItem>) lVar);
    }

    @Override // sg.g
    public a withIsExpanded(boolean z10) {
        this.mExpanded = z10;
        return this;
    }

    @Override // sg.p
    /* renamed from: withParent  reason: avoid collision after fix types in other method */
    public a withParent2(Parent parent) {
        this.mParent = parent;
        return this;
    }

    public a<Parent, VH, SubItem> withSubItems(List<SubItem> list) {
        this.mSubItems = list;
        for (SubItem subitem : list) {
            subitem.withParent(this);
        }
        return this;
    }
}
