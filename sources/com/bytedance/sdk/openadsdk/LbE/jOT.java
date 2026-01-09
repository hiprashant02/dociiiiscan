package com.bytedance.sdk.openadsdk.LbE;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT {
    private static final int[] tU = {10, 30, 50, 75, 100};
    private String AC;
    private jC ACI;
    private int BOt;
    private final AtomicBoolean FBi;
    private String FQj;
    private com.bytedance.sdk.openadsdk.vv.jC FtF;
    private volatile long Fyd;
    private long Gn;
    private volatile long HVo;
    private final AtomicBoolean ISU;
    private volatile long Jl;
    private final AtomicBoolean KN;
    private long LbE;
    private final AtomicInteger MC;
    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ MSB;
    private volatile long NpP;
    private final AtomicBoolean QM;
    private int QlQ;
    public KN.Ry Ry;
    private long VgX;
    private int YrO;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10756bi;
    private volatile int cD;

    /* renamed from: cm  reason: collision with root package name */
    private final AtomicInteger f10757cm;
    private final vv eJ;
    private final Context fzd;
    private final AtomicInteger gM;
    private final boolean iy;
    private final AtomicBoolean jC;
    private boolean jOT;
    private WeakReference<WebView> kV;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.widget.Ry.KN f10758kj;

    /* renamed from: kp  reason: collision with root package name */
    private String f10759kp;
    private final AtomicBoolean nvZ;
    private long pIU;
    private String pNK;
    private boolean pjf;
    private long qH;

    /* renamed from: qi  reason: collision with root package name */
    private boolean f10760qi;
    private long qv;

    /* renamed from: ri  reason: collision with root package name */
    private int f10761ri;
    private BOt uV;
    private long utO;
    private boolean vv;

    /* renamed from: wb  reason: collision with root package name */
    private final AtomicBoolean f10762wb;
    private boolean xD;
    private String yN;
    private int zJ;

    /* loaded from: classes.dex */
    private class Ry {
        private Ry() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i10 = 0;
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i10 = 100;
                } else if (intValue >= 0) {
                    i10 = intValue;
                }
            } catch (Throwable unused) {
            }
            jOT.this.gM.set(i10);
        }
    }

    public jOT(vv vvVar, WebView webView, BOt bOt, int i10) {
        this(vvVar, webView);
        this.uV = bOt;
        this.YrO = i10;
    }

    private int BOt() {
        WebView webView;
        WeakReference<WebView> weakReference = this.kV;
        if (weakReference != null) {
            webView = weakReference.get();
        } else {
            webView = null;
        }
        if (webView != null) {
            try {
                WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                if (copyBackForwardList != null) {
                    if (copyBackForwardList.getCurrentIndex() == 0) {
                        return 1;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private boolean QM() {
        vv vvVar;
        if (this.xD && (vvVar = this.eJ) != null && vvVar.Vm()) {
            return true;
        }
        return false;
    }

    public void ISU() {
        if (this.VgX == 0) {
            this.VgX = System.currentTimeMillis();
        }
        this.pIU = System.currentTimeMillis();
        if ("landingpage".equals(this.f10759kp) || "landingpage_endcard".equals(this.f10759kp) || "landingpage_split_screen".equals(this.f10759kp) || "landingpage_direct".equals(this.f10759kp) || "aggregate_page".equals(this.f10759kp)) {
            if (this.FBi.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("landingStart", this.eJ, this.pNK);
            } else {
                com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("landingContinue", this.eJ, this.pNK);
            }
        }
    }

    public void KN() {
        if (QM() && this.Fyd > 0 && this.HVo > 0 && !this.nvZ.getAndSet(true)) {
            zJ.tU(this.HVo - this.Fyd, this.eJ, this.FQj, (String) null);
        }
    }

    public void LbE() {
        if (QM()) {
            this.Jl = SystemClock.elapsedRealtime();
            zJ.Ry(this.eJ, this.FQj);
        }
    }

    public void QlQ() {
        if (QM()) {
            this.Fyd = SystemClock.elapsedRealtime();
            KN();
        }
    }

    public void jC() {
        boolean z10;
        if (!"landingpage".equals(this.f10759kp) && !"landingpage_endcard".equals(this.f10759kp) && !"landingpage_split_screen".equals(this.f10759kp) && !"landingpage_direct".equals(this.f10759kp) && !"aggregate_page".equals(this.f10759kp)) {
            return;
        }
        if (this.QlQ == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.qv > 0 || !zJ()) {
                long currentTimeMillis = System.currentTimeMillis() - Math.max(this.pIU, this.qv);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.QlQ);
                    jSONObject.put("max_scroll_percent", this.gM.get());
                    jSONObject.put("jump_times", this.MC.getAndSet(0));
                    jSONObject.put("click_times", this.f10757cm.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.QM.set(true);
                Ry("stay_page", jSONObject, Math.min(currentTimeMillis, (long) TTAdConstant.AD_MAX_EVENT_TIME));
                com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("landingPause", this.eJ, this.pNK);
            }
        }
    }

    public com.bytedance.sdk.openadsdk.LbE.LbE.QlQ tU() {
        return this.MSB;
    }

    public boolean zJ() {
        return this.xD;
    }

    private String zJ(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public void tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.FQj = str;
    }

    public jOT(vv vvVar, WebView webView) {
        this(vvVar, webView, false);
    }

    public vv Ry() {
        return this.eJ;
    }

    public void zJ(boolean z10) {
        WeakReference<WebView> weakReference = this.kV;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("LandingPageLog", "removeJavascriptInterface exception", e10);
            }
        }
        if (this.ISU.compareAndSet(false, true)) {
            Ry(z10, "1");
            if (this.f10760qi) {
                zJ.Ry(this.eJ, this.f10759kp, System.currentTimeMillis() - this.VgX, this.YrO, BOt());
            }
        } else if (this.QlQ == 2 && !this.QM.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.QlQ);
                jSONObject.put("max_scroll_percent", this.gM.get());
                jSONObject.put("jump_times", this.MC.getAndSet(0));
                jSONObject.put("click_times", this.f10757cm.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            Ry("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.f10759kp) || "landingpage_endcard".equals(this.f10759kp) || "landingpage_split_screen".equals(this.f10759kp) || "landingpage_direct".equals(this.f10759kp) || "aggregate_page".equals(this.f10759kp)) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("landingFinish", this.eJ, this.pNK);
        }
    }

    public jOT(vv vvVar, WebView webView, boolean z10) {
        this.zJ = 0;
        this.LbE = -1L;
        this.QlQ = 1;
        this.KN = new AtomicBoolean(false);
        this.ISU = new AtomicBoolean(false);
        this.jC = new AtomicBoolean(false);
        this.QM = new AtomicBoolean(false);
        this.BOt = -1;
        this.vv = false;
        this.f10759kp = "landingpage";
        this.pIU = 0L;
        this.qv = 0L;
        this.Gn = 0L;
        this.utO = 0L;
        this.VgX = 0L;
        this.f10756bi = false;
        this.iy = false;
        this.gM = new AtomicInteger(0);
        this.f10760qi = false;
        this.xD = false;
        this.NpP = 0L;
        this.MC = new AtomicInteger(0);
        this.f10757cm = new AtomicInteger(0);
        this.f10762wb = new AtomicBoolean(false);
        this.cD = 0;
        this.YrO = -1;
        this.nvZ = new AtomicBoolean(false);
        this.FBi = new AtomicBoolean(false);
        Context Ry2 = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        this.fzd = Ry2;
        this.eJ = vvVar;
        if (webView == null) {
            return;
        }
        this.vv = z10;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.kV = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (vvVar != null && vvVar.nvZ()) {
            com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.core.widget.Ry.KN(webView2, vvVar, Ry2, this.vv);
            this.f10758kj = kn2;
            this.Ry = kn2.zJ();
        }
        if (vvVar != null && vvVar.FQj() && com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().muP()) {
            this.ACI = new jC(vvVar, webView, this.vv);
        }
        if (webView instanceof com.bytedance.sdk.component.QM.zJ) {
            this.qH = ((com.bytedance.sdk.component.QM.zJ) webView2).Ry;
        } else {
            this.qH = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new Ry(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("LandingPageLog", "addJavascriptInterface exception", e10);
        }
        if (vvVar != null && vvVar.mPR() != null) {
            this.LbE = vvVar.mPR().optLong("page_id", -1L);
        }
        this.pNK = String.valueOf(SystemClock.elapsedRealtime());
    }

    public void Ry(long j10) {
        this.qv = j10;
    }

    public void tU(boolean z10) {
        this.xD = z10;
    }

    public void Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 != null) {
            kn2.Ry(str);
        }
        jC jCVar = this.ACI;
        if (jCVar != null) {
            jCVar.zJ(str);
        }
        this.f10759kp = str;
    }

    public void tU(WebView webView, String str, boolean z10) {
        jC jCVar = this.ACI;
        if (jCVar == null || !z10) {
            return;
        }
        jCVar.Ry(webView, str);
    }

    public void tU(int i10) {
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 == null || !this.pjf) {
            return;
        }
        kn2.Ry(i10);
    }

    public void Ry(int i10) {
        this.YrO = i10;
    }

    public void Ry(com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ) {
        this.MSB = qlQ;
    }

    public jOT Ry(boolean z10) {
        this.f10760qi = z10;
        return this;
    }

    public void Ry(com.bytedance.sdk.openadsdk.vv.jC jCVar) {
        this.FtF = jCVar;
    }

    public void Ry(WebView webView, int i10) {
        if (webView == null) {
            return;
        }
        if (this.NpP == 0) {
            this.NpP = SystemClock.elapsedRealtime();
        }
        if (this.Gn == 0 && i10 > 0) {
            this.Gn = System.currentTimeMillis();
        } else if (this.utO == 0 && i10 == 100) {
            this.utO = System.currentTimeMillis();
        }
        if (this.zJ != tU.length && ("landingpage".equals(this.f10759kp) || "landingpage_endcard".equals(this.f10759kp) || "landingpage_split_screen".equals(this.f10759kp) || "landingpage_direct".equals(this.f10759kp) || "aggregate_page".equals(this.f10759kp))) {
            int i11 = this.zJ;
            while (true) {
                int[] iArr = tU;
                if (i11 >= iArr.length || i10 < iArr[this.zJ]) {
                    break;
                }
                int i12 = i11 + 1;
                this.zJ = i12;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j10 = this.LbE;
                    if (j10 != -1) {
                        jSONObject.put("page_id", j10);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i11]);
                } catch (Exception unused) {
                }
                Ry("progress_load_finish", jSONObject);
                i11 = i12;
            }
        }
        if (i10 == 100) {
            Ry(webView.getUrl(), "progress", Math.min(this.utO - this.Gn, (long) TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    private void Ry(String str, String str2, long j10) {
        if (this.jC.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int indexOf = str.indexOf(38, 200);
                    int i10 = 300;
                    if (indexOf == -1 || indexOf > 300) {
                        indexOf = str.indexOf(63);
                    }
                    if (indexOf != -1 && indexOf <= 300) {
                        i10 = indexOf;
                    }
                    str = str.substring(0, i10);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            Ry("load_finish_progress", jSONObject, j10);
        }
    }

    public void Ry(WebView webView, String str, Bitmap bitmap, boolean z10, int i10) {
        this.pjf = z10;
        this.f10761ri++;
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 != null && z10) {
            kn2.tU(str);
            this.f10758kj.tU();
        }
        jC jCVar = this.ACI;
        if (jCVar != null && z10) {
            jCVar.Ry(str, i10);
        }
        WeakReference<WebView> weakReference = this.kV;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList copyBackForwardList = webView2.copyBackForwardList();
                if (copyBackForwardList != null && copyBackForwardList.getCurrentIndex() > this.cD) {
                    this.MC.incrementAndGet();
                }
                this.cD = copyBackForwardList.getCurrentIndex();
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("LandingPageLog", "copyBackForwardList exception", e10);
            }
        }
        if (this.NpP == 0) {
            this.NpP = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.MSB;
        if (qlQ != null) {
            qlQ.QlQ();
        }
        if (this.KN.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i11 = this.YrO;
                if (i11 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i11));
                }
            } catch (Exception unused) {
            }
            Ry("load_start", jSONObject);
        }
    }

    public void Ry(WebView webView, String str, boolean z10) {
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 != null && z10) {
            kn2.Ry();
        }
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.MSB;
        if (qlQ != null) {
            qlQ.KN();
        }
        jC jCVar = this.ACI;
        if (jCVar != null && z10) {
            jCVar.Ry(str);
        }
        if (webView != null && !this.f10756bi && this.f10760qi) {
            this.f10756bi = true;
            com.bytedance.sdk.component.utils.jOT.Ry(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.ISU.compareAndSet(false, true)) {
            if (this.QlQ != 3) {
                this.QlQ = 2;
            }
            this.pIU = System.currentTimeMillis();
            boolean z11 = this.QlQ == 2;
            int BOt = BOt();
            if (z11) {
                long j10 = this.utO - this.Gn;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, this.BOt);
                    jSONObject.put("error_msg", this.AC);
                    jSONObject.put("error_url", this.yN);
                    int i10 = this.YrO;
                    if (i10 >= 0) {
                        jSONObject.put("preload_status", i10);
                    }
                    jSONObject.put("first_page", BOt);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.eJ.rn());
                    jSONObject.put("preload_h5_type", this.eJ.KMP());
                } catch (Exception unused) {
                }
                Ry(z10, "0");
                long min = Math.min(j10, (long) TTAdConstant.AD_MAX_EVENT_TIME);
                Ry("load_finish", jSONObject, min);
                if (QM()) {
                    this.HVo = SystemClock.elapsedRealtime();
                    KN();
                    zJ.Ry(this.eJ, this.FQj, this.HVo - this.Jl);
                }
                Ry(str, "load_finish", min);
                BOt bOt = this.uV;
                if (bOt != null) {
                    bOt.Ry(BOt);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(AuthenticationConstants.OAuth2.ERROR_CODE, this.BOt);
                jSONObject2.put("error_msg", this.AC);
                jSONObject2.put("error_url", this.yN);
                jSONObject2.put("first_page", BOt);
                int i11 = this.YrO;
                if (i11 >= 0) {
                    jSONObject2.put("preload_status", i11);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.eJ.rn());
                jSONObject2.put("preload_h5_type", this.eJ.KMP());
            } catch (Exception unused2) {
            }
            Ry(z10, "2");
            Ry("load_fail", jSONObject2);
            if (QM()) {
                zJ.Ry(this.eJ, this.FQj, SystemClock.elapsedRealtime() - this.Jl, this.BOt, this.AC, this.yN);
            }
            if (this.jOT) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                Ry("load_fail_main", jSONObject2);
            }
        }
    }

    public void Ry(WebView webView, int i10, String str, String str2, String str3, boolean z10) {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.MSB;
        if (qlQ != null) {
            qlQ.Ry((JSONObject) null);
        }
        if (!(str3 != null && str3.startsWith("image")) && this.QlQ != 2) {
            this.QlQ = 3;
        }
        this.BOt = i10;
        this.AC = str;
        this.yN = str2;
        this.jOT = z10;
    }

    public void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        int FGr;
        Bitmap Ry2;
        vv vvVar;
        if ((!"landingpage".equals(this.f10759kp) && !"landingpage_endcard".equals(this.f10759kp) && !"landingpage_split_screen".equals(this.f10759kp) && !"landingpage_direct".equals(this.f10759kp) && !"aggregate_page".equals(this.f10759kp)) || (FGr = com.bytedance.sdk.openadsdk.core.FtF.LbE().FGr()) == 0 || new Random().nextInt(100) + 1 > FGr || lbE == null || lbE.getWebView() == null || lbE.getVisibility() != 0 || (Ry2 = uV.Ry(lbE)) == null || (vvVar = this.eJ) == null) {
            return;
        }
        uV.Ry(vvVar, this.f10759kp, "landing_page_blank", Ry2, lbE.getUrl(), this.LbE);
    }

    private void Ry(String str, JSONObject jSONObject) {
        Ry(str, jSONObject, -1L);
    }

    private void Ry(final String str, final JSONObject jSONObject, final long j10) {
        if (!this.f10760qi || this.eJ == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.vv.jC jCVar = this.FtF;
        final int uV = jCVar != null ? jCVar.uV() : -1;
        zJ.Ry(System.currentTimeMillis(), this.eJ, this.f10759kp, str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.jOT.1
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                int i10;
                int i11;
                if (jSONObject == null) {
                    return null;
                }
                try {
                    boolean tU2 = pIU.tU(jOT.this.eJ);
                    JSONObject jSONObject2 = jSONObject;
                    int i12 = 0;
                    if (tU2) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    jSONObject2.put("is_playable", i10);
                    JSONObject jSONObject3 = jSONObject;
                    if (com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(jOT.this.eJ)) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    jSONObject3.put("usecache", i11);
                    if (tU2 && ("load_finish".equals(str) || "load_fail".equals(str))) {
                        jSONObject.put("playable_has_show", uV);
                    }
                    if ("stay_page".equals(str)) {
                        JSONObject jSONObject4 = jSONObject;
                        if (jOT.this.f10761ri <= 1) {
                            i12 = 1;
                        }
                        jSONObject4.put("first_page", i12);
                    }
                } catch (JSONException unused) {
                }
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("ad_extra_data", jSONObject.toString());
                        long j11 = j10;
                        if (j11 > 0) {
                            jSONObject5.put(IronSourceConstants.EVENTS_DURATION, j11);
                        }
                    } catch (JSONException unused2) {
                    }
                    return jSONObject5;
                } catch (JSONException unused3) {
                    return null;
                }
            }
        });
    }

    public void Ry(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 != null && this.pjf) {
            kn2.Ry(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.NpP != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f10757cm.incrementAndGet();
                if (this.f10762wb.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.eJ.rn());
                } catch (JSONException unused) {
                }
                Ry("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.NpP, 0L));
            }
        }
    }

    public void Ry(String str, boolean z10) {
        com.bytedance.sdk.openadsdk.core.widget.Ry.KN kn2 = this.f10758kj;
        if (kn2 != null && z10) {
            kn2.zJ(str);
        }
        jC jCVar = this.ACI;
        if (jCVar == null || !z10) {
            return;
        }
        jCVar.tU(str);
    }

    private void Ry(boolean z10, final String str) {
        if (z10) {
            final int BOt = BOt();
            zJ.Ry(new com.bytedance.sdk.component.jC.jC("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.LbE.jOT.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.ISU Gn = com.bytedance.sdk.openadsdk.core.FtF.LbE().Gn();
                        boolean Ry2 = jOT.this.Ry(Gn, str);
                        if (!Ry2) {
                            return;
                        }
                        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.ISU.tU)) {
                            jOT.this.Ry(BOt, str);
                        } else if (!TextUtils.isEmpty(Gn.zJ) && Ry2) {
                            String str2 = Gn.zJ;
                            com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
                            zJ.tU(str2);
                            HashMap hashMap = new HashMap();
                            hashMap.put("content-type", "application/json; charset=utf-8");
                            zJ.LbE(hashMap);
                            zJ.Ry(9);
                            zJ.Ry("sendPrefLog");
                            zJ.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.jOT.2.1
                                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                                }

                                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.ISU.tU = tUVar.LbE();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        jOT.this.Ry(BOt, str);
                                    } catch (Exception e10) {
                                        com.bytedance.sdk.component.utils.AC.Ry("LandingPageLog", "TTWebViewClient : onPageFinished", e10);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.ISU.tU)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.ISU.tU);
            jSONObject.putOpt("cid", Ry().FKK());
            jSONObject.putOpt("ad_id", Ry().FKK());
            jSONObject.put("log_extra", Ry().Cn());
            xD.Ry(sb2, "\"/** adInfo **/\"", jSONObject.toString());
            xD.Ry(sb2, "\"/** first_page **/\"", String.valueOf(i10));
            xD.Ry(sb2, "\"/** ix_to_externalurl **/\"", this.LbE != -1 ? "1" : "0");
            xD.Ry(sb2, "\"/** preload_status **/\"", this.YrO == 2 ? "2" : "0");
            xD.Ry(sb2, "\"/** scene_state **/\"", str);
            xD.Ry(sb2, "\"/** web_init_time **/\"", String.valueOf(this.qH));
            xD.Ry(sb2, "\"/** channel_name **/\"", "\"" + Ry().LM() + "\"");
            xD.Ry(sb2, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            xD.Ry(sb2, "\"/** web_url **/\"", "\"" + Ry().rn() + "\"");
            String sb3 = sb2.toString();
            if (TextUtils.isEmpty(sb3)) {
                return;
            }
            final String zJ = zJ(sb3);
            WeakReference<WebView> weakReference = this.kV;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(zJ) || webView == null) {
                return;
            }
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.jOT.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.jOT.Ry(webView, zJ);
                }
            });
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(com.bytedance.sdk.openadsdk.core.settings.ISU isu, String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c10 = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    c10 = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return isu.LbE;
            case 1:
                return isu.QlQ;
            case 2:
                return isu.KN;
            default:
                return false;
        }
    }
}
