package com.bytedance.sdk.component.Ry;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class pjf {
    public final String ISU;
    public final String KN;
    public final String LbE;
    public final String QlQ;
    public final int Ry;
    public final String jC;
    public final String tU;
    public final String zJ;

    /* loaded from: classes.dex */
    public static final class Ry {
        private String ISU;
        private String KN;
        private String LbE;
        private String QlQ;
        private String Ry;
        private String tU;
        private String zJ;

        private Ry() {
        }

        public Ry ISU(String str) {
            this.ISU = str;
            return this;
        }

        public Ry KN(String str) {
            this.KN = str;
            return this;
        }

        public Ry LbE(String str) {
            this.LbE = str;
            return this;
        }

        public Ry QlQ(String str) {
            this.QlQ = str;
            return this;
        }

        public Ry Ry(String str) {
            this.Ry = str;
            return this;
        }

        public Ry tU(String str) {
            this.tU = str;
            return this;
        }

        public Ry zJ(String str) {
            this.zJ = str;
            return this;
        }

        public pjf Ry() {
            return new pjf(this);
        }
    }

    public static Ry Ry() {
        return new Ry();
    }

    public String toString() {
        return "methodName: " + this.LbE + ", params: " + this.QlQ + ", callbackId: " + this.KN + ", type: " + this.zJ + ", version: " + this.tU + ", ";
    }

    private pjf(String str, int i10) {
        this.tU = null;
        this.zJ = null;
        this.LbE = null;
        this.QlQ = null;
        this.KN = str;
        this.ISU = null;
        this.Ry = i10;
        this.jC = null;
    }

    public static pjf Ry(String str, int i10) {
        return new pjf(str, i10);
    }

    public static boolean Ry(pjf pjfVar) {
        return pjfVar == null || pjfVar.Ry != 1 || TextUtils.isEmpty(pjfVar.LbE) || TextUtils.isEmpty(pjfVar.QlQ);
    }

    private pjf(Ry ry) {
        this.tU = ry.Ry;
        this.zJ = ry.tU;
        this.LbE = ry.zJ;
        this.QlQ = ry.LbE;
        this.KN = ry.QlQ;
        this.ISU = ry.KN;
        this.Ry = 1;
        this.jC = ry.ISU;
    }
}
