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
import android.widget.FrameLayout;
import androidx.core.view.a1;
import androidx.core.view.g1;
import androidx.core.view.t3;
import com.mikepenz.materialize.R$style;
import com.mikepenz.materialize.R$styleable;
import th.b;
/* loaded from: classes2.dex */
public class ScrimInsetsFrameLayout extends FrameLayout implements th.a {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f40270a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f40271b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f40272c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40273d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f40274e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40275f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements a1 {
        a() {
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            boolean z10;
            if (ScrimInsetsFrameLayout.this.f40271b == null) {
                ScrimInsetsFrameLayout.this.f40271b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f40271b.set(t3Var.j(), t3Var.l(), t3Var.k(), t3Var.i());
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f40270a == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            scrimInsetsFrameLayout.setWillNotDraw(z10);
            g1.g0(ScrimInsetsFrameLayout.this);
            ScrimInsetsFrameLayout.d(ScrimInsetsFrameLayout.this);
            return t3Var.c();
        }
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40272c = new Rect();
        this.f40273d = true;
        this.f40274e = true;
        this.f40275f = true;
        e(context, attributeSet, 0);
    }

    static /* synthetic */ b d(ScrimInsetsFrameLayout scrimInsetsFrameLayout) {
        scrimInsetsFrameLayout.getClass();
        return null;
    }

    private void e(Context context, AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrimInsetsView, i10, R$style.Widget_Materialize_ScrimInsetsRelativeLayout);
        this.f40270a = obtainStyledAttributes.getDrawable(R$styleable.ScrimInsetsView_siv_insetForeground);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        g1.D0(this, new a());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f40271b != null && this.f40270a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (!this.f40275f) {
                Rect rect = this.f40271b;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.left = 0;
            }
            if (this.f40273d) {
                this.f40272c.set(0, 0, width, this.f40271b.top);
                this.f40270a.setBounds(this.f40272c);
                this.f40270a.draw(canvas);
            }
            if (this.f40274e) {
                this.f40272c.set(0, height - this.f40271b.bottom, width, height);
                this.f40270a.setBounds(this.f40272c);
                this.f40270a.draw(canvas);
            }
            Rect rect2 = this.f40272c;
            Rect rect3 = this.f40271b;
            rect2.set(0, rect3.top, rect3.left, height - rect3.bottom);
            this.f40270a.setBounds(this.f40272c);
            this.f40270a.draw(canvas);
            Rect rect4 = this.f40272c;
            Rect rect5 = this.f40271b;
            rect4.set(width - rect5.right, rect5.top, width, height - rect5.bottom);
            this.f40270a.setBounds(this.f40272c);
            this.f40270a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    public Drawable getInsetForeground() {
        return this.f40270a;
    }

    public b getOnInsetsCallback() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f40270a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f40270a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setInsetForeground(Drawable drawable) {
        this.f40270a = drawable;
    }

    @Override // th.a
    public void setSystemUIVisible(boolean z10) {
        this.f40275f = z10;
    }

    @Override // th.a
    public void setTintNavigationBar(boolean z10) {
        this.f40274e = z10;
    }

    @Override // th.a
    public void setTintStatusBar(boolean z10) {
        this.f40273d = z10;
    }

    @Override // th.a
    public void setInsetForeground(int i10) {
        this.f40270a = new ColorDrawable(i10);
    }

    @Override // th.a
    public ViewGroup getView() {
        return this;
    }

    public void setOnInsetsCallback(b bVar) {
    }
}
