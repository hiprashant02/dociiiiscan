package com.bytedance.adsdk.Ry.tU;

import com.bytedance.adsdk.Ry.tU.zJ.Ry.BOt;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.ISU;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.KN;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.LbE;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.QM;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.QlQ;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.jC;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.tU;
import com.bytedance.adsdk.Ry.tU.zJ.Ry.zJ;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private static final com.bytedance.adsdk.Ry.tU.zJ.Ry Ry;
    private Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> LbE = new LinkedList();
    private String QlQ;
    private final com.bytedance.adsdk.Ry.tU.zJ.Ry tU;
    private com.bytedance.adsdk.Ry.tU.tU.Ry zJ;

    static {
        int i10 = 8;
        KN[] knArr = {new BOt(), new LbE(), new QM(), new tU(), new QlQ(), new com.bytedance.adsdk.Ry.tU.zJ.Ry.Ry(), new ISU(), new zJ(), new jC()};
        final com.bytedance.adsdk.Ry.tU.zJ.Ry ry = new com.bytedance.adsdk.Ry.tU.zJ.Ry() { // from class: com.bytedance.adsdk.Ry.tU.Ry.1
            @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry
            public int Ry(String str, int i11, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque) {
                return i11;
            }
        };
        while (i10 >= 0) {
            final KN kn2 = knArr[i10];
            i10--;
            ry = new com.bytedance.adsdk.Ry.tU.zJ.Ry() { // from class: com.bytedance.adsdk.Ry.tU.Ry.2
                @Override // com.bytedance.adsdk.Ry.tU.zJ.Ry
                public int Ry(String str, int i11, Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque) {
                    return KN.this.Ry(str, i11, deque, ry);
                }
            };
        }
        Ry = ry;
    }

    private Ry(String str, com.bytedance.adsdk.Ry.tU.zJ.Ry ry) {
        this.tU = ry;
        this.QlQ = str;
        try {
            Ry();
        } catch (Exception e10) {
            throw new com.bytedance.adsdk.Ry.Ry.tU(str, e10);
        }
    }

    public static Ry Ry(String str) {
        return new Ry(str, Ry);
    }

    private void Ry() {
        int length = this.QlQ.length();
        int i10 = 0;
        while (i10 < length) {
            int Ry2 = this.tU.Ry(this.QlQ, i10, this.LbE);
            if (Ry2 == i10) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.QlQ.substring(0, i10));
            }
            i10 = Ry2;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.Ry.tU.tU.Ry pollFirst = this.LbE.pollFirst();
            if (pollFirst != null) {
                arrayList.add(0, pollFirst);
            } else {
                this.zJ = com.bytedance.adsdk.Ry.tU.QlQ.tU.Ry(arrayList, this.QlQ, i10);
                this.LbE = null;
                return;
            }
        }
    }

    public <T> T Ry(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("default_key", jSONObject);
        return (T) Ry(hashMap);
    }

    public <T> T Ry(Map<String, JSONObject> map) {
        return (T) this.zJ.Ry(map);
    }
}
