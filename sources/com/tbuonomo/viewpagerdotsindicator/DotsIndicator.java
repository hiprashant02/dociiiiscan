package com.tbuonomo.viewpagerdotsindicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: DotsIndicator.kt */
/* loaded from: classes3.dex */
public final class DotsIndicator extends BaseDotsIndicator {

    /* renamed from: o */
    public static final a f40695o = new a(null);

    /* renamed from: i */
    private LinearLayout f40696i;

    /* renamed from: j */
    private float f40697j;

    /* renamed from: k */
    private boolean f40698k;

    /* renamed from: l */
    private float f40699l;

    /* renamed from: m */
    private int f40700m;

    /* renamed from: n */
    private final ArgbEvaluator f40701n;

    /* compiled from: DotsIndicator.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* compiled from: DotsIndicator.kt */
    /* loaded from: classes3.dex */
    public static final class b extends g {
        b() {
            DotsIndicator.this = r1;
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.g
        public int a() {
            return DotsIndicator.this.f40688a.size();
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.g
        public void c(int i10, int i11, float f10) {
            ImageView imageView = DotsIndicator.this.f40688a.get(i10);
            r.f(imageView, "dots[selectedPosition]");
            ImageView imageView2 = imageView;
            float f11 = 1;
            f.g(imageView2, (int) (DotsIndicator.this.getDotsSize() + (DotsIndicator.this.getDotsSize() * (DotsIndicator.this.f40697j - f11) * (f11 - f10))));
            if (f.a(DotsIndicator.this.f40688a, i11)) {
                ImageView imageView3 = DotsIndicator.this.f40688a.get(i11);
                r.f(imageView3, "dots[nextPosition]");
                ImageView imageView4 = imageView3;
                f.g(imageView4, (int) (DotsIndicator.this.getDotsSize() + (DotsIndicator.this.getDotsSize() * (DotsIndicator.this.f40697j - f11) * f10)));
                Drawable background = imageView2.getBackground();
                if (background != null) {
                    d dVar = (d) background;
                    Drawable background2 = imageView4.getBackground();
                    if (background2 != null) {
                        d dVar2 = (d) background2;
                        if (DotsIndicator.this.getSelectedDotColor() != DotsIndicator.this.getDotsColor()) {
                            Object evaluate = DotsIndicator.this.f40701n.evaluate(f10, Integer.valueOf(DotsIndicator.this.getSelectedDotColor()), Integer.valueOf(DotsIndicator.this.getDotsColor()));
                            if (evaluate != null) {
                                int intValue = ((Integer) evaluate).intValue();
                                Object evaluate2 = DotsIndicator.this.f40701n.evaluate(f10, Integer.valueOf(DotsIndicator.this.getDotsColor()), Integer.valueOf(DotsIndicator.this.getSelectedDotColor()));
                                if (evaluate2 != null) {
                                    dVar2.setColor(((Integer) evaluate2).intValue());
                                    if (DotsIndicator.this.f40698k) {
                                        BaseDotsIndicator.b pager = DotsIndicator.this.getPager();
                                        r.d(pager);
                                        if (i10 <= pager.b()) {
                                            dVar.setColor(DotsIndicator.this.getSelectedDotColor());
                                        }
                                    }
                                    dVar.setColor(intValue);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                            }
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.tbuonomo.viewpagerdotsindicator.DotsGradientDrawable");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.tbuonomo.viewpagerdotsindicator.DotsGradientDrawable");
                }
            }
            DotsIndicator.this.invalidate();
        }

        @Override // com.tbuonomo.viewpagerdotsindicator.g
        public void d(int i10) {
            ImageView imageView = DotsIndicator.this.f40688a.get(i10);
            r.f(imageView, "dots[position]");
            f.g(imageView, (int) DotsIndicator.this.getDotsSize());
            DotsIndicator.this.l(i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        r.g(context, "context");
    }

    public static final void y(DotsIndicator this$0, int i10, View view) {
        int i11;
        r.g(this$0, "this$0");
        if (this$0.getDotsClickable()) {
            BaseDotsIndicator.b pager = this$0.getPager();
            if (pager != null) {
                i11 = pager.getCount();
            } else {
                i11 = 0;
            }
            if (i10 < i11) {
                BaseDotsIndicator.b pager2 = this$0.getPager();
                r.d(pager2);
                pager2.a(i10, true);
            }
        }
    }

    private final void z(AttributeSet attributeSet) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f40696i = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = this.f40696i;
        if (linearLayout2 == null) {
            r.x("linearLayout");
            linearLayout2 = null;
        }
        addView(linearLayout2, -2, -2);
        this.f40697j = 2.5f;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.DotsIndicator);
            r.f(obtainStyledAttributes, "context.obtainStyledAttr….styleable.DotsIndicator)");
            setSelectedDotColor(obtainStyledAttributes.getColor(R$styleable.DotsIndicator_selectedDotColor, -16711681));
            float f10 = obtainStyledAttributes.getFloat(R$styleable.DotsIndicator_dotsWidthFactor, 2.5f);
            this.f40697j = f10;
            if (f10 < 1.0f) {
                Log.w("DotsIndicator", "The dotsWidthFactor can't be set under 1.0f, please set an higher value");
                this.f40697j = 1.0f;
            }
            this.f40698k = obtainStyledAttributes.getBoolean(R$styleable.DotsIndicator_progressMode, false);
            this.f40699l = obtainStyledAttributes.getDimension(R$styleable.DotsIndicator_dotsElevation, 0.0f);
            obtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            e(5);
            m();
        }
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public void d(int i10) {
        int dotsColor;
        int dotsColor2;
        View dot = LayoutInflater.from(getContext()).inflate(R$layout.dot_layout, (ViewGroup) this, false);
        ImageView imageView = (ImageView) dot.findViewById(R$id.dot);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            dot.setLayoutDirection(0);
            int dotsSize = (int) getDotsSize();
            layoutParams2.height = dotsSize;
            layoutParams2.width = dotsSize;
            layoutParams2.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
            d dVar = new d();
            dVar.setCornerRadius(getDotsCornerRadius());
            if (isInEditMode()) {
                if (i10 == 0) {
                    dotsColor2 = this.f40700m;
                } else {
                    dotsColor2 = getDotsColor();
                }
                dVar.setColor(dotsColor2);
            } else {
                BaseDotsIndicator.b pager = getPager();
                r.d(pager);
                if (pager.b() == i10) {
                    dotsColor = this.f40700m;
                } else {
                    dotsColor = getDotsColor();
                }
                dVar.setColor(dotsColor);
            }
            r.f(imageView, "imageView");
            f.d(imageView, dVar);
            dot.setOnClickListener(new e(this, i10));
            r.f(dot, "dot");
            f.e(dot, (int) (this.f40699l * 0.8f));
            f.f(dot, (int) (this.f40699l * 2));
            imageView.setElevation(this.f40699l);
            this.f40688a.add(imageView);
            LinearLayout linearLayout = this.f40696i;
            if (linearLayout == null) {
                r.x("linearLayout");
                linearLayout = null;
            }
            linearLayout.addView(dot);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    public final int getSelectedDotColor() {
        return this.f40700m;
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public BaseDotsIndicator.Type getType() {
        return BaseDotsIndicator.Type.DEFAULT;
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public g h() {
        return new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0037, code lost:
        if (r4 < r2.b()) goto L12;
     */
    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l(int r4) {
        /*
            r3 = this;
            java.util.ArrayList<android.widget.ImageView> r0 = r3.f40688a
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r1 = "dots[index]"
            kotlin.jvm.internal.r.f(r0, r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            boolean r2 = r1 instanceof com.tbuonomo.viewpagerdotsindicator.d
            if (r2 == 0) goto L18
            com.tbuonomo.viewpagerdotsindicator.d r1 = (com.tbuonomo.viewpagerdotsindicator.d) r1
            goto L19
        L18:
            r1 = 0
        L19:
            if (r1 == 0) goto L47
            com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator$b r2 = r3.getPager()
            kotlin.jvm.internal.r.d(r2)
            int r2 = r2.b()
            if (r4 == r2) goto L42
            boolean r2 = r3.f40698k
            if (r2 == 0) goto L3a
            com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator$b r2 = r3.getPager()
            kotlin.jvm.internal.r.d(r2)
            int r2 = r2.b()
            if (r4 >= r2) goto L3a
            goto L42
        L3a:
            int r4 = r3.getDotsColor()
            r1.setColor(r4)
            goto L47
        L42:
            int r4 = r3.f40700m
            r1.setColor(r4)
        L47:
            com.tbuonomo.viewpagerdotsindicator.f.d(r0, r1)
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tbuonomo.viewpagerdotsindicator.DotsIndicator.l(int):void");
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator
    public void s() {
        ArrayList<ImageView> arrayList;
        LinearLayout linearLayout = this.f40696i;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            r.x("linearLayout");
            linearLayout = null;
        }
        LinearLayout linearLayout3 = this.f40696i;
        if (linearLayout3 == null) {
            r.x("linearLayout");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout.removeViewAt(linearLayout2.getChildCount() - 1);
        this.f40688a.remove(arrayList.size() - 1);
    }

    public final void setSelectedDotColor(int i10) {
        this.f40700m = i10;
        o();
    }

    public final void setSelectedPointColor(int i10) {
        setSelectedDotColor(i10);
    }

    public /* synthetic */ DotsIndicator(Context context, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        this.f40701n = new ArgbEvaluator();
        z(attributeSet);
    }
}
