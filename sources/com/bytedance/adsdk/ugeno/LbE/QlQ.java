package com.bytedance.adsdk.ugeno.LbE;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.LbE.tU;
import com.bytedance.adsdk.ugeno.LbE.tU.Ry;
import com.bytedance.adsdk.ugeno.LbE.zJ.Ry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ implements ISU {
    private Map<String, com.bytedance.adsdk.ugeno.LbE.zJ.Ry> Ry;
    private com.bytedance.adsdk.ugeno.tU.zJ tU;
    private boolean zJ;

    public QlQ(com.bytedance.adsdk.ugeno.tU.zJ zJVar, Map<String, com.bytedance.adsdk.ugeno.LbE.zJ.Ry> map) {
        this.tU = zJVar;
        this.Ry = map;
    }

    public void LbE() {
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry = Ry("timer");
        if (Ry != null) {
            Ry.Ry(this);
            Ry.Ry(new Object[0]);
        }
    }

    public void Ry() {
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry = Ry("shake");
        if (Ry != null) {
            Ry.Ry(this);
            Ry.Ry(new Object[0]);
        }
    }

    public void tU() {
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry = Ry("twist");
        if (Ry != null) {
            Ry.Ry(this);
            Ry.Ry(new Object[0]);
        }
    }

    public void zJ() {
        for (Map.Entry<String, com.bytedance.adsdk.ugeno.LbE.zJ.Ry> entry : this.Ry.entrySet()) {
            if (entry != null) {
                com.bytedance.adsdk.ugeno.LbE.zJ.Ry value = entry.getValue();
                if (value instanceof com.bytedance.adsdk.ugeno.LbE.zJ.tU) {
                    value.Ry(this);
                    value.Ry(new Object[0]);
                }
            }
        }
    }

    public boolean Ry(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry = Ry("tap");
        if (Ry instanceof com.bytedance.adsdk.ugeno.LbE.zJ.LbE) {
            Ry.Ry(this);
            this.zJ = Ry.Ry(motionEvent);
        }
        if (this.zJ) {
            return true;
        }
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry2 = Ry("slide");
        if (Ry2 instanceof com.bytedance.adsdk.ugeno.LbE.zJ.zJ) {
            Ry2.Ry(this);
            return Ry2.Ry(motionEvent);
        }
        return this.zJ;
    }

    private void Ry(String str, List<tU.Ry> list) {
        com.bytedance.adsdk.ugeno.LbE.tU.Ry Ry;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (tU.Ry ry : list) {
            if (ry != null && (Ry = Ry.C0174Ry.Ry(this.tU, str, ry)) != null) {
                Ry.Ry();
            }
        }
    }

    public com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry(String str) {
        Map<String, com.bytedance.adsdk.ugeno.LbE.zJ.Ry> map = this.Ry;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.Ry.get(str);
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.ISU
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, List<tU.Ry> list) {
        Ry(str, list);
    }

    public static QlQ Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str) {
        com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry;
        if (zJVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                HashMap hashMap = new HashMap();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null && (Ry = Ry.C0175Ry.Ry(zJVar.QM().getContext(), zJVar, optJSONObject, zJVar.BOt())) != null) {
                        hashMap.put(Ry.tU(), Ry);
                    }
                }
                return new QlQ(zJVar, hashMap);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
