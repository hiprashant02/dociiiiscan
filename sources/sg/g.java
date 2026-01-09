package sg;

import java.util.List;
import sg.l;
import sg.p;
/* compiled from: IExpandable.java */
/* loaded from: classes2.dex */
public interface g<T, Item extends l & p> {
    List<Item> getSubItems();

    boolean isAutoExpanding();

    boolean isExpanded();

    T withIsExpanded(boolean z10);
}
