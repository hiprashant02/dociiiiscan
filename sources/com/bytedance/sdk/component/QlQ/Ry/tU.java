package com.bytedance.sdk.component.QlQ.Ry;

import com.bytedance.sdk.component.QlQ.AC;
import com.bytedance.sdk.component.QlQ.QM;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class tU {
    public static AC Ry() {
        return new AC() { // from class: com.bytedance.sdk.component.QlQ.Ry.tU.1
            private WeakHashMap<String, String> Ry = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.QlQ.AC
            public String Ry(QM qm2) {
                return Ry(qm2.Ry() + "#width=" + qm2.tU() + "#height=" + qm2.zJ() + "#scaletype=" + qm2.LbE() + "#bitmapConfig=" + qm2.KN());
            }

            @Override // com.bytedance.sdk.component.QlQ.AC
            public String tU(QM qm2) {
                return Ry(qm2.Ry());
            }

            private String Ry(String str) {
                String str2 = this.Ry.get(str);
                if (str2 == null) {
                    String Ry = com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(str);
                    this.Ry.put(str, Ry);
                    return Ry;
                }
                return str2;
            }
        };
    }
}
