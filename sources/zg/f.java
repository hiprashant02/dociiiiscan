package zg;

import android.util.SparseArray;
import sg.l;
import sg.q;
/* compiled from: DefaultTypeInstanceCache.java */
/* loaded from: classes2.dex */
public class f<Item extends l> implements q<Item> {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<Item> f56750a = new SparseArray<>();

    @Override // sg.q
    public boolean a(Item item) {
        if (this.f56750a.indexOfKey(item.getType()) < 0) {
            this.f56750a.put(item.getType(), item);
            return true;
        }
        return false;
    }

    @Override // sg.q
    public void clear() {
        this.f56750a.clear();
    }

    @Override // sg.q
    public Item get(int i10) {
        return this.f56750a.get(i10);
    }
}
