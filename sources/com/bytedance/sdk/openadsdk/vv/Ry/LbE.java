package com.bytedance.sdk.openadsdk.vv.Ry;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.openadsdk.AC.QlQ;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.bytedance.sdk.openadsdk.vv.Ry.Ry;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    private static volatile LbE tU;
    private final Handler Ry;
    private int zJ = 0;
    private int LbE = 2;
    private int QlQ = 3600000;
    private final ArrayList<tU> KN = new ArrayList<>();

    private LbE() {
        qi.tU(new jC("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                LbE.this.zJ = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_pre_render_enable", 0);
                LbE.this.LbE = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_pre_render_max_count", 2);
                if (LbE.this.LbE <= 0 || LbE.this.LbE > 4) {
                    LbE.this.LbE = 2;
                }
                LbE.this.QlQ = com.bytedance.sdk.openadsdk.ri.Ry.Ry("plb_pre_render_alive_time", 3600000);
                if (LbE.this.QlQ <= 0 || LbE.this.QlQ > 3600000) {
                    LbE.this.QlQ = 3600000;
                }
            }
        });
        this.Ry = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.obj instanceof tU) {
                    LbE.this.KN.remove(message.obj);
                    ((tU) message.obj).LbE();
                    return true;
                }
                return false;
            }
        });
    }

    public static LbE Ry() {
        if (tU == null) {
            synchronized (LbE.class) {
                if (tU == null) {
                    tU = new LbE();
                }
            }
        }
        return tU;
    }

    public boolean tU() {
        return this.zJ == 1;
    }

    public void Ry(final vv vvVar) {
        if (tU() && vvVar != null && pIU.KN(vvVar)) {
            final String Vr = vvVar.Vr();
            if (TextUtils.isEmpty(Vr)) {
                return;
            }
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (LbE.this.KN.size() >= LbE.this.LbE) {
                            LbE.this.KN.size();
                            tU tUVar = (tU) LbE.this.KN.remove(0);
                            if (tUVar != null) {
                                LbE.this.Ry.removeMessages(tUVar.jC().hashCode());
                                tUVar.LbE();
                            }
                        }
                        vvVar.BOt(true);
                        Context Ry = FtF.Ry();
                        vv vvVar2 = vvVar;
                        final tU tUVar2 = new tU(Ry, vvVar2, vvVar2.il(), true, new FrameLayout(FtF.Ry()), Vr);
                        LbE.this.KN.add(tUVar2);
                        tUVar2.ISU();
                        Message obtain = Message.obtain();
                        obtain.what = Vr.hashCode();
                        obtain.obj = tUVar2;
                        LbE.this.Ry.sendMessageDelayed(obtain, LbE.this.QlQ);
                        tUVar2.Ry(new Ry.InterfaceC0263Ry() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.3.1
                            @Override // com.bytedance.sdk.openadsdk.vv.Ry.Ry.InterfaceC0263Ry
                            public void Ry() {
                                LbE.this.Ry.removeMessages(Vr.hashCode());
                                LbE.this.KN.remove(tUVar2);
                                tUVar2.LbE();
                            }
                        });
                        vv vvVar3 = vvVar;
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar3, xD.zJ(vvVar3.MSB().getDurationSlotType()), "PL_start_pre_render", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.3.2
                            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                            public JSONObject Ry() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("is_pre_render", 1);
                                } catch (JSONException unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                }
            });
        }
    }

    public tU Ry(vv vvVar, FrameLayout frameLayout, QlQ qlQ) {
        tU tUVar;
        if (tU() && vvVar.MSB() != null && !TextUtils.isEmpty(vvVar.MSB().getBidAdm()) && pIU.KN(vvVar) && frameLayout != null) {
            String Vr = vvVar.Vr();
            if (TextUtils.isEmpty(Vr)) {
                return null;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= this.KN.size()) {
                    i10 = -1;
                    tUVar = null;
                    break;
                }
                tUVar = this.KN.get(i10);
                if (Vr.equals(tUVar.jC())) {
                    break;
                }
                i10++;
            }
            if (tUVar != null) {
                this.Ry.removeMessages(Vr.hashCode());
                this.KN.remove(i10);
                this.KN.size();
                vvVar.BOt(true);
                tUVar.Ry(frameLayout, qlQ);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, xD.zJ(vvVar.MSB().getDurationSlotType()), "PL_use_pre_render", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.LbE.4
                    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                    public JSONObject Ry() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_pre_render", 1);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
                return tUVar;
            }
        }
        return null;
    }
}
