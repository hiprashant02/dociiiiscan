package com.bytedance.sdk.openadsdk.common;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE implements qv.Ry {
    private long BOt;
    private final com.bytedance.sdk.component.QM.LbE LbE;
    private int QM;
    private zJ QlQ;
    private final vv Ry;
    private boolean fzd;
    private float jC;

    /* renamed from: kj  reason: collision with root package name */
    private long f10804kj;
    private boolean pjf;

    /* renamed from: ri  reason: collision with root package name */
    private String f10805ri;
    private final boolean tU;
    private int vv;
    private int yN;
    private WebView zJ;
    private String KN = "landingpage";
    private final Handler ISU = new qv(com.bytedance.sdk.openadsdk.core.fzd.tU().getLooper(), this);
    private final AtomicBoolean jOT = new AtomicBoolean(false);
    private Pattern AC = null;
    private long ACI = -1;
    private final List<Integer> FtF = new ArrayList();

    public LbE(vv vvVar, com.bytedance.sdk.component.QM.LbE lbE, String str, boolean z10) {
        this.Ry = vvVar;
        this.LbE = lbE;
        this.tU = z10;
        tU();
    }

    private int ISU() {
        try {
            return this.zJ.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean KN() {
        return ISU() > 0 && !this.jOT.get();
    }

    private void LbE() {
        Handler handler = this.ISU;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QlQ() {
        this.fzd = false;
        if (this.jOT.getAndSet(true)) {
            return;
        }
        this.BOt = SystemClock.elapsedRealtime();
        this.f10804kj = System.currentTimeMillis();
        jC();
        if (this.QlQ == null) {
            return;
        }
        WebView webView = this.zJ;
        if (webView != null) {
            this.f10805ri = webView.getUrl();
        }
        this.QlQ.setVisibility(0);
        this.QlQ.Ry(this.Ry);
        this.QlQ.Ry();
        this.QlQ.setAlpha(this.jC);
        this.QlQ.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.LbE.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        LbE();
        zJ();
    }

    private void jC() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.ACI);
            jSONObject.put("loading_show_timestamp", this.f10804kj);
            WebView webView = this.zJ;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.Ry, this.KN, jSONObject);
    }

    private void tU() {
        com.bytedance.sdk.component.QM.LbE lbE = this.LbE;
        if (lbE != null) {
            this.zJ = lbE.getWebView();
            View arbitrageLoadingView = this.LbE.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof zJ) {
                this.QlQ = (zJ) arbitrageLoadingView;
            }
        }
        this.QM = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().GzA();
        this.jC = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Qd();
    }

    public void zJ(WebView webView, String str, boolean z10) {
        this.FtF.clear();
        this.pjf = z10;
        if (z10) {
            this.fzd = true;
        }
        this.vv = ISU();
    }

    public void Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.KN = str;
    }

    public void Ry(WebView webView, String str, boolean z10) {
        if (z10 && KN()) {
            Ry();
        }
    }

    private void zJ() {
        Handler handler = this.ISU;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.QM);
        }
    }

    public void Ry(WebView webView, String str) {
        vv vvVar = this.Ry;
        if (vvVar == null || !com.bytedance.sdk.component.QM.tU.Ry(vvVar.AC().zJ(), str)) {
            return;
        }
        this.yN++;
        com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.KN()) {
                    LbE.this.Ry();
                }
            }
        });
    }

    public void tU(WebView webView, String str, boolean z10) {
        if (!z10 || this.QlQ == null) {
            return;
        }
        Ry(1);
    }

    public void Ry(WebView webView, int i10) {
        zJ zJVar = this.QlQ;
        if (zJVar != null) {
            zJVar.Ry(i10);
        }
        if (this.pjf) {
            if (Ry(i10, 30)) {
                Ry(30, webView);
            }
            if (Ry(i10, 50)) {
                Ry(50, webView);
            }
            if (Ry(i10, 70)) {
                Ry(70, webView);
            }
        }
        if (this.QlQ == null || i10 != 100) {
            return;
        }
        Ry(1);
    }

    public void Ry() {
        if (qi.QlQ()) {
            QlQ();
        } else {
            com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LbE.2
                @Override // java.lang.Runnable
                public void run() {
                    LbE.this.QlQ();
                }
            });
        }
    }

    private void Ry(final int i10) {
        WebView webView = this.zJ;
        if (webView != null && i10 == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.f10805ri)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LbE.4
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.QlQ != null) {
                    LbE.this.jOT.set(false);
                    LbE.this.QlQ.Ry(LbE.this.Ry, LbE.this.KN, i10, LbE.this.f10805ri, LbE.this.BOt, LbE.this.fzd, LbE.this.yN, LbE.this.f10804kj);
                    LbE.this.yN = 0;
                }
            }
        });
        LbE();
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message.what == 1) {
            Ry(0);
        }
    }

    public void Ry(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.ACI = SystemClock.elapsedRealtime();
        }
    }

    private boolean Ry(int i10, int i11) {
        if (i10 < i11 || this.FtF.contains(Integer.valueOf(i11)) || this.vv < 2) {
            return false;
        }
        this.FtF.add(Integer.valueOf(i11));
        return true;
    }

    private void Ry(int i10, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i10);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.zJ(this.Ry, this.KN, jSONObject);
    }
}
