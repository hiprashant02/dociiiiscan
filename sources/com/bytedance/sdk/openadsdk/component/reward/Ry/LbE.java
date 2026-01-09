package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    private boolean LbE;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry QlQ;
    com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN Ry;
    private final com.bytedance.sdk.openadsdk.core.model.vv tU;
    private final String zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12);

        void Ry(String str, JSONObject jSONObject);
    }

    public LbE(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.QlQ = ry;
        this.tU = ry.tU;
        this.zJ = ry.QlQ;
    }

    private void LbE() {
        if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ() && this.tU.HVo() == 4) {
            this.Ry = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.QlQ.cD, this.tU, this.zJ);
        }
        if (this.Ry == null) {
            this.Ry = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.QlQ.f10823cm, this.tU, this.zJ);
        }
    }

    public void Ry() {
        if (this.LbE) {
            return;
        }
        this.LbE = true;
        LbE();
    }

    public void tU() {
        com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2 = this.Ry;
        if (kn2 != null) {
            kn2.LbE();
        }
    }

    public com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN zJ() {
        return this.Ry;
    }

    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12, Ry ry) {
        if (this.Ry != null) {
            int id2 = view.getId();
            if (id2 == com.bytedance.sdk.openadsdk.utils.fzd.QlQ) {
                ry.Ry("click_play_star_level", null);
                return;
            } else if (id2 == com.bytedance.sdk.openadsdk.utils.fzd.LbE) {
                ry.Ry("click_play_star_nums", null);
                return;
            } else if (id2 == com.bytedance.sdk.openadsdk.utils.fzd.zJ) {
                ry.Ry("click_play_source", null);
                return;
            } else if (id2 == com.bytedance.sdk.openadsdk.utils.fzd.tU) {
                ry.Ry("click_play_logo", null);
                return;
            } else {
                return;
            }
        }
        ry.Ry(view, f10, f11, f12, f13, sparseArray, i10, i11, i12);
    }
}
