package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
import z1.m;
/* compiled from: Visibility.java */
/* loaded from: classes.dex */
public abstract class p0 extends m {
    private static final String[] K = {"android:visibility:visibility", "android:visibility:parent"};
    private int J = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Visibility.java */
    /* loaded from: classes.dex */
    public class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55604a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f55605b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f55606c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f55604a = viewGroup;
            this.f55605b = view;
            this.f55606c = view2;
        }

        @Override // z1.m.f
        public void b(m mVar) {
            this.f55606c.setTag(R$id.save_overlay_view, null);
            z.a(this.f55604a).d(this.f55605b);
            mVar.S(this);
        }

        @Override // z1.n, z1.m.f
        public void c(m mVar) {
            z.a(this.f55604a).d(this.f55605b);
        }

        @Override // z1.n, z1.m.f
        public void d(m mVar) {
            if (this.f55605b.getParent() == null) {
                z.a(this.f55604a).c(this.f55605b);
            } else {
                p0.this.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Visibility.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f55614a;

        /* renamed from: b  reason: collision with root package name */
        boolean f55615b;

        /* renamed from: c  reason: collision with root package name */
        int f55616c;

        /* renamed from: d  reason: collision with root package name */
        int f55617d;

        /* renamed from: e  reason: collision with root package name */
        ViewGroup f55618e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f55619f;

        c() {
        }
    }

    private void g0(t tVar) {
        tVar.f55628a.put("android:visibility:visibility", Integer.valueOf(tVar.f55629b.getVisibility()));
        tVar.f55628a.put("android:visibility:parent", tVar.f55629b.getParent());
        int[] iArr = new int[2];
        tVar.f55629b.getLocationOnScreen(iArr);
        tVar.f55628a.put("android:visibility:screenLocation", iArr);
    }

    private c h0(t tVar, t tVar2) {
        c cVar = new c();
        cVar.f55614a = false;
        cVar.f55615b = false;
        if (tVar != null && tVar.f55628a.containsKey("android:visibility:visibility")) {
            cVar.f55616c = ((Integer) tVar.f55628a.get("android:visibility:visibility")).intValue();
            cVar.f55618e = (ViewGroup) tVar.f55628a.get("android:visibility:parent");
        } else {
            cVar.f55616c = -1;
            cVar.f55618e = null;
        }
        if (tVar2 != null && tVar2.f55628a.containsKey("android:visibility:visibility")) {
            cVar.f55617d = ((Integer) tVar2.f55628a.get("android:visibility:visibility")).intValue();
            cVar.f55619f = (ViewGroup) tVar2.f55628a.get("android:visibility:parent");
        } else {
            cVar.f55617d = -1;
            cVar.f55619f = null;
        }
        if (tVar != null && tVar2 != null) {
            int i10 = cVar.f55616c;
            int i11 = cVar.f55617d;
            if (i10 == i11 && cVar.f55618e == cVar.f55619f) {
                return cVar;
            }
            if (i10 != i11) {
                if (i10 == 0) {
                    cVar.f55615b = false;
                    cVar.f55614a = true;
                } else if (i11 == 0) {
                    cVar.f55615b = true;
                    cVar.f55614a = true;
                }
            } else if (cVar.f55619f == null) {
                cVar.f55615b = false;
                cVar.f55614a = true;
            } else if (cVar.f55618e == null) {
                cVar.f55615b = true;
                cVar.f55614a = true;
            }
        } else if (tVar == null && cVar.f55617d == 0) {
            cVar.f55615b = true;
            cVar.f55614a = true;
        } else if (tVar2 == null && cVar.f55616c == 0) {
            cVar.f55615b = false;
            cVar.f55614a = true;
        }
        return cVar;
    }

    @Override // z1.m
    public String[] G() {
        return K;
    }

    @Override // z1.m
    public boolean I(t tVar, t tVar2) {
        if (tVar == null && tVar2 == null) {
            return false;
        }
        if (tVar != null && tVar2 != null && tVar2.f55628a.containsKey("android:visibility:visibility") != tVar.f55628a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c h02 = h0(tVar, tVar2);
        if (!h02.f55614a) {
            return false;
        }
        if (h02.f55616c != 0 && h02.f55617d != 0) {
            return false;
        }
        return true;
    }

    @Override // z1.m
    public void g(t tVar) {
        g0(tVar);
    }

    public abstract Animator i0(ViewGroup viewGroup, View view, t tVar, t tVar2);

    @Override // z1.m
    public void j(t tVar) {
        g0(tVar);
    }

    public Animator j0(ViewGroup viewGroup, t tVar, int i10, t tVar2, int i11) {
        if ((this.J & 1) != 1 || tVar2 == null) {
            return null;
        }
        if (tVar == null) {
            View view = (View) tVar2.f55629b.getParent();
            if (h0(w(view, false), H(view, false)).f55614a) {
                return null;
            }
        }
        return i0(viewGroup, tVar2.f55629b, tVar, tVar2);
    }

    public abstract Animator k0(ViewGroup viewGroup, View view, t tVar, t tVar2);

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
        if (r17.f55581v != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator l0(android.view.ViewGroup r18, z1.t r19, int r20, z1.t r21, int r22) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.p0.l0(android.view.ViewGroup, z1.t, int, z1.t, int):android.animation.Animator");
    }

    public void m0(int i10) {
        if ((i10 & (-4)) == 0) {
            this.J = i10;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // z1.m
    public Animator o(ViewGroup viewGroup, t tVar, t tVar2) {
        c h02 = h0(tVar, tVar2);
        if (h02.f55614a) {
            if (h02.f55618e != null || h02.f55619f != null) {
                if (h02.f55615b) {
                    return j0(viewGroup, tVar, h02.f55616c, tVar2, h02.f55617d);
                }
                return l0(viewGroup, tVar, h02.f55616c, tVar2, h02.f55617d);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Visibility.java */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements m.f {

        /* renamed from: a  reason: collision with root package name */
        private final View f55608a;

        /* renamed from: b  reason: collision with root package name */
        private final int f55609b;

        /* renamed from: c  reason: collision with root package name */
        private final ViewGroup f55610c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f55611d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f55612e;

        /* renamed from: f  reason: collision with root package name */
        boolean f55613f = false;

        b(View view, int i10, boolean z10) {
            this.f55608a = view;
            this.f55609b = i10;
            this.f55610c = (ViewGroup) view.getParent();
            this.f55611d = z10;
            g(true);
        }

        private void f() {
            if (!this.f55613f) {
                c0.h(this.f55608a, this.f55609b);
                ViewGroup viewGroup = this.f55610c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z10) {
            ViewGroup viewGroup;
            if (this.f55611d && this.f55612e != z10 && (viewGroup = this.f55610c) != null) {
                this.f55612e = z10;
                z.c(viewGroup, z10);
            }
        }

        @Override // z1.m.f
        public void b(m mVar) {
            f();
            mVar.S(this);
        }

        @Override // z1.m.f
        public void c(m mVar) {
            g(false);
        }

        @Override // z1.m.f
        public void d(m mVar) {
            g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f55613f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f55613f) {
                c0.h(this.f55608a, this.f55609b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f55613f) {
                c0.h(this.f55608a, 0);
            }
        }

        @Override // z1.m.f
        public void a(m mVar) {
        }

        @Override // z1.m.f
        public void e(m mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
