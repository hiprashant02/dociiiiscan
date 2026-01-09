package com.bytedance.adsdk.tU.zJ;
/* loaded from: classes.dex */
public class KN {
    public final float Ry;
    public final float tU;
    private final String zJ;

    public KN(String str, float f10, float f11) {
        this.zJ = str;
        this.tU = f11;
        this.Ry = f10;
    }

    public boolean Ry(String str) {
        if (this.zJ.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.zJ.endsWith("\r")) {
            String str2 = this.zJ;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
