package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class kj {
    private String KN;
    private double LbE;
    private boolean QlQ;
    private String Ry;
    private int tU;
    private int zJ;

    public String ISU() {
        return this.KN;
    }

    public boolean KN() {
        return this.QlQ;
    }

    public double LbE() {
        return this.LbE;
    }

    public boolean QlQ() {
        if (!TextUtils.isEmpty(this.Ry) && this.tU > 0 && this.zJ > 0) {
            return true;
        }
        return false;
    }

    public String Ry() {
        return this.Ry;
    }

    public int tU() {
        return this.tU;
    }

    public int zJ() {
        return this.zJ;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(int i10) {
        this.zJ = i10;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    public void tU(String str) {
        this.KN = str;
    }

    public void Ry(boolean z10) {
        this.QlQ = z10;
    }
}
