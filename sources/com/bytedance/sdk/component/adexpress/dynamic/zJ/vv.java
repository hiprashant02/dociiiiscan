package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.utO;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class vv implements ISU<utO> {
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt KN;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU LbE;
    private String QlQ;
    private utO Ry;
    private Context tU;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ zJ;

    public vv(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, String str, com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt) {
        this.tU = context;
        this.zJ = qlQ;
        this.LbE = isu;
        this.QlQ = str;
        this.KN = bOt;
        QlQ();
    }

    private void QlQ() {
        int HVo = this.LbE.HVo();
        final com.bytedance.sdk.component.adexpress.dynamic.KN.Ry dynamicClickListener = this.zJ.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.QlQ)) {
            Context context = this.tU;
            utO uto = new utO(context, com.bytedance.sdk.component.adexpress.zJ.Ry.QM(context), this.KN);
            this.Ry = uto;
            if (uto.getWriggleLayout() != null) {
                this.Ry.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.Ry.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.LbE.FKK())) {
                    this.Ry.getTopTextView().setText(com.bytedance.sdk.component.utils.vv.tU(this.tU, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.Ry.getTopTextView().setText(this.LbE.FKK());
                }
            }
        } else {
            Context context2 = this.tU;
            this.Ry = new utO(context2, com.bytedance.sdk.component.adexpress.zJ.Ry.QM(context2), this.KN);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.Ry.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.tU, HVo)));
        this.Ry.setLayoutParams(layoutParams);
        this.Ry.setShakeText(this.LbE.FBi());
        this.Ry.setClipChildren(false);
        final View wriggleProgressIv = this.Ry.getWriggleProgressIv();
        this.Ry.setOnShakeViewListener(new utO.Ry() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.vv.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    /* renamed from: LbE */
    public utO zJ() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.ISU
    public void tU() {
        this.Ry.clearAnimation();
    }
}
