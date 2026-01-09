package com.bytedance.sdk.openadsdk.multipro.tU;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    public long ISU;
    public long KN;
    public boolean LbE;
    public long QlQ;
    public boolean Ry;
    public boolean tU;
    public boolean zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0257Ry {
        Ry KN();
    }

    public Ry LbE(boolean z10) {
        this.zJ = z10;
        return this;
    }

    public Ry Ry(boolean z10) {
        this.LbE = z10;
        return this;
    }

    public Ry tU(boolean z10) {
        this.Ry = z10;
        return this;
    }

    public Ry zJ(boolean z10) {
        this.tU = z10;
        return this;
    }

    public Ry Ry(long j10) {
        this.QlQ = j10;
        return this;
    }

    public Ry tU(long j10) {
        this.KN = j10;
        return this;
    }

    public Ry zJ(long j10) {
        this.ISU = j10;
        return this;
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.Ry);
            jSONObject.put("isFromVideoDetailPage", this.tU);
            jSONObject.put("isFromDetailPage", this.zJ);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.QlQ);
            jSONObject.put("totalPlayDuration", this.KN);
            jSONObject.put("currentPlayPosition", this.ISU);
            jSONObject.put("isAutoPlay", this.LbE);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static Ry Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Ry ry = new Ry();
        ry.tU(jSONObject.optBoolean("isCompleted"));
        ry.zJ(jSONObject.optBoolean("isFromVideoDetailPage"));
        ry.LbE(jSONObject.optBoolean("isFromDetailPage"));
        ry.Ry(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        ry.tU(jSONObject.optLong("totalPlayDuration"));
        ry.zJ(jSONObject.optLong("currentPlayPosition"));
        ry.Ry(jSONObject.optBoolean("isAutoPlay"));
        return ry;
    }
}
