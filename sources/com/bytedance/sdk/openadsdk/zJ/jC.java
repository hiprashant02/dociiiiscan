package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.zJ.BOt;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class jC extends ViewGroup implements BOt.zJ {
    private final BOt Ry;

    public jC(Context context, BOt bOt) {
        super(context);
        this.Ry = bOt;
        bOt.Ry(this);
    }

    private View tU(FilterWord filterWord) {
        TextView textView = new TextView(getContext());
        textView.setTag(filterWord);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int zJ = uV.zJ(getContext(), 8.0f);
        marginLayoutParams.leftMargin = zJ;
        marginLayoutParams.bottomMargin = zJ;
        textView.setTextColor(Ry());
        textView.setText(filterWord.getName());
        textView.setPadding(zJ, zJ, zJ, zJ);
        textView.setBackground(tU());
        textView.setSelected(false);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.jC.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (jC.this.Ry != null) {
                    if (view.isSelected()) {
                        jC.this.Ry.Ry(BOt.Ry);
                        return;
                    }
                    Object tag = view.getTag();
                    if (tag instanceof FilterWord) {
                        jC.this.Ry.Ry((FilterWord) tag);
                    }
                }
            }
        });
        textView.setSelected(false);
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int childCount = getChildCount();
        int i16 = i12 - i10;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (i19 != 0) {
                i14 = marginLayoutParams.leftMargin;
            } else {
                i14 = 0;
            }
            if (measuredWidth + i14 + i17 < i16) {
                i15 = i17 + i14;
            } else {
                i18 += marginLayoutParams.bottomMargin + measuredHeight;
                i15 = 0;
            }
            childAt.layout(i15, marginLayoutParams.topMargin + i18, i15 + measuredWidth, measuredHeight + i18);
            i17 = i15 + measuredWidth + marginLayoutParams.rightMargin;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        View.MeasureSpec.getMode(i10);
        View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        View.MeasureSpec.getSize(i11);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            measureChild(childAt, i10, i11);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (i16 != 0) {
                i12 = marginLayoutParams.leftMargin;
            } else {
                i12 = 0;
            }
            if (measuredWidth + i12 + i15 < size) {
                i13 = i15 + i12;
            } else {
                i13 = 0;
            }
            if (i13 == 0) {
                i14 += measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            i15 = i13 + measuredWidth + marginLayoutParams.rightMargin;
        }
        setMeasuredDimension(size, i14);
    }

    public void Ry(List<FilterWord> list) {
        if (list == null) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            FilterWord filterWord = list.get(i10);
            if (filterWord != null) {
                addView(tU(filterWord));
            }
        }
    }

    private ColorStateList Ry() {
        return new ColorStateList(new int[][]{new int[]{16842913}, new int[0]}, new int[]{Color.rgb((int) LoaderCallbackInterface.INIT_FAILED, 44, 85), -16777216});
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.zJ
    public void Ry(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                if (BOt.Ry.equals(filterWord)) {
                    childAt.setSelected(false);
                } else {
                    childAt.setSelected(filterWord.equals(childAt.getTag()));
                }
            }
        }
    }

    private Drawable tU() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float zJ = uV.zJ(getContext(), 5.0f);
        gradientDrawable.setCornerRadius(zJ);
        gradientDrawable.setColor(Color.parseColor("#0D000000"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(uV.zJ(getContext(), 1.0f), Color.parseColor("#FE2C55"));
        gradientDrawable2.setCornerRadius(zJ);
        gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842913}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }
}
