package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public ArrayList<Integer> LbE;
    public AdSlot QlQ;
    public String Ry;
    public int tU;
    public int zJ = 1;

    public AdSlot LbE() {
        return this.QlQ;
    }

    public ArrayList<Integer> QlQ() {
        return this.LbE;
    }

    public String Ry() {
        return this.Ry;
    }

    public int tU() {
        return this.tU;
    }

    public int zJ() {
        return this.zJ;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(int i10) {
        this.zJ = i10;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    public void Ry(AdSlot adSlot) {
        this.QlQ = adSlot;
    }

    public void Ry(ArrayList<Integer> arrayList) {
        this.LbE = arrayList;
    }

    public static void Ry(tU tUVar) {
        int tU;
        if (tUVar == null || tUVar.LbE() == null || (tU = tUVar.tU()) >= 0 || tU == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.model.tU.1
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", tU.this.zJ());
                jSONObject.put("err_code", tU.this.tU());
                jSONObject.put("server_res_str", tU.this.Ry());
                if (tU.this.QlQ() != null && tU.this.QlQ().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) tU.this.QlQ()).toString());
                }
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("rd_client_custom_error").Ry(tU.this.LbE().getDurationSlotType()).tU(jSONObject.toString());
            }
        });
    }
}
