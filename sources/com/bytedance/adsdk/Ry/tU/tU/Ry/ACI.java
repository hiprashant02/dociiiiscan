package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ACI extends FtF {
    private static final ThreadLocal<StringBuilder> LbE = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.Ry.tU.tU.Ry.ACI.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: Ry */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public ACI() {
        super(com.bytedance.adsdk.Ry.tU.LbE.zJ.PLUS);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry;
        Object Ry2 = this.Ry.Ry(map);
        if (Ry2 == null || (Ry = this.tU.Ry(map)) == null) {
            return null;
        }
        if (!(Ry2 instanceof String) && !(Ry instanceof String)) {
            return com.bytedance.adsdk.Ry.tU.QlQ.Ry.jC.Ry((Number) Ry2, (Number) Ry);
        }
        StringBuilder sb2 = LbE.get();
        sb2.append(Ry2);
        sb2.append(Ry);
        String sb3 = sb2.toString();
        sb2.setLength(0);
        return sb3;
    }
}
