package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.core.view.a3;
import androidx.core.view.z2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsActionBarView.java */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    protected final C0020a f1484a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f1485b;

    /* renamed from: c  reason: collision with root package name */
    protected ActionMenuView f1486c;

    /* renamed from: d  reason: collision with root package name */
    protected c f1487d;

    /* renamed from: e  reason: collision with root package name */
    protected int f1488e;

    /* renamed from: f  reason: collision with root package name */
    protected z2 f1489f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1490g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1491h;

    /* compiled from: AbsActionBarView.java */
    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    protected class C0020a implements a3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1492a = false;

        /* renamed from: b  reason: collision with root package name */
        int f1493b;

        protected C0020a() {
        }

        @Override // androidx.core.view.a3
        public void a(View view) {
            this.f1492a = true;
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            if (this.f1492a) {
                return;
            }
            a aVar = a.this;
            aVar.f1489f = null;
            a.super.setVisibility(this.f1493b);
        }

        @Override // androidx.core.view.a3
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1492a = false;
        }

        public C0020a d(z2 z2Var, int i10) {
            a.this.f1489f = z2Var;
            this.f1493b = i10;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int d(int i10, int i11, boolean z10) {
        if (z10) {
            return i10 - i11;
        }
        return i10 + i11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        if (z10) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public z2 f(int i10, long j10) {
        z2 z2Var = this.f1489f;
        if (z2Var != null) {
            z2Var.c();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            z2 b10 = androidx.core.view.g1.e(this).b(1.0f);
            b10.g(j10);
            b10.i(this.f1484a.d(b10, i10));
            return b10;
        }
        z2 b11 = androidx.core.view.g1.e(this).b(0.0f);
        b11.g(j10);
        b11.i(this.f1484a.d(b11, i10));
        return b11;
    }

    public int getAnimatedVisibility() {
        if (this.f1489f != null) {
            return this.f1484a.f1493b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f1488e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f1487d;
        if (cVar != null) {
            cVar.H(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1491h = false;
        }
        if (!this.f1491h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1491h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1491h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1490g = false;
        }
        if (!this.f1490g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1490g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1490g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f1488e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            z2 z2Var = this.f1489f;
            if (z2Var != null) {
                z2Var.c();
            }
            super.setVisibility(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1484a = new C0020a();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f1485b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f1485b = context;
        }
    }
}
