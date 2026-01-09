package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScrollEventAdapter.java */
/* loaded from: classes.dex */
public final class e extends RecyclerView.t {

    /* renamed from: a  reason: collision with root package name */
    private ViewPager2.i f6912a;

    /* renamed from: b  reason: collision with root package name */
    private final ViewPager2 f6913b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView f6914c;

    /* renamed from: d  reason: collision with root package name */
    private final LinearLayoutManager f6915d;

    /* renamed from: e  reason: collision with root package name */
    private int f6916e;

    /* renamed from: f  reason: collision with root package name */
    private int f6917f;

    /* renamed from: g  reason: collision with root package name */
    private a f6918g;

    /* renamed from: h  reason: collision with root package name */
    private int f6919h;

    /* renamed from: i  reason: collision with root package name */
    private int f6920i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6921j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f6922k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6923l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f6924m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollEventAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f6925a;

        /* renamed from: b  reason: collision with root package name */
        float f6926b;

        /* renamed from: c  reason: collision with root package name */
        int f6927c;

        a() {
        }

        void a() {
            this.f6925a = -1;
            this.f6926b = 0.0f;
            this.f6927c = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(ViewPager2 viewPager2) {
        this.f6913b = viewPager2;
        RecyclerView recyclerView = viewPager2.f6874j;
        this.f6914c = recyclerView;
        this.f6915d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f6918g = new a();
        n();
    }

    private void c(int i10, float f10, int i11) {
        ViewPager2.i iVar = this.f6912a;
        if (iVar != null) {
            iVar.onPageScrolled(i10, f10, i11);
        }
    }

    private void d(int i10) {
        ViewPager2.i iVar = this.f6912a;
        if (iVar != null) {
            iVar.onPageSelected(i10);
        }
    }

    private void e(int i10) {
        if ((this.f6916e == 3 && this.f6917f == 0) || this.f6917f == i10) {
            return;
        }
        this.f6917f = i10;
        ViewPager2.i iVar = this.f6912a;
        if (iVar != null) {
            iVar.onPageScrollStateChanged(i10);
        }
    }

    private int f() {
        return this.f6915d.i2();
    }

    private boolean k() {
        int i10 = this.f6916e;
        if (i10 == 1 || i10 == 4) {
            return true;
        }
        return false;
    }

    private void n() {
        this.f6916e = 0;
        this.f6917f = 0;
        this.f6918g.a();
        this.f6919h = -1;
        this.f6920i = -1;
        this.f6921j = false;
        this.f6922k = false;
        this.f6924m = false;
        this.f6923l = false;
    }

    private void p(boolean z10) {
        int i10;
        this.f6924m = z10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 1;
        }
        this.f6916e = i10;
        int i11 = this.f6920i;
        if (i11 != -1) {
            this.f6919h = i11;
            this.f6920i = -1;
        } else if (this.f6919h == -1) {
            this.f6919h = f();
        }
        e(1);
    }

