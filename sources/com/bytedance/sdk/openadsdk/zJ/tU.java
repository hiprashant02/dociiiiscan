package com.bytedance.sdk.openadsdk.zJ;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.vv;
import java.util.List;
/* loaded from: classes.dex */
public class tU {
    private static volatile tU Ry;
    private final vv<com.bytedance.sdk.openadsdk.LbE.Ry> tU = FtF.zJ();

    private tU() {
    }

    public static tU Ry() {
        if (Ry == null) {
            synchronized (tU.class) {
                if (Ry == null) {
                    Ry = new tU();
                }
            }
        }
        return Ry;
    }

    public void Ry(String str, List<FilterWord> list, String str2) {
        Ry(str, list, null, null, str2);
    }

    public void Ry(String str, List<FilterWord> list, String str2, String str3, String str4) {
        this.tU.Ry(str, list, str2, str3, str4);
    }
}
