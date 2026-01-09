package com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a;
import g7.c;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class TouchFocusView extends View implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f14054a;

    /* renamed from: b  reason: collision with root package name */
    private c f14055b;

    /* renamed from: c  reason: collision with root package name */
    private float f14056c;

    /* renamed from: d  reason: collision with root package name */
    private int f14057d;

    /* renamed from: e  reason: collision with root package name */
    private float f14058e;

    /* renamed from: f  reason: collision with root package name */
    private Animator f14059f;

    /* renamed from: g  reason: collision with root package name */
    private ArgbEvaluator f14060g;

    /* renamed from: h  reason: collision with root package name */
    float f14061h;

    /* renamed from: i  reason: collision with root package name */
    float f14062i;

    public TouchFocusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14061h = 0.0f;
        this.f14062i = 0.0f;
        this.f14056c = getResources().getDisplayMetrics().density;
        this.f14059f = null;
        this.f14060g = new ArgbEvaluator();
        Paint paint = new Paint();
        this.f14054a = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
    }

    private void b(c cVar) {
        Animator animator = this.f14059f;
        if (animator != null) {
            animator.cancel();
        }
        this.f14055b = cVar;
        this.f14058e = 1.0f;
        this.f14057d = -1;
        invalidate();
    }

    private synchronized void c(MotionEvent motionEvent, int i10, int i11) {
        int round = Math.round(this.f14056c * 50.0f);
        ArrayList arrayList = new ArrayList();
        c J = c.J((int) (motionEvent.getX() - (round / 6)), (int) (motionEvent.getY() - (round / 6)), (int) (motionEvent.getX() + (round / 6)), (int) (motionEvent.getY() + (round / 6)));
        float f10 = i10;
        float f11 = i11;
        c J2 = c.J(((J.o() * 2000.0f) / f10) - 1000.0f, ((J.B() * 2000.0f) / f11) - 1000.0f, ((J.p() * 2000.0f) / f10) - 1000.0f, ((J.j() * 2000.0f) / f11) - 1000.0f);
        arrayList.add(new Camera.Area(J2.A(), 1000));
        b(J);
        a g10 = a.g();
        if (g10 != null) {
            g10.i(this);
            g10.j(arrayList);
        }
        J.N();
        J2.N();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a.b
    public void a(boolean z10, a aVar) {
        Animator animator = this.f14059f;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "focusAlpha", getFocusAlpha(), 0.0f));
        animatorSet3.setStartDelay(500L);
        animatorSet3.setDuration(100L);
        animatorSet.playSequentially(animatorSet2, animatorSet3);
        this.f14059f = animatorSet;
        animatorSet.start();
    }

    @Deprecated
    public float getFocusAlpha() {
        return this.f14058e;
    }

    protected int getFocusColor() {
        return this.f14057d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        c(motionEvent, getMeasuredWidth(), getMeasuredHeight());
        if (motionEvent.getAction() == 0) {
            this.f14061h = motionEvent.getX();
            this.f14062i = motionEvent.getY();
            invalidate();
        }
        return onTouchEvent;
    }

    @Deprecated
    public void setFocusAlpha(float f10) {
        this.f14058e = f10;
        invalidate();
    }

    @Deprecated
    protected void setFocusColor(int i10) {
        this.f14057d = i10;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }
}
