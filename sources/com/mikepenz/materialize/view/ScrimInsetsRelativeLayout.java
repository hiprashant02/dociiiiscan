package com.mikepenz.materialize.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.a1;
import androidx.core.view.g1;
import androidx.core.view.t3;
import com.mikepenz.materialize.R$style;
import com.mikepenz.materialize.R$styleable;
import th.b;
/* loaded from: classes2.dex */
public class ScrimInsetsRelativeLayout extends RelativeLayout implements th.a {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f40277a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f40278b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f40279c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40280d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f40281e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40282f;

    /* loaded from: classes2.dex */
    class a implements a1 {
        a() {
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            boolean z10;
            if (ScrimInsetsRelativeLayout.this.f40278b == null) {
                ScrimInsetsRelativeLayout.this.f40278b = new Rect();
            }
            ScrimInsetsRelativeLayout.this.f40278b.set(t3Var.j(), t3Var.l(), t3Var.k(), t3Var.i());
            ScrimInsetsRelativeLayout scrimInsetsRelativeLayout = ScrimInsetsRelativeLayout.this;
            if (scrimInsetsRelativeLayout.f40277a == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            scrimInsetsRelativeLayout.setWillNotDraw(z10);
            g1.g0(ScrimInsetsRelativeLayout.this);
            ScrimInsetsRelativeLayout.d(ScrimInsetsRelativeLayout.this);
            return t3Var.c();
        }
    }

    public ScrimInsetsRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ b d(ScrimInsetsRelativeLayout scrimInsetsRelativeLayout) {
        scrimInsetsRelativeLayout.getClass();
        return null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f40278b != null && this.f40277a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (!this.f40282f) {
                Rect rect = this.f40278b;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.left = 0;
            }
            if (this.f40280d) {
                this.f40279c.set(0, 0, width, this.f40278b.top);
                this.f40277a.setBounds(this.f40279c);
                this.f40277a.draw(canvas);
            }
            if (this.f40281e) {
                this.f40279c.set(0, height - this.f40278b.bottom, width, height);
                this.f40277a.setBounds(this.f40279c);
                this.f40277a.draw(canvas);
            }
            Rect rect2 = this.f40279c;
            Rect rect3 = this.f40278b;
            rect2.set(0, rect3.top, rect3.left, height - rect3.bottom);
            this.f40277a.setBounds(this.f40279c);
            this.f40277a.draw(canvas);
            Rect rect4 = this.f40279c;
            Rect rect5 = this.f40278b;
            rect4.set(width - rect5.right, rect5.top, width, height - rect5.bottom);
            this.f40277a.setBounds(this.f40279c);
            this.f40277a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    public Drawable getInsetForeground() {
        return this.f40277a;
    }

    public b getOnInsetsCallback() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f40277a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f40277a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setInsetForeground(Drawable drawable) {
        this.f40277a = drawable;
    }

    @Override // th.a
    public void setSystemUIVisible(boolean z10) {
        this.f40282f = z10;
    }

    @Override // th.a
    public void setTintNavigationBar(boolean z10) {
        this.f40281e = z10;
    }

    @Override // th.a
    public void setTintStatusBar(boolean z10) {
        this.f40280d = z10;
    }

    public ScrimInsetsRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40279c = new Rect();
        this.f40280d = true;
        this.f40281e = true;
        this.f40282f = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrimInsetsRelativeLayout, i10, R$style.Widget_Materialize_ScrimInsetsRelativeLayout);
        this.f40277a = obtainStyledAttributes.getDrawable(R$styleable.ScrimInsetsRelativeLayout_sirl_insetForeground);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        g1.D0(this, new a());
    }

    @Override // th.a
    public void setInsetForeground(int i10) {
        this.f40277a = new ColorDrawable(i10);
    }

    @Override // th.a
    public ViewGroup getView() {
        return this;
    }

    public void setOnInsetsCallback(b bVar) {
    }
}
