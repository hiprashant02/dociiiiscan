package com.bytedance.sdk.component.KN.Ry.LbE.Ry;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.sdk.component.KN.Ry.LbE.Ry {
    private int AC;
    private byte BOt;
    private long ISU;
    private long KN;
    private byte LbE;
    private String QM;
    private long QlQ;
    protected JSONObject Ry;
    private String jC;
    private String jOT;
    private tU tU;
    private byte zJ;

    public Ry(String str, JSONObject jSONObject) {
        this.QM = str;
        this.Ry = jSONObject;
    }

    public static com.bytedance.sdk.component.KN.Ry.LbE.Ry zJ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            Ry ry = new Ry();
            ry.Ry((byte) optInt);
            ry.tU((byte) optInt2);
            ry.Ry(jSONObject.optJSONObject(BoxEvent.TYPE));
            ry.Ry(jSONObject.optString("localId"));
            ry.tU(jSONObject.optString("genTime"));
            ry.Ry(jSONObject.optInt("channel"));
            return ry;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String AC() {
        return this.jC;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public int BOt() {
        return this.AC;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public synchronized JSONObject ISU() {
        tU tUVar;
        if (this.Ry == null && (tUVar = this.tU) != null) {
            this.Ry = tUVar.Ry(jOT());
        }
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public String KN() {
        if (!TextUtils.isEmpty(this.QM)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", this.QM);
                jSONObject.put(BoxEvent.TYPE, ISU());
                jSONObject.put("genTime", AC());
                jSONObject.put("priority", (int) this.LbE);
                jSONObject.put("type", (int) this.zJ);
                jSONObject.put("channel", this.AC);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public byte LbE() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public long QM() {
        return this.KN;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public byte QlQ() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public tU Ry() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public long jC() {
        return this.QlQ;
    }

    public String jOT() {
        return this.jOT;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public byte tU() {
        return this.BOt;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void Ry(JSONObject jSONObject) {
        this.Ry = jSONObject;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void tU(String str) {
        this.jC = str;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void Ry(byte b10) {
        this.zJ = b10;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void tU(long j10) {
        this.KN = j10;
    }

    public Ry(String str, tU tUVar) {
        this.QM = str;
        this.tU = tUVar;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void Ry(String str) {
        this.QM = str;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void tU(byte b10) {
        this.LbE = b10;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void Ry(long j10) {
        this.QlQ = j10;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void Ry(int i10) {
        this.AC = i10;
    }

    private Ry() {
    }

    public void zJ(byte b10) {
        this.BOt = b10;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public String zJ() {
        return this.QM;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry
    public void zJ(long j10) {
        this.ISU = j10;
    }
}
