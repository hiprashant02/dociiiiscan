package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
/* compiled from: AdapterListUpdateCallback.java */
/* loaded from: classes.dex */
public final class b implements s {

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView.Adapter f6280a;

    public b(RecyclerView.Adapter adapter) {
        this.f6280a = adapter;
    }

    @Override // androidx.recyclerview.widget.s
    public void onChanged(int i10, int i11, Object obj) {
        this.f6280a.notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.s
    public void onInserted(int i10, int i11) {
        this.f6280a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.s
    public void onMoved(int i10, int i11) {
        this.f6280a.notifyItemMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.s
    public void onRemoved(int i10, int i11) {
        this.f6280a.notifyItemRangeRemoved(i10, i11);
    }
}
