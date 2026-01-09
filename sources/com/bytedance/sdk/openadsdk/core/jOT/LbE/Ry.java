package com.bytedance.sdk.openadsdk.core.jOT.LbE;

import com.bytedance.adsdk.ugeno.core.kj;
import com.bytedance.sdk.component.adexpress.tU.yN;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry extends yN {
    private float LbE;
    private JSONObject Ry;
    private kj tU;
    private float zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jOT.LbE.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0240Ry extends yN.Ry {
        private float LbE;
        private JSONObject Ry;
        private kj tU;
        private float zJ;

        public C0240Ry tU(float f10) {
            this.LbE = f10;
            return this;
        }

        public C0240Ry Ry(JSONObject jSONObject) {
            this.Ry = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.tU.yN.Ry
        /* renamed from: tU */
        public Ry Ry() {
            return new Ry(this);
        }

        public C0240Ry Ry(kj kjVar) {
            this.tU = kjVar;
            return this;
        }

        public C0240Ry Ry(float f10) {
            this.zJ = f10;
            return this;
        }
    }

    public Ry(C0240Ry c0240Ry) {
        super(c0240Ry);
        this.Ry = c0240Ry.Ry;
        this.tU = c0240Ry.tU;
        this.zJ = c0240Ry.zJ;
        this.LbE = c0240Ry.LbE;
    }

    public float VgX() {
        return this.LbE;
    }

    public JSONObject bi() {
        return this.Ry;
    }

    public kj iy() {
        return this.tU;
    }

    public float utO() {
        return this.zJ;
    }
}
