package androidx.appcompat.widget;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.a;
import androidx.appcompat.widget.LinearLayoutCompat;
/* compiled from: ScrollingTabContainerView.java */
/* loaded from: classes.dex */
public class h1 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: j  reason: collision with root package name */
    private static final Interpolator f1614j = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    Runnable f1615a;

    /* renamed from: b  reason: collision with root package name */
    private c f1616b;

    /* renamed from: c  reason: collision with root package name */
    LinearLayoutCompat f1617c;

    /* renamed from: d  reason: collision with root package name */
    private Spinner f1618d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1619e;

    /* renamed from: f  reason: collision with root package name */
    int f1620f;

    /* renamed from: g  reason: collision with root package name */
    int f1621g;

    /* renamed from: h  reason: collision with root package name */
    private int f1622h;

    /* renamed from: i  reason: collision with root package name */
    private int f1623i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollingTabContainerView.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f1624a;

        a(View view) {
            this.f1624a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            h1.this.smoothScrollTo(this.f1624a.getLeft() - ((h1.this.getWidth() - this.f1624a.getWidth()) / 2), 0);
            h1.this.f1615a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* loaded from: classes.dex */
    public class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return h1.this.f1617c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) h1.this.f1617c.getChildAt(i10)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return h1.this.c((a.c) getItem(i10), true);
            }
            ((d) view).a((a.c) getItem(i10));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10;
            ((d) view).b().e();
            int childCount = h1.this.f1617c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = h1.this.f1617c.getChildAt(i10);
                if (childAt == view) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                childAt.setSelected(z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScrollingTabContainerView.java */
    /* loaded from: classes.dex */
    public class d extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1628a;

        /* renamed from: b  reason: collision with root package name */
        private a.c f1629b;

        /* renamed from: c  reason: collision with root package name */
        private TextView f1630c;

        /* renamed from: d  reason: collision with root package name */
        private ImageView f1631d;

        /* renamed from: e  reason: collision with root package name */
        private View f1632e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(android.content.Context r6, androidx.appcompat.app.a.c r7, boolean r8) {
            /*
                r4 = this;
                androidx.appcompat.widget.h1.this = r5
                int r5 = androidx.appcompat.R$attr.actionBarTabStyle
                r0 = 0
                r4.<init>(r6, r0, r5)
                r1 = 1
                int[] r1 = new int[r1]
                r2 = 16842964(0x10100d4, float:2.3694152E-38)
                r3 = 0
                r1[r3] = r2
                r4.f1628a = r1
                r4.f1629b = r7
                androidx.appcompat.widget.p1 r5 = androidx.appcompat.widget.p1.v(r6, r0, r1, r5, r3)
                boolean r6 = r5.s(r3)
                if (r6 == 0) goto L26
                android.graphics.drawable.Drawable r6 = r5.g(r3)
                r4.setBackgroundDrawable(r6)
            L26:
                r5.w()
                if (r8 == 0) goto L31
                r5 = 8388627(0x800013, float:1.175497E-38)
                r4.setGravity(r5)
            L31:
                r4.c()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h1.d.<init>(androidx.appcompat.widget.h1, android.content.Context, androidx.appcompat.app.a$c, boolean):void");
        }

        public void a(a.c cVar) {
            this.f1629b = cVar;
            c();
        }

        public a.c b() {
            return this.f1629b;
        }

        public void c() {
            a.c cVar = this.f1629b;
            View b10 = cVar.b();
            CharSequence charSequence = null;
            if (b10 != null) {
                ViewParent parent = b10.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b10);
                    }
                    addView(b10);
                }
                this.f1632e = b10;
                TextView textView = this.f1630c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1631d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1631d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1632e;
            if (view != null) {
                removeView(view);
                this.f1632e = null;
            }
            Drawable c10 = cVar.c();
            CharSequence d10 = cVar.d();
            if (c10 != null) {
                if (this.f1631d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1631d = appCompatImageView;
                }
                this.f1631d.setImageDrawable(c10);
                this.f1631d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1631d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1631d.setImageDrawable(null);
                }
            }
            boolean z10 = !TextUtils.isEmpty(d10);
            if (z10) {
                if (this.f1630c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R$attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1630c = appCompatTextView;
                }
                this.f1630c.setText(d10);
                this.f1630c.setVisibility(0);
            } else {
                TextView textView2 = this.f1630c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1630c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1631d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            if (!z10) {
                charSequence = cVar.a();
            }
            v1.a(this, charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (h1.this.f1620f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = h1.this.f1620f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11;
            if (isSelected() != z10) {
                z11 = true;
            } else {
                z11 = false;
            }
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private boolean d() {
        Spinner spinner = this.f1618d;
        if (spinner != null && spinner.getParent() == this) {
            return true;
        }
        return false;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1618d == null) {
            this.f1618d = b();
        }
        removeView(this.f1617c);
        addView(this.f1618d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1618d.getAdapter() == null) {
            this.f1618d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1615a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1615a = null;
        }
        this.f1618d.setSelection(this.f1623i);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1618d);
        addView(this.f1617c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1618d.getSelectedItemPosition());
        return false;
    }

    public void a(int i10) {
        View childAt = this.f1617c.getChildAt(i10);
        Runnable runnable = this.f1615a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1615a = aVar;
        post(aVar);
    }

    d c(a.c cVar, boolean z10) {
        d dVar = new d(getContext(), cVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1622h));
        } else {
            dVar.setFocusable(true);
            if (this.f1616b == null) {
                this.f1616b = new c();
            }
            dVar.setOnClickListener(this.f1616b);
        }
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1615a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(getContext());
        setContentHeight(b10.f());
        this.f1621g = b10.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1615a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        int mode = View.MeasureSpec.getMode(i10);
        boolean z11 = true;
        if (mode == 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        setFillViewport(z10);
        int childCount = this.f1617c.getChildCount();
        if (childCount > 1 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (childCount > 2) {
                this.f1620f = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f1620f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f1620f = Math.min(this.f1620f, this.f1621g);
        } else {
            this.f1620f = -1;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1622h, 1073741824);
        if (z10 || !this.f1619e) {
            z11 = false;
        }
        if (z11) {
            this.f1617c.measure(0, makeMeasureSpec);
            if (this.f1617c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                e();
            } else {
                f();
            }
        } else {
            f();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z10 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f1623i);
        }
    }

    public void setAllowCollapse(boolean z10) {
        this.f1619e = z10;
    }

    public void setContentHeight(int i10) {
        this.f1622h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        boolean z10;
        this.f1623i = i10;
        int childCount = this.f1617c.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f1617c.getChildAt(i11);
            if (i11 == i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            childAt.setSelected(z10);
            if (z10) {
                a(i10);
            }
        }
        Spinner spinner = this.f1618d;
        if (spinner != null && i10 >= 0) {
            spinner.setSelection(i10);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
