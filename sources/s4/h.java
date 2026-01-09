package s4;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
/* compiled from: HelpAndFaqViewpagerAdapter.java */
/* loaded from: classes.dex */
public class h extends FragmentStateAdapter {

    /* renamed from: d  reason: collision with root package name */
    public e5.h f52237d;

    /* renamed from: e  reason: collision with root package name */
    public e5.d f52238e;

    /* renamed from: f  reason: collision with root package name */
    public e5.i f52239f;

    public h(androidx.fragment.app.j jVar) {
        super(jVar);
        this.f52237d = new e5.h();
        this.f52238e = new e5.d();
        this.f52239f = new e5.i();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return this.f52239f;
            }
            return this.f52238e;
        }
        return this.f52237d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }
}
