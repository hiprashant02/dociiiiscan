package com.bytedance.adsdk.Ry;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class ISU {
    public static Object Ry(com.bytedance.adsdk.Ry.tU.Ry.Ry ry) {
        QlQ Ry;
        if (ry == null || (Ry = Ry(ry.Ry())) == null) {
            return null;
        }
        return Ry.Ry(null, ry.tU());
    }

    public static QlQ Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 3143097:
                if (str.equals("find")) {
                    c10 = 0;
                    break;
                }
                break;
            case 96955127:
                if (str.equals("exist")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c10 = 2;
                    break;
                }
                break;
            case 2056988195:
                if (str.equals("isDigit")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new zJ();
            case 1:
                return new tU();
            case 2:
                return new KN();
            case 3:
                return new LbE();
            default:
                return null;
        }
    }
}
