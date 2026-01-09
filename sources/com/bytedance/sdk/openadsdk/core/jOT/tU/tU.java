package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class tU extends com.bytedance.adsdk.ugeno.QM.KN.tU {
    private String LbE;

    /* renamed from: ib  reason: collision with root package name */
    private String f10878ib;

    public tU(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU
    public void ISU(String str) {
        float f10;
        float f11;
        str = (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) ? "" : "";
        if (TextUtils.isEmpty(this.f10878ib) || TextUtils.equals(this.f10878ib, "null")) {
            this.f10878ib = "";
        }
        if (TextUtils.isEmpty(this.LbE) || TextUtils.equals(this.LbE, "null")) {
            this.LbE = "";
        }
        String str2 = this.LbE + str + this.f10878ib;
        ((com.bytedance.adsdk.ugeno.QM.KN.tU) this).Ry = str2;
        ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setText(str2);
        try {
            if (this.uV) {
                f10 = this.gM;
            } else {
                f10 = this.iy;
            }
            if (this.NpP) {
                f11 = this.kV;
            } else {
                f11 = this.iy;
            }
            float measureText = ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).getPaint().measureText(((com.bytedance.adsdk.ugeno.QM.KN.tU) this).Ry);
            if (measureText >= 0.0f) {
                QlQ((int) (f10 + measureText + f11));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU, com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        if (!str.equals("before")) {
            if (str.equals("after")) {
                this.f10878ib = str2;
                return;
            }
            return;
        }
        this.LbE = str2;
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        if (TextUtils.isEmpty(this.f10878ib) || TextUtils.equals(this.f10878ib, "null")) {
            this.f10878ib = "";
        }
        if (TextUtils.isEmpty(this.LbE) || TextUtils.equals(this.LbE, "null")) {
            this.LbE = "";
        }
        String str = this.LbE + this.f10878ib;
        ((com.bytedance.adsdk.ugeno.QM.KN.tU) this).Ry = str;
        ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setText(str);
        ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setGravity(17);
    }
}
