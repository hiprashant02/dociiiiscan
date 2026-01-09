package sg;

import java.util.List;
import sg.l;
/* compiled from: IItemAdapter.java */
/* loaded from: classes2.dex */
public interface m<Model, Item extends l> extends c<Item> {

    /* compiled from: IItemAdapter.java */
    /* loaded from: classes2.dex */
    public interface a<Item extends l> {
        boolean a(Item item, CharSequence charSequence);
    }

    m<Model, Item> b(List<Model> list);

    m<Model, Item> c(List<Model> list);

    m<Model, Item> clear();

    m<Model, Item> d(Model... modelArr);

    m<Model, Item> h(int i10, List<Model> list);

    m<Model, Item> i(int i10, List<Item> list);

    m<Model, Item> j(int i10, int i11);

    m<Model, Item> remove(int i10);
}
