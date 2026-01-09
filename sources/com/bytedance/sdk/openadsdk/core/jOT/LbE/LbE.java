package com.bytedance.sdk.openadsdk.core.jOT.LbE;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.ACI;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.KN;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class LbE {
    private final JSONObject AC;
    private KN BOt;
    private final Context ISU;
    private com.bytedance.adsdk.ugeno.tU.zJ LbE;
    private final String QM;
    private com.bytedance.adsdk.ugeno.tU.zJ QlQ;
    private boolean fzd;
    private final vv jC;
    private JSONObject jOT;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10872kj;
    private JSONArray pjf;
    private boolean yN;
    private com.bytedance.adsdk.ugeno.tU.zJ zJ;
    private int Ry = -1;
    private int tU = -1;
    private final String KN = "UGenSwiperEvent";

    public LbE(Context context, vv vvVar, String str, JSONObject jSONObject) {
        this.ISU = context;
        this.jC = vvVar;
        this.QM = str;
        this.AC = jSONObject;
    }

    public JSONObject LbE() {
        return this.jOT;
    }

    public void tU() {
        int i10;
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.QlQ;
        if (!(zJVar instanceof com.bytedance.adsdk.ugeno.tU) || (i10 = this.Ry) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.tU) zJVar).Ry(i10 - 1);
    }

    public void zJ() {
        int i10;
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.QlQ;
        if (!(zJVar instanceof com.bytedance.adsdk.ugeno.tU) || (i10 = this.Ry) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.tU) zJVar).Ry(i10 + 1);
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ = zJVar.zJ("swiperLayout");
        this.QlQ = zJ;
        if (zJ instanceof com.bytedance.adsdk.ugeno.tU) {
            this.pjf = this.AC.optJSONArray("dpa_data");
            this.zJ = zJVar.zJ("swiperLeftArrow");
            this.LbE = zJVar.zJ("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.tU) this.QlQ).Ry(new com.bytedance.adsdk.ugeno.KN.zJ() { // from class: com.bytedance.sdk.openadsdk.core.jOT.LbE.LbE.1
                @Override // com.bytedance.adsdk.ugeno.KN.zJ
                public void Ry(boolean z10, int i10, int i11, boolean z11, boolean z12) {
                    LbE.this.tU = i10;
                    LbE.this.Ry = i11;
                    LbE.this.yN = z10;
                    LbE.this.fzd = z11;
                    LbE.this.f10872kj = z12;
                    LbE.this.Ry(z10, z11, z12);
                    LbE.this.Ry(i10);
                }
            });
        }
    }

    public void Ry() {
        Ry(this.yN, this.fzd, this.f10872kj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10, boolean z11, boolean z12) {
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.zJ;
        if (zJVar == null || this.LbE == null) {
            return;
        }
        View QM = zJVar.QM();
        View QM2 = this.LbE.QM();
        JSONArray jSONArray = this.pjf;
        if (jSONArray != null && jSONArray.length() == 1) {
            QM.setVisibility(8);
            QM2.setVisibility(8);
        } else if (z10) {
        } else {
            if (z11) {
                if (QM instanceof TextView) {
                    Ry((TextView) QM, 90);
                }
                if (QM2 instanceof TextView) {
                    Ry((TextView) QM2, LoaderCallbackInterface.INIT_FAILED);
                }
            } else if (z12) {
                if (QM instanceof TextView) {
                    Ry((TextView) QM, LoaderCallbackInterface.INIT_FAILED);
                }
                if (QM2 instanceof TextView) {
                    Ry((TextView) QM2, 90);
                }
            } else {
                if (QM instanceof TextView) {
                    Ry((TextView) QM, LoaderCallbackInterface.INIT_FAILED);
                }
                if (QM2 instanceof TextView) {
                    Ry((TextView) QM2, LoaderCallbackInterface.INIT_FAILED);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", i10);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.jC, this.QM, "carousel_show", jSONObject);
    }

    private void Ry(TextView textView, int i10) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i10, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void Ry(KN kn2) {
        this.BOt = kn2;
    }

    public boolean Ry(BOt bOt) {
        JSONObject optJSONObject;
        this.jOT = null;
        int i10 = this.tU;
        if (i10 != -1 && i10 != 0) {
            try {
                JSONObject zJ = bOt.zJ();
                if (zJ != null && (optJSONObject = zJ.optJSONObject("related_dpa_click")) != null) {
                    boolean optBoolean = optJSONObject.optBoolean("enableOpenExternalUrl");
                    int optInt = optJSONObject.optInt("landingStyle");
                    if (optBoolean && optInt != -1) {
                        if (this.pjf != null) {
                            String Ry = com.bytedance.adsdk.ugeno.zJ.tU.Ry(optJSONObject.optString("url"), this.pjf.optJSONObject(this.tU));
                            String Ry2 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(optJSONObject.optString("fallback_url"), this.pjf.optJSONObject(this.tU));
                            optJSONObject.put("url", Ry);
                            optJSONObject.put("fallback_url", Ry2);
                            Ry(optJSONObject, this.pjf.optJSONObject(this.tU));
                        }
                        Ry(optJSONObject, bOt.Ry().QM());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th2) {
                AC.Ry("UGenSwiperEvent", th2.getMessage());
            }
        }
        return false;
    }

    private void Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
        this.jOT = optJSONObject;
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    this.jOT.putOpt(next, com.bytedance.adsdk.ugeno.zJ.tU.Ry((String) this.jOT.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.jOT);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0008, code lost:
        if (r4 != 3) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean Ry(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            goto L27
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.kj.Ry(r6)
            if (r4 != 0) goto L26
            goto L27
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.kj.Ry(r5)
            if (r4 != 0) goto L26
            goto L27
        L26:
            r0 = r1
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jOT.LbE.LbE.Ry(int, java.lang.String, java.lang.String):boolean");
    }

    private void Ry(JSONObject jSONObject, View view) {
        if (Ry(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            ACI.Ry(Ry(view), this.ISU instanceof Activity, jSONObject, this.jC, this.QM, xD.Ry(this.QM), null, this.BOt);
        }
    }

    private Context Ry(View view) {
        Activity Ry = view != null ? com.bytedance.sdk.component.utils.tU.Ry(view) : null;
        return Ry == null ? this.ISU : Ry;
    }
}
