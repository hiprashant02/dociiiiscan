package com.bytedance.sdk.openadsdk.LbE;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    private long LbE;
    private long QlQ;
    private long Ry;
    private long tU;
    private long zJ;

    public void LbE(long j10) {
        if (this.LbE <= 0) {
            this.LbE = j10;
        }
    }

    public void QlQ(long j10) {
        if (this.QlQ <= 0) {
            this.QlQ = j10;
        }
    }

    public void Ry(long j10) {
        if (this.Ry <= 0) {
            this.Ry = j10;
        }
    }

    public void tU(long j10) {
        if (this.tU <= 0) {
            this.tU = j10;
        }
    }

    public void zJ(long j10) {
        if (this.zJ <= 0) {
            this.zJ = j10;
        }
    }

    public boolean Ry() {
        return this.Ry > 0;
    }

    public JSONObject tU() {
        return Ry((JSONObject) null);
    }

    public void Ry(long j10, float f10) {
        if (f10 > 0.0f) {
            Ry(j10);
        }
        double d10 = f10;
        if (d10 >= 0.25d) {
            Ry(j10);
            tU(j10);
        }
        if (d10 >= 0.5d) {
            Ry(j10);
            tU(j10);
            zJ(j10);
        }
        if (d10 >= 0.75d) {
            Ry(j10);
            tU(j10);
            zJ(j10);
            LbE(j10);
        }
        if (f10 >= 1.0f) {
            Ry(j10);
            tU(j10);
            zJ(j10);
            LbE(j10);
            QlQ(j10);
        }
    }

    public JSONObject Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j10 = this.Ry;
        if (j10 > 0) {
            jSONObject.put("show_start", j10);
            long j11 = this.tU;
            if (j11 > 0) {
                jSONObject.put("show_firstQuartile", j11);
                long j12 = this.zJ;
                if (j12 > 0) {
                    jSONObject.put("show_mid", j12);
                    long j13 = this.LbE;
                    if (j13 > 0) {
                        jSONObject.put("show_thirdQuartile", j13);
                        long j14 = this.QlQ;
                        if (j14 > 0) {
                            jSONObject.put("show_full", j14);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
