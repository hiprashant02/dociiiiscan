package com.bytedance.sdk.openadsdk.LbE.Ry;
/* loaded from: classes.dex */
public class Ry {
    public static final tU Ry = new tU(0);
    public static final tU tU = new tU(1);
    public static final tU zJ = new tU(2);
    public static final tU LbE = new tU(0);
    public static final tU QlQ = new tU(1);
    public static final tU KN = new tU(2);

    public static void Ry(tU tUVar, boolean z10, int i10, long j10) {
        try {
            tUVar.ISU.getAndSet(true);
            if (z10) {
                tUVar.Ry.incrementAndGet();
                tUVar.zJ.addAndGet(j10);
                return;
            }
            tUVar.tU.incrementAndGet();
            Integer num = tUVar.KN.get(Integer.valueOf(i10));
            if (num != null) {
                tUVar.KN.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
            } else {
                tUVar.KN.put(Integer.valueOf(i10), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void tU() {
        try {
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_ad");
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_state");
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_trail");
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_ad");
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_state");
            com.bytedance.sdk.openadsdk.fzd.zJ.tU("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void Ry(tU tUVar, boolean z10) {
        try {
            tUVar.ISU.getAndSet(true);
            if (z10) {
                tUVar.Ry.incrementAndGet();
            } else {
                tUVar.tU.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void Ry(tU tUVar) {
        try {
            tUVar.ISU.getAndSet(true);
            tUVar.QlQ.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void Ry() {
        try {
            tU tUVar = Ry;
            if (tUVar.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", tUVar.Ry().toString());
            }
            tU tUVar2 = tU;
            if (tUVar2.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_state", "tt_sdk_event_net_state", tUVar2.Ry().toString());
            }
            tU tUVar3 = zJ;
            if (tUVar3.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", tUVar3.Ry().toString());
            }
            tU tUVar4 = LbE;
            if (tUVar4.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", tUVar4.tU().toString());
            }
            tU tUVar5 = QlQ;
            if (tUVar5.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_state", "tt_sdk_event_db_state", tUVar5.tU().toString());
            }
            tU tUVar6 = KN;
            if (tUVar6.ISU.get()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", tUVar6.tU().toString());
            }
        } catch (Throwable unused) {
        }
    }
}
