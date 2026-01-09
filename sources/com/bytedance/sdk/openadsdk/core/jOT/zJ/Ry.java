package com.bytedance.sdk.openadsdk.core.jOT.zJ;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.adsdk.ugeno.LbE.tU;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.core.QM;
import com.bytedance.adsdk.ugeno.core.yN;
import com.bytedance.adsdk.ugeno.tU.zJ;
import com.bytedance.sdk.openadsdk.core.jOT.QlQ.LbE;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.ironsource.ge;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements AC, yN {
    private yN LbE;
    private final Context Ry;
    private zJ<View> tU;
    private InterfaceC0243Ry zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    interface InterfaceC0243Ry {
        void Ry(BOt bOt);
    }

    public Ry(Context context) {
        this.Ry = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(JSONObject jSONObject, JSONObject jSONObject2, LbE lbE) {
        try {
            QM qm2 = new QM(this.Ry);
            zJ<View> Ry = qm2.Ry(jSONObject);
            this.tU = Ry;
            if (Ry == null) {
                if (lbE != null) {
                    lbE.Ry(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View QM = Ry.QM();
            if (QM != null) {
                QM.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            qm2.Ry((AC) this);
            qm2.Ry((yN) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put(BoxUser.FIELD_LANGUAGE, com.bytedance.sdk.openadsdk.core.AC.tU());
                    jSONObject2.put(ge.E, "Android");
                } catch (JSONException unused) {
                }
            }
            qm2.tU(jSONObject2);
            if (lbE != null) {
                lbE.Ry(this.tU);
            }
        } catch (Exception e10) {
            if (lbE != null) {
                lbE.Ry(3000, "ugen render fail exception is" + e10.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(zJ zJVar, String str, tU.Ry ry) {
    }

    public void Ry(final JSONObject jSONObject, final JSONObject jSONObject2, final LbE lbE) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            tU(jSONObject, jSONObject2, lbE);
        } else {
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.this.tU(jSONObject, jSONObject2, lbE);
                }
            });
        }
    }

    public void Ry(InterfaceC0243Ry interfaceC0243Ry) {
        this.zJ = interfaceC0243Ry;
    }

    public void Ry(yN yNVar) {
        this.LbE = yNVar;
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(BOt bOt, AC.tU tUVar, AC.Ry ry) {
        InterfaceC0243Ry interfaceC0243Ry;
        if (bOt == null) {
            return;
        }
        if ((bOt.tU() == 1 || bOt.tU() == 4) && (interfaceC0243Ry = this.zJ) != null) {
            interfaceC0243Ry.Ry(bOt);
        }
        if (tUVar == null || bOt.LbE() == null) {
            return;
        }
        tUVar.Ry(bOt.LbE());
    }

    @Override // com.bytedance.adsdk.ugeno.core.yN
    public void Ry(zJ zJVar, MotionEvent motionEvent) {
        yN yNVar = this.LbE;
        if (yNVar != null) {
            yNVar.Ry(zJVar, motionEvent);
        }
    }
}
