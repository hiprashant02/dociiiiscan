package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.ISU;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.NpP;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class pjf {
    private final com.bytedance.sdk.openadsdk.Ry.tU.Ry BOt;
    private com.bytedance.sdk.openadsdk.Ry.tU.KN ISU;
    private final String KN;
    private final PAGNativeAd LbE;
    private final com.bytedance.sdk.openadsdk.core.model.vv Ry;
    private com.bytedance.sdk.openadsdk.core.tU.Ry fzd;
    private long jC;
    private c jOT;
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN tU;
    private com.bytedance.sdk.openadsdk.core.tU.tU yN;
    private final Context zJ;
    private List<View> QlQ = new ArrayList();
    private final com.bytedance.sdk.openadsdk.LbE.ISU QM = new com.bytedance.sdk.openadsdk.LbE.ISU();
    private final AtomicBoolean AC = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.LbE.ISU Ry;
        private final ViewGroup tU;

        public Ry(com.bytedance.sdk.openadsdk.LbE.ISU isu, ViewGroup viewGroup) {
            this.Ry = isu;
            this.tU = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.Ry.Ry(System.currentTimeMillis(), gM.Ry(this.tU));
        }
    }

    public pjf(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, com.bytedance.sdk.openadsdk.Ry.tU.Ry ry) {
        this.LbE = pAGNativeAd;
        this.Ry = vvVar;
        this.zJ = context;
        this.KN = str;
        this.BOt = ry;
        if (vvVar.HVo() == 4) {
            this.tU = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(context, vvVar, str);
        }
    }

    private ISU LbE(ViewGroup viewGroup) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof ISU) {
                return (ISU) childAt;
            }
        }
        return null;
    }

    private ISU tU(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.Ry.tU.KN kn2) {
        this.ISU = kn2;
        viewGroup.addOnLayoutChangeListener(new Ry(this.QM, viewGroup));
        this.QlQ = list;
        ISU LbE = LbE(viewGroup);
        if (LbE == null) {
            LbE = new ISU(this.zJ, viewGroup);
            viewGroup.addView(LbE);
        }
        LbE.Ry();
        LbE.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.QlQ) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        LbE.setRefCreativeViews(list3);
        return LbE;
    }

    private void zJ(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.QlQ != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.QlQ) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            PAGMediaView jC = this.BOt.jC();
            if (jC != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", uV.LbE(this.zJ, jC.getWidth()) * 1.0f);
                    jSONObject4.put("height", uV.LbE(this.zJ, jC.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.jC.vv tU = this.BOt.tU();
            if (tU != null && (vvVar = this.Ry) != null) {
                jSONObject.put("dynamic_show_type", vvVar.VgX());
                tU.Ry(jSONObject, this.Ry);
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.Ry, this.KN, jSONObject);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(this.Ry);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("InteractionManager", "onShowFun json error", e10);
        }
    }

    public com.bytedance.sdk.openadsdk.LbE.ISU Ry() {
        return this.QM;
    }

    public void Ry(View view, int i10) {
        com.bytedance.sdk.openadsdk.Ry.tU.KN kn2 = this.ISU;
        if (kn2 != null) {
            kn2.onAdClicked();
        }
    }

    public void Ry(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.bytedance.sdk.openadsdk.Ry.tU.KN kn2) {
        Ry(viewGroup, list, list2, list3, kn2);
        Ry(viewGroup, view);
        Ry(viewGroup, list2, list3);
    }

    private void Ry(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.Ry.tU.KN kn2) {
        this.ISU = kn2;
        viewGroup.addOnLayoutChangeListener(new Ry(this.QM, viewGroup));
        this.QlQ = list;
        Ry(list2, (com.bytedance.sdk.openadsdk.core.tU.zJ) null);
        if (list != null) {
            for (View view : this.QlQ) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        Ry(list3, (com.bytedance.sdk.openadsdk.core.tU.zJ) null);
    }

    private void tU(com.bytedance.sdk.openadsdk.core.tU.tU tUVar, com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry2 = this.BOt;
        if (ry2 != null && ry2.tU() != null) {
            com.bytedance.sdk.openadsdk.core.jC.vv tU = this.BOt.tU();
            if ((tUVar instanceof com.bytedance.sdk.openadsdk.core.jC.QM) && (ry instanceof com.bytedance.sdk.openadsdk.core.jC.jC)) {
                tU.setClickListener((com.bytedance.sdk.openadsdk.core.jC.QM) tUVar);
                tU.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.jC.jC) ry);
            }
            tU.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.core.pjf.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.KN
                public void Ry() {
                    if (pjf.this.ISU != null) {
                        pjf.this.ISU.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry3 = this.BOt;
        if (ry3 != null && ry3.Ry() != null) {
            this.BOt.Ry().setOnClickListener(ry);
            this.BOt.Ry().setOnTouchListener(ry);
        }
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry4 = this.BOt;
        if (ry4 != null) {
            ry4.Ry(ry);
            this.BOt.Ry(tUVar);
        }
    }

    private void Ry(List<View> list, com.bytedance.sdk.openadsdk.core.tU.zJ zJVar) {
        if (com.bytedance.sdk.component.utils.BOt.tU(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(zJVar);
                    view.setOnTouchListener(zJVar);
                }
            }
        }
    }

    public void Ry(c cVar) {
        this.jOT = cVar;
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar = this.yN;
        if (tUVar != null) {
            tUVar.Ry(cVar);
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = this.fzd;
        if (ry != null) {
            ry.Ry(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(ViewGroup viewGroup) {
        this.QM.Ry(System.currentTimeMillis(), gM.Ry(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        if (this.jC > 0) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(String.valueOf(SystemClock.elapsedRealtime() - this.jC), this.Ry, this.KN, this.QM);
            this.jC = 0L;
        }
    }

    private void Ry(ViewGroup viewGroup, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        Context Ry2 = viewGroup != null ? com.bytedance.sdk.component.utils.tU.Ry(viewGroup) : null;
        if (Ry2 == null) {
            Ry2 = this.zJ;
        }
        if (this.Ry.qv() == 2) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
            String str = this.KN;
            this.yN = new com.bytedance.sdk.openadsdk.core.jC.QM(Ry2, vvVar, str, xD.Ry(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.Ry;
            String str2 = this.KN;
            this.yN = new com.bytedance.sdk.openadsdk.core.tU.tU(Ry2, vvVar2, str2, xD.Ry(str2));
        }
        this.yN.Ry(viewGroup);
        this.yN.Ry(this.jOT);
        this.yN.tU(view);
        this.yN.Ry(this.tU);
        this.yN.Ry(this.LbE);
        this.yN.Ry(hashMap);
        this.yN.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.pjf.1
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view2, int i10) {
                if (pjf.this.ISU != null) {
                    pjf.this.ISU.onAdClicked();
                }
            }
        });
        if (this.Ry.qv() == 2) {
            Context context = this.zJ;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar3 = this.Ry;
            String str3 = this.KN;
            this.fzd = new com.bytedance.sdk.openadsdk.core.jC.jC(context, vvVar3, str3, xD.Ry(str3));
        } else {
            Context context2 = this.zJ;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar4 = this.Ry;
            String str4 = this.KN;
            this.fzd = new com.bytedance.sdk.openadsdk.core.tU.Ry(context2, vvVar4, str4, xD.Ry(str4));
        }
        this.fzd.Ry(viewGroup);
        this.fzd.Ry(this.jOT);
        this.fzd.tU(view);
        this.fzd.Ry(this.tU);
        this.fzd.Ry(this.LbE);
        this.fzd.Ry(hashMap);
        this.fzd.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.pjf.2
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view2, int i10) {
                if (pjf.this.ISU != null) {
                    pjf.this.ISU.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(pjf.this.Ry, 9);
                pjf.this.BOt.yN();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(ViewGroup viewGroup, View view) {
        if (this.AC.get()) {
            return;
        }
        this.AC.set(true);
        if (this.LbE instanceof com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ) {
            com.bytedance.sdk.openadsdk.core.jC.vv tU = this.BOt.tU();
            if (tU != null) {
                tU.jC();
            }
            ((com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ) this.LbE).Ry(true);
        }
        this.QM.Ry(System.currentTimeMillis(), gM.Ry(viewGroup));
        this.jC = SystemClock.elapsedRealtime();
        zJ(viewGroup);
        com.bytedance.sdk.openadsdk.Ry.tU.KN kn2 = this.ISU;
        if (kn2 != null) {
            kn2.Ry(this.LbE);
        }
        if (this.Ry.fS()) {
            xD.Ry(this.Ry, view);
        }
        if (this.Ry.Sp() != null) {
            this.Ry.Sp().Ry().Ry(0L);
        }
    }

    private void Ry(ViewGroup viewGroup, ISU isu, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar = this.yN;
        if (tUVar == null || this.fzd == null) {
            return;
        }
        isu.Ry(list, tUVar);
        isu.Ry(list2, this.fzd);
        Ry(this.yN, this.fzd);
        Ry(isu, viewGroup);
    }

    private void Ry(ViewGroup viewGroup, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar = this.yN;
        if (tUVar == null || this.fzd == null) {
            return;
        }
        Ry(list, tUVar);
        Ry(list2, this.fzd);
        Ry(this.yN, this.fzd);
        Ry(viewGroup);
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.tU.tU tUVar, com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        if (this.Ry.qv() == 2) {
            tU(tUVar, ry);
        } else {
            Ry(ry);
        }
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        if (com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().LbE(String.valueOf(this.Ry.UMT()))) {
            com.bytedance.sdk.openadsdk.Ry.tU.Ry ry2 = this.BOt;
            if (ry2 != null && ry2.Ry() != null) {
                this.BOt.Ry().setOnClickListener(ry);
                this.BOt.Ry().setOnTouchListener(ry);
            }
            com.bytedance.sdk.openadsdk.Ry.tU.Ry ry3 = this.BOt;
            if (ry3 != null) {
                ry3.Ry(ry);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry4 = this.BOt;
        if (ry4 != null && ry4.Ry() != null) {
            PAGMediaView Ry2 = this.BOt.Ry();
            com.bytedance.sdk.openadsdk.core.tU.zJ zJVar = new com.bytedance.sdk.openadsdk.core.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.core.pjf.4
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.bytedance.sdk.openadsdk.core.tU.zJ
                public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            Ry2.setOnClickListener(zJVar);
            Ry2.setOnTouchListener(zJVar);
        }
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry5 = this.BOt;
        if (ry5 != null) {
            ry5.Ry((com.bytedance.sdk.openadsdk.core.tU.Ry) null);
        }
    }

    private void Ry(ISU isu, final ViewGroup viewGroup) {
        isu.setCallback(new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.pjf.5
            @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
            public void Ry(boolean z10) {
                pjf.this.Ry(z10, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
            public void tU() {
                pjf.this.tU();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
            public void Ry() {
                pjf.this.tU(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
            @JProtect
            public void Ry(View view) {
                pjf.this.tU(viewGroup, view);
            }
        });
    }

    private void Ry(final ViewGroup viewGroup) {
        NpP.Ry(viewGroup, true, 5, new NpP.tU() { // from class: com.bytedance.sdk.openadsdk.core.pjf.6
            @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
            public void Ry(boolean z10) {
                pjf.this.Ry(z10, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
            public void tU() {
                pjf.this.tU();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
            public void Ry() {
                pjf.this.tU(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
            public void Ry(View view, boolean z10) {
                if (!z10) {
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(pjf.this.Ry, 8);
                    return;
                }
                com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(pjf.this.Ry, 4);
                pjf.this.tU(viewGroup, view);
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10, ViewGroup viewGroup) {
        if (z10 && this.Ry.gf() && !this.Ry.mG()) {
            this.Ry.ISU(true);
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, this.KN, vvVar.iVw());
        }
        if (!z10 && this.jC > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.jC);
            this.QM.Ry(System.currentTimeMillis(), gM.Ry(viewGroup));
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(valueOf, this.Ry, this.KN, this.QM);
            this.jC = 0L;
            return;
        }
        this.QM.Ry(System.currentTimeMillis(), gM.Ry(viewGroup));
        this.jC = SystemClock.elapsedRealtime();
    }
}
