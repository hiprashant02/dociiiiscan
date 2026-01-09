package gi;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.f;
import com.tbuonomo.viewpagerdotsindicator.g;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: ViewPager2Attacher.kt */
/* loaded from: classes3.dex */
public final class c extends gi.b<ViewPager2, RecyclerView.Adapter<?>> {

    /* compiled from: ViewPager2Attacher.kt */
    /* loaded from: classes3.dex */
    public static final class a implements BaseDotsIndicator.b {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager2.i f43799a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPager2 f43800b;

        /* compiled from: ViewPager2Attacher.kt */
        /* renamed from: gi.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0551a extends ViewPager2.i {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f43801a;

            C0551a(g gVar) {
                this.f43801a = gVar;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void onPageScrolled(int i10, float f10, int i11) {
                super.onPageScrolled(i10, f10, i11);
                this.f43801a.b(i10, f10);
            }
        }

        a(ViewPager2 viewPager2) {
            this.f43800b = viewPager2;
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void a(int i10, boolean z10) {
            this.f43800b.j(i10, z10);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public int b() {
            return this.f43800b.getCurrentItem();
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void c(g onPageChangeListenerHelper) {
            r.g(onPageChangeListenerHelper, "onPageChangeListenerHelper");
            C0551a c0551a = new C0551a(onPageChangeListenerHelper);
            this.f43799a = c0551a;
            ViewPager2 viewPager2 = this.f43800b;
            r.d(c0551a);
            viewPager2.g(c0551a);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public boolean d() {
            return f.c(this.f43800b);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void e() {
            ViewPager2.i iVar = this.f43799a;
            if (iVar != null) {
                this.f43800b.n(iVar);
            }
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public int getCount() {
            RecyclerView.Adapter adapter = this.f43800b.getAdapter();
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }
    }

    /* compiled from: ViewPager2Attacher.kt */
    /* loaded from: classes3.dex */
    public static final class b extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ jk.a<e0> f43802a;

        b(jk.a<e0> aVar) {
            this.f43802a = aVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            super.a();
            this.f43802a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i10, int i11) {
            super.b(i10, i11);
            this.f43802a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i10, int i11, Object obj) {
            super.c(i10, i11, obj);
            this.f43802a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            super.d(i10, i11);
            this.f43802a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i10, int i11, int i12) {
            super.e(i10, i11, i12);
            this.f43802a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i10, int i11) {
            super.f(i10, i11);
            this.f43802a.invoke();
        }
    }

    @Override // gi.b
    /* renamed from: e */
    public BaseDotsIndicator.b a(ViewPager2 attachable, RecyclerView.Adapter<?> adapter) {
        r.g(attachable, "attachable");
        r.g(adapter, "adapter");
        return new a(attachable);
    }

    @Override // gi.b
    /* renamed from: f */
    public RecyclerView.Adapter<?> b(ViewPager2 attachable) {
        r.g(attachable, "attachable");
        return attachable.getAdapter();
    }

    @Override // gi.b
    /* renamed from: g */
    public void c(ViewPager2 attachable, RecyclerView.Adapter<?> adapter, jk.a<e0> onChanged) {
        r.g(attachable, "attachable");
        r.g(adapter, "adapter");
        r.g(onChanged, "onChanged");
        adapter.registerAdapterDataObserver(new b(onChanged));
    }
}