    private void q() {
        boolean z10;
        int top;
        float f10;
        a aVar = this.f6918g;
        int i22 = this.f6915d.i2();
        aVar.f6925a = i22;
        if (i22 == -1) {
            aVar.a();
            return;
        }
        View N = this.f6915d.N(i22);
        if (N == null) {
            aVar.a();
            return;
        }
        int l02 = this.f6915d.l0(N);
        int q02 = this.f6915d.q0(N);
        int t02 = this.f6915d.t0(N);
        int S = this.f6915d.S(N);
        ViewGroup.LayoutParams layoutParams = N.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            l02 += marginLayoutParams.leftMargin;
            q02 += marginLayoutParams.rightMargin;
            t02 += marginLayoutParams.topMargin;
            S += marginLayoutParams.bottomMargin;
        }
        int height = N.getHeight() + t02 + S;
        int width = N.getWidth() + l02 + q02;
        if (this.f6915d.w2() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            top = (N.getLeft() - l02) - this.f6914c.getPaddingLeft();
            if (this.f6913b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (N.getTop() - t02) - this.f6914c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f6927c = i10;
        if (i10 < 0) {
            if (new androidx.viewpager2.widget.a(this.f6915d).d()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f6927c)));
        }
        if (height == 0) {
            f10 = 0.0f;
        } else {
            f10 = i10 / height;
        }
        aVar.f6926b = f10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i10) {
        boolean z10 = true;
        if ((this.f6916e != 1 || this.f6917f != 1) && i10 == 1) {
            p(false);
        } else if (k() && i10 == 2) {
            if (this.f6922k) {
                e(2);
                this.f6921j = true;
            }
        } else {
            if (k() && i10 == 0) {
                q();
                if (!this.f6922k) {
                    int i11 = this.f6918g.f6925a;
                    if (i11 != -1) {
                        c(i11, 0.0f, 0);
                    }
                } else {
                    a aVar = this.f6918g;
                    if (aVar.f6927c == 0) {
                        int i12 = this.f6919h;
                        int i13 = aVar.f6925a;
                        if (i12 != i13) {
                            d(i13);
                        }
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    e(0);
                    n();
                }
            }
            if (this.f6916e == 2 && i10 == 0 && this.f6923l) {
                q();
                a aVar2 = this.f6918g;
                if (aVar2.f6927c == 0) {
                    int i14 = this.f6920i;
                    int i15 = aVar2.f6925a;
                    if (i14 != i15) {
                        if (i15 == -1) {
                            i15 = 0;
                        }
                        d(i15);
                    }
                    e(0);
                    n();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r5 == r3.f6913b.d()) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f6922k = r4
            r3.q()
            boolean r0 = r3.f6921j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3d
            r3.f6921j = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = r4
            goto L17
        L16:
            r5 = r2
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f6913b
            boolean r6 = r6.d()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = r2
            goto L23
        L22:
            r5 = r4
        L23:
            if (r5 == 0) goto L2f
            androidx.viewpager2.widget.e$a r5 = r3.f6918g
            int r6 = r5.f6927c
            if (r6 == 0) goto L2f
            int r5 = r5.f6925a
            int r5 = r5 + r4
            goto L33
        L2f:
            androidx.viewpager2.widget.e$a r5 = r3.f6918g
            int r5 = r5.f6925a
        L33:
            r3.f6920i = r5
            int r6 = r3.f6919h
            if (r6 == r5) goto L4b
            r3.d(r5)
            goto L4b
        L3d:
            int r5 = r3.f6916e
            if (r5 != 0) goto L4b
            androidx.viewpager2.widget.e$a r5 = r3.f6918g
            int r5 = r5.f6925a
            if (r5 != r1) goto L48
            r5 = r2
        L48:
            r3.d(r5)
        L4b:
            androidx.viewpager2.widget.e$a r5 = r3.f6918g
            int r6 = r5.f6925a
            if (r6 != r1) goto L52
            r6 = r2
        L52:
            float r0 = r5.f6926b
            int r5 = r5.f6927c
            r3.c(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f6918g
            int r6 = r5.f6925a
            int r0 = r3.f6920i
            if (r6 == r0) goto L63
            if (r0 != r1) goto L71
        L63:
            int r5 = r5.f6927c
            if (r5 != 0) goto L71
            int r5 = r3.f6917f
            if (r5 == r4) goto L71
            r3.e(r2)
            r3.n()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double g() {
        q();
        a aVar = this.f6918g;
        return aVar.f6925a + aVar.f6926b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f6917f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f6924m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        if (this.f6917f == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        this.f6923l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        this.f6916e = i11;
        boolean z11 = false;
        this.f6924m = false;
        if (this.f6920i != i10) {
            z11 = true;
        }
        this.f6920i = i10;
        e(2);
        if (z11) {
            d(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ViewPager2.i iVar) {
        this.f6912a = iVar;
    }
}
