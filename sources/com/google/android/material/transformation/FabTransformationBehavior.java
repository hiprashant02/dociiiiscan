package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import com.google.android.material.R$id;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
import ta.h;
import ta.i;
import ta.j;
import ya.d;
@Deprecated
/* loaded from: classes3.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    private final Rect f18092c;

    /* renamed from: d  reason: collision with root package name */
    private final RectF f18093d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f18094e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f18095f;

    /* renamed from: g  reason: collision with root package name */
    private float f18096g;

    /* renamed from: h  reason: collision with root package name */
    private float f18097h;

    /* loaded from: classes3.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f18098a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f18099b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f18100c;

        a(boolean z10, View view, View view2) {
            this.f18098a = z10;
            this.f18099b = view;
            this.f18100c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f18098a) {
                this.f18099b.setVisibility(4);
                this.f18100c.setAlpha(1.0f);
                this.f18100c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f18098a) {
                this.f18099b.setVisibility(0);
                this.f18100c.setAlpha(0.0f);
                this.f18100c.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f18102a;

        b(View view) {
            this.f18102a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f18102a.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ya.d f18104a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Drawable f18105b;

        c(ya.d dVar, Drawable drawable) {
            this.f18104a = dVar;
            this.f18105b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18104a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18104a.setCircularRevealOverlayDrawable(this.f18105b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ya.d f18107a;

        d(ya.d dVar) {
            this.f18107a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.e revealInfo = this.f18107a.getRevealInfo();
            revealInfo.f55184c = Float.MAX_VALUE;
            this.f18107a.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public h f18109a;

        /* renamed from: b  reason: collision with root package name */
        public j f18110b;
    }

    public FabTransformationBehavior() {
        this.f18092c = new Rect();
        this.f18093d = new RectF();
        this.f18094e = new RectF();
        this.f18095f = new int[2];
    }

    private ViewGroup B(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    private ViewGroup g(View view) {
        View findViewById = view.findViewById(R$id.mtrl_child_content_container);
        if (findViewById != null) {
            return B(findViewById);
        }
        if (!(view instanceof ob.b) && !(view instanceof ob.a)) {
            return B(view);
        }
        return B(((ViewGroup) view).getChildAt(0));
    }

    private void h(View view, e eVar, i iVar, i iVar2, float f10, float f11, float f12, float f13, RectF rectF) {
        float o10 = o(eVar, iVar, f10, f12);
        float o11 = o(eVar, iVar2, f11, f13);
        Rect rect = this.f18092c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f18093d;
        rectF2.set(rect);
        RectF rectF3 = this.f18094e;
        p(view, rectF3);
        rectF3.offset(o10, o11);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void i(View view, RectF rectF) {
        p(view, rectF);
        rectF.offset(this.f18096g, this.f18097h);
    }

    private Pair<i, i> j(float f10, float f11, boolean z10, e eVar) {
        i e10;
        i e11;
        int i10;
        if (f10 != 0.0f && f11 != 0.0f) {
            if ((z10 && f11 < 0.0f) || (!z10 && i10 > 0)) {
                e10 = eVar.f18109a.e("translationXCurveUpwards");
                e11 = eVar.f18109a.e("translationYCurveUpwards");
            } else {
                e10 = eVar.f18109a.e("translationXCurveDownwards");
                e11 = eVar.f18109a.e("translationYCurveDownwards");
            }
        } else {
            e10 = eVar.f18109a.e("translationXLinear");
            e11 = eVar.f18109a.e("translationYLinear");
        }
        return new Pair<>(e10, e11);
    }

    private float k(View view, View view2, j jVar) {
        RectF rectF = this.f18093d;
        RectF rectF2 = this.f18094e;
        i(view, rectF);
        p(view2, rectF2);
        rectF2.offset(-m(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float l(View view, View view2, j jVar) {
        RectF rectF = this.f18093d;
        RectF rectF2 = this.f18094e;
        i(view, rectF);
        p(view2, rectF2);
        rectF2.offset(0.0f, -n(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float m(View view, View view2, j jVar) {
        float centerX;
        float centerX2;
        float f10;
        RectF rectF = this.f18093d;
        RectF rectF2 = this.f18094e;
        i(view, rectF);
        p(view2, rectF2);
        int i10 = jVar.f52971a & 7;
        if (i10 != 1) {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = 0.0f;
                    return f10 + jVar.f52972b;
                }
                centerX = rectF2.right;
                centerX2 = rectF.right;
            } else {
                centerX = rectF2.left;
                centerX2 = rectF.left;
            }
        } else {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        }
        f10 = centerX - centerX2;
        return f10 + jVar.f52972b;
    }

    private float n(View view, View view2, j jVar) {
        float centerY;
        float centerY2;
        float f10;
        RectF rectF = this.f18093d;
        RectF rectF2 = this.f18094e;
        i(view, rectF);
        p(view2, rectF2);
        int i10 = jVar.f52971a & 112;
        if (i10 != 16) {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = 0.0f;
                    return f10 + jVar.f52973c;
                }
                centerY = rectF2.bottom;
                centerY2 = rectF.bottom;
            } else {
                centerY = rectF2.top;
                centerY2 = rectF.top;
            }
        } else {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        }
        f10 = centerY - centerY2;
        return f10 + jVar.f52973c;
    }

    private float o(e eVar, i iVar, float f10, float f11) {
        long c10 = iVar.c();
        long d10 = iVar.d();
        i e10 = eVar.f18109a.e("expansion");
        return ta.a.a(f10, f11, iVar.e().getInterpolation(((float) (((e10.c() + e10.d()) + 17) - c10)) / ((float) d10)));
    }

    private void p(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f18095f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void q(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup g10;
        ObjectAnimator ofFloat;
        if (!(view2 instanceof ViewGroup)) {
            return;
        }
        if (((view2 instanceof ya.d) && ya.c.f55177a == 0) || (g10 = g(view2)) == null) {
            return;
        }
        if (z10) {
            if (!z11) {
                ta.d.f52957a.set(g10, Float.valueOf(0.0f));
            }
            ofFloat = ObjectAnimator.ofFloat(g10, ta.d.f52957a, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(g10, ta.d.f52957a, 0.0f);
        }
        eVar.f18109a.e("contentFade").a(ofFloat);
        list.add(ofFloat);
    }

    private void r(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof ya.d)) {
            return;
        }
        ya.d dVar = (ya.d) view2;
        int z12 = z(view);
        int i10 = 16777215 & z12;
        if (z10) {
            if (!z11) {
                dVar.setCircularRevealScrimColor(z12);
            }
            ofInt = ObjectAnimator.ofInt(dVar, d.C0755d.f55181a, i10);
        } else {
            ofInt = ObjectAnimator.ofInt(dVar, d.C0755d.f55181a, z12);
        }
        ofInt.setEvaluator(ta.c.b());
        eVar.f18109a.e(b9.h.S).a(ofInt);
        list.add(ofInt);
    }

    private void s(View view, View view2, boolean z10, e eVar, List<Animator> list) {
        float m10 = m(view, view2, eVar.f18110b);
        float n10 = n(view, view2, eVar.f18110b);
        Pair<i, i> j10 = j(m10, n10, z10, eVar);
        i iVar = (i) j10.first;
        i iVar2 = (i) j10.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z10) {
            m10 = this.f18096g;
        }
        fArr[0] = m10;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z10) {
            n10 = this.f18097h;
        }
        fArr2[0] = n10;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, fArr2);
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private void t(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float w10 = g1.w(view2) - g1.w(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-w10);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -w10);
        }
        eVar.f18109a.e("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    private void u(View view, View view2, boolean z10, boolean z11, e eVar, float f10, float f11, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (!(view2 instanceof ya.d)) {
            return;
        }
        ya.d dVar = (ya.d) view2;
        float k10 = k(view, view2, eVar.f18110b);
        float l10 = l(view, view2, eVar.f18110b);
        ((FloatingActionButton) view).h(this.f18092c);
        float width = this.f18092c.width() / 2.0f;
        i e10 = eVar.f18109a.e("expansion");
        if (z10) {
            if (!z11) {
                dVar.setRevealInfo(new d.e(k10, l10, width));
            }
            if (z11) {
                width = dVar.getRevealInfo().f55184c;
            }
            animator = ya.a.a(dVar, k10, l10, fb.a.b(k10, l10, 0.0f, 0.0f, f10, f11));
            animator.addListener(new d(dVar));
            x(view2, e10.c(), (int) k10, (int) l10, width, list);
        } else {
            float f12 = dVar.getRevealInfo().f55184c;
            Animator a10 = ya.a.a(dVar, k10, l10, width);
            int i10 = (int) k10;
            int i11 = (int) l10;
            x(view2, e10.c(), i10, i11, f12, list);
            w(view2, e10.c(), e10.d(), eVar.f18109a.f(), i10, i11, width, list);
            animator = a10;
        }
        e10.a(animator);
        list.add(animator);
        list2.add(ya.a.b(dVar));
    }

    private void v(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof ya.d) && (view instanceof ImageView)) {
            ya.d dVar = (ya.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                }
                ofInt = ObjectAnimator.ofInt(drawable, ta.e.f52958b, 0);
            } else {
                ofInt = ObjectAnimator.ofInt(drawable, ta.e.f52958b, LoaderCallbackInterface.INIT_FAILED);
            }
            ofInt.addUpdateListener(new b(view2));
            eVar.f18109a.e("iconFade").a(ofInt);
            list.add(ofInt);
            list2.add(new c(dVar, drawable));
        }
    }

    private void w(View view, long j10, long j11, long j12, int i10, int i11, float f10, List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(j13);
            createCircularReveal.setDuration(j12 - j13);
            list.add(createCircularReveal);
        }
    }

    private void x(View view, long j10, int i10, int i11, float f10, List<Animator> list) {
        if (j10 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j10);
            list.add(createCircularReveal);
        }
    }

    private void y(View view, View view2, boolean z10, boolean z11, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float m10 = m(view, view2, eVar.f18110b);
        float n10 = n(view, view2, eVar.f18110b);
        Pair<i, i> j10 = j(m10, n10, z10, eVar);
        i iVar = (i) j10.first;
        i iVar2 = (i) j10.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-m10);
                view2.setTranslationY(-n10);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            h(view2, eVar, iVar, iVar2, -m10, -n10, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -m10);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -n10);
        }
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private int z(View view) {
        ColorStateList s10 = g1.s(view);
        if (s10 != null) {
            return s10.getColorForState(view.getDrawableState(), s10.getDefaultColor());
        }
        return 0;
    }

    protected abstract e A(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet f(View view, View view2, boolean z10, boolean z11) {
        e A = A(view2.getContext(), z10);
        if (z10) {
            this.f18096g = view.getTranslationX();
            this.f18097h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        t(view, view2, z10, z11, A, arrayList, arrayList2);
        RectF rectF = this.f18093d;
        y(view, view2, z10, z11, A, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        s(view, view2, z10, A, arrayList);
        v(view, view2, z10, z11, A, arrayList, arrayList2);
        u(view, view2, z10, z11, A, width, height, arrayList, arrayList2);
        r(view, view2, z10, z11, A, arrayList, arrayList2);
        q(view, view2, z10, z11, A, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        ta.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener(arrayList2.get(i10));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            if (!(view2 instanceof FloatingActionButton)) {
                return false;
            }
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint != 0 && expandedComponentIdHint != view.getId()) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onAttachedToLayoutParams(CoordinatorLayout.f fVar) {
        if (fVar.f4389h == 0) {
            fVar.f4389h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18092c = new Rect();
        this.f18093d = new RectF();
        this.f18094e = new RectF();
        this.f18095f = new int[2];
    }
}
