package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import b1.c;
/* loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    b1.c f16771a;

    /* renamed from: b  reason: collision with root package name */
    c f16772b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f16773c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f16774d;

    /* renamed from: f  reason: collision with root package name */
    private boolean f16776f;

    /* renamed from: e  reason: collision with root package name */
    private float f16775e = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    int f16777g = 2;

    /* renamed from: h  reason: collision with root package name */
    float f16778h = 0.5f;

    /* renamed from: i  reason: collision with root package name */
    float f16779i = 0.0f;

    /* renamed from: j  reason: collision with root package name */
    float f16780j = 0.5f;

    /* renamed from: k  reason: collision with root package name */
    private final c.AbstractC0113c f16781k = new a();

    /* loaded from: classes3.dex */
    class a extends c.AbstractC0113c {

        /* renamed from: a  reason: collision with root package name */
        private int f16782a;

        /* renamed from: b  reason: collision with root package name */
        private int f16783b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            boolean z10;
            int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
            if (i10 != 0) {
                if (g1.B(view) == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int i11 = SwipeDismissBehavior.this.f16777g;
                if (i11 == 2) {
                    return true;
                }
                if (i11 == 0) {
                    if (z10) {
                        if (f10 >= 0.0f) {
                            return false;
                        }
                    } else if (i10 <= 0) {
                        return false;
                    }
                    return true;
                } else if (i11 != 1) {
                    return false;
                } else {
                    if (z10) {
                        if (i10 <= 0) {
                            return false;
                        }
                    } else if (f10 >= 0.0f) {
                        return false;
                    }
                    return true;
                }
            }
            if (Math.abs(view.getLeft() - this.f16782a) < Math.round(view.getWidth() * SwipeDismissBehavior.this.f16778h)) {
                return false;
            }
            return true;
        }

        @Override // b1.c.AbstractC0113c
        public int a(View view, int i10, int i11) {
            boolean z10;
            int width;
            int width2;
            int width3;
            if (g1.B(view) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i12 = SwipeDismissBehavior.this.f16777g;
            if (i12 == 0) {
                if (z10) {
                    width = this.f16782a - view.getWidth();
                    width2 = this.f16782a;
                } else {
                    width = this.f16782a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 == 1) {
                if (z10) {
                    width = this.f16782a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                } else {
                    width = this.f16782a - view.getWidth();
                    width2 = this.f16782a;
                }
            } else {
                width = this.f16782a - view.getWidth();
                width2 = view.getWidth() + this.f16782a;
            }
            return SwipeDismissBehavior.d(width, i10, width2);
        }

        @Override // b1.c.AbstractC0113c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // b1.c.AbstractC0113c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // b1.c.AbstractC0113c
        public void i(View view, int i10) {
            this.f16783b = i10;
            this.f16782a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f16774d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f16774d = false;
            }
        }

        @Override // b1.c.AbstractC0113c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f16772b;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // b1.c.AbstractC0113c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f16779i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f16780j;
            float abs = Math.abs(i10 - this.f16782a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.c(0.0f, 1.0f - SwipeDismissBehavior.f(width, width2, abs), 1.0f));
            }
        }

        @Override // b1.c.AbstractC0113c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            c cVar;
            this.f16783b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f16782a;
                    if (left >= i11) {
                        i10 = i11 + width;
                        z10 = true;
                    }
                }
                i10 = this.f16782a - width;
                z10 = true;
            } else {
                i10 = this.f16782a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f16771a.O(i10, view.getTop())) {
                g1.h0(view, new d(view, z10));
            } else if (z10 && (cVar = SwipeDismissBehavior.this.f16772b) != null) {
                cVar.a(view);
            }
        }

        @Override // b1.c.AbstractC0113c
        public boolean m(View view, int i10) {
            int i11 = this.f16783b;
            if ((i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.b(view)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b implements b0 {
        b() {
        }

        @Override // androidx.core.view.accessibility.b0
        public boolean a(View view, b0.a aVar) {
            boolean z10;
            boolean z11 = false;
            if (!SwipeDismissBehavior.this.b(view)) {
                return false;
            }
            if (g1.B(view) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i10 = SwipeDismissBehavior.this.f16777g;
            if ((i10 == 0 && z10) || (i10 == 1 && !z10)) {
                z11 = true;
            }
            int width = view.getWidth();
            if (z11) {
                width = -width;
            }
            g1.Z(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f16772b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(View view);

        void b(int i10);
    }

    /* loaded from: classes3.dex */
    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final View f16786a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f16787b;

        d(View view, boolean z10) {
            this.f16786a = view;
            this.f16787b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            b1.c cVar2 = SwipeDismissBehavior.this.f16771a;
            if (cVar2 != null && cVar2.m(true)) {
                g1.h0(this.f16786a, this);
            } else if (this.f16787b && (cVar = SwipeDismissBehavior.this.f16772b) != null) {
                cVar.a(this.f16786a);
            }
        }
    }

    static float c(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int d(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void e(ViewGroup viewGroup) {
        b1.c o10;
        if (this.f16771a == null) {
            if (this.f16776f) {
                o10 = b1.c.n(viewGroup, this.f16775e, this.f16781k);
            } else {
                o10 = b1.c.o(viewGroup, this.f16781k);
            }
            this.f16771a = o10;
        }
    }

    static float f(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void k(View view) {
        g1.j0(view, 1048576);
        if (b(view)) {
            g1.l0(view, y.a.f4835y, null, new b());
        }
    }

    public boolean b(View view) {
        return true;
    }

    public void g(float f10) {
        this.f16780j = c(0.0f, f10, 1.0f);
    }

    public void h(c cVar) {
        this.f16772b = cVar;
    }

    public void i(float f10) {
        this.f16779i = c(0.0f, f10, 1.0f);
    }

    public void j(int i10) {
        this.f16777g = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10 = this.f16773c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f16773c = false;
            }
        } else {
            z10 = coordinatorLayout.B(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f16773c = z10;
        }
        if (!z10) {
            return false;
        }
        e(coordinatorLayout);
        if (!this.f16774d && this.f16771a.P(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        boolean onLayoutChild = super.onLayoutChild(coordinatorLayout, v10, i10);
        if (g1.z(v10) == 0) {
            g1.A0(v10, 1);
            k(v10);
        }
        return onLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (this.f16771a != null) {
            if (!this.f16774d || motionEvent.getActionMasked() != 3) {
                this.f16771a.F(motionEvent);
                return true;
            }
            return true;
        }
        return false;
    }
}
