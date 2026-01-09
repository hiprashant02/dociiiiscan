package com.bytedance.sdk.openadsdk.core.jOT.zJ;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.core.yN;
import com.bytedance.adsdk.ugeno.tU.zJ;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jOT.Ry.tU;
import com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry;
import com.bytedance.sdk.openadsdk.core.kV;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.vungle.ads.internal.presenter.i;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU implements yN, Ry.InterfaceC0243Ry {
    protected static int Ry = 8;
    private String AC;
    private long ACI;
    private final com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU BOt;
    private float FtF;
    private String ISU;
    private String KN;
    private final vv LbE;
    private JSONObject QM;
    private final com.bytedance.sdk.openadsdk.core.jOT.KN.Ry QlQ;
    private float fzd;
    private String jC;
    private com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry jOT;

    /* renamed from: kj  reason: collision with root package name */
    private float f10879kj;
    private float pjf;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10880ri = true;
    private Ry tU;
    private long vv;
    private View yN;
    private final Activity zJ;

    public tU(Activity activity, vv vvVar, com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry, String str, com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU tUVar) {
        this.zJ = activity;
        this.AC = str;
        this.LbE = vvVar;
        this.BOt = tUVar;
        this.QlQ = ry;
    }

    private void tU() {
        int HVo = this.LbE.HVo();
        if (HVo != 2 && HVo != 3) {
            if (HVo == 4) {
                ISU.Ry(this.zJ, this.LbE, this.AC).LbE();
                return;
            } else if (HVo != 5) {
                return;
            } else {
                xD.zJ(this.zJ, this.LbE.FGr());
                return;
            }
        }
        if (HVo == 3) {
            String rn2 = this.LbE.rn();
            if (!TextUtils.isEmpty(rn2) && rn2.contains("play.google.com/store")) {
                if (LbE.Ry(this.zJ, rn2, rn2.substring(rn2.indexOf("?id=") + 4), this.AC, this.LbE)) {
                    return;
                }
            }
        }
        Activity activity = this.zJ;
        vv vvVar = this.LbE;
        int Ry2 = xD.Ry(this.AC);
        String str = this.AC;
        kV.Ry((Context) activity, vvVar, Ry2, (PAGNativeAd) null, (PangleAd) null, str, ISU.Ry(this.zJ, this.LbE, str), true, 0);
    }

    public void Ry() {
        if (this.LbE == null) {
            this.BOt.Ry(1, "material is null", "net");
        } else if (this.QlQ == null) {
            this.BOt.Ry(1, "material ugen template is null", "net");
        } else {
            this.tU = new Ry(this.zJ);
            this.jC = this.QlQ.zJ();
            this.KN = this.QlQ.Ry();
            this.ISU = this.QlQ.tU();
            this.QM = this.LbE.Qd();
            this.BOt.Ry("endcard");
            com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry("endcard", this.jC, this.KN, this.ISU, "", new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.jOT.zJ.tU.1
                @Override // com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry
                public void Ry(JSONObject jSONObject, String str) {
                    tU tUVar = tU.this;
                    tUVar.Ry(jSONObject, tUVar.QM);
                    tU.this.BOt.tU(str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry
                public void Ry(int i10, String str, String str2) {
                    tU.this.BOt.Ry(i10, str, str2);
                }
            });
        }
    }

    public void Ry(View view) {
        this.yN = view;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry ry) {
        this.jOT = ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        this.tU.Ry((Ry.InterfaceC0243Ry) this);
        this.tU.Ry((yN) this);
        this.BOt.Ry();
        this.tU.Ry(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.jOT.QlQ.LbE() { // from class: com.bytedance.sdk.openadsdk.core.jOT.zJ.tU.2
            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.LbE
            public void Ry(int i10, String str) {
                if (tU.this.BOt != null) {
                    tU.this.BOt.Ry(i10, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.LbE
            public void Ry(zJ<View> zJVar) {
                if (tU.this.BOt != null) {
                    tU.this.BOt.Ry(zJVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry.InterfaceC0243Ry
    public void Ry(BOt bOt) {
        String optString = bOt.zJ().optString("type");
        optString.hashCode();
        char c10 = 65535;
        switch (optString.hashCode()) {
            case -314498168:
                if (optString.equals("privacy")) {
                    c10 = 0;
                    break;
                }
                break;
            case 94756344:
                if (optString.equals(i.CLOSE)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1820422063:
                if (optString.equals("creative")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (this.zJ == null || TextUtils.isEmpty(FtF.LbE().xD())) {
                    return;
                }
                TTWebsiteActivity.Ry(this.zJ, this.LbE, this.AC);
                return;
            case 1:
                com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry ry = this.jOT;
                if (ry != null) {
                    ry.tU();
                    return;
                }
                return;
            case 2:
                if (this.zJ == null || this.LbE == null) {
                    return;
                }
                tU();
                Activity activity = this.zJ;
                if (activity instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.tU) {
                    ((com.bytedance.sdk.openadsdk.core.yN.LbE.tU) activity).LbE();
                }
                Ry(bOt, this.LbE);
                return;
            default:
                return;
        }
    }

    private void Ry(BOt bOt, vv vvVar) {
        int[] iArr;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.fzd);
            jSONObject.put("down_y", this.f10879kj);
            jSONObject.put("down_time", this.ACI);
            jSONObject.put("up_x", this.pjf);
            jSONObject.put("up_y", this.FtF);
            jSONObject.put("up_time", this.vv);
            View QM = bOt.Ry().QM();
            int i10 = 1;
            if (QM != null) {
                JSONObject jSONObject2 = new JSONObject();
                QM.getLocationOnScreen(new int[2]);
                jSONObject2.put("width", QM.getWidth());
                jSONObject2.put("height", QM.getHeight());
                jSONObject2.put("left", iArr[0]);
                jSONObject2.put("top", iArr[1]);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.yN;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.yN.getWidth());
                jSONObject.put("button_height", this.yN.getHeight());
            }
            View findViewById = this.zJ.findViewById(16908290);
            if (findViewById != null) {
                int[] iArr3 = new int[2];
                findViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", findViewById.getWidth());
                jSONObject.put("height", findViewById.getHeight());
            }
            jSONObject.put("click_area_type", bOt.Ry().kV());
            jSONObject.put("brick_id", bOt.Ry().gM());
            jSONObject.put("endcard_id", this.KN);
            jSONObject.put("click_scence", 2);
            if (!this.f10880ri) {
                i10 = 2;
            }
            jSONObject.put("user_behavior_type", i10);
            com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry ry = this.jOT;
            if (ry != null) {
                jSONObject.put("endcard_type", ry.Ry());
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, this.AC, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.yN
    public void Ry(zJ zJVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ACI = System.currentTimeMillis();
            this.fzd = motionEvent.getRawX();
            this.f10879kj = motionEvent.getRawY();
            this.f10880ri = true;
        } else if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.fzd) >= Ry || Math.abs(motionEvent.getRawY() - this.f10879kj) >= Ry) {
                this.f10880ri = false;
            }
        } else {
            this.pjf = motionEvent.getRawX();
            this.FtF = motionEvent.getRawY();
            if (Math.abs(this.pjf - this.fzd) >= Ry || Math.abs(this.FtF - this.f10879kj) >= Ry) {
                this.f10880ri = false;
            }
            this.vv = System.currentTimeMillis();
        }
    }
}
