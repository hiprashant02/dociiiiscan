package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.R$attr;
import com.afollestad.materialdialogs.R$dimen;
import com.afollestad.materialdialogs.R$id;
import com.afollestad.materialdialogs.R$styleable;
import com.afollestad.materialdialogs.StackingBehavior;
/* loaded from: classes.dex */
public class MDRootLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private final MDButton[] f8413a;

    /* renamed from: b  reason: collision with root package name */
    private int f8414b;

    /* renamed from: c  reason: collision with root package name */
    private View f8415c;

    /* renamed from: d  reason: collision with root package name */
    private View f8416d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8417e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f8418f;

    /* renamed from: g  reason: collision with root package name */
    private StackingBehavior f8419g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8420h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8421i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8422j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8423k;

    /* renamed from: l  reason: collision with root package name */
    private int f8424l;

    /* renamed from: m  reason: collision with root package name */
    private int f8425m;

    /* renamed from: n  reason: collision with root package name */
    private int f8426n;

    /* renamed from: o  reason: collision with root package name */
    private GravityEnum f8427o;

    /* renamed from: p  reason: collision with root package name */
    private int f8428p;

    /* renamed from: q  reason: collision with root package name */
    private Paint f8429q;

    /* renamed from: r  reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f8430r;

    /* renamed from: s  reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f8431s;

    /* renamed from: t  reason: collision with root package name */
    private int f8432t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f8433a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f8434b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f8435c;

        a(View view, boolean z10, boolean z11) {
            this.f8433a = view;
            this.f8434b = z10;
            this.f8435c = z11;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.f8433a.getMeasuredHeight() != 0) {
                if (MDRootLayout.l((WebView) this.f8433a)) {
                    MDRootLayout.this.h((ViewGroup) this.f8433a, this.f8434b, this.f8435c);
                } else {
                    if (this.f8434b) {
                        MDRootLayout.this.f8417e = false;
                    }
                    if (this.f8435c) {
                        MDRootLayout.this.f8418f = false;
                    }
                }
                this.f8433a.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f8437a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f8438b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f8439c;

        b(ViewGroup viewGroup, boolean z10, boolean z11) {
            this.f8437a = viewGroup;
            this.f8438b = z10;
            this.f8439c = z11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            super.b(recyclerView, i10, i11);
            MDButton[] mDButtonArr = MDRootLayout.this.f8413a;
            int length = mDButtonArr.length;
            boolean z10 = false;
            int i12 = 0;
            while (true) {
                if (i12 < length) {
                    MDButton mDButton = mDButtonArr[i12];
                    if (mDButton != null && mDButton.getVisibility() != 8) {
                        z10 = true;
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
            MDRootLayout.this.p(this.f8437a, this.f8438b, this.f8439c, z10);
            MDRootLayout.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ViewTreeObserver.OnScrollChangedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f8441a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f8442b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f8443c;

        c(ViewGroup viewGroup, boolean z10, boolean z11) {
            this.f8441a = viewGroup;
            this.f8442b = z10;
            this.f8443c = z11;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            MDButton[] mDButtonArr = MDRootLayout.this.f8413a;
            int length = mDButtonArr.length;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    MDButton mDButton = mDButtonArr[i10];
                    if (mDButton != null && mDButton.getVisibility() != 8) {
                        z10 = true;
                        break;
                    }
                    i10++;
                } else {
                    break;
                }
            }
            ViewGroup viewGroup = this.f8441a;
            if (viewGroup instanceof WebView) {
                MDRootLayout.this.q((WebView) viewGroup, this.f8442b, this.f8443c, z10);
            } else {
                MDRootLayout.this.p(viewGroup, this.f8442b, this.f8443c, z10);
            }
            MDRootLayout.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8445a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f8445a = iArr;
            try {
                iArr[GravityEnum.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8445a[GravityEnum.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MDRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8413a = new MDButton[3];
        this.f8417e = false;
        this.f8418f = false;
        this.f8419g = StackingBehavior.ADAPTIVE;
        this.f8420h = false;
        this.f8421i = true;
        this.f8427o = GravityEnum.START;
        o(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(ViewGroup viewGroup, boolean z10, boolean z11) {
        if ((!z11 && this.f8430r == null) || (z11 && this.f8431s == null)) {
            if (viewGroup instanceof RecyclerView) {
                b bVar = new b(viewGroup, z10, z11);
                RecyclerView recyclerView = (RecyclerView) viewGroup;
                recyclerView.l(bVar);
                bVar.b(recyclerView, 0, 0);
                return;
            }
            c cVar = new c(viewGroup, z10, z11);
            if (!z11) {
                this.f8430r = cVar;
                viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f8430r);
            } else {
                this.f8431s = cVar;
                viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f8431s);
            }
            cVar.onScrollChanged();
        }
    }

    private static boolean i(AdapterView adapterView) {
        boolean z10;
        boolean z11;
        if (adapterView.getLastVisiblePosition() == -1) {
            return false;
        }
        if (adapterView.getFirstVisiblePosition() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (adapterView.getLastVisiblePosition() == adapterView.getCount() - 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11 && adapterView.getChildCount() > 0 && adapterView.getChildAt(0).getTop() >= adapterView.getPaddingTop() && adapterView.getChildAt(adapterView.getChildCount() - 1).getBottom() <= adapterView.getHeight() - adapterView.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public static boolean j(RecyclerView recyclerView) {
        if (recyclerView != null && recyclerView.getLayoutManager() != null && recyclerView.getLayoutManager().w()) {
            return true;
        }
        return false;
    }

    private static boolean k(ScrollView scrollView) {
        if (scrollView.getChildCount() == 0) {
            return false;
        }
        if ((scrollView.getMeasuredHeight() - scrollView.getPaddingTop()) - scrollView.getPaddingBottom() >= scrollView.getChildAt(0).getMeasuredHeight()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(WebView webView) {
        if (webView.getMeasuredHeight() < webView.getContentHeight() * webView.getScale()) {
            return true;
        }
        return false;
    }

    private static View m(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt.getBottom() == viewGroup.getMeasuredHeight()) {
                return childAt;
            }
        }
        return null;
    }

    private static View n(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt.getTop() == 0) {
                return childAt;
            }
        }
        return null;
    }

    private void o(Context context, AttributeSet attributeSet, int i10) {
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MDRootLayout, i10, 0);
        this.f8422j = obtainStyledAttributes.getBoolean(R$styleable.MDRootLayout_md_reduce_padding_no_title_no_buttons, true);
        obtainStyledAttributes.recycle();
        this.f8424l = resources.getDimensionPixelSize(R$dimen.md_notitle_vertical_padding);
        this.f8425m = resources.getDimensionPixelSize(R$dimen.md_button_frame_vertical_padding);
        this.f8428p = resources.getDimensionPixelSize(R$dimen.md_button_padding_frame_side);
        this.f8426n = resources.getDimensionPixelSize(R$dimen.md_button_height);
        this.f8429q = new Paint();
        this.f8432t = resources.getDimensionPixelSize(R$dimen.md_divider_height);
        this.f8429q.setColor(r2.a.l(context, R$attr.md_divider_color));
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(ViewGroup viewGroup, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        boolean z14 = true;
        if (z10 && viewGroup.getChildCount() > 0) {
            View view = this.f8415c;
            if (view != null && view.getVisibility() != 8 && viewGroup.getScrollY() + viewGroup.getPaddingTop() > viewGroup.getChildAt(0).getTop()) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.f8417e = z13;
        }
        if (z11 && viewGroup.getChildCount() > 0) {
            if (!z12 || (viewGroup.getScrollY() + viewGroup.getHeight()) - viewGroup.getPaddingBottom() >= viewGroup.getChildAt(viewGroup.getChildCount() - 1).getBottom()) {
                z14 = false;
            }
            this.f8418f = z14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(WebView webView, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        boolean z14 = true;
        if (z10) {
            View view = this.f8415c;
            if (view != null && view.getVisibility() != 8 && webView.getScrollY() + webView.getPaddingTop() > 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.f8417e = z13;
        }
        if (z11) {
            if (!z12 || (webView.getScrollY() + webView.getMeasuredHeight()) - webView.getPaddingBottom() >= webView.getContentHeight() * webView.getScale()) {
                z14 = false;
            }
            this.f8418f = z14;
        }
    }

    private void r() {
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            int i10 = d.f8445a[this.f8427o.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    this.f8427o = GravityEnum.START;
                    return;
                }
                return;
            }
            this.f8427o = GravityEnum.END;
        }
    }

    private static boolean s(View view) {
        boolean z10;
        boolean z11 = true;
        if (view != null && view.getVisibility() != 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && (view instanceof MDButton)) {
            if (((MDButton) view).getText().toString().trim().length() <= 0) {
                z11 = false;
            }
            return z11;
        }
        return z10;
    }

    private void u(View view, boolean z10, boolean z11) {
        if (view == null) {
            return;
        }
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            if (k(scrollView)) {
                h(scrollView, z10, z11);
                return;
            }
            if (z10) {
                this.f8417e = false;
            }
            if (z11) {
                this.f8418f = false;
            }
        } else if (view instanceof AdapterView) {
            AdapterView adapterView = (AdapterView) view;
            if (i(adapterView)) {
                h(adapterView, z10, z11);
                return;
            }
            if (z10) {
                this.f8417e = false;
            }
            if (z11) {
                this.f8418f = false;
            }
        } else if (view instanceof WebView) {
            view.getViewTreeObserver().addOnPreDrawListener(new a(view, z10, z11));
        } else if (view instanceof RecyclerView) {
            boolean j10 = j((RecyclerView) view);
            if (z10) {
                this.f8417e = j10;
            }
            if (z11) {
                this.f8418f = j10;
            }
            if (j10) {
                h((ViewGroup) view, z10, z11);
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            View n10 = n(viewGroup);
            u(n10, z10, z11);
            View m10 = m(viewGroup);
            if (m10 != n10) {
                u(m10, false, true);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        View view = this.f8416d;
        if (view != null) {
            if (this.f8417e) {
                int top = view.getTop();
                canvas.drawRect(0.0f, top - this.f8432t, getMeasuredWidth(), top, this.f8429q);
            }
            if (this.f8418f) {
                int bottom = this.f8416d.getBottom();
                canvas.drawRect(0.0f, bottom, getMeasuredWidth(), bottom + this.f8432t, this.f8429q);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() == R$id.md_titleFrame) {
                this.f8415c = childAt;
            } else if (childAt.getId() == R$id.md_buttonDefaultNeutral) {
                this.f8413a[0] = (MDButton) childAt;
            } else if (childAt.getId() == R$id.md_buttonDefaultNegative) {
                this.f8413a[1] = (MDButton) childAt;
            } else if (childAt.getId() == R$id.md_buttonDefaultPositive) {
                this.f8413a[2] = (MDButton) childAt;
            } else {
                this.f8416d = childAt;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int measuredWidth;
        int i16;
        int i17;
        int i18;
        int measuredWidth2;
        int measuredWidth3;
        int i19;
        MDButton[] mDButtonArr;
        if (s(this.f8415c)) {
            int measuredHeight = this.f8415c.getMeasuredHeight() + i11;
            this.f8415c.layout(i10, i11, i12, measuredHeight);
            i11 = measuredHeight;
        } else if (!this.f8423k && this.f8421i) {
            i11 += this.f8424l;
        }
        if (s(this.f8416d)) {
            View view = this.f8416d;
            view.layout(i10, i11, i12, view.getMeasuredHeight() + i11);
        }
        if (this.f8420h) {
            int i20 = i13 - this.f8425m;
            for (MDButton mDButton : this.f8413a) {
                if (s(mDButton)) {
                    mDButton.layout(i10, i20 - mDButton.getMeasuredHeight(), i12, i20);
                    i20 -= mDButton.getMeasuredHeight();
                }
            }
        } else {
            if (this.f8421i) {
                i13 -= this.f8425m;
            }
            int i21 = i13 - this.f8426n;
            int i22 = this.f8428p;
            if (s(this.f8413a[2])) {
                if (this.f8427o == GravityEnum.END) {
                    measuredWidth3 = i10 + i22;
                    i19 = this.f8413a[2].getMeasuredWidth() + measuredWidth3;
                    i14 = -1;
                } else {
                    int i23 = i12 - i22;
                    measuredWidth3 = i23 - this.f8413a[2].getMeasuredWidth();
                    i19 = i23;
                    i14 = measuredWidth3;
                }
                this.f8413a[2].layout(measuredWidth3, i21, i19, i13);
                i22 += this.f8413a[2].getMeasuredWidth();
            } else {
                i14 = -1;
            }
            if (s(this.f8413a[1])) {
                GravityEnum gravityEnum = this.f8427o;
                if (gravityEnum == GravityEnum.END) {
                    i18 = i22 + i10;
                    measuredWidth2 = this.f8413a[1].getMeasuredWidth() + i18;
                } else if (gravityEnum == GravityEnum.START) {
                    measuredWidth2 = i12 - i22;
                    i18 = measuredWidth2 - this.f8413a[1].getMeasuredWidth();
                } else {
                    i18 = this.f8428p + i10;
                    measuredWidth2 = this.f8413a[1].getMeasuredWidth() + i18;
                    i15 = measuredWidth2;
                    this.f8413a[1].layout(i18, i21, measuredWidth2, i13);
                }
                i15 = -1;
                this.f8413a[1].layout(i18, i21, measuredWidth2, i13);
            } else {
                i15 = -1;
            }
            if (s(this.f8413a[0])) {
                GravityEnum gravityEnum2 = this.f8427o;
                if (gravityEnum2 == GravityEnum.END) {
                    i16 = i12 - this.f8428p;
                    i17 = i16 - this.f8413a[0].getMeasuredWidth();
                } else if (gravityEnum2 == GravityEnum.START) {
                    i17 = i10 + this.f8428p;
                    i16 = this.f8413a[0].getMeasuredWidth() + i17;
                } else {
                    if (i15 == -1 && i14 != -1) {
                        i15 = i14 - this.f8413a[0].getMeasuredWidth();
                    } else {
                        if (i14 == -1 && i15 != -1) {
                            measuredWidth = this.f8413a[0].getMeasuredWidth();
                        } else if (i14 == -1) {
                            i15 = ((i12 - i10) / 2) - (this.f8413a[0].getMeasuredWidth() / 2);
                            measuredWidth = this.f8413a[0].getMeasuredWidth();
                        }
                        i14 = i15 + measuredWidth;
                    }
                    i16 = i14;
                    i17 = i15;
                }
                this.f8413a[0].layout(i17, i21, i16, i13);
            }
        }
        u(this.f8416d, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.afollestad.materialdialogs.internal.MDRootLayout.onMeasure(int, int):void");
    }

    public void setButtonGravity(GravityEnum gravityEnum) {
        this.f8427o = gravityEnum;
        r();
    }

    public void setButtonStackedGravity(GravityEnum gravityEnum) {
        MDButton[] mDButtonArr;
        for (MDButton mDButton : this.f8413a) {
            if (mDButton != null) {
                mDButton.setStackedGravity(gravityEnum);
            }
        }
    }

    public void setDividerColor(int i10) {
        this.f8429q.setColor(i10);
        invalidate();
    }

    public void setMaxHeight(int i10) {
        this.f8414b = i10;
    }

    public void setStackingBehavior(StackingBehavior stackingBehavior) {
        this.f8419g = stackingBehavior;
        invalidate();
    }

    public void t() {
        this.f8423k = true;
    }
}
