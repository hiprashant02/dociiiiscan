package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.zJ.BOt;
import java.util.List;
/* loaded from: classes.dex */
public class QM extends com.bytedance.sdk.openadsdk.core.QlQ.zJ implements BOt.LbE, BOt.Ry, BOt.tU, BOt.zJ {
    private int AC;
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE BOt;
    private jOT ISU;
    private TextView KN;
    private final BOt LbE;
    private View QM;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC QlQ;
    KN Ry;
    private FilterWord fzd;
    private View jC;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC jOT;
    private int tU;
    private int yN;
    private int zJ;

    public QM(Context context, BOt bOt) {
        this(context, bOt, null);
    }

    private boolean LbE() {
        if (this.AC == 0) {
            zJ();
        }
        return this.AC < this.yN;
    }

    private com.bytedance.sdk.openadsdk.core.QlQ.jC tU(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = LbE() ? this.tU : uV.zJ(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.zJ);
        int rgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(rgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.zJ);
        gradientDrawable2.setColor(rgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i10 = this.zJ;
        jCVar.setPadding(0, i10, 0, i10);
        jCVar.setGravity(17);
        jCVar.setBackground(stateListDrawable);
        jCVar.setTextColor(-1);
        jCVar.setTextSize(16.0f);
        jCVar.setText(vv.Ry(context, "tt_suggestion_commit"));
        jCVar.setEnabled(false);
        jCVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.QM.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QM.this.LbE.LbE();
            }
        });
        jCVar.setLayoutParams(layoutParams);
        return jCVar;
    }

    private void zJ() {
        if (this.AC > 0) {
            return;
        }
        this.AC = uV.zJ(getContext());
        int LbE = uV.LbE(getContext());
        this.yN = LbE;
        this.LbE.Ry(this.AC, LbE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QlQ.zJ, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.AC == 0) {
                zJ();
            }
            layoutParams.width = Math.min(this.AC, this.yN) - (uV.zJ(getContext(), 16.0f) * 2);
        }
    }

    public QM(Context context, BOt bOt, List<FilterWord> list) {
        super(context);
        this.LbE = bOt;
        bOt.Ry((BOt.zJ) this);
        bOt.Ry((BOt.tU) this);
        bOt.Ry((BOt.LbE) this);
        bOt.Ry((BOt.Ry) this);
        zJ();
        Ry(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        tU(list);
    }

    private void Ry(Context context) {
        this.zJ = uV.zJ(context, 8.0f);
        this.tU = uV.zJ(context, 20.0f);
        int zJ = uV.zJ(context, 56.0f);
        int zJ2 = uV.zJ(context, 30.0f);
        int zJ3 = uV.zJ(context, 12.0f);
        if (LbE()) {
            zJ3 = this.tU;
        }
        if (!LbE()) {
            zJ = zJ2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, uV.zJ(getContext(), 98.0f));
        view.setBackground(vv.zJ(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.zJ);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        int zJ4 = uV.zJ(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(zJ4, zJ4);
        layoutParams3.setMargins(0, zJ3, zJ3, 0);
        layoutParams3.gravity = 8388661;
        lbE.setImageDrawable(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_titlebar_close_seletor"));
        addView(lbE, layoutParams3);
        lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.QM.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                QM.this.LbE.QlQ();
            }
        });
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        this.BOt = lbE2;
        lbE2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.QM.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                QM.this.tU();
            }
        });
        this.BOt.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(zJ4, zJ4);
        layoutParams4.setMargins(zJ3, zJ3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable Ry = com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_leftbackicon_selector");
        Ry.setAutoMirrored(true);
        this.BOt.setImageDrawable(Ry);
        addView(this.BOt, layoutParams4);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(zJ3, zJ, zJ3, zJ3);
        qlQ.setOrientation(1);
        addView(qlQ, layoutParams5);
        View zJ5 = zJ(context);
        this.jC = zJ5;
        qlQ.addView(zJ5);
        View LbE = LbE(context);
        this.QM = LbE;
        qlQ.addView(LbE);
        com.bytedance.sdk.openadsdk.core.QlQ.jC tU = tU(context);
        this.QlQ = tU;
        qlQ.addView(tU);
    }

    private View LbE(Context context) {
        int zJ;
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(1);
        if (!LbE()) {
            zJ = uV.zJ(context, 200.0f);
        } else {
            zJ = uV.zJ(context, 358.0f);
        }
        qlQ.setLayoutParams(new LinearLayout.LayoutParams(-1, zJ));
        TextView textView = new TextView(context);
        textView.setText(vv.Ry(context, "tt_select_reason"));
        textView.setTextSize(LbE() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = uV.zJ(context, LbE() ? 24.0f : 4.0f);
        qlQ.addView(textView, layoutParams);
        KN kn2 = new KN(context, this.LbE);
        this.Ry = kn2;
        qlQ.addView(kn2);
        if (pjf.vIB().HVo()) {
            com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
            this.jOT = jCVar;
            jCVar.setId(fzd.FIK);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = LbE() ? this.tU : uV.zJ(context, 6.0f);
            layoutParams2.gravity = 17;
            this.jOT.setLayoutParams(layoutParams2);
            this.jOT.setFocusable(false);
            this.jOT.setHint(vv.Ry(context, "tt_add_bad_reason"));
            this.jOT.setHintTextColor(Color.parseColor("#57000000"));
            this.jOT.setTextColor(Color.rgb(22, 24, 35));
            this.jOT.setTextSize(15.0f);
            this.jOT.setGravity(8388615);
            this.jOT.setVisibility(0);
            this.jOT.setPadding(0, uV.zJ(context, 15.0f), 0, uV.zJ(context, 14.0f));
            this.jOT.setEllipsize(TextUtils.TruncateAt.END);
            this.jOT.setSingleLine();
            this.jOT.setMaxLines(1);
            this.jOT.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.QM.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    QM.this.LbE.KN();
                }
            });
            qlQ.addView(this.jOT, layoutParams2);
            qlQ.addView(new jOT(context, Color.argb(128, 0, 0, 0)));
        }
        qlQ.setVisibility(8);
        return qlQ;
    }

    private View zJ(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        qlQ.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(vv.Ry(context, "tt_like_this_ad"));
        textView.setTextSize(LbE() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        qlQ.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(vv.Ry(context, "tt_feel_hint"));
        textView2.setTextSize(LbE() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (LbE()) {
            layoutParams2.topMargin = uV.zJ(context, 4.0f);
        }
        qlQ.addView(textView2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ2 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int zJ = uV.zJ(context, 16.0f);
        int zJ2 = uV.zJ(context, 12.0f);
        int zJ3 = uV.zJ(context, 8.0f);
        if (LbE()) {
            layoutParams3.topMargin = zJ;
            layoutParams3.bottomMargin = zJ;
        } else {
            layoutParams3.topMargin = zJ2;
            layoutParams3.bottomMargin = zJ3;
        }
        qlQ.addView(qlQ2, layoutParams3);
        qlQ2.addView(new QlQ(context, 1, this.LbE));
        QlQ qlQ3 = new QlQ(context, 2, this.LbE);
        ViewGroup.LayoutParams layoutParams4 = qlQ3.getLayoutParams();
        boolean z10 = layoutParams4 instanceof LinearLayout.LayoutParams;
        LinearLayout.LayoutParams layoutParams5 = layoutParams4;
        if (!z10) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = zJ;
        layoutParams7.rightMargin = zJ;
        qlQ2.addView(qlQ3, layoutParams5);
        qlQ2.addView(new QlQ(context, 3, this.LbE));
        jOT jot = new jOT(context);
        this.ISU = jot;
        qlQ.addView(jot);
        this.KN = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!LbE()) {
            zJ = zJ3;
        }
        layoutParams8.topMargin = zJ;
        this.KN.setTextColor(-16777216);
        this.KN.setPadding(zJ2, zJ3, zJ2, zJ3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(zJ3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.KN.setBackground(gradientDrawable);
        this.KN.setText(vv.Ry(context, "tt_report_this_ad"));
        this.KN.setTextSize(LbE() ? 14 : 12);
        Drawable zJ4 = vv.zJ(context, "tt_report_ad_arrow");
        zJ4.setBounds(0, 0, zJ2, zJ2);
        this.KN.setCompoundDrawables(null, null, zJ4, null);
        this.KN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.zJ.QM.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QM.this.Ry();
            }
        });
        qlQ.addView(this.KN, layoutParams8);
        return qlQ;
    }

    private void tU(List<FilterWord> list) {
        this.Ry.Ry(list);
    }

    public void tU() {
        View view = this.QM;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.jC;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = this.BOt;
        if (lbE != null) {
            lbE.setVisibility(8);
        }
        BOt bOt = this.LbE;
        if (bOt != null) {
            FilterWord filterWord = this.fzd;
            if (filterWord != null) {
                bOt.Ry(filterWord);
            } else {
                bOt.Ry(BOt.Ry);
            }
            this.LbE.zJ(null);
        }
    }

    public void Ry() {
        View view = this.QM;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.jC;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = this.BOt;
        if (lbE != null) {
            lbE.setVisibility(0);
        }
        BOt bOt = this.LbE;
        if (bOt == null || !bOt.zJ()) {
            return;
        }
        this.fzd = this.LbE.tU();
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.zJ
    public void Ry(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.QlQ != null && TextUtils.isEmpty(this.LbE.ISU())) {
            this.QlQ.setEnabled(!BOt.Ry.equals(filterWord));
        }
        if (QlQ.Ry.equals(filterWord) || QlQ.tU.equals(filterWord)) {
            this.KN.setVisibility(8);
            this.ISU.setVisibility(8);
        }
        if (QlQ.zJ.equals(filterWord) || BOt.Ry.equals(filterWord)) {
            this.KN.setVisibility(0);
            this.ISU.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.tU
    public void Ry(int i10) {
        if (BOt.zJ == i10) {
            this.fzd = null;
            tU();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.LbE
    public void Ry(String str) {
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar;
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = this.jOT;
        if (jCVar2 != null) {
            jCVar2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            BOt bOt = this.LbE;
            if (bOt == null || (jCVar = this.QlQ) == null) {
                return;
            }
            jCVar.setEnabled(bOt.zJ());
            return;
        }
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar3 = this.QlQ;
        if (jCVar3 != null) {
            jCVar3.setEnabled(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.Ry
    public void Ry(List<FilterWord> list) {
        tU(list);
    }
}
