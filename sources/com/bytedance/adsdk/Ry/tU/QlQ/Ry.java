package com.bytedance.adsdk.Ry.tU.QlQ;
/* loaded from: classes.dex */
public class Ry {
    public static boolean LbE(char c10) {
        if ('+' != c10 && '-' != c10 && '*' != c10 && '/' != c10 && '%' != c10 && '=' != c10 && '>' != c10 && '<' != c10 && '!' != c10 && '&' != c10 && '|' != c10 && '?' != c10 && ':' != c10) {
            return false;
        }
        return true;
    }

    public static boolean Ry(char c10) {
        if (c10 == ' ') {
            return true;
        }
        return false;
    }

    public static boolean tU(char c10) {
        if (c10 < 'A' || c10 > 'Z') {
            if (c10 >= 'a' && c10 <= 'z') {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean zJ(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return true;
        }
        return false;
    }
}
