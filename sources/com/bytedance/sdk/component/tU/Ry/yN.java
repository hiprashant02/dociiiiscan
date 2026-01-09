package com.bytedance.sdk.component.tU.Ry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class yN {
    public jOT Ry;
    public com.bytedance.sdk.component.zJ.Ry.Ry tU = new com.bytedance.sdk.component.zJ.Ry.Ry();

    /* loaded from: classes.dex */
    public static class Ry {
        int ISU;
        fzd KN;
        String LbE;
        Object QlQ;
        com.bytedance.sdk.component.tU.Ry.Ry Ry;
        String jC;
        Map<String, List<String>> tU;
        ISU zJ;

        public Ry() {
            this.tU = new HashMap();
        }

        public Ry Ry(com.bytedance.sdk.component.tU.Ry.Ry ry) {
            this.Ry = ry;
            return this;
        }

        public Ry tU(String str) {
            return Ry(ISU.zJ(str));
        }

        public Ry Ry(String str) {
            this.jC = str;
            return this;
        }

        public Ry tU(String str, String str2) {
            if (!this.tU.containsKey(str)) {
                this.tU.put(str, new ArrayList());
            }
            this.tU.get(str).add(str2);
            return this;
        }

        Ry(yN yNVar) {
            this.zJ = yNVar.tU();
            this.LbE = yNVar.zJ();
            this.tU = yNVar.LbE();
            this.QlQ = yNVar.Ry();
            this.KN = yNVar.jC();
            this.Ry = yNVar.QlQ();
            this.ISU = yNVar.ISU();
            this.jC = yNVar.KN();
        }

        public Ry Ry(int i10) {
            this.ISU = i10;
            return this;
        }

        public Ry Ry(Object obj) {
            this.QlQ = obj;
            return this;
        }

        public Ry Ry(ISU isu) {
            this.zJ = isu;
            return this;
        }

        public yN tU() {
            return new yN() { // from class: com.bytedance.sdk.component.tU.Ry.yN.Ry.1
                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public int ISU() {
                    return Ry.this.ISU;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public String KN() {
                    return Ry.this.jC;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public Map LbE() {
                    return Ry.this.tU;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public com.bytedance.sdk.component.tU.Ry.Ry QlQ() {
                    return Ry.this.Ry;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public Object Ry() {
                    return Ry.this.QlQ;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public fzd jC() {
                    return Ry.this.KN;
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public ISU tU() {
                    return Ry.this.zJ;
                }

                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.tU.Ry.yN
                public String zJ() {
                    return Ry.this.LbE;
                }
            };
        }

        public Ry Ry(String str, String str2) {
            return tU(str, str2);
        }

        public Ry Ry() {
            return Ry("GET", (fzd) null);
        }

        private Ry Ry(String str, fzd fzdVar) {
            this.LbE = str;
            this.KN = fzdVar;
            return this;
        }

        public Ry Ry(fzd fzdVar) {
            return Ry("POST", fzdVar);
        }
    }

    public abstract int ISU();

    public abstract String KN();

    public abstract Map<String, List<String>> LbE();

    public Ry QM() {
        return new Ry(this);
    }

    public abstract com.bytedance.sdk.component.tU.Ry.Ry QlQ();

    public abstract Object Ry();

    public void Ry(jOT jot) {
        this.Ry = jot;
    }

    public fzd jC() {
        return null;
    }

    public abstract ISU tU();

    public abstract String zJ();
}
