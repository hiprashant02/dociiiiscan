package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.zJ.AC;
import com.bytedance.sdk.openadsdk.zJ.BOt;
/* loaded from: classes.dex */
public class kj extends com.bytedance.sdk.openadsdk.core.QlQ.zJ implements BOt.tU {
    private final com.bytedance.sdk.openadsdk.zJ.BOt ISU;
    private boolean KN;
    private Context LbE;
    private String QlQ;
    private View Ry;
    private vv tU;
    private Ry zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view);

        void Ry(FilterWord filterWord);

        void tU(View view);
    }

    public kj(Context context, vv vvVar) {
        this(context.getApplicationContext());
        this.tU = vvVar;
        this.LbE = context;
        LbE();
        QlQ();
    }

    private AC.Ry KN() {
        return new AC.Ry() { // from class: com.bytedance.sdk.openadsdk.common.kj.2
            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void Ry() {
                kj.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void tU() {
                kj.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void zJ() {
                kj.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void Ry(int i10, FilterWord filterWord, String str) {
                kj.this.ISU.zJ(str);
                kj.this.setVisibility(0);
            }
        };
    }

    private void LbE() {
        this.ISU.Ry(this.tU.Cn());
        this.ISU.Ry(this);
    }

    private void QlQ() {
        com.bytedance.sdk.openadsdk.zJ.BOt bOt;
        vv vvVar = this.tU;
        if (vvVar != null && (bOt = this.ISU) != null) {
            bOt.Ry(vvVar.SaP());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.zJ.BOt bOt = this.ISU;
        if (bOt != null) {
            bOt.Ry();
        }
    }

    public void setCallback(Ry ry) {
        this.zJ = ry;
    }

    public void setDislikeSource(String str) {
        this.QlQ = str;
        this.ISU.tU(str);
    }

    public void tU() {
        setVisibility(8);
        this.KN = false;
        Ry ry = this.zJ;
        if (ry != null) {
            ry.tU(this);
        }
    }

    public void zJ() {
        Context context = this.LbE;
        if (!(context instanceof Activity)) {
            return;
        }
        boolean z10 = !((Activity) context).isFinishing();
        com.bytedance.sdk.openadsdk.zJ.AC ac2 = new com.bytedance.sdk.openadsdk.zJ.AC(this.LbE, this.ISU);
        ac2.Ry(KN());
        ac2.Ry(this.tU.Cn(), this.tU.Qd().toString());
        ac2.Ry(this.QlQ);
        if (z10 && !ac2.isShowing()) {
            ac2.show();
        }
    }

    private void Ry(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.kj.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (kj.this.ISU != null) {
                    kj.this.ISU.QlQ();
                } else {
                    kj.this.tU();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.Ry = new com.bytedance.sdk.openadsdk.zJ.QM(context, this.ISU);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = uV.zJ(getContext(), 20.0f);
        layoutParams.rightMargin = uV.zJ(getContext(), 20.0f);
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setClickable(true);
        QlQ();
    }

    public kj(Context context) {
        this(context, (AttributeSet) null);
    }

    public kj(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public kj(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.KN = false;
        this.ISU = new com.bytedance.sdk.openadsdk.zJ.BOt();
        Ry(context, attributeSet);
    }

    public void Ry() {
        if (this.Ry.getParent() == null) {
            addView(this.Ry);
        }
        setVisibility(0);
        this.KN = true;
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.zJ.BOt.tU
    public void Ry(int i10) {
        if (com.bytedance.sdk.openadsdk.zJ.BOt.tU == i10) {
            FilterWord tU = this.ISU.tU();
            if (tU == null || com.bytedance.sdk.openadsdk.zJ.BOt.Ry.equals(tU)) {
                return;
            }
            Ry ry = this.zJ;
            if (ry != null) {
                try {
                    ry.Ry(tU);
                } catch (Throwable unused) {
                }
            }
            tU();
        } else if (com.bytedance.sdk.openadsdk.zJ.BOt.zJ == i10) {
            tU();
        } else if (com.bytedance.sdk.openadsdk.zJ.BOt.QlQ == i10) {
            zJ();
        }
    }
}
