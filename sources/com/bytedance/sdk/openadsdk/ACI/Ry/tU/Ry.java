package com.bytedance.sdk.openadsdk.ACI.Ry.tU;

import com.bytedance.sdk.openadsdk.core.FtF;
import com.ironsource.ge;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry tU;
    private String Ry = "";

    private Ry() {
    }

    public static Ry Ry() {
        if (tU == null) {
            synchronized (Ry.class) {
                if (tU == null) {
                    tU = new Ry();
                }
            }
        }
        return tU;
    }

    public String tU() {
        if (FtF.LbE().bi(ge.S0)) {
            return this.Ry;
        }
        return "";
    }

    public void Ry(String str) {
        this.Ry = str;
    }
}
