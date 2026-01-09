package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class QM extends BOt {
    public QM(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.BOt
    protected boolean Ry() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.BOt
    public void Ry(int i10, int i11) {
        super.Ry(i10, i11);
        if (vv.QlQ(this.LbE) && this.LbE.gM() == 3 && this.LbE.kV() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.zJ.MC.findViewById(fzd.BOt);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.LbE.il() == 1) {
                    int zJ = uV.zJ(FtF.Ry(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = zJ;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
