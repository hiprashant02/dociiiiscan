package com.bytedance.sdk.openadsdk.LbE;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class FtF implements com.bytedance.sdk.openadsdk.LbE.LbE.QlQ {
    private JSONArray ISU;
    private JSONObject KN;
    private Boolean LbE;
    private Boolean QlQ;
    private String Ry;
    private JSONArray jC;
    private vv tU;
    private Boolean zJ;

    public FtF(int i10, String str, vv vvVar) {
        Boolean bool = Boolean.FALSE;
        this.zJ = bool;
        this.LbE = bool;
        this.QlQ = bool;
        this.Ry = str;
        this.tU = vvVar;
        this.KN = new JSONObject();
        this.ISU = new JSONArray();
        this.jC = new JSONArray();
        Ry(this.KN, "webview_source", Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean FtF() {
        if (!this.QlQ.booleanValue()) {
            if (!this.LbE.booleanValue() || !this.zJ.booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.QlQ
    public void AC() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.10
            @Override // java.lang.Runnable
            public void run() {
                if (!FtF.this.FtF()) {
                    return;
                }
                if (FtF.this.ISU != null && FtF.this.ISU.length() != 0) {
                    try {
                        FtF.this.KN.put("native_switchBackgroundAndForeground", FtF.this.ISU);
                    } catch (Exception unused) {
                    }
                }
                if (FtF.this.jC != null && FtF.this.jC.length() != 0) {
                    try {
                        FtF.this.KN.put("intercept_source", FtF.this.jC);
                    } catch (Exception unused2) {
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("webview_time_track", FtF.this.KN);
                } catch (JSONException e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("WebviewTimeTrack", "trySendTrackInfo json error", e10);
                }
                if (com.bytedance.sdk.openadsdk.core.QM.tU().FtF() && FtF.this.KN != null) {
                    JSONObject unused3 = FtF.this.KN;
                }
                zJ.tU(FtF.this.tU, FtF.this.Ry, "webview_time_track", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.zJ
    public void BOt() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.4
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "type", "native_enterForeground");
                FtF ftF = FtF.this;
                ftF.Ry(ftF.ISU, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.zJ
    public void ISU() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.30
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.zJ
    public void QM() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.3
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "type", "native_enterBackground");
                FtF ftF = FtF.this;
                ftF.Ry(ftF.ISU, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.tU
    public void fzd() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.15
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.zJ
    public void jC() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.2
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.QlQ
    public void jOT() {
        this.zJ = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.LbE
    public void kj() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.16
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.LbE
    public void pjf() {
        try {
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.17
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.KN, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.tU
    public void yN() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.14
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "native_render_end", jSONObject);
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                FtF.this.Ry(jSONObject2, "ts", Long.valueOf(currentTimeMillis2));
                FtF ftF2 = FtF.this;
                ftF2.Ry(ftF2.KN, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void ISU(final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.22
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void KN() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.28
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.zJ
    public void LbE() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.26
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void QlQ() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.27
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.LbE
    public void tU() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.12
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.tU
    public void zJ() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.25
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void KN(final String str) {
        try {
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.20
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.KN, str, jSONObject);
                }
            });
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void LbE(final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.18
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void QlQ(final String str) {
        try {
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.19
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.KN, str, jSONObject);
                }
            });
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void tU(final String str, final long j10, final long j11, final int i10) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.6
            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(str) && j11 >= j10) {
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "start_ts", Long.valueOf(j10));
                    FtF.this.Ry(jSONObject, "end_ts", Long.valueOf(j11));
                    FtF.this.Ry(jSONObject, "intercept_type", Integer.valueOf(i10));
                    FtF.this.Ry(jSONObject, "type", "intercept_js");
                    FtF.this.Ry(jSONObject, "url", str);
                    FtF.this.Ry(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j11 - j10));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.jC, jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void zJ(final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.11
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void tU(final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "jsb", str);
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void zJ(final int i10, final String str) {
        try {
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.21
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    FtF.this.Ry(jSONObject, "code", Integer.valueOf(i10));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.KN, str, jSONObject);
                }
            });
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void tU(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (FtF.this.KN != null && (jSONObject2 = jSONObject) != null) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        FtF ftF = FtF.this;
                        ftF.Ry(ftF.KN, next, jSONObject.opt(next));
                    }
                    FtF.this.LbE = Boolean.TRUE;
                    FtF.this.AC();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.LbE
    public void Ry() {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.1
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF ftF = FtF.this;
                ftF.Ry(jSONObject, "render_sequence", Integer.valueOf(ftF.tU.VgX()));
                if (FtF.this.tU != null) {
                    if (FtF.this.tU.cm() != null) {
                        if (FtF.this.tU.cm().fzd()) {
                            FtF.this.Ry(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().LbE()));
                            FtF.this.Ry(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().LbE()));
                        } else {
                            FtF.this.Ry(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().zJ()));
                            FtF.this.Ry(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().zJ()));
                        }
                    } else if (FtF.this.tU.cD() != null) {
                        FtF.this.Ry(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().LbE()));
                        FtF.this.Ry(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().LbE()));
                    }
                }
                FtF ftF2 = FtF.this;
                ftF2.Ry(ftF2.KN, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.Ry
    public void tU(final int i10, final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.13
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "code", Integer.valueOf(i10));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.LbE
    public void Ry(final int i10, final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.23
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "code", Integer.valueOf(i10));
                String str2 = str;
                if (str2 != null) {
                    FtF.this.Ry(jSONObject, "reason", str2);
                }
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void Ry(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.29
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                FtF.this.Ry(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void Ry(final String str, final long j10, final long j11, final int i10) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.5
            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(str) && j11 >= j10) {
                    JSONObject jSONObject = new JSONObject();
                    FtF.this.Ry(jSONObject, "start_ts", Long.valueOf(j10));
                    FtF.this.Ry(jSONObject, "end_ts", Long.valueOf(j11));
                    FtF.this.Ry(jSONObject, "intercept_type", Integer.valueOf(i10));
                    FtF.this.Ry(jSONObject, "type", "intercept_html");
                    FtF.this.Ry(jSONObject, "url", str);
                    FtF.this.Ry(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j11 - j10));
                    FtF ftF = FtF.this;
                    ftF.Ry(ftF.jC, jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void Ry(final String str) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "jsb", str);
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "webview_jsb_start", jSONObject);
            }
        });
    }

    protected FtF() {
        this.Ry = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.zJ = bool;
        this.LbE = bool;
        this.QlQ = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.QlQ
    public void Ry(boolean z10) {
        this.QlQ = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(JSONObject jSONObject, String str, Object obj, boolean z10) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(JSONObject jSONObject, String str, Object obj) {
        Ry(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(JSONArray jSONArray, Object obj) {
        if (jSONArray != null && jSONArray.length() < 10) {
            try {
                jSONArray.put(obj);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.LbE.KN
    public void Ry(final int i10) {
        com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.FtF.24
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                FtF.this.Ry(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                FtF.this.Ry(jSONObject, "isWebViewCache", Integer.valueOf(i10));
                if (FtF.this.tU != null) {
                    if (FtF.this.tU.wb()) {
                        FtF.this.Ry(jSONObject, "engine_version", "v3");
                    } else {
                        FtF.this.Ry(jSONObject, "engine_version", "v1");
                    }
                }
                FtF ftF = FtF.this;
                ftF.Ry(ftF.KN, "before_webview_request", jSONObject);
            }
        });
    }
}
