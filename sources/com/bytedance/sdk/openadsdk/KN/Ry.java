package com.bytedance.sdk.openadsdk.KN;

import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.zJ;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry Ry;
    private int[] AC;
    private boolean BOt;
    private boolean FtF;
    private int[] ISU;
    private int[] KN;
    private boolean LbE;
    private int[] QM;
    private int[] QlQ;
    private boolean fzd;
    private int[] jC;
    private boolean jOT;

    /* renamed from: kj  reason: collision with root package name */
    private int f10750kj;
    private boolean pjf;
    private boolean tU;
    private boolean yN;
    private boolean zJ;

    private Ry() {
        tU();
    }

    public int[] AC() {
        return this.jC;
    }

    public boolean ACI() {
        return this.FtF;
    }

    public int[] BOt() {
        return this.KN;
    }

    public boolean FtF() {
        return this.yN;
    }

    public boolean fzd() {
        return this.BOt;
    }

    public int[] jOT() {
        return this.ISU;
    }

    public boolean kj() {
        return this.jOT;
    }

    public int[] pjf() {
        return this.AC;
    }

    public int[] yN() {
        return this.QM;
    }

    public boolean ISU() {
        return this.zJ;
    }

    public int[] QM() {
        return this.QlQ;
    }

    public boolean jC() {
        return this.LbE;
    }

    public boolean KN() {
        return this.tU;
    }

    public int LbE() {
        return this.f10750kj;
    }

    public boolean QlQ() {
        return this.pjf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] zJ(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i10 = 0;
        for (String str : strArr) {
            try {
                int parseInt = Integer.parseInt(str);
                iArr[i10] = parseInt;
                if (parseInt > 0) {
                    i10++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i10 != length) {
            int[] iArr2 = new int[i10];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            return iArr2;
        }
        return iArr;
    }

    public void tU() {
        fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                Ry.this.fzd = com.bytedance.sdk.openadsdk.ri.Ry.Ry("feature_switch", false);
                if (!Ry.this.fzd) {
                    return;
                }
                try {
                    Ry.this.FtF = com.bytedance.sdk.openadsdk.ri.Ry.Ry("exclude_banner_native", false);
                    Ry.this.f10750kj = com.bytedance.sdk.openadsdk.ri.Ry.Ry("feature_timer_interval", 10000);
                    Ry.this.pjf = com.bytedance.sdk.openadsdk.ri.Ry.Ry("enable_feature_cids", true);
                    String[] split = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_ad_show_cnt", "1,3,5&session").split("&");
                    String[] split2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_ad_click_cnt", "1,3,5&session").split("&");
                    String[] split3 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_video_play_cnt", "1,3,5&session").split("&");
                    String[] split4 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_dislike_cnt", "1,3,5session").split(SchemaConstants.SEPARATOR_COMMA);
                    Ry ry = Ry.this;
                    ry.tU = ry.Ry(split);
                    Ry ry2 = Ry.this;
                    ry2.zJ = ry2.Ry(split2);
                    Ry ry3 = Ry.this;
                    ry3.LbE = ry3.Ry(split3);
                    Ry ry4 = Ry.this;
                    ry4.QlQ = ry4.tU(split);
                    Ry ry5 = Ry.this;
                    ry5.KN = ry5.tU(split2);
                    Ry ry6 = Ry.this;
                    ry6.ISU = ry6.tU(split3);
                    Ry ry7 = Ry.this;
                    ry7.AC = ry7.zJ(split4);
                    String[] split5 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_landingPage_stay_time", "1,3,5&session").split("&");
                    String[] split6 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_video_stay_time", "1,3,5&session").split("&");
                    Ry ry8 = Ry.this;
                    ry8.BOt = ry8.Ry(split5);
                    Ry ry9 = Ry.this;
                    ry9.jOT = ry9.Ry(split6);
                    Ry ry10 = Ry.this;
                    ry10.jC = ry10.tU(split5);
                    Ry ry11 = Ry.this;
                    ry11.QM = ry11.tU(split6);
                    Ry.this.yN = com.bytedance.sdk.openadsdk.ri.Ry.Ry("pag_video_30p_session", true);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] tU(String[] strArr) {
        return strArr.length > 0 ? zJ(strArr[0].split(SchemaConstants.SEPARATOR_COMMA)) : new int[0];
    }

    public static Ry Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new Ry();
                }
            }
        }
        return Ry;
    }

    public boolean zJ() {
        return this.fzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }
}
