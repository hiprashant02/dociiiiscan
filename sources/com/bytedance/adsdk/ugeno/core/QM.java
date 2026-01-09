package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.QlQ;
import com.bytedance.adsdk.ugeno.tU.Ry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QM {
    private jC BOt;
    private yN ISU;
    private kj KN;
    private KN LbE;
    private String QM;
    private AC QlQ;
    private Context Ry;
    private com.bytedance.adsdk.ugeno.LbE.Ry.Ry fzd;
    private QlQ jC;
    private JSONObject jOT;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10621kj;
    private List<String> pjf;
    private JSONObject tU;
    private com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
    private boolean AC = true;
    private boolean yN = false;

    public QM(Context context) {
        this.Ry = context;
    }

    public void Ry(String str, jC jCVar) {
        this.BOt = jCVar;
        this.QM = str;
        if (jCVar != null) {
            this.tU = jCVar.Ry();
        }
    }

    public com.bytedance.adsdk.ugeno.tU.zJ<View> tU(QlQ.Ry ry, com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
        List<QlQ.Ry> zJ;
        Ry.C0183Ry c0183Ry = null;
        if (QlQ.Ry(ry)) {
            String zJ2 = ry.zJ();
            tU Ry = LbE.Ry(zJ2);
            if (Ry == null) {
                Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(zJ2)));
                this.f10621kj = true;
                if (this.pjf == null) {
                    this.pjf = new ArrayList();
                }
                this.pjf.add(zJ2);
                return null;
            }
            com.bytedance.adsdk.ugeno.tU.zJ Ry2 = Ry.Ry(this.Ry);
            if (Ry2 == null) {
                return null;
            }
            Ry2.QlQ(com.bytedance.adsdk.ugeno.zJ.tU.Ry(ry.Ry(), this.tU));
            Ry2.KN(zJ2);
            Ry2.tU(ry.LbE());
            Ry2.Ry(ry);
            Ry2.Ry(this.BOt);
            if (zJVar instanceof com.bytedance.adsdk.ugeno.tU.Ry) {
                com.bytedance.adsdk.ugeno.tU.Ry ry2 = (com.bytedance.adsdk.ugeno.tU.Ry) zJVar;
                Ry2.Ry(ry2);
                c0183Ry = ry2.zJ();
            }
            Iterator<String> keys = ry.LbE().keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String Ry3 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(ry.LbE().optString(next), this.tU);
                Ry2.Ry(next, Ry3);
                if (c0183Ry != null) {
                    c0183Ry.Ry(this.Ry, next, Ry3);
                }
            }
            if (Ry2 instanceof com.bytedance.adsdk.ugeno.tU.Ry) {
                List<QlQ.Ry> QlQ = ry.QlQ();
                if (QlQ != null && QlQ.size() > 0) {
                    if (TextUtils.equals(Ry2.kV(), "Swiper") && QlQ.size() != 1) {
                        Log.e("UGTemplateEngine", "Swiper must be only one widget");
                    }
                    for (QlQ.Ry ry3 : QlQ) {
                        com.bytedance.adsdk.ugeno.tU.zJ<View> tU = tU(ry3, Ry2);
                        if (tU != null && tU.xD()) {
                            ((com.bytedance.adsdk.ugeno.tU.Ry) Ry2).Ry(tU);
                        }
                    }
                } else {
                    if (TextUtils.equals(Ry2.kV(), "RecyclerLayout") && (zJ = this.jC.zJ()) != null && zJ.size() > 0) {
                        for (QlQ.Ry ry4 : zJ) {
                            com.bytedance.adsdk.ugeno.tU.zJ<View> tU2 = tU(ry4, Ry2);
                            if (tU2 != null && tU2.xD()) {
                                ((com.bytedance.adsdk.ugeno.tU.Ry) Ry2).Ry(tU2);
                            }
                        }
                    }
                    return Ry2;
                }
            }
            if (c0183Ry != null) {
                Ry2.Ry(c0183Ry.Ry());
            }
            this.zJ = Ry2;
            return Ry2;
        }
        return null;
    }

    public com.bytedance.adsdk.ugeno.tU.zJ<View> Ry(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.tU = jSONObject2;
        kj kjVar = this.KN;
        if (kjVar != null) {
            kjVar.Ry();
        }
        this.jC = new QlQ(jSONObject, jSONObject2, jSONObject3);
        this.fzd = new com.bytedance.adsdk.ugeno.LbE.Ry.Ry();
        AC ac2 = this.QlQ;
        if (ac2 instanceof com.bytedance.adsdk.ugeno.core.Ry.Ry) {
            ((com.bytedance.adsdk.ugeno.core.Ry.Ry) ac2).Ry(this.jC.tU());
        }
        this.zJ = Ry(this.jC.Ry(), (com.bytedance.adsdk.ugeno.tU.zJ<View>) null);
        kj kjVar2 = this.KN;
        if (kjVar2 != null) {
            kjVar2.tU();
            this.zJ.Ry(this.KN);
        }
        Ry(this.zJ);
        return this.zJ;
    }

    public com.bytedance.adsdk.ugeno.tU.zJ<View> Ry(QlQ.Ry ry, com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
        List<QlQ.Ry> zJ;
        Ry.C0183Ry c0183Ry = null;
        if (QlQ.Ry(ry)) {
            String zJ2 = ry.zJ();
            tU Ry = LbE.Ry(zJ2);
            tU tUVar = Ry;
            if (Ry == null) {
                this.f10621kj = true;
                if (this.pjf == null) {
                    this.pjf = new ArrayList();
                }
                this.pjf.add(zJ2);
                zJ2 = "View";
                ry.Ry("View");
                tU Ry2 = LbE.Ry("View");
                Log.d("UGTemplateEngine", "unknown component; use view widget");
                tUVar = Ry2;
                if (Ry2 == null) {
                    Log.d("UGTemplateEngine", "not found component ".concat("View"));
                    return null;
                }
            }
            com.bytedance.adsdk.ugeno.tU.zJ Ry3 = tUVar.Ry(this.Ry);
            if (Ry3 == null) {
                return null;
            }
            JSONObject LbE = ry.LbE();
            Ry3.QlQ(com.bytedance.adsdk.ugeno.zJ.tU.Ry(ry.Ry(), this.tU));
            Ry3.KN(zJ2);
            Ry3.tU(LbE);
            Ry3.Ry(ry);
            Ry3.Ry(this.jC.LbE());
            Ry3.Ry(this.BOt);
            Ry3.Ry(this.fzd);
            Iterator<String> keys = LbE.keys();
            if (zJVar instanceof com.bytedance.adsdk.ugeno.tU.Ry) {
                com.bytedance.adsdk.ugeno.tU.Ry ry2 = (com.bytedance.adsdk.ugeno.tU.Ry) zJVar;
                c0183Ry = ry2.zJ();
                Ry3.Ry(ry2);
            }
            while (keys.hasNext()) {
                String next = keys.next();
                String Ry4 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(LbE.optString(next), this.tU);
                Ry3.Ry(next, Ry4);
                if (c0183Ry != null) {
                    c0183Ry.Ry(this.Ry, next, Ry4);
                }
            }
            if (c0183Ry != null) {
                Ry3.Ry(c0183Ry.Ry());
            }
            if (Ry3 instanceof com.bytedance.adsdk.ugeno.tU.Ry) {
                List<QlQ.Ry> QlQ = ry.QlQ();
                if (QlQ != null && QlQ.size() > 0) {
                    if (TextUtils.equals(Ry3.kV(), "Swiper") && QlQ.size() != 1) {
                        Log.e("UGTemplateEngine", "Swiper must be only one widget");
                    }
                    for (QlQ.Ry ry3 : QlQ) {
                        com.bytedance.adsdk.ugeno.tU.zJ<View> Ry5 = Ry(ry3, Ry3);
                        if (Ry5 != null && !Ry5.HVo()) {
                            ((com.bytedance.adsdk.ugeno.tU.Ry) Ry3).Ry(Ry5, Ry5.Gn());
                        }
                    }
                } else {
                    if (TextUtils.equals(Ry3.kV(), "RecyclerLayout") && (zJ = this.jC.zJ()) != null && zJ.size() > 0) {
                        for (QlQ.Ry ry4 : zJ) {
                            com.bytedance.adsdk.ugeno.tU.zJ<View> Ry6 = Ry(ry4, Ry3);
                            if (Ry6 != null && Ry6.xD()) {
                                ((com.bytedance.adsdk.ugeno.tU.Ry) Ry3).Ry(Ry6);
                            }
                        }
                    }
                    return Ry3;
                }
            }
            this.zJ = Ry3;
            return Ry3;
        }
        return null;
    }

    public void tU(JSONObject jSONObject) {
        kj kjVar = this.KN;
        if (kjVar != null) {
            kjVar.zJ();
        }
        this.tU = jSONObject;
        Ry(this.zJ, jSONObject);
        Ry(this.zJ);
        if (this.KN != null) {
            fzd fzdVar = new fzd();
            fzdVar.Ry(0);
            fzdVar.Ry(this.zJ);
            this.KN.Ry(fzdVar);
        }
    }

    private void tU(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        try {
            if (!zJVar.bi() || zJVar.VgX() == null || zJVar.VgX().KN() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", zJVar.VgX().KN());
            this.tU.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public List<String> tU() {
        return this.pjf;
    }

    public com.bytedance.adsdk.ugeno.tU.zJ<View> Ry(JSONObject jSONObject) {
        kj kjVar = this.KN;
        if (kjVar != null) {
            kjVar.Ry();
        }
        QlQ qlQ = new QlQ(jSONObject, this.tU);
        this.jC = qlQ;
        AC ac2 = this.QlQ;
        if (ac2 instanceof com.bytedance.adsdk.ugeno.core.Ry.Ry) {
            ((com.bytedance.adsdk.ugeno.core.Ry.Ry) ac2).Ry(qlQ.tU());
        }
        this.zJ = tU(this.jC.Ry(), null);
        kj kjVar2 = this.KN;
        if (kjVar2 != null) {
            kjVar2.tU();
            this.zJ.Ry(this.KN);
        }
        return this.zJ;
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        if (zJVar == null) {
            return;
        }
        if (zJVar instanceof com.bytedance.adsdk.ugeno.tU.Ry) {
            zJVar.Ry(jSONObject);
            List<com.bytedance.adsdk.ugeno.tU.zJ<View>> Ry = ((com.bytedance.adsdk.ugeno.tU.Ry) zJVar).Ry();
            if (Ry == null || Ry.size() <= 0) {
                return;
            }
            for (com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar2 : Ry) {
                Ry(zJVar2, jSONObject);
            }
            return;
        }
        zJVar.Ry(jSONObject);
    }

    private void Ry(com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
        List<com.bytedance.adsdk.ugeno.tU.zJ<View>> Ry;
        if (zJVar == null) {
            return;
        }
        JSONObject kp2 = zJVar.kp();
        Iterator<String> keys = kp2.keys();
        com.bytedance.adsdk.ugeno.tU.Ry iy = zJVar.iy();
        Ry.C0183Ry zJ = iy != null ? iy.zJ() : null;
        tU(zJVar);
        while (keys.hasNext()) {
            String next = keys.next();
            String Ry2 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(kp2.optString(next), this.tU);
            zJVar.Ry(next, Ry2);
            if (zJ != null) {
                zJ.Ry(this.Ry, next, Ry2);
            }
        }
        zJVar.Ry(this.LbE);
        zJVar.Ry(this.QlQ);
        zJVar.Ry(this.ISU);
        if ((zJVar instanceof com.bytedance.adsdk.ugeno.tU.Ry) && (Ry = ((com.bytedance.adsdk.ugeno.tU.Ry) zJVar).Ry()) != null && Ry.size() > 0) {
            for (com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar2 : Ry) {
                Ry(zJVar2);
            }
        }
        if (zJ != null) {
            zJVar.Ry(zJ.Ry());
        }
        zJVar.tU();
    }

    public void Ry(AC ac2) {
        com.bytedance.adsdk.ugeno.core.Ry.Ry ry = new com.bytedance.adsdk.ugeno.core.Ry.Ry(ac2);
        ry.Ry(this.jOT);
        ry.Ry(this.AC);
        ry.tU(this.yN);
        QlQ qlQ = this.jC;
        if (qlQ != null) {
            ry.Ry(qlQ.tU());
        }
        this.QlQ = ry;
    }

    public void Ry(yN yNVar) {
        this.ISU = yNVar;
    }

    public boolean Ry() {
        return this.f10621kj;
    }
}
