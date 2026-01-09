package com.bytedance.sdk.openadsdk.LbE.Ry;

import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public int LbE;
    public AtomicInteger Ry = new AtomicInteger(0);
    public AtomicInteger tU = new AtomicInteger(0);
    public AtomicLong zJ = new AtomicLong(0);
    public AtomicInteger QlQ = new AtomicInteger(0);
    public Map<Integer, Integer> KN = new HashMap();
    public AtomicBoolean ISU = new AtomicBoolean(false);

    public tU(int i10) {
        this.LbE = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject Ry() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.Ry.get());
            jSONObject.put(b9.f.f23576e, this.tU.get());
            jSONObject.put("type", this.LbE);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.zJ.get() / this.Ry.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.KN.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.KN.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject tU() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.Ry.get());
            jSONObject.put(b9.f.f23576e, this.tU.get());
            jSONObject.put("type", this.LbE);
            jSONObject.put("time", this.QlQ.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
