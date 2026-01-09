package com.bytedance.sdk.openadsdk.fzd.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
/* loaded from: classes.dex */
public class tU {
    private int ISU;
    private String KN;
    private int LbE;
    private boolean QlQ;
    private String Ry;
    private vv tU;
    private String zJ;
    private int jC = 0;
    private int QM = 0;

    public int ISU() {
        return this.ISU;
    }

    public String KN() {
        return this.KN;
    }

    public int LbE() {
        return this.LbE;
    }

    public int QM() {
        return this.QM;
    }

    public boolean QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public int jC() {
        return this.jC;
    }

    public vv tU() {
        return this.tU;
    }

    public String zJ() {
        vv vvVar;
        if (TextUtils.isEmpty(this.zJ) && (vvVar = this.tU) != null) {
            this.zJ = xD.Ry(vvVar);
        }
        return this.zJ;
    }

    public void LbE(int i10) {
        this.QM = i10;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.zJ = str;
    }

    public void Ry(vv vvVar) {
        this.tU = vvVar;
    }

    public void tU(int i10) {
        this.ISU = i10;
    }

    public void Ry(int i10) {
        this.LbE = i10;
    }

    public void Ry(boolean z10) {
        this.QlQ = z10;
    }

    public void zJ(String str) {
        this.KN = str;
    }

    public void zJ(int i10) {
        this.jC = i10;
    }
}
