package gi;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import com.tbuonomo.viewpagerdotsindicator.f;
import com.tbuonomo.viewpagerdotsindicator.g;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: ViewPagerAttacher.kt */
/* loaded from: classes3.dex */
public final class d extends gi.b<ViewPager, androidx.viewpager.widget.a> {

    /* compiled from: ViewPagerAttacher.kt */
    /* loaded from: classes3.dex */
    public static final class b extends DataSetObserver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ jk.a<e0> f43806a;

        b(jk.a<e0> aVar) {
            this.f43806a = aVar;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            this.f43806a.invoke();
        }
    }

    @Override // gi.b
    /* renamed from: e */
    public BaseDotsIndicator.b a(ViewPager attachable, androidx.viewpager.widget.a adapter) {
        r.g(attachable, "attachable");
        r.g(adapter, "adapter");
        return new a(attachable);
    }

    @Override // gi.b
    /* renamed from: f */
    public androidx.viewpager.widget.a b(ViewPager attachable) {
        r.g(attachable, "attachable");
        return attachable.getAdapter();
    }

    @Override // gi.b
    /* renamed from: g */
    public void c(ViewPager attachable, androidx.viewpager.widget.a adapter, jk.a<e0> onChanged) {
        r.g(attachable, "attachable");
        r.g(adapter, "adapter");
        r.g(onChanged, "onChanged");
        adapter.registerDataSetObserver(new b(onChanged));
    }

    /* compiled from: ViewPagerAttacher.kt */
    /* loaded from: classes3.dex */
    public static final class a implements BaseDotsIndicator.b {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager.j f43803a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPager f43804b;

        a(ViewPager viewPager) {
            this.f43804b = viewPager;
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void a(int i10, boolean z10) {
            this.f43804b.M(i10, z10);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public int b() {
            return this.f43804b.getCurrentItem();
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void c(g onPageChangeListenerHelper) {
            r.g(onPageChangeListenerHelper, "onPageChangeListenerHelper");
            C0552a c0552a = new C0552a(onPageChangeListenerHelper);
            this.f43803a = c0552a;
            ViewPager viewPager = this.f43804b;
            r.d(c0552a);
            viewPager.c(c0552a);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public boolean d() {
            return f.b(this.f43804b);
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public void e() {
            ViewPager.j jVar = this.f43803a;
            if (jVar != null) {
                this.f43804b.I(jVar);
            }
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator.b
        public int getCount() {
            androidx.viewpager.widget.a adapter = this.f43804b.getAdapter();
            if (adapter != null) {
                return adapter.getCount();
            }
            return 0;
        }

        /* compiled from: ViewPagerAttacher.kt */
        /* renamed from: gi.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0552a implements ViewPager.j {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f43805a;

            C0552a(g gVar) {
                this.f43805a = gVar;
            }

            @Override // androidx.viewpager.widget.ViewPager.j
            public void onPageScrolled(int i10, float f10, int i11) {
                this.f43805a.b(i10, f10);
            }

            @Override // androidx.viewpager.widget.ViewPager.j
            public void onPageScrollStateChanged(int i10) {
            }

            @Override // androidx.viewpager.widget.ViewPager.j
            public void onPageSelected(int i10) {
            }
        }
    }
}
