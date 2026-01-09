package com.bytedance.sdk.openadsdk.pjf;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.ironsource.mediationsdk.metadata.a;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationResponse;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private static volatile Handler LbE;
    private static volatile Ry Ry;
    private static Boolean tU;
    private static volatile HandlerThread zJ;

    static {
        HandlerThread handlerThread = new HandlerThread("pag__bus_monitor", 0);
        zJ = handlerThread;
        handlerThread.start();
    }

    private static Handler QlQ() {
        if (zJ != null && zJ.isAlive()) {
            if (LbE == null) {
                synchronized (fzd.class) {
                    if (LbE == null) {
                        LbE = new Handler(zJ.getLooper());
                    }
                }
            }
        } else {
            synchronized (fzd.class) {
                if (zJ == null || !zJ.isAlive()) {
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    zJ = handlerThread;
                    handlerThread.start();
                    LbE = new Handler(zJ.getLooper());
                }
            }
        }
        return LbE;
    }

    public static void tU(LbE lbE) {
        Ry().Ry(new QlQ(lbE, 0, 1, 0));
    }

    static /* synthetic */ Handler zJ() {
        return QlQ();
    }

    public static Ry Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = Ry.Ry(new tU() { // from class: com.bytedance.sdk.openadsdk.pjf.zJ.1
                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public Context getContext() {
                            return FtF.Ry();
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public Handler getHandler() {
                            return zJ.zJ();
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public int getOnceLogCount() {
                            int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("bus_monitor_config", "once_count", 10);
                            if (Ry2 > 100 || Ry2 < 5) {
                                return 10;
                            }
                            return Ry2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public int getOnceLogInterval() {
                            int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("bus_monitor_config", "once_interval", 10000);
                            if (Ry2 < 10000) {
                                return 10000;
                            }
                            return Ry2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public int getUploadIntervalTime() {
                            int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("bus_monitor_config", MicrosoftAuthorizationResponse.INTERVAL, 43200000);
                            if (Ry2 < 3600000) {
                                return 86400000;
                            }
                            return Ry2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public boolean isMonitorOpen() {
                            if (zJ.tU != null) {
                                return zJ.tU.booleanValue();
                            }
                            boolean z10 = false;
                            if (com.bytedance.sdk.openadsdk.ri.Ry.Ry("bus_monitor_config", a.f25795j, 0) == 1) {
                                z10 = true;
                            }
                            Boolean unused = zJ.tU = Boolean.valueOf(z10);
                            return zJ.tU.booleanValue();
                        }

                        @Override // com.bytedance.sdk.openadsdk.pjf.tU
                        public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.pjf.tU.Ry> list) {
                            if (list != null && !list.isEmpty()) {
                                for (final com.bytedance.sdk.openadsdk.pjf.tU.Ry ry : list) {
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry("bus_monitor", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.pjf.zJ.1.1
                                        @Override // com.bytedance.sdk.openadsdk.fzd.tU
                                        public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("sdk_version", ry.tU());
                                                jSONObject.put("scene", ry.zJ());
                                                jSONObject.put("start_count", ry.LbE());
                                                jSONObject.put("success_count", ry.QlQ());
                                                jSONObject.put("fail_count", ry.KN());
                                                jSONObject.put("rit", ry.ISU());
                                                jSONObject.put("tag", ry.jC());
                                                jSONObject.put("label", ry.QM());
                                                jSONObject.put("mediation", ry.jOT());
                                                jSONObject.put("is_init", ry.AC());
                                                jSONObject.put("extra", ry.yN());
                                                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("bus_monitor").tU(jSONObject.toString());
                                            } catch (Exception e10) {
                                                AC.Ry("BusMonitorUtils", "onMonitorUpload: ", e10);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }
        }
        return Ry;
    }

    public static void tU() {
        Ry().Ry(true);
    }

    public static void zJ(LbE lbE) {
        Ry().Ry(new QlQ(lbE, 0, 0, 1));
    }

    public static void Ry(LbE lbE) {
        Ry().Ry(new QlQ(lbE, 1, 0, 0));
    }
}
