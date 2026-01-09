package ph;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mikepenz.materialize.R$attr;
import com.mikepenz.materialize.R$color;
import com.mikepenz.materialize.R$id;
import com.mikepenz.materialize.R$layout;
import com.mikepenz.materialize.view.ScrimInsetsFrameLayout;
/* compiled from: MaterializeBuilder.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected Activity f50274a;

    /* renamed from: b  reason: collision with root package name */
    protected ViewGroup f50275b;

    /* renamed from: c  reason: collision with root package name */
    protected ViewGroup f50276c;

    /* renamed from: d  reason: collision with root package name */
    protected th.a f50277d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f50278e = true;

    /* renamed from: f  reason: collision with root package name */
    protected int f50279f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected int f50280g = -1;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f50281h = false;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f50282i = false;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f50283j = false;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f50284k = true;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f50285l = false;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f50286m = false;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f50287n = false;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f50288o = false;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f50289p = false;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f50290q = false;

    /* renamed from: r  reason: collision with root package name */
    protected ViewGroup f50291r = null;

    /* renamed from: s  reason: collision with root package name */
    protected ViewGroup.LayoutParams f50292s = null;

    public a a() {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        Activity activity = this.f50274a;
        if (activity != null) {
            if (this.f50278e) {
                this.f50277d = (ScrimInsetsFrameLayout) activity.getLayoutInflater().inflate(R$layout.materialize, this.f50275b, false);
                ViewGroup viewGroup = this.f50275b;
                if (viewGroup != null && viewGroup.getChildCount() != 0) {
                    View childAt = this.f50275b.getChildAt(0);
                    int id2 = childAt.getId();
                    int i13 = R$id.materialize_root;
                    if (id2 == i13) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i14 = this.f50279f;
                    if (i14 == 0 && (i12 = this.f50280g) != -1) {
                        this.f50279f = androidx.core.content.b.getColor(this.f50274a, i12);
                    } else if (i14 == 0) {
                        this.f50279f = sh.a.m(this.f50274a, R$attr.colorPrimaryDark, R$color.materialize_primary_dark);
                    }
                    this.f50277d.setInsetForeground(this.f50279f);
                    this.f50277d.setTintStatusBar(this.f50284k);
                    this.f50277d.setTintNavigationBar(this.f50288o);
                    th.a aVar = this.f50277d;
                    if (!this.f50289p && !this.f50290q) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    aVar.setSystemUIVisible(z11);
                    if (!z10) {
                        this.f50275b.removeView(childAt);
                    } else {
                        this.f50275b.removeAllViews();
                    }
                    this.f50277d.getView().addView(childAt, new FrameLayout.LayoutParams(-1, -1));
                    this.f50276c = this.f50277d.getView();
                    ViewGroup viewGroup2 = this.f50291r;
                    if (viewGroup2 != null) {
                        this.f50276c = viewGroup2;
                        viewGroup2.addView(this.f50277d.getView(), new ViewGroup.LayoutParams(-1, -1));
                    }
                    this.f50276c.setId(i13);
                    if (this.f50292s == null) {
                        this.f50292s = new ViewGroup.LayoutParams(-1, -1);
                    }
                    this.f50275b.addView(this.f50276c, this.f50292s);
                } else {
                    throw new RuntimeException("You have to set your layout for this activity with setContentView() first. Or you build the drawer on your own with .buildView()");
                }
            } else if (this.f50291r != null) {
                View childAt2 = this.f50275b.getChildAt(0);
                this.f50275b.removeView(childAt2);
                this.f50291r.addView(childAt2, new FrameLayout.LayoutParams(-1, -1));
                if (this.f50292s == null) {
                    this.f50292s = new ViewGroup.LayoutParams(-1, -1);
                }
                this.f50275b.addView(this.f50291r, this.f50292s);
            } else {
                throw new RuntimeException("please pass a container");
            }
            if (this.f50290q) {
                this.f50274a.getWindow().getDecorView().setSystemUiVisibility(5894);
            }
            if (this.f50282i) {
                sh.a.r(this.f50274a, false);
            }
            if (this.f50285l) {
                sh.a.q(this.f50274a, true);
            }
            if (this.f50281h || this.f50286m) {
                this.f50274a.getWindow().addFlags(Integer.MIN_VALUE);
            }
            if (this.f50281h) {
                sh.a.r(this.f50274a, false);
                this.f50274a.getWindow().setStatusBarColor(0);
            }
            if (this.f50286m) {
                sh.a.q(this.f50274a, true);
                this.f50274a.getWindow().setNavigationBarColor(0);
            }
            if (this.f50283j) {
                i10 = sh.a.i(this.f50274a);
            } else {
                i10 = 0;
            }
            if (this.f50287n) {
                i11 = sh.a.d(this.f50274a);
            } else {
                i11 = 0;
            }
            if (this.f50283j || this.f50287n) {
                this.f50277d.getView().setPadding(0, i10, 0, i11);
            }
            this.f50274a = null;
            return new a(this);
        }
        throw new RuntimeException("please pass an activity");
    }

    public b b(Activity activity) {
        this.f50275b = (ViewGroup) activity.findViewById(16908290);
        this.f50274a = activity;
        return this;
    }

    public b c(ViewGroup viewGroup) {
        this.f50291r = viewGroup;
        return this;
    }

    public b d(boolean z10) {
        this.f50289p = z10;
        if (z10) {
            i(true);
            h(false);
            g(false);
        }
        return this;
    }

    public b e(ViewGroup viewGroup) {
        this.f50275b = viewGroup;
        return this;
    }

    public b f(boolean z10) {
        this.f50290q = z10;
        if (z10) {
            d(z10);
        }
        return this;
    }

    public b g(boolean z10) {
        this.f50288o = z10;
        if (z10) {
            i(true);
        }
        return this;
    }

    public b h(boolean z10) {
        this.f50284k = z10;
        return this;
    }

    public b i(boolean z10) {
        this.f50285l = z10;
        return this;
    }

    public b j(boolean z10) {
        this.f50281h = z10;
        return this;
    }

    public b k(boolean z10) {
        this.f50278e = z10;
        return this;
    }
}
