package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
/* compiled from: FragmentPagerAdapter.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class b0 extends androidx.viewpager.widget.a {

    /* renamed from: h  reason: collision with root package name */
    private final w f5396h;

    /* renamed from: i  reason: collision with root package name */
    private final int f5397i;

    /* renamed from: j  reason: collision with root package name */
    private f0 f5398j;

    /* renamed from: k  reason: collision with root package name */
    private Fragment f5399k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5400l;

    @Deprecated
    public b0(w wVar) {
        this(wVar, 0);
    }

    private static String c(int i10, long j10) {
        return "android:switcher:" + i10 + ":" + j10;
    }

    public abstract Fragment a(int i10);

    public long b(int i10) {
        return i10;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f5398j == null) {
            this.f5398j = this.f5396h.q();
        }
        this.f5398j.m(fragment);
        if (fragment.equals(this.f5399k)) {
            this.f5399k = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup viewGroup) {
        f0 f0Var = this.f5398j;
        if (f0Var != null) {
            if (!this.f5400l) {
                try {
                    this.f5400l = true;
                    f0Var.l();
                } finally {
                    this.f5400l = false;
                }
            }
            this.f5398j = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        if (this.f5398j == null) {
            this.f5398j = this.f5396h.q();
        }
        long b10 = b(i10);
        Fragment k02 = this.f5396h.k0(c(viewGroup.getId(), b10));
        if (k02 != null) {
            this.f5398j.h(k02);
        } else {
            k02 = a(i10);
            this.f5398j.c(viewGroup.getId(), k02, c(viewGroup.getId(), b10));
        }
        if (k02 != this.f5399k) {
            k02.setMenuVisibility(false);
            if (this.f5397i == 1) {
                this.f5398j.v(k02, Lifecycle.State.STARTED);
            } else {
                k02.setUserVisibleHint(false);
            }
        }
        return k02;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(ViewGroup viewGroup, int i10, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f5399k;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f5397i == 1) {
                    if (this.f5398j == null) {
                        this.f5398j = this.f5396h.q();
                    }
                    this.f5398j.v(this.f5399k, Lifecycle.State.STARTED);
                } else {
                    this.f5399k.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f5397i == 1) {
                if (this.f5398j == null) {
                    this.f5398j = this.f5396h.q();
                }
                this.f5398j.v(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f5399k = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public b0(w wVar, int i10) {
        this.f5398j = null;
        this.f5399k = null;
        this.f5396h = wVar;
        this.f5397i = i10;
    }

    @Override // androidx.viewpager.widget.a
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }
}
