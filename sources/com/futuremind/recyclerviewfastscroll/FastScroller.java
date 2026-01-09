package com.futuremind.recyclerviewfastscroll;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.n;
import androidx.recyclerview.widget.RecyclerView;
import com.hbb20.R$attr;
import com.hbb20.R$styleable;
/* loaded from: classes2.dex */
public class FastScroller extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final com.futuremind.recyclerviewfastscroll.a f16111a;

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f16112b;

    /* renamed from: c  reason: collision with root package name */
    private View f16113c;

    /* renamed from: d  reason: collision with root package name */
    private View f16114d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f16115e;

    /* renamed from: f  reason: collision with root package name */
    private int f16116f;

    /* renamed from: g  reason: collision with root package name */
    private int f16117g;

    /* renamed from: h  reason: collision with root package name */
    private int f16118h;

    /* renamed from: i  reason: collision with root package name */
    private int f16119i;

    /* renamed from: j  reason: collision with root package name */
    private int f16120j;

    /* renamed from: k  reason: collision with root package name */
    private int f16121k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f16122l;

    /* renamed from: m  reason: collision with root package name */
    private o9.c f16123m;

    /* renamed from: n  reason: collision with root package name */
    private com.futuremind.recyclerviewfastscroll.b f16124n;

    /* loaded from: classes2.dex */
    class a implements ViewGroup.OnHierarchyChangeListener {
        a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            FastScroller.this.j();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            FastScroller.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            FastScroller.this.requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                if (motionEvent.getAction() == 1) {
                    FastScroller.this.f16122l = false;
                    if (FastScroller.this.f16124n != null) {
                        FastScroller.this.f16123m.g();
                    }
                    return true;
                }
                return false;
            }
            if (FastScroller.this.f16124n != null && motionEvent.getAction() == 0) {
                FastScroller.this.f16123m.f();
            }
            FastScroller.this.f16122l = true;
            float h10 = FastScroller.this.h(motionEvent);
            FastScroller.this.setScrollerPosition(h10);
            FastScroller.this.setRecyclerViewPosition(h10);
            return true;
        }
    }

    public FastScroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void g() {
        int i10 = this.f16118h;
        if (i10 != -1) {
            m(this.f16115e, i10);
        }
        int i11 = this.f16117g;
        if (i11 != -1) {
            m(this.f16114d, i11);
        }
        int i12 = this.f16119i;
        if (i12 != -1) {
            n.o(this.f16115e, i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float h(MotionEvent motionEvent) {
        float rawX;
        int width;
        int width2;
        if (l()) {
            rawX = motionEvent.getRawY() - c.c(this.f16114d);
            width = getHeight();
            width2 = this.f16114d.getHeight();
        } else {
            rawX = motionEvent.getRawX() - c.b(this.f16114d);
            width = getWidth();
            width2 = this.f16114d.getWidth();
        }
        return rawX / (width - width2);
    }

    private void i() {
        this.f16114d.setOnTouchListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f16112b.getAdapter() != null && this.f16112b.getAdapter().getItemCount() != 0 && this.f16112b.getChildAt(0) != null && !k() && this.f16121k == 0) {
            super.setVisibility(0);
        } else {
            super.setVisibility(4);
        }
    }

    private boolean k() {
        if (l()) {
            if (this.f16112b.getChildAt(0).getHeight() * this.f16112b.getAdapter().getItemCount() <= this.f16112b.getHeight()) {
                return true;
            }
            return false;
        } else if (this.f16112b.getChildAt(0).getWidth() * this.f16112b.getAdapter().getItemCount() <= this.f16112b.getWidth()) {
            return true;
        } else {
            return false;
        }
    }

    private void m(View view, int i10) {
        Drawable r10 = androidx.core.graphics.drawable.a.r(view.getBackground());
        if (r10 == null) {
            return;
        }
        androidx.core.graphics.drawable.a.n(r10.mutate(), i10);
        c.d(view, r10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerViewPosition(float f10) {
        TextView textView;
        RecyclerView recyclerView = this.f16112b;
        if (recyclerView == null) {
            return;
        }
        int itemCount = recyclerView.getAdapter().getItemCount();
        int a10 = (int) c.a(0.0f, itemCount - 1, (int) (f10 * itemCount));
        this.f16112b.t1(a10);
        com.futuremind.recyclerviewfastscroll.b bVar = this.f16124n;
        if (bVar != null && (textView = this.f16115e) != null) {
            textView.setText(bVar.d(a10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o9.c getViewProvider() {
        return this.f16123m;
    }

    public boolean l() {
        if (this.f16120j == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        if (this.f16114d != null && !this.f16122l && this.f16112b.getChildCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        i();
        this.f16116f = this.f16123m.b();
        g();
        if (!isInEditMode()) {
            this.f16111a.d(this.f16112b);
        }
    }

    public void setBubbleColor(int i10) {
        this.f16118h = i10;
        invalidate();
    }

    public void setBubbleTextAppearance(int i10) {
        this.f16119i = i10;
        invalidate();
    }

    public void setHandleColor(int i10) {
        this.f16117g = i10;
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        int i11;
        this.f16120j = i10;
        if (i10 == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        super.setOrientation(i11);
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.f16112b = recyclerView;
        if (recyclerView.getAdapter() instanceof com.futuremind.recyclerviewfastscroll.b) {
            this.f16124n = (com.futuremind.recyclerviewfastscroll.b) recyclerView.getAdapter();
        }
        recyclerView.l(this.f16111a);
        j();
        recyclerView.setOnHierarchyChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setScrollerPosition(float f10) {
        if (l()) {
            this.f16113c.setY(c.a(0.0f, getHeight() - this.f16113c.getHeight(), ((getHeight() - this.f16114d.getHeight()) * f10) + this.f16116f));
            this.f16114d.setY(c.a(0.0f, getHeight() - this.f16114d.getHeight(), f10 * (getHeight() - this.f16114d.getHeight())));
            return;
        }
        this.f16113c.setX(c.a(0.0f, getWidth() - this.f16113c.getWidth(), ((getWidth() - this.f16114d.getWidth()) * f10) + this.f16116f));
        this.f16114d.setX(c.a(0.0f, getWidth() - this.f16114d.getWidth(), f10 * (getWidth() - this.f16114d.getWidth())));
    }

    public void setViewProvider(o9.c cVar) {
        removeAllViews();
        this.f16123m = cVar;
        cVar.o(this);
        this.f16113c = cVar.l(this);
        this.f16114d = cVar.n(this);
        this.f16115e = cVar.k();
        addView(this.f16113c);
        addView(this.f16114d);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        this.f16121k = i10;
        j();
    }

    public FastScroller(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16111a = new com.futuremind.recyclerviewfastscroll.a(this);
        setClipChildren(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.fastscroll__fastScroller, R$attr.fastscroll__style, 0);
        try {
            this.f16118h = obtainStyledAttributes.getColor(R$styleable.fastscroll__fastScroller_fastscroll__bubbleColor, -1);
            this.f16117g = obtainStyledAttributes.getColor(R$styleable.fastscroll__fastScroller_fastscroll__handleColor, -1);
            this.f16119i = obtainStyledAttributes.getResourceId(R$styleable.fastscroll__fastScroller_fastscroll__bubbleTextAppearance, -1);
            obtainStyledAttributes.recycle();
            this.f16121k = getVisibility();
            setViewProvider(new o9.b());
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
