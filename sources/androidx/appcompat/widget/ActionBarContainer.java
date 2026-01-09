package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import com.google.api.client.googleapis.media.MediaHttpUploader;
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f1271a;

    /* renamed from: b  reason: collision with root package name */
    private View f1272b;

    /* renamed from: c  reason: collision with root package name */
    private View f1273c;

    /* renamed from: d  reason: collision with root package name */
    private View f1274d;

    /* renamed from: e  reason: collision with root package name */
    Drawable f1275e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f1276f;

    /* renamed from: g  reason: collision with root package name */
    Drawable f1277g;

    /* renamed from: h  reason: collision with root package name */
    boolean f1278h;

    /* renamed from: i  reason: collision with root package name */
    boolean f1279i;

    /* renamed from: j  reason: collision with root package name */
    private int f1280j;

    /* loaded from: classes.dex */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.core.view.g1.t0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBar);
        this.f1275e = obtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f1276f = obtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.f1280j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z10 = true;
        if (getId() == R$id.split_action_bar) {
            this.f1278h = true;
            this.f1277g = obtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        if (!this.f1278h ? this.f1275e != null || this.f1276f != null : this.f1277g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        if (view != null && view.getVisibility() != 8 && view.getMeasuredHeight() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1275e;
        if (drawable != null && drawable.isStateful()) {
            this.f1275e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1276f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1276f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1277g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f1277g.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f1272b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1275e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1276f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1277g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1273c = findViewById(R$id.action_bar);
        this.f1274d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f1271a && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f1272b;
        boolean z12 = true;
        boolean z13 = false;
        if (view != null && view.getVisibility() != 8) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            int i14 = ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin;
            view.layout(i10, (measuredHeight - view.getMeasuredHeight()) - i14, i12, measuredHeight - i14);
        }
        if (this.f1278h) {
            Drawable drawable2 = this.f1277g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            z12 = z13;
        } else {
            if (this.f1275e != null) {
                if (this.f1273c.getVisibility() == 0) {
                    this.f1275e.setBounds(this.f1273c.getLeft(), this.f1273c.getTop(), this.f1273c.getRight(), this.f1273c.getBottom());
                } else {
                    View view2 = this.f1274d;
                    if (view2 != null && view2.getVisibility() == 0) {
                        this.f1275e.setBounds(this.f1274d.getLeft(), this.f1274d.getTop(), this.f1274d.getRight(), this.f1274d.getBottom());
                    } else {
                        this.f1275e.setBounds(0, 0, 0, 0);
                    }
                }
                z13 = true;
            }
            this.f1279i = z11;
            if (z11 && (drawable = this.f1276f) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            z12 = z13;
        }
        if (z12) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        if (this.f1273c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i14 = this.f1280j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i14, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1273c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f1272b;
        if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
            if (!b(this.f1273c)) {
                i12 = a(this.f1273c);
            } else if (!b(this.f1274d)) {
                i12 = a(this.f1274d);
            } else {
                i12 = 0;
            }
            if (mode == Integer.MIN_VALUE) {
                i13 = View.MeasureSpec.getSize(i11);
            } else {
                i13 = Integer.MAX_VALUE;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f1272b), i13));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1275e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1275e);
        }
        this.f1275e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1273c;
            if (view != null) {
                this.f1275e.setBounds(view.getLeft(), this.f1273c.getTop(), this.f1273c.getRight(), this.f1273c.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f1278h ? this.f1275e != null || this.f1276f != null : this.f1277g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1277g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1277g);
        }
        this.f1277g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1278h && (drawable2 = this.f1277g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1278h ? !(this.f1275e != null || this.f1276f != null) : this.f1277g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1276f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1276f);
        }
        this.f1276f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1279i && (drawable2 = this.f1276f) != null) {
                drawable2.setBounds(this.f1272b.getLeft(), this.f1272b.getTop(), this.f1272b.getRight(), this.f1272b.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f1278h ? this.f1275e != null || this.f1276f != null : this.f1277g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(h1 h1Var) {
        View view = this.f1272b;
        if (view != null) {
            removeView(view);
        }
        this.f1272b = h1Var;
        if (h1Var != null) {
            addView(h1Var);
            ViewGroup.LayoutParams layoutParams = h1Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            h1Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        int i10;
        this.f1271a = z10;
        if (z10) {
            i10 = 393216;
        } else {
            i10 = MediaHttpUploader.MINIMUM_CHUNK_SIZE;
        }
        setDescendantFocusability(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        boolean z10;
        super.setVisibility(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable = this.f1275e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1276f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1277g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if ((drawable == this.f1275e && !this.f1278h) || ((drawable == this.f1276f && this.f1279i) || ((drawable == this.f1277g && this.f1278h) || super.verifyDrawable(drawable)))) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
