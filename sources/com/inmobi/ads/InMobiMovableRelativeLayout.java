package com.inmobi.ads;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.media.C0954k5;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class InMobiMovableRelativeLayout extends RelativeLayout {
    public static final C0954k5 Companion = new C0954k5();

    /* renamed from: a  reason: collision with root package name */
    public WeakReference f21246a;

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup.LayoutParams f21247b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21248c;

    /* renamed from: d  reason: collision with root package name */
    public float f21249d;

    /* renamed from: e  reason: collision with root package name */
    public float f21250e;

    public InMobiMovableRelativeLayout(Context context) {
        super(context);
        this.f21246a = new WeakReference(null);
        this.f21248c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    private final void setParentView(ViewGroup viewGroup) {
        this.f21246a = new WeakReference(viewGroup);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        r.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        setParentView((ViewGroup) parent);
        if (this.f21247b == null) {
            this.f21247b = getLayoutParams();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setParentView(null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        ViewGroup viewGroup;
        r.g(ev, "ev");
        if (this.f21248c) {
            float rawX = ev.getRawX();
            float rawY = ev.getRawY();
            int action = ev.getAction();
            if (action != 0) {
                if (action == 2 && (viewGroup = (ViewGroup) this.f21246a.get()) != null) {
                    int left = (int) (getLeft() + (rawX - this.f21249d));
                    int top = (int) (getTop() + (rawY - this.f21250e));
                    int paddingLeft = viewGroup.getPaddingLeft();
                    int paddingTop = viewGroup.getPaddingTop();
                    int width = viewGroup.getWidth() - viewGroup.getPaddingRight();
                    int height = viewGroup.getHeight() - viewGroup.getPaddingBottom();
                    int max = Math.max(paddingLeft, Math.min(left, width - getWidth()));
                    int max2 = Math.max(paddingTop, Math.min(top, height - getHeight()));
                    layout(max, max2, getWidth() + max, getHeight() + max2);
                    this.f21249d = rawX;
                    this.f21250e = rawY;
                }
            } else {
                this.f21249d = rawX;
                this.f21250e = rawY;
            }
        }
        return super.onInterceptTouchEvent(ev);
    }

    public final void resetPosition() {
        setLayoutParams(this.f21247b);
    }

    public final void setIsMovable(boolean z10) {
        this.f21248c = z10;
    }

    public InMobiMovableRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21246a = new WeakReference(null);
        this.f21248c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    public InMobiMovableRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21246a = new WeakReference(null);
        this.f21248c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }
}
