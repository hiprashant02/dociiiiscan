package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.g1;
import com.ironsource.b9;
import java.util.Map;
/* compiled from: ChangeBounds.java */
/* loaded from: classes.dex */
public class c extends m {
    private static final String[] M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> N = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> O = new C0759c(PointF.class, "topLeft");
    private static final Property<k, PointF> P = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> Q = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> R = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> S = new g(PointF.class, b9.h.L);
    private static z1.i T = new z1.i();
    private int[] J = new int[2];
    private boolean K = false;
    private boolean L = false;

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55496a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f55497b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f55498c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f55499d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f55496a = viewGroup;
            this.f55497b = bitmapDrawable;
            this.f55498c = view;
            this.f55499d = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.b(this.f55496a).b(this.f55497b);
            c0.g(this.f55498c, this.f55499d);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f55501a;

        b(Class cls, String str) {
            super(cls, str);
            this.f55501a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f55501a);
            Rect rect = this.f55501a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f55501a);
            this.f55501a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f55501a);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: z1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0759c extends Property<k, PointF> {
        C0759c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            c0.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f55502a;
        private k mViewBounds;

        h(k kVar) {
            this.f55502a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f55504a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f55505b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f55506c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f55507d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f55508e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f55509f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f55510g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f55505b = view;
            this.f55506c = rect;
            this.f55507d = i10;
            this.f55508e = i11;
            this.f55509f = i12;
            this.f55510g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f55504a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f55504a) {
                g1.w0(this.f55505b, this.f55506c);
                c0.f(this.f55505b, this.f55507d, this.f55508e, this.f55509f, this.f55510g);
            }
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    class j extends n {

        /* renamed from: a  reason: collision with root package name */
        boolean f55512a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55513b;

        j(ViewGroup viewGroup) {
            this.f55513b = viewGroup;
        }

        @Override // z1.m.f
        public void b(m mVar) {
            if (!this.f55512a) {
                z.c(this.f55513b, false);
            }
            mVar.S(this);
        }

        @Override // z1.n, z1.m.f
        public void c(m mVar) {
            z.c(this.f55513b, false);
        }

        @Override // z1.n, z1.m.f
        public void d(m mVar) {
            z.c(this.f55513b, true);
        }

        @Override // z1.n, z1.m.f
        public void e(m mVar) {
            z.c(this.f55513b, false);
            this.f55512a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f55515a;

        /* renamed from: b  reason: collision with root package name */
        private int f55516b;

        /* renamed from: c  reason: collision with root package name */
        private int f55517c;

        /* renamed from: d  reason: collision with root package name */
        private int f55518d;

        /* renamed from: e  reason: collision with root package name */
        private View f55519e;

        /* renamed from: f  reason: collision with root package name */
        private int f55520f;

        /* renamed from: g  reason: collision with root package name */
        private int f55521g;

        k(View view) {
            this.f55519e = view;
        }

        private void b() {
            c0.f(this.f55519e, this.f55515a, this.f55516b, this.f55517c, this.f55518d);
            this.f55520f = 0;
            this.f55521g = 0;
        }

        void a(PointF pointF) {
            this.f55517c = Math.round(pointF.x);
            this.f55518d = Math.round(pointF.y);
            int i10 = this.f55521g + 1;
            this.f55521g = i10;
            if (this.f55520f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f55515a = Math.round(pointF.x);
            this.f55516b = Math.round(pointF.y);
            int i10 = this.f55520f + 1;
            this.f55520f = i10;
            if (i10 == this.f55521g) {
                b();
            }
        }
    }

    private void g0(t tVar) {
        View view = tVar.f55629b;
        if (g1.T(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            tVar.f55628a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            tVar.f55628a.put("android:changeBounds:parent", tVar.f55629b.getParent());
            if (this.L) {
                tVar.f55629b.getLocationInWindow(this.J);
                tVar.f55628a.put("android:changeBounds:windowX", Integer.valueOf(this.J[0]));
                tVar.f55628a.put("android:changeBounds:windowY", Integer.valueOf(this.J[1]));
            }
            if (this.K) {
                tVar.f55628a.put("android:changeBounds:clip", g1.u(view));
            }
        }
    }

    private boolean h0(View view, View view2) {
        if (!this.L) {
            return true;
        }
        t w10 = w(view, true);
        if (w10 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == w10.f55629b) {
            return true;
        }
        return false;
    }

    @Override // z1.m
    public String[] G() {
        return M;
    }

    @Override // z1.m
    public void g(t tVar) {
        g0(tVar);
    }

    @Override // z1.m
    public void j(t tVar) {
        g0(tVar);
    }

    @Override // z1.m
    public Animator o(ViewGroup viewGroup, t tVar, t tVar2) {
        int i10;
        View view;
        ObjectAnimator a10;
        int i11;
        Rect rect;
        Rect rect2;
        ObjectAnimator objectAnimator;
        Animator c10;
        if (tVar != null && tVar2 != null) {
            Map<String, Object> map = tVar.f55628a;
            Map<String, Object> map2 = tVar2.f55628a;
            ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
            if (viewGroup2 != null && viewGroup3 != null) {
                View view2 = tVar2.f55629b;
                if (h0(viewGroup2, viewGroup3)) {
                    Rect rect3 = (Rect) tVar.f55628a.get("android:changeBounds:bounds");
                    Rect rect4 = (Rect) tVar2.f55628a.get("android:changeBounds:bounds");
                    int i12 = rect3.left;
                    int i13 = rect4.left;
                    int i14 = rect3.top;
                    int i15 = rect4.top;
                    int i16 = rect3.right;
                    int i17 = rect4.right;
                    int i18 = rect3.bottom;
                    int i19 = rect4.bottom;
                    int i20 = i16 - i12;
                    int i21 = i18 - i14;
                    int i22 = i17 - i13;
                    int i23 = i19 - i15;
                    Rect rect5 = (Rect) tVar.f55628a.get("android:changeBounds:clip");
                    Rect rect6 = (Rect) tVar2.f55628a.get("android:changeBounds:clip");
                    if ((i20 != 0 && i21 != 0) || (i22 != 0 && i23 != 0)) {
                        if (i12 == i13 && i14 == i15) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        if (i16 != i17 || i18 != i19) {
                            i10++;
                        }
                    } else {
                        i10 = 0;
                    }
                    if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
                        i10++;
                    }
                    if (i10 > 0) {
                        if (!this.K) {
                            view = view2;
                            c0.f(view, i12, i14, i16, i18);
                            if (i10 == 2) {
                                if (i20 == i22 && i21 == i23) {
                                    c10 = z1.f.a(view, S, y().a(i12, i14, i13, i15));
                                } else {
                                    k kVar = new k(view);
                                    ObjectAnimator a11 = z1.f.a(kVar, O, y().a(i12, i14, i13, i15));
                                    ObjectAnimator a12 = z1.f.a(kVar, P, y().a(i16, i18, i17, i19));
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(a11, a12);
                                    animatorSet.addListener(new h(kVar));
                                    c10 = animatorSet;
                                }
                            } else if (i12 == i13 && i14 == i15) {
                                c10 = z1.f.a(view, Q, y().a(i16, i18, i17, i19));
                            } else {
                                c10 = z1.f.a(view, R, y().a(i12, i14, i13, i15));
                            }
                        } else {
                            view = view2;
                            c0.f(view, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
                            if (i12 == i13 && i14 == i15) {
                                a10 = null;
                            } else {
                                a10 = z1.f.a(view, S, y().a(i12, i14, i13, i15));
                            }
                            if (rect5 == null) {
                                i11 = 0;
                                rect = new Rect(0, 0, i20, i21);
                            } else {
                                i11 = 0;
                                rect = rect5;
                            }
                            if (rect6 == null) {
                                rect2 = new Rect(i11, i11, i22, i23);
                            } else {
                                rect2 = rect6;
                            }
                            if (!rect.equals(rect2)) {
                                g1.w0(view, rect);
                                z1.i iVar = T;
                                Object[] objArr = new Object[2];
                                objArr[i11] = rect;
                                objArr[1] = rect2;
                                ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", iVar, objArr);
                                ofObject.addListener(new i(view, rect6, i13, i15, i17, i19));
                                objectAnimator = ofObject;
                            } else {
                                objectAnimator = null;
                            }
                            c10 = s.c(a10, objectAnimator);
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            z.c(viewGroup4, true);
                            a(new j(viewGroup4));
                        }
                        return c10;
                    }
                    return null;
                }
                int intValue = ((Integer) tVar.f55628a.get("android:changeBounds:windowX")).intValue();
                int intValue2 = ((Integer) tVar.f55628a.get("android:changeBounds:windowY")).intValue();
                int intValue3 = ((Integer) tVar2.f55628a.get("android:changeBounds:windowX")).intValue();
                int intValue4 = ((Integer) tVar2.f55628a.get("android:changeBounds:windowY")).intValue();
                if (intValue == intValue3 && intValue2 == intValue4) {
                    return null;
                }
                viewGroup.getLocationInWindow(this.J);
                Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(createBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
                float c11 = c0.c(view2);
                c0.g(view2, 0.0f);
                c0.b(viewGroup).a(bitmapDrawable);
                z1.g y10 = y();
                int[] iArr = this.J;
                int i24 = iArr[0];
                int i25 = iArr[1];
                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, z1.h.a(N, y10.a(intValue - i24, intValue2 - i25, intValue3 - i24, intValue4 - i25)));
                ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c11));
                return ofPropertyValuesHolder;
            }
            return null;
        }
        return null;
    }
}
