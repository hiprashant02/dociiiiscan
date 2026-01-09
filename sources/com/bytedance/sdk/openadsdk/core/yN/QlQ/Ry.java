package com.bytedance.sdk.openadsdk.core.yN.QlQ;

import android.os.SystemClock;
import android.text.TextUtils;
import c4.c;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.tU.Ry.ISU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.AC;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.BOt;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.QM;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.jOT;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import org.json.JSONObject;
import z3.a;
/* loaded from: classes.dex */
public class Ry {
    public static final a Ry = new h4.a();

    private static boolean Ry(c cVar) {
        return true;
    }

    private static void tU(c cVar, vv vvVar, AdSlot adSlot) {
        if (Ry(cVar)) {
            zJ.Ry("load_video_start", new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(vvVar, xD.zJ(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(vvVar, (String) null, -1, cVar), new jOT(cVar.yN(), cVar.BOt() ? cVar.QM() : cVar.zJ())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ(c cVar, vv vvVar, AdSlot adSlot) {
        if (!Ry(cVar)) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(vvVar, xD.zJ(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(vvVar, (String) null, -1, cVar), new QM(cVar.yN(), cVar.zJ())));
    }

    public static void Ry(final c cVar, final a.InterfaceC0763a interfaceC0763a) {
        vv vvVar;
        AdSlot adSlot;
        if ((cVar.zJ() > 0 || cVar.BOt()) && cVar.kj() != -2) {
            boolean z10 = true;
            if (cVar.kj() != 1) {
                cVar.LbE(6000);
                cVar.QlQ(6000);
                cVar.KN(6000);
                boolean z11 = cVar.QlQ("material_meta") != null && (cVar.QlQ("material_meta") instanceof vv);
                if (cVar.QlQ("ad_slot") == null || !(cVar.QlQ("ad_slot") instanceof AdSlot)) {
                    z10 = false;
                }
                if (z11 && z10) {
                    vvVar = (vv) cVar.QlQ("material_meta");
                    AdSlot adSlot2 = (AdSlot) cVar.QlQ("ad_slot");
                    tU(cVar, vvVar, adSlot2);
                    adSlot = adSlot2;
                } else {
                    vvVar = null;
                    adSlot = null;
                }
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                final vv vvVar2 = vvVar;
                final AdSlot adSlot3 = adSlot;
                final a.InterfaceC0763a interfaceC0763a2 = new a.InterfaceC0763a() { // from class: com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.1
                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar2, int i10) {
                        a.InterfaceC0763a interfaceC0763a3 = a.InterfaceC0763a.this;
                        if (interfaceC0763a3 != null) {
                            interfaceC0763a3.Ry(cVar2, i10);
                        }
                        if (vvVar2 == null || adSlot3 == null) {
                            return;
                        }
                        Ry.tU(cVar, vvVar2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime);
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void tU(c cVar2, int i10) {
                        AdSlot adSlot4;
                        a.InterfaceC0763a interfaceC0763a3 = a.InterfaceC0763a.this;
                        if (interfaceC0763a3 != null) {
                            interfaceC0763a3.Ry(cVar2, i10);
                        }
                        vv vvVar3 = vvVar2;
                        if (vvVar3 != null && (adSlot4 = adSlot3) != null) {
                            Ry.zJ(cVar, vvVar3, adSlot4);
                        }
                        cVar.fzd();
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar2, int i10, String str) {
                        a.InterfaceC0763a interfaceC0763a3 = a.InterfaceC0763a.this;
                        if (interfaceC0763a3 != null) {
                            interfaceC0763a3.Ry(cVar2, i10, str);
                        }
                        if (vvVar2 == null || adSlot3 == null) {
                            return;
                        }
                        Ry.tU(cVar, vvVar2, adSlot3, SystemClock.elapsedRealtime() - elapsedRealtime, i10, str);
                    }
                };
                if (!Ry(cVar.yN())) {
                    if (interfaceC0763a != null) {
                        interfaceC0763a.Ry(cVar, 404, "unexpected url: " + cVar.yN());
                    }
                    tU(cVar, vvVar, adSlot, SystemClock.elapsedRealtime() - elapsedRealtime, -1, "video url is invalid");
                    return;
                }
                jC jCVar = new jC("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Ry.Ry.a(FtF.Ry(), cVar, interfaceC0763a2);
                        } catch (Throwable th2) {
                            th2.getMessage();
                        }
                    }
                };
                if (qi.QlQ()) {
                    qi.tU(jCVar);
                    return;
                } else {
                    jCVar.run();
                    return;
                }
            }
        }
        if (interfaceC0763a != null) {
            interfaceC0763a.Ry(cVar, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(c cVar, vv vvVar, AdSlot adSlot, long j10, int i10, String str) {
        if (Ry(cVar)) {
            String zJ = xD.zJ(adSlot.getDurationSlotType());
            JSONObject Ry2 = com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(vvVar, (String) null, -1, cVar);
            BOt bOt = new BOt();
            bOt.Ry(cVar.yN());
            bOt.Ry(cVar.zJ());
            bOt.tU(j10);
            bOt.Ry(i10);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            bOt.tU(str);
            bOt.zJ("");
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(vvVar, zJ, Ry2, bOt));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(c cVar, vv vvVar, AdSlot adSlot, long j10) {
        if (Ry(cVar)) {
            String zJ = xD.zJ(adSlot.getDurationSlotType());
            JSONObject Ry2 = com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(vvVar, (String) null, -1, cVar);
            AC ac2 = new AC();
            ac2.Ry(cVar.yN());
            ac2.Ry(cVar.zJ());
            ac2.tU(j10);
            if (cVar.vv() == 1) {
                ac2.zJ(1L);
            } else {
                ac2.zJ(0L);
            }
            zJ.Ry("load_video_success", new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(vvVar, zJ, Ry2, ac2));
        }
    }

    public static boolean Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return ISU.zJ(str) != null;
    }

    public static boolean Ry() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("video_lower_support_discard", 0) == 0;
    }
}
