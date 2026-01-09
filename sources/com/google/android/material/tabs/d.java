package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
/* compiled from: TabLayoutMediator.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final TabLayout f17828a;

    /* renamed from: b  reason: collision with root package name */
    private final ViewPager2 f17829b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f17830c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f17831d;

    /* renamed from: e  reason: collision with root package name */
    private final b f17832e;

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.Adapter<?> f17833f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f17834g;

    /* renamed from: h  reason: collision with root package name */
    private c f17835h;

    /* renamed from: i  reason: collision with root package name */
    private TabLayout.d f17836i;

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView.i f17837j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TabLayoutMediator.java */
    /* loaded from: classes3.dex */
    public class a extends RecyclerView.i {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i10, int i11) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i10, int i11, Object obj) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i10, int i11, int i12) {
            d.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i10, int i11) {
            d.this.b();
        }
    }

    /* compiled from: TabLayoutMediator.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a(TabLayout.g gVar, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TabLayoutMediator.java */
    /* loaded from: classes3.dex */
    public static class c extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TabLayout> f17839a;

        /* renamed from: b  reason: collision with root package name */
        private int f17840b;

        /* renamed from: c  reason: collision with root package name */
        private int f17841c;

        c(TabLayout tabLayout) {
            this.f17839a = new WeakReference<>(tabLayout);
            a();
        }

        void a() {
            this.f17841c = 0;
            this.f17840b = 0;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i10) {
            this.f17840b = this.f17841c;
            this.f17841c = i10;
            TabLayout tabLayout = this.f17839a.get();
            if (tabLayout != null) {
                tabLayout.V(this.f17841c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrolled(int i10, float f10, int i11) {
            boolean z10;
            boolean z11;
            TabLayout tabLayout = this.f17839a.get();
            if (tabLayout != null) {
                int i12 = this.f17841c;
                if (i12 == 2 && this.f17840b != 1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i12 == 2 && this.f17840b == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                tabLayout.P(i10, f10, z10, z11, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            boolean z10;
            TabLayout tabLayout = this.f17839a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i10 && i10 < tabLayout.getTabCount()) {
                int i11 = this.f17841c;
                if (i11 != 0 && (i11 != 2 || this.f17840b != 0)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                tabLayout.L(tabLayout.B(i10), z10);
            }
        }
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, b bVar) {
        this(tabLayout, viewPager2, true, bVar);
    }

    public void a() {
        if (!this.f17834g) {
            RecyclerView.Adapter<?> adapter = this.f17829b.getAdapter();
            this.f17833f = adapter;
            if (adapter != null) {
                this.f17834g = true;
                c cVar = new c(this.f17828a);
                this.f17835h = cVar;
                this.f17829b.g(cVar);
                C0338d c0338d = new C0338d(this.f17829b, this.f17831d);
                this.f17836i = c0338d;
                this.f17828a.h(c0338d);
                if (this.f17830c) {
                    a aVar = new a();
                    this.f17837j = aVar;
                    this.f17833f.registerAdapterDataObserver(aVar);
                }
                b();
                this.f17828a.N(this.f17829b.getCurrentItem(), 0.0f, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    void b() {
        this.f17828a.H();
        RecyclerView.Adapter<?> adapter = this.f17833f;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                TabLayout.g E = this.f17828a.E();
                this.f17832e.a(E, i10);
                this.f17828a.k(E, false);
            }
            if (itemCount > 0) {
                int min = Math.min(this.f17829b.getCurrentItem(), this.f17828a.getTabCount() - 1);
                if (min != this.f17828a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f17828a;
                    tabLayout.K(tabLayout.B(min));
                }
            }
        }
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, b bVar) {
        this(tabLayout, viewPager2, z10, true, bVar);
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, boolean z11, b bVar) {
        this.f17828a = tabLayout;
        this.f17829b = viewPager2;
        this.f17830c = z10;
        this.f17831d = z11;
        this.f17832e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TabLayoutMediator.java */
    /* renamed from: com.google.android.material.tabs.d$d  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0338d implements TabLayout.d {

        /* renamed from: a  reason: collision with root package name */
        private final ViewPager2 f17842a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f17843b;

        C0338d(ViewPager2 viewPager2, boolean z10) {
            this.f17842a = viewPager2;
            this.f17843b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(TabLayout.g gVar) {
            this.f17842a.j(gVar.g(), this.f17843b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(TabLayout.g gVar) {
        }
    }
}
