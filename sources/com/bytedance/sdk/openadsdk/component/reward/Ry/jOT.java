package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.Ry.LbE;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.tU.Ry;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT {
    private final Ry Ry;
    private final com.bytedance.sdk.openadsdk.core.tU.tU tU;
    private final com.bytedance.sdk.openadsdk.core.tU.QlQ zJ;

    @DungeonFlag
    public jOT(Ry ry) {
        int i10;
        this.Ry = ry;
        this.zJ = Ry(ry, ry.tU);
        Activity activity = ry.f10823cm;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
        String str = ry.QlQ;
        if (ry.LbE) {
            i10 = 7;
        } else {
            i10 = 5;
        }
        this.tU = new com.bytedance.sdk.openadsdk.core.tU.tU(activity, vvVar, str, i10) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.jOT.1
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                try {
                    jOT.this.Ry(view, f10, f11, f12, f13, sparseArray, this.iy, this.VgX, this.f10926bi);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFReportManager", "onClickReport error :" + e10.getMessage());
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(jOT.this.Ry.tU, 9);
                jOT.this.Ry.pIU.qi();
            }
        };
    }

    private JSONObject QM() {
        try {
            long pjf = this.Ry.pIU.pjf();
            int FtF = this.Ry.pIU.FtF();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, pjf);
                jSONObject.put("percent", FtF);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private boolean jC() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry.tU;
        if (vvVar == null || vvVar.YrO() != 1) {
            return false;
        }
        return true;
    }

    public void ISU() {
        JSONObject jSONObject = new JSONObject();
        Ry(jSONObject);
        Ry ry = this.Ry;
        com.bytedance.sdk.openadsdk.LbE.zJ.QlQ(ry.tU, ry.QlQ, jSONObject);
    }

    public void KN() {
        JSONObject jSONObject = new JSONObject();
        if (pIU.ACI(this.Ry.tU)) {
            this.Ry.Gn.Ry(jSONObject);
        }
        int i10 = 1;
        try {
            if (this.Ry.BOt.get()) {
                if (!this.Ry.f10827qi.zJ()) {
                    if (this.Ry.MSB.LbE()) {
                        i10 = 3;
                    } else if (this.Ry.f10827qi.LbE()) {
                        i10 = 2;
                    } else {
                        i10 = 0;
                    }
                }
                jSONObject.put("endcard_content", i10);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        Ry ry = this.Ry;
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(ry.tU, ry.QlQ, "click_close", jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.tU.tU LbE() {
        return this.tU;
    }

    public com.bytedance.sdk.openadsdk.core.tU.QlQ QlQ() {
        return this.zJ;
    }

    @DungeonFlag
    public void tU() {
        boolean z10;
        com.bytedance.sdk.openadsdk.activity.KN kn2;
        com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar;
        if (this.Ry.yN.get()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.Ry.tU.tU() || (jCVar = this.Ry.utO) == null) {
                z10 = false;
            } else {
                jSONObject.put("dynamic_show_type", jCVar.QM());
                this.Ry.utO.Ry(jSONObject);
                z10 = true;
            }
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry.tU;
            Ry(jSONObject);
            View findViewById = this.Ry.f10823cm.findViewById(16908290);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", findViewById.getWidth());
                jSONObject2.put("height", findViewById.getHeight());
                jSONObject2.put("alpha", findViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.Ry.yN.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, this.Ry.QlQ, jSONObject);
                this.Ry.f10830wb.KN();
                QlQ.Ry ry = new QlQ.Ry(z10 ? this.Ry.utO.QM() : -1);
                Ry ry2 = this.Ry;
                if (ry2.XXD && (kn2 = ry2.Cn) != null) {
                    ry.tU = kn2.QM;
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(ry2.f10823cm.findViewById(16908290), vvVar, ry);
                com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(vvVar);
            }
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e10);
        }
    }

    public com.bytedance.sdk.openadsdk.core.tU.QlQ zJ() {
        this.zJ.Ry(this.Ry.f10823cm.findViewById(16908290));
        this.zJ.tU(this.Ry.MC.findViewById(520093713));
        if (this.Ry.qv.zJ() != null) {
            this.zJ.Ry(this.Ry.qv.zJ());
        }
        this.Ry.Gn.Ry(this.zJ);
        this.zJ.Ry(new Ry.InterfaceC0248Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.jOT.3
            @Override // com.bytedance.sdk.openadsdk.core.tU.Ry.InterfaceC0248Ry
            public long getVideoProgress() {
                return jOT.this.Ry.pIU.ISU();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = this.Ry.NpP;
        com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ = this.zJ;
        bOt.Ry(qlQ, qlQ, this.tU);
        this.Ry.uV.Ry(this.zJ);
        return this.zJ;
    }

    @DungeonFlag
    public void Ry() {
        com.bytedance.sdk.openadsdk.activity.KN kn2;
        if (this.Ry.yN.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry.tU;
        Ry(jSONObject);
        if (this.Ry.yN.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, this.Ry.QlQ, jSONObject);
            this.Ry.f10830wb.KN();
            QlQ.Ry ry = new QlQ.Ry(-1);
            Ry ry2 = this.Ry;
            if (ry2.XXD && (kn2 = ry2.Cn) != null) {
                ry.tU = kn2.QM;
            }
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(ry2.f10823cm.findViewById(16908290), vvVar, ry);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(vvVar);
        }
    }

    public void zJ(boolean z10) {
        Ry ry = this.Ry;
        if (ry != null && z10 && ry.tU.gf() && !this.Ry.tU.mG()) {
            this.Ry.tU.ISU(true);
            Ry ry2 = this.Ry;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry2.tU;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, ry2.QlQ, vvVar.iVw());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.activity.KN kn2;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry.tU;
        if ((vvVar instanceof ri) && ((ri) vvVar).Ms()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFReportManager", "reportShow json error", e10);
            }
        }
        Ry ry = this.Ry;
        if (!ry.XXD || (kn2 = ry.Cn) == null) {
            return;
        }
        try {
            jSONObject.put("ad_show_order", kn2.QM + 1);
        } catch (JSONException unused) {
        }
    }

    @DungeonFlag
    public void Ry(final Map<String, Object> map) {
        if (this.Ry.yN.get()) {
            return;
        }
        this.Ry.yN.set(true);
        final View findViewById = this.Ry.f10823cm.findViewById(16908290);
        if (findViewById == null) {
            findViewById = this.Ry.f10823cm.getWindow().getDecorView();
        }
        findViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.jOT.2
            @Override // java.lang.Runnable
            public void run() {
                int i10;
                Map map2;
                JSONObject jSONObject;
                boolean z10 = false;
                if (!jOT.this.Ry.fzd.compareAndSet(false, true)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.vv vvVar = jOT.this.Ry.tU;
                JSONObject jSONObject2 = null;
                try {
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject2 = jSONObject;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", findViewById.getWidth());
                    jSONObject3.put("height", findViewById.getHeight());
                    jSONObject3.put("alpha", findViewById.getAlpha());
                    jSONObject2.put("root_view", jSONObject3.toString());
                    jOT.this.Ry(jSONObject2);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFReportManager", "run: ", th2);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, jOT.this.Ry.QlQ, jSONObject2);
                jOT.this.Ry.f10830wb.KN();
                if (jOT.this.Ry.utO != null && (map2 = map) != null && map2.containsKey("dynamic_show_type")) {
                    z10 = true;
                }
                if (z10) {
                    i10 = jOT.this.Ry.utO.QM();
                } else {
                    i10 = -1;
                }
                QlQ.Ry ry = new QlQ.Ry(i10);
                if (jOT.this.Ry.XXD && jOT.this.Ry.Cn != null) {
                    ry.tU = jOT.this.Ry.Cn.QM;
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(jOT.this.Ry.f10823cm.findViewById(16908290), vvVar, ry);
                com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(vvVar);
            }
        });
    }

    @DungeonFlag
    public void tU(boolean z10) {
        Ry ry = this.Ry;
        if (ry == null) {
            return;
        }
        if (!z10 && ry.yN.get() && this.Ry.ZRY > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.Ry.ZRY);
            Ry ry2 = this.Ry;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(valueOf, ry2.tU, ry2.QlQ, ry2.pIU.Ry());
            this.Ry.ZRY = 0L;
        } else {
            this.Ry.ZRY = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.Ry.tU, z10 ? 4 : 8);
        com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(this.Ry.tU, z10 ? 4 : 8);
    }

    public void Ry(boolean z10) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry.tU;
        if (vvVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fzd.Ry.LbE QlQ = com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry(z10 ? 7 : 8).zJ(String.valueOf(vvVar.UMT())).QlQ(this.Ry.tU.Vr());
        QlQ.tU(this.Ry.f10827qi.pIU()).KN(this.Ry.f10827qi.qv());
        QlQ.ISU(this.Ry.tU.Cn()).LbE(this.Ry.tU.FKK());
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry().tU(QlQ);
    }

    private void tU(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12) {
        if (!jC() || this.Ry.tU == null || view == null) {
            return;
        }
        int id2 = view.getId();
        if (id2 == com.bytedance.sdk.openadsdk.utils.fzd.QlQ || id2 == com.bytedance.sdk.openadsdk.utils.fzd.LbE || id2 == com.bytedance.sdk.openadsdk.utils.fzd.zJ || id2 == com.bytedance.sdk.openadsdk.utils.fzd.tU || id2 == com.bytedance.sdk.openadsdk.utils.fzd.AC || id2 == com.bytedance.sdk.openadsdk.utils.fzd.f10974il || id2 == com.bytedance.sdk.openadsdk.utils.fzd.FtF || id2 == 520093705 || id2 == com.bytedance.sdk.openadsdk.utils.fzd.jOT || id2 == 520093707 || id2 == com.bytedance.sdk.openadsdk.utils.fzd.ISU) {
            int ISU = uV.ISU(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            com.bytedance.sdk.openadsdk.core.model.BOt Ry = new BOt.Ry().KN(f10).QlQ(f11).LbE(f12).zJ(f13).tU(System.currentTimeMillis()).Ry(0L).tU(uV.Ry(this.Ry.NpP.jOT())).Ry(uV.Ry((View) null)).zJ(uV.zJ(this.Ry.NpP.jOT())).LbE(uV.zJ((View) null)).LbE(i11).QlQ(i12).KN(i10).Ry(sparseArray).tU(com.bytedance.sdk.openadsdk.core.QM.tU().Ry() ? 1 : 2).zJ(ISU).Ry(uV.QlQ(com.bytedance.sdk.openadsdk.core.FtF.Ry())).tU(uV.KN(com.bytedance.sdk.openadsdk.core.FtF.Ry())).Ry();
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.Ry.pIU.ISU()));
            Ry ry = this.Ry;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click_other", ry.tU, Ry, ry.QlQ, true, (Map<String, Object>) hashMap, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.QlQ) {
            Ry("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.fzd.LbE && view.getId() != com.bytedance.sdk.openadsdk.utils.fzd.ISU) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.zJ) {
                Ry("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.tU) {
                Ry("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.fzd.AC && view.getId() != com.bytedance.sdk.openadsdk.utils.fzd.f10974il && view.getId() != com.bytedance.sdk.openadsdk.utils.fzd.FtF) {
                if (view.getId() == 520093705) {
                    Ry("click_start_play", QM());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.jOT) {
                    Ry("click_video", QM());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.jC) {
                    Ry("fallback_endcard_click", QM());
                }
            } else {
                Ry("click_start_play_bar", QM());
            }
        } else {
            Ry("click_play_star_nums", (JSONObject) null);
        }
        tU(view, f10, f11, f12, f13, sparseArray, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, JSONObject jSONObject) {
        Ry ry = this.Ry;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
        String str2 = ry.QlQ;
        if (!ry.LbE) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.tU.QlQ Ry(final Ry ry, final com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return new com.bytedance.sdk.openadsdk.core.tU.QlQ(ry.f10823cm, vvVar, ry.QlQ, ry.LbE ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.jOT.4
            @Override // com.bytedance.sdk.openadsdk.core.tU.QlQ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12, boolean z10) {
                if (vvVar.OT() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        Ry((String) tag);
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(ry.pIU.ISU()));
                if (ry.BOt.get()) {
                    hashMap.put("click_scence", 2);
                } else if (pIU.ACI(vvVar)) {
                    hashMap.put("click_scence", 3);
                } else {
                    hashMap.put("click_scence", 1);
                }
                Ry(hashMap);
                ry.f10830wb.c_();
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.fzd.UMT && pIU.ACI(vvVar)) {
                    JSONObject jSONObject = new JSONObject();
                    if (vvVar.Jl() != null) {
                        try {
                            jSONObject.put("playable_url", vvVar.Jl().a());
                        } catch (JSONException e10) {
                            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFReportManager", "onRewardBarClick json error", e10);
                        }
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, ry.QlQ, "click_playable_download_button_loading", jSONObject);
                }
                ry.qv.Ry(view, f10, f11, f12, f13, sparseArray, i10, i11, i12, new LbE.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.jOT.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.LbE.Ry
                    public void Ry(String str, JSONObject jSONObject2) {
                        jOT.this.Ry(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.LbE.Ry
                    public void Ry(View view2, float f14, float f15, float f16, float f17, SparseArray<zJ.Ry> sparseArray2, int i13, int i14, int i15) {
                        jOT.this.Ry(view2, f14, f15, f16, f17, sparseArray2, i13, i14, i15);
                    }
                });
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(vvVar, 9);
                ry.pIU.qi();
            }
        };
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, boolean z10) {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(z10 ? "reward_callback" : "reward_fail_callback", vvVar, vvVar.Ry(), (Map<String, Object>) null);
    }
}
