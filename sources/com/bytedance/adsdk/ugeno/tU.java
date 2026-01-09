package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.box.androidsdk.content.models.BoxOrder;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.core.QM;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends com.bytedance.adsdk.ugeno.tU.Ry<com.bytedance.adsdk.ugeno.KN.tU> {
    private com.bytedance.adsdk.ugeno.tU.zJ AH;
    private int JjF;
    private boolean LbE;
    private boolean OT;
    private float PH;
    private String RBl;
    private int Sp;
    private float TD;
    private float XqX;

    /* renamed from: ib  reason: collision with root package name */
    private float f10634ib;
    private String tU;
    private float vIB;
    private float wz;
    private JSONArray xcC;
    private boolean zJ;

    public tU(Context context) {
        super(context);
        this.zJ = true;
        this.LbE = true;
        this.f10634ib = 0.0f;
        this.PH = 2000.0f;
        this.RBl = "normal";
        this.OT = true;
        this.Sp = Color.parseColor("#666666");
        this.JjF = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public View LbE() {
        com.bytedance.adsdk.ugeno.KN.tU tUVar = new com.bytedance.adsdk.ugeno.KN.tU(this.QlQ);
        this.jC = tUVar;
        tUVar.Ry((zJ) this);
        return this.jC;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        JSONArray jSONArray = this.xcC;
        if (jSONArray != null && jSONArray.length() > 0) {
            ((com.bytedance.adsdk.ugeno.KN.tU) this.jC).LbE((int) this.TD).QlQ((int) this.XqX).KN((int) this.wz).tU(this.OT).tU(this.JjF).zJ(this.Sp).Ry(this.RBl).zJ(this.zJ).Ry(this.vIB).Ry(this.LbE).Ry((int) this.PH).tU(this.OT);
            for (int i10 = 0; i10 < this.xcC.length(); i10++) {
                QM qm2 = new QM(this.QlQ);
                qm2.Ry(this.GzA);
                com.bytedance.adsdk.ugeno.tU.zJ<View> tU = qm2.tU(this.AH.VgX(), null);
                qm2.tU(this.xcC.optJSONObject(i10));
                ((com.bytedance.adsdk.ugeno.KN.tU) this.jC).Ry((com.bytedance.adsdk.ugeno.KN.tU) tU);
            }
            if (this.LbE) {
                ((com.bytedance.adsdk.ugeno.KN.tU) this.jC).Ry();
            }
        }
    }

    public void Ry(com.bytedance.adsdk.ugeno.KN.zJ zJVar) {
        T t10 = this.jC;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.KN.tU) t10).setOnPageChangeListener(zJVar);
        }
    }

    public void Ry(int i10) {
        T t10 = this.jC;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.KN.tU) t10).QM(i10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.AH = zJVar;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1657957217:
                if (str.equals("delayStart")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    c10 = 3;
                    break;
                }
                break;
            case -962590849:
                if (str.equals(BoxOrder.FIELD_DIRECTION)) {
                    c10 = 4;
                    break;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    c10 = 5;
                    break;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c10 = 7;
                    break;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    c10 = '\r';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.f10634ib = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 1:
                this.Sp = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case 2:
                this.wz = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 3:
                this.RBl = str2;
                return;
            case 4:
                this.tU = str2;
                return;
            case 5:
                this.OT = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, true);
                return;
            case 6:
                this.XqX = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 7:
                this.zJ = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, true);
                return;
            case '\b':
                this.PH = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 500.0f);
                return;
            case '\t':
                this.vIB = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 1.0f);
                return;
            case '\n':
                this.TD = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 11:
                this.JjF = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case '\f':
                this.LbE = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, true);
                return;
            case '\r':
                this.xcC = com.bytedance.adsdk.ugeno.ISU.tU.Ry(str2, (JSONArray) null);
                return;
            default:
                return;
        }
    }
}
