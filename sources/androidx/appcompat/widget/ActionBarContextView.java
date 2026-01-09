package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.core.view.z2;
/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f1281i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f1282j;

    /* renamed from: k  reason: collision with root package name */
    private View f1283k;

    /* renamed from: l  reason: collision with root package name */
    private View f1284l;

    /* renamed from: m  reason: collision with root package name */
    private View f1285m;

    /* renamed from: n  reason: collision with root package name */
    private LinearLayout f1286n;

    /* renamed from: o  reason: collision with root package name */
    private TextView f1287o;

    /* renamed from: p  reason: collision with root package name */
    private TextView f1288p;

    /* renamed from: q  reason: collision with root package name */
    private int f1289q;

    /* renamed from: r  reason: collision with root package name */
    private int f1290r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1291s;

    /* renamed from: t  reason: collision with root package name */
    private int f1292t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f1293a;

        a(androidx.appcompat.view.b bVar) {
            this.f1293a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1293a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        int i10;
        if (this.f1286n == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1286n = linearLayout;
            this.f1287o = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f1288p = (TextView) this.f1286n.findViewById(R$id.action_bar_subtitle);
            if (this.f1289q != 0) {
                this.f1287o.setTextAppearance(getContext(), this.f1289q);
            }
            if (this.f1290r != 0) {
                this.f1288p.setTextAppearance(getContext(), this.f1290r);
            }
        }
        this.f1287o.setText(this.f1281i);
        this.f1288p.setText(this.f1282j);
        boolean z10 = !TextUtils.isEmpty(this.f1281i);
        boolean z11 = !TextUtils.isEmpty(this.f1282j);
        TextView textView = this.f1288p;
        int i11 = 0;
        if (z11) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        textView.setVisibility(i10);
        LinearLayout linearLayout2 = this.f1286n;
        if (!z10 && !z11) {
            i11 = 8;
        }
        linearLayout2.setVisibility(i11);
        if (this.f1286n.getParent() == null) {
            addView(this.f1286n);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ z2 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f1283k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1282j;
    }

    public CharSequence getTitle() {
        return this.f1281i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f1283k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f1292t, (ViewGroup) this, false);
            this.f1283k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f1283k);
        }
        View findViewById = this.f1283k.findViewById(R$id.action_mode_close_button);
        this.f1284l = findViewById;
        findViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.e();
        c cVar = this.f1487d;
        if (cVar != null) {
            cVar.A();
        }
        c cVar2 = new c(getContext());
        this.f1487d = cVar2;
        cVar2.L(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.c(this.f1487d, this.f1485b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f1487d.q(this);
        this.f1486c = actionMenuView;
        androidx.core.view.g1.t0(actionMenuView, null);
        addView(this.f1486c, layoutParams);
    }

    public boolean j() {
        return this.f1291s;
    }

    public void k() {
        removeAllViews();
        this.f1285m = null;
        this.f1486c = null;
        this.f1487d = null;
        View view = this.f1284l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f1487d;
        if (cVar != null) {
            return cVar.M();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f1487d;
        if (cVar != null) {
            cVar.D();
            this.f1487d.E();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int paddingRight;
        int i14;
        int i15;
        boolean b10 = b2.b(this);
        if (b10) {
            paddingLeft = (i12 - i10) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1283k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1283k.getLayoutParams();
            if (b10) {
                i14 = marginLayoutParams.rightMargin;
            } else {
                i14 = marginLayoutParams.leftMargin;
            }
            if (b10) {
                i15 = marginLayoutParams.leftMargin;
            } else {
                i15 = marginLayoutParams.rightMargin;
            }
            int d10 = androidx.appcompat.widget.a.d(paddingLeft, i14, b10);
            paddingLeft = androidx.appcompat.widget.a.d(d10 + e(this.f1283k, d10, paddingTop, paddingTop2, b10), i15, b10);
        }
        int i16 = paddingLeft;
        LinearLayout linearLayout = this.f1286n;
        if (linearLayout != null && this.f1285m == null && linearLayout.getVisibility() != 8) {
            i16 += e(this.f1286n, i16, paddingTop, paddingTop2, b10);
        }
        int i17 = i16;
        View view2 = this.f1285m;
        if (view2 != null) {
            e(view2, i17, paddingTop, paddingTop2, b10);
        }
        if (b10) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = (i12 - i10) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f1486c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingRight, paddingTop, paddingTop2, !b10);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        int i14 = 1073741824;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            if (View.MeasureSpec.getMode(i11) != 0) {
                int size = View.MeasureSpec.getSize(i10);
                int i15 = this.f1488e;
                if (i15 <= 0) {
                    i15 = View.MeasureSpec.getSize(i11);
                }
                int paddingTop = getPaddingTop() + getPaddingBottom();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int i16 = i15 - paddingTop;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, Integer.MIN_VALUE);
                View view = this.f1283k;
                if (view != null) {
                    int c10 = c(view, paddingLeft, makeMeasureSpec, 0);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1283k.getLayoutParams();
                    paddingLeft = c10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                }
                ActionMenuView actionMenuView = this.f1486c;
                if (actionMenuView != null && actionMenuView.getParent() == this) {
                    paddingLeft = c(this.f1486c, paddingLeft, makeMeasureSpec, 0);
                }
                LinearLayout linearLayout = this.f1286n;
                if (linearLayout != null && this.f1285m == null) {
                    if (this.f1291s) {
                        this.f1286n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                        int measuredWidth = this.f1286n.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            paddingLeft -= measuredWidth;
                        }
                        LinearLayout linearLayout2 = this.f1286n;
                        if (z10) {
                            i13 = 0;
                        } else {
                            i13 = 8;
                        }
                        linearLayout2.setVisibility(i13);
                    } else {
                        paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                    }
                }
                View view2 = this.f1285m;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int i17 = layoutParams.width;
                    if (i17 != -2) {
                        i12 = 1073741824;
                    } else {
                        i12 = Integer.MIN_VALUE;
                    }
                    if (i17 >= 0) {
                        paddingLeft = Math.min(i17, paddingLeft);
                    }
                    int i18 = layoutParams.height;
                    if (i18 == -2) {
                        i14 = Integer.MIN_VALUE;
                    }
                    if (i18 >= 0) {
                        i16 = Math.min(i18, i16);
                    }
                    this.f1285m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(i16, i14));
                }
                if (this.f1488e <= 0) {
                    int childCount = getChildCount();
                    int i19 = 0;
                    for (int i20 = 0; i20 < childCount; i20++) {
                        int measuredHeight = getChildAt(i20).getMeasuredHeight() + paddingTop;
                        if (measuredHeight > i19) {
                            i19 = measuredHeight;
                        }
                    }
                    setMeasuredDimension(size, i19);
                    return;
                }
                setMeasuredDimension(size, i15);
                return;
            }
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i10) {
        this.f1488e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1285m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1285m = view;
        if (view != null && (linearLayout = this.f1286n) != null) {
            removeView(linearLayout);
            this.f1286n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1282j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1281i = charSequence;
        i();
        androidx.core.view.g1.s0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f1291s) {
            requestLayout();
        }
        this.f1291s = z10;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        p1 v10 = p1.v(context, attributeSet, R$styleable.ActionMode, i10, 0);
        androidx.core.view.g1.t0(this, v10.g(R$styleable.ActionMode_background));
        this.f1289q = v10.n(R$styleable.ActionMode_titleTextStyle, 0);
        this.f1290r = v10.n(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f1488e = v10.m(R$styleable.ActionMode_height, 0);
        this.f1292t = v10.n(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        v10.w();
    }
}
