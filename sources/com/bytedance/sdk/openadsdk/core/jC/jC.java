package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC extends com.bytedance.sdk.openadsdk.core.tU.Ry {
    public jC(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, int i10) {
        super(context, vvVar, str, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.tU.tU
    public com.bytedance.sdk.openadsdk.core.model.BOt Ry(float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, long j10, long j11, View view, View view2, String str, float f14, int i10, float f15, int i11, JSONObject jSONObject, JSONObject jSONObject2) {
        float f16;
        float f17;
        float f18;
        float f19;
        int i12;
        int i13;
        int i14;
        long j12;
        long j13;
        char c10;
        int i15;
        int i16;
        int[] Ry = uV.Ry(view);
        int i17 = 0;
        if (Ry == null || Ry.length != 2) {
            f16 = f10;
            f17 = f11;
            f18 = f12;
            f19 = f13;
            i12 = 0;
            i13 = 0;
        } else {
            i12 = Ry[0];
            i13 = Ry[1];
            if (this.f10925ri == 0) {
                f19 = (uV.zJ(this.LbE, f13) + i13) - 0.5f;
                f18 = (uV.zJ(this.LbE, f12) + i12) - 0.5f;
                f16 = (uV.zJ(this.LbE, f10) + i12) - 0.5f;
                f17 = (uV.zJ(this.LbE, f11) + i13) - 0.5f;
            } else {
                f16 = f10;
                f17 = f11;
                f18 = f12;
                f19 = f13;
            }
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        com.bytedance.sdk.openadsdk.core.model.fzd fzdVar = this.QlQ;
        if (fzdVar != null) {
            j12 = fzdVar.QlQ;
            j13 = fzdVar.KN;
            if (this.f10925ri == 0) {
                iArr[0] = uV.zJ(this.LbE, fzdVar.ISU) + i12;
                iArr[1] = uV.zJ(this.LbE, this.QlQ.jC) + i13;
                i15 = uV.zJ(this.LbE, this.QlQ.QM);
                i16 = uV.zJ(this.LbE, this.QlQ.BOt);
                c10 = 0;
                i14 = 1;
            } else {
                c10 = 0;
                iArr[0] = fzdVar.ISU;
                i14 = 1;
                iArr[1] = fzdVar.jC;
                i15 = fzdVar.QM;
                i16 = fzdVar.BOt;
            }
            iArr2[c10] = i15;
            iArr2[i14] = i16;
            if (i15 == 0 && i16 == 0 && view2 != null) {
                iArr = uV.Ry(view2);
                iArr2 = uV.zJ(view2);
            }
            i17 = 0;
        } else {
            i14 = 1;
            j12 = j10;
            j13 = j11;
        }
        this.f10925ri = i17;
        return new BOt.Ry().KN(f16).QlQ(f17).LbE(f18).zJ(f19).tU(j12).Ry(j13).tU(Ry).Ry(iArr).zJ(uV.zJ(view)).LbE(iArr2).LbE(this.VgX).QlQ(this.f10926bi).KN(this.iy).tU(com.bytedance.sdk.openadsdk.core.QM.tU().Ry() ? i14 : 2).Ry(sparseArray).Ry(str).Ry(f14).zJ(i10).tU(f15).Ry(i11).Ry(jSONObject).tU(jSONObject2).Ry();
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.fzd fzdVar) {
        this.QlQ = fzdVar;
    }
}
