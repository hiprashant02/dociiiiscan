package com.bytedance.sdk.openadsdk.fzd;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.ge;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.io.File;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private static volatile zJ Ry;

    private zJ() {
    }

    public static void LbE() {
        Ry("disk_log", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.13
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                File[] listFiles;
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j10 = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long Ry2 = zJ.Ry(file2);
                        j10 += Ry2;
                        jSONObject.put(file2.getName(), Ry2);
                    }
                }
                if (j10 < 524288000) {
                    return null;
                }
                return LbE.tU().Ry("disk_log").tU(jSONObject.toString());
            }
        });
    }

    public static zJ Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new zJ();
                }
            }
        }
        return Ry;
    }

    public static void tU(final vv vvVar) {
        if (xD.Ry(vvVar) == null || TextUtils.isEmpty(vvVar.LM())) {
            return;
        }
        Ry("download_gecko_start", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.19
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", vv.this.rn());
                jSONObject.put("channel_name", vv.this.LM());
                return LbE.tU().Ry("download_gecko_start").Ry(vv.this.him()).tU(jSONObject.toString());
            }
        });
    }

    private boolean zJ(LbE lbE) {
        return lbE == null;
    }

    public static void zJ(final String str) {
        qi.zJ(new jC("adOpenShowFailLog") { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reason", str);
                    zJ.Ry().Ry("show_fail_log", jSONObject);
                } catch (Throwable th2) {
                    AC.Ry("StatsLogManager", th2.getMessage());
                }
            }
        });
    }

    public void zJ() {
        Ry("blind_mode_status", true, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.10
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return LbE.tU().Ry("blind_mode_status");
            }
        });
    }

    public static void zJ(final String str, final String str2) {
        Ry("playable_url_mime", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.17
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    String str3 = str;
                    Object obj = "not validate";
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "not validate";
                    }
                    jSONObject.put("original_mime", str3);
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str2));
                    if (!TextUtils.isEmpty(mimeTypeFromExtension)) {
                        obj = mimeTypeFromExtension;
                    }
                    jSONObject.put("new_mime", obj);
                    jSONObject.put("url", str2);
                    jSONObject.put("is_same", str3.equals(obj) ? 1 : 0);
                } catch (Throwable unused) {
                }
                return LbE.tU().Ry("playable_url_mime").tU(jSONObject.toString());
            }
        });
    }

    public void tU(final LbE lbE) {
        if (zJ(lbE)) {
            return;
        }
        lbE.Ry("show_backup_endcard");
        FtF.QlQ().Ry(new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.22
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return lbE;
            }
        });
    }

    public static void Ry(final vv vvVar) {
        if (vvVar == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        Ry("bidding_receive", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.1
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", currentTimeMillis);
                if (vvVar.him() == 3) {
                    jSONObject.put("is_icon_only", vvVar.AK() ? 1 : 0);
                }
                return LbE.tU().Ry("bidding_receive").tU(jSONObject.toString());
            }
        });
    }

    public void tU(final String str) {
        Ry("close_playable_test_tool", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.3
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return LbE.tU().Ry("close_playable_test_tool").tU(jSONObject.toString());
            }
        });
    }

    public static void tU() {
        qi.zJ(new jC("showFailLog") { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    zJ.Ry().Ry("show_fail_log", new JSONObject());
                } catch (Throwable th2) {
                    AC.Ry("StatsLogManager", th2.getMessage());
                }
            }
        });
    }

    public static void Ry(vv vvVar, final long j10) {
        if (vvVar == null) {
            return;
        }
        Ry("bidding_load", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.12
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                return LbE.tU().Ry("bidding_load").tU(jSONObject.toString());
            }
        });
    }

    public static void tU(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final LbE tU = LbE.tU().Ry(str).tU(str2);
                FtF.QlQ().Ry(new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.14
                    @Override // com.bytedance.sdk.openadsdk.fzd.tU
                    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                        return LbE.this;
                    }
                }, false);
            }
        } catch (Throwable th2) {
            AC.Ry("StatsLogManager", th2.getMessage());
        }
    }

    public static void Ry(final String str, final com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry) {
        if (ry == null) {
            return;
        }
        Ry(str, false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.18
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject zJ = com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.zJ();
                if (zJ == null) {
                    zJ = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ LbE = com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.LbE();
                if (LbE != null) {
                    LbE.Ry(zJ);
                }
                return LbE.tU().Ry(str).Ry(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.Ry().him()).tU(zJ.toString());
            }
        });
    }

    public static void Ry(final vv vvVar, final JSONObject jSONObject) {
        if (xD.Ry(vvVar) == null || TextUtils.isEmpty(vvVar.LM())) {
            return;
        }
        Ry("download_gecko_end", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.20
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", vv.this.rn());
                jSONObject2.put("channel_name", vv.this.LM());
                jSONObject2.put("data", jSONObject);
                return LbE.tU().Ry("download_gecko_end").Ry(vv.this.him()).tU(jSONObject2.toString());
            }
        });
    }

    public void Ry(final LbE lbE) {
        if (zJ(lbE)) {
            return;
        }
        lbE.Ry("express_ad_render");
        FtF.QlQ().Ry(new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.21
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return lbE;
            }
        });
    }

    public void Ry(final String str) {
        Ry("click_playable_test_tool", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return LbE.tU().Ry("click_playable_test_tool").tU(jSONObject.toString());
            }
        });
    }

    public void Ry(final String str, final int i10, final String str2) {
        Ry("use_playable_test_tool_error", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.4
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return LbE.tU().Ry("use_playable_test_tool_error").tU(jSONObject.toString());
            }
        });
    }

    public void Ry(final long j10, final long j11) {
        final long j12 = j11 - j10;
        Ry("general_label", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.5
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                int i10 = !fzd.tU.get();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j10);
                    jSONObject.put("endtime", j11);
                    jSONObject.put("start_type", i10);
                } catch (Throwable unused) {
                }
                return LbE.tU().Ry("general_label").jC(String.valueOf(j12)).tU(jSONObject.toString());
            }
        });
    }

    public void Ry(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        Ry(str, false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.8
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return LbE.tU().Ry(str).tU(jSONObject.toString());
            }
        });
    }

    public void Ry(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        Ry(str, false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.9
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return LbE.tU().Ry(str).tU(str2);
            }
        });
    }

    public void Ry(final JSONObject jSONObject) {
        if (jSONObject == null) {
            eJ.Ry("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object opt = jSONObject.opt("device_ad_mediation_platform");
        if ((opt instanceof String) && !TextUtils.isEmpty((String) opt)) {
            eJ.Ry("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
            Ry("ad_revenue", true, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.11
                @Override // com.bytedance.sdk.openadsdk.fzd.tU
                public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                    try {
                        jSONObject.put(BoxEvent.TYPE, 272);
                        jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.AC.zJ(FtF.Ry()));
                        String str = "";
                        if (com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry()) != null) {
                            str = com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry());
                        }
                        jSONObject.put("device_id", str);
                        jSONObject.put(ge.G, "android");
                        jSONObject.put("partner", "PangleSDK");
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return LbE.tU().Ry("ad_revenue").tU(jSONObject.toString());
                }
            });
            return;
        }
        eJ.Ry("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
    }

    public static long Ry(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long j10 = 0;
        for (File file2 : file.listFiles()) {
            j10 += Ry(file2);
        }
        return j10;
    }

    public static void Ry(String str, boolean z10, tU tUVar) {
        int tU = pjf.vIB().tU(str);
        if (TextUtils.isEmpty(str) || tU == 0 || tUVar == null) {
            return;
        }
        boolean z11 = tU == 100;
        if (!z11) {
            z11 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= tU;
        }
        if (z11) {
            FtF.QlQ().Ry(tUVar, z10);
        }
    }

    public static void Ry(long j10, long j11, final String str, final int i10) {
        if (j10 == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final long j12 = elapsedRealtime - j10;
        final long j13 = elapsedRealtime - j11;
        final long j14 = j11 - j10;
        Ry("ad_show_cost_time", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.15
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j12);
                jSONObject.put("renderDuration", j13);
                jSONObject.put("showToRenderDuration", j14);
                jSONObject.put("tag", str);
                jSONObject.put("renderType", i10);
                return LbE.tU().Ry("ad_show_cost_time").tU(jSONObject.toString());
            }
        });
    }

    public static void Ry(int i10, String str) {
        Ry(i10, str, 0, (String) null);
    }

    public static void Ry(final int i10, final String str, final int i11, final String str2) {
        Ry("ipv6_req", false, (tU) new tU<com.bytedance.sdk.openadsdk.fzd.Ry.zJ>() { // from class: com.bytedance.sdk.openadsdk.fzd.zJ.16
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i12 = i10;
                if (i12 == 1) {
                    str3 = "success";
                } else if (i12 == -1) {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i11);
                    jSONObject.put("error_msg", str2);
                    str3 = b9.f.f23576e;
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str3);
                return LbE.tU().Ry("ipv6_req").tU(jSONObject.toString());
            }
        });
    }
}
