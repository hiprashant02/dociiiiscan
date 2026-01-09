package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.zJ.BOt;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.sdk.openadsdk.core.QlQ.QlQ implements View.OnClickListener, BOt.zJ {
    private StateListDrawable ISU;
    private FilterWord KN;
    private final BOt QlQ;
    private final int jC;
    public static FilterWord Ry = new FilterWord("100:1", "GOOD");
    public static FilterWord tU = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord zJ = new FilterWord("100:3", "BAD");
    public static List<QlQ> LbE = new ArrayList(3);

    public QlQ(Context context, int i10, BOt bOt) {
        super(context);
        this.jC = i10;
        this.QlQ = bOt;
        if (bOt != null) {
            bOt.Ry(this);
        }
        Ry(i10);
        Ry();
        tU();
        LbE.add(this);
    }

    private void Ry(int i10) {
        if (i10 == 1) {
            this.KN = Ry;
        } else if (i10 == 2) {
            this.KN = tU;
        } else if (i10 != 3) {
        } else {
            this.KN = zJ;
        }
    }

    private void tU() {
        int i10;
        float f10;
        int i11;
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(getContext());
        if (this.QlQ.QM()) {
            i10 = 40;
        } else {
            i10 = 30;
        }
        jCVar.setTextSize(i10);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        Context context = getContext();
        if (this.QlQ.QM()) {
            f10 = 8.0f;
        } else {
            f10 = 4.0f;
        }
        layoutParams.setMargins(0, uV.zJ(getContext(), 12.0f), 0, uV.zJ(context, f10));
        addView(jCVar, layoutParams);
        Ry ry = new Ry(getContext());
        if (this.QlQ.QM()) {
            i11 = 17;
        } else {
            i11 = 12;
        }
        ry.setTextSize(i11);
        ry.setTextColor(-16777216);
        ry.setMaxLines(1);
        ry.setSingleLine();
        ry.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, uV.zJ(getContext(), 12.0f));
        addView(ry, layoutParams2);
        int i12 = this.jC;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    ry.setText(vv.Ry(getContext(), "tt_bad"));
                    jCVar.setText("😡");
                    return;
                }
                return;
            }
            ry.setText(vv.Ry(getContext(), "tt_not_bad"));
            jCVar.setText("😐");
            return;
        }
        jCVar.setText("😍");
        ry.setText(vv.Ry(getContext(), "tt_good"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isSelected()) {
            this.QlQ.Ry(BOt.Ry);
        } else {
            this.QlQ.Ry(this.KN);
        }
    }

    private void Ry() {
        if (this.ISU == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(uV.zJ(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(uV.zJ(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(uV.zJ(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.ISU = stateListDrawable;
            stateListDrawable.addState(new int[]{16842913}, gradientDrawable2);
            this.ISU.addState(new int[0], gradientDrawable);
        }
        setBackground(this.ISU);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.zJ
    public void Ry(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.KN) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
