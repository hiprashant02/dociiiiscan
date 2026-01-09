package com.cv.docscanner.CvUtility;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.cv.docscanner.R;
import com.cv.docscanner.R$styleable;
/* loaded from: classes.dex */
public class PageIndicator extends LinearLayout implements ViewPager.j {

    /* renamed from: a  reason: collision with root package name */
    private int f11002a;

    /* renamed from: b  reason: collision with root package name */
    private int f11003b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11004c;

    /* renamed from: d  reason: collision with root package name */
    private IndicatorType f11005d;

    /* renamed from: e  reason: collision with root package name */
    private ViewPager f11006e;

    /* loaded from: classes.dex */
    public enum IndicatorType {
        CIRCLE(0),
        FRACTION(1),
        UNKNOWN(-1);
        
        private int type;

        IndicatorType(int i10) {
            this.type = i10;
        }

        public static IndicatorType of(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    return UNKNOWN;
                }
                return FRACTION;
            }
            return CIRCLE;
        }
    }

    public PageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(int i10) {
        d();
        if (i10 <= 0) {
            return;
        }
        IndicatorType indicatorType = this.f11005d;
        if (indicatorType == IndicatorType.CIRCLE) {
            for (int i11 = 0; i11 < i10; i11++) {
                ImageView imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i12 = this.f11003b;
                layoutParams.leftMargin = i12;
                layoutParams.rightMargin = i12;
                imageView.setImageResource(R.drawable.ind_empty_circle);
                addView(imageView, layoutParams);
            }
        } else if (indicatorType == IndicatorType.FRACTION) {
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            int b10 = b(getContext(), 10);
            int i13 = b10 >> 1;
            textView.setPadding(b10, i13, b10, i13);
            textView.setBackgroundResource(R.drawable.fraction_indicator_bg);
            textView.setTag(Integer.valueOf(i10));
            addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        e(this.f11006e.getCurrentItem());
    }

    private int b(Context context, int i10) {
        return ((int) context.getResources().getDisplayMetrics().density) * i10;
    }

    private void c() {
        setOrientation(0);
        if (!(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 8388691;
            setLayoutParams(layoutParams);
        }
    }

    private void d() {
        removeAllViews();
    }

    private void e(int i10) {
        if (this.f11004c || this.f11002a != i10) {
            this.f11004c = false;
            IndicatorType indicatorType = this.f11005d;
            if (indicatorType == IndicatorType.CIRCLE) {
                int i11 = this.f11002a;
                if (i11 == -1) {
                    ((ImageView) getChildAt(i10)).setImageResource(R.drawable.ind_circle);
                    this.f11002a = i10;
                    return;
                }
                ((ImageView) getChildAt(i11)).setImageResource(R.drawable.ind_empty_circle);
                ((ImageView) getChildAt(i10)).setImageResource(R.drawable.ind_circle);
            } else if (indicatorType == IndicatorType.FRACTION) {
                TextView textView = (TextView) getChildAt(0);
                textView.setText(String.format("%d/%d", Integer.valueOf(i10 + 1), Integer.valueOf(((Integer) textView.getTag()).intValue())));
            }
            this.f11002a = i10;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageSelected(int i10) {
        e(i10);
    }

    public void setIndicatorType(IndicatorType indicatorType) {
        this.f11005d = indicatorType;
        this.f11004c = true;
        ViewPager viewPager = this.f11006e;
        if (viewPager != null) {
            a(viewPager.getAdapter().getCount());
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f11006e = viewPager;
        viewPager.c(this);
        setIndicatorType(this.f11005d);
    }

    public PageIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11002a = -1;
        this.f11004c = false;
        this.f11005d = IndicatorType.of(0);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PageIndicator, 0, 0);
        try {
            this.f11003b = obtainStyledAttributes.getDimensionPixelSize(0, b(context, 5));
            this.f11005d = IndicatorType.of(obtainStyledAttributes.getInt(1, this.f11005d.type));
            obtainStyledAttributes.recycle();
            c();
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrolled(int i10, float f10, int i11) {
    }
}
