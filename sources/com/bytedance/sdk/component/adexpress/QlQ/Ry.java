package com.bytedance.sdk.component.adexpress.QlQ;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.tU.ISU;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.component.adexpress.tU.jC;
import com.bytedance.sdk.component.adexpress.tU.jOT;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class Ry implements com.bytedance.sdk.component.adexpress.Ry, com.bytedance.sdk.component.adexpress.tU.LbE<com.bytedance.sdk.component.QM.LbE>, jOT, com.bytedance.sdk.component.adexpress.theme.Ry {
    private yN AC;
    private boolean BOt;
    private String ISU;
    private Context KN;
    private volatile ISU QM;
    protected JSONObject Ry;
    private int fzd;
    private String jC;
    private jC jOT;
    protected boolean tU;
    private boolean yN;
    protected com.bytedance.sdk.component.QM.LbE zJ;
    protected int LbE = 8;
    protected AtomicBoolean QlQ = new AtomicBoolean(false);

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10692kj = false;

    public Ry(Context context, yN yNVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.BOt = false;
        this.KN = context;
        this.AC = yNVar;
        this.ISU = yNVar.LbE();
        themeStatusBroadcastReceiver.Ry(this);
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            AC();
            return;
        }
        com.bytedance.sdk.component.QM.LbE yN = yN();
        this.zJ = yN;
        if (yN == null) {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.LbE.Ry() != null) {
                this.zJ = new com.bytedance.sdk.component.QM.LbE(com.bytedance.sdk.component.adexpress.LbE.Ry());
                return;
            }
            return;
        }
        this.BOt = true;
        Log.d("WebViewRender", "initWebView: reuse WebView");
    }

    private void AC() {
        if (this.KN == null && com.bytedance.sdk.component.adexpress.LbE.Ry() != null) {
            this.KN = com.bytedance.sdk.component.adexpress.LbE.Ry();
        }
        if (this.KN != null) {
            com.bytedance.sdk.component.QM.LbE yN = yN();
            this.zJ = yN;
            if (yN == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.zJ = new com.bytedance.sdk.component.QM.LbE(new MutableContextWrapper(this.KN.getApplicationContext()));
                return;
            }
            this.BOt = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        }
    }

    private void fzd() {
        if (this.AC.pIU()) {
            QlQ.Ry().tU(this.zJ);
        } else {
            QlQ.Ry().zJ(this.zJ);
        }
    }

    private com.bytedance.sdk.component.QM.LbE yN() {
        if (this.AC.pIU()) {
            return QlQ.Ry().Ry(this.KN, this.ISU);
        }
        return QlQ.Ry().tU(this.KN, this.ISU);
    }

    public abstract void ISU();

    public void KN() {
        if (Ry() == null) {
            return;
        }
        try {
            Ry().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    public void LbE() {
        if (this.QlQ.get()) {
            return;
        }
        this.QlQ.set(true);
        ISU();
        if (this.zJ.getParent() != null) {
            ((ViewGroup) this.zJ.getParent()).removeView(this.zJ);
        }
        if (this.tU) {
            fzd();
        } else {
            QlQ.Ry().QlQ(this.zJ);
        }
    }

    public abstract void Ry(int i10);

    public void jC() {
        QM();
        Activity Ry = com.bytedance.sdk.component.utils.tU.Ry(this.zJ);
        if (Ry != null) {
            this.fzd = tU(Ry);
        }
    }

    public yN jOT() {
        return this.AC;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    /* renamed from: tU */
    public com.bytedance.sdk.component.QM.LbE QlQ() {
        return Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public int zJ() {
        return 0;
    }

    private int tU(Activity activity) {
        return activity.hashCode();
    }

    public void Ry(String str) {
        this.jC = str;
    }

    public com.bytedance.sdk.component.QM.LbE Ry() {
        return this.zJ;
    }

    public void tU(boolean z10) {
        this.f10692kj = z10;
    }

    public void Ry(jC jCVar) {
        this.jOT = jCVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(ISU isu) {
        this.QM = isu;
        if (Ry() != null && Ry().getWebView() != null) {
            if (TextUtils.isEmpty(this.jC)) {
                this.QM.Ry(102, "url is empty");
                return;
            }
            if (!this.AC.pIU()) {
                if (!this.f10692kj && !com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(this.Ry)) {
                    ISU isu2 = this.QM;
                    StringBuilder sb2 = new StringBuilder("data null is ");
                    sb2.append(this.Ry == null);
                    isu2.Ry(103, sb2.toString());
                    return;
                } else if (this.f10692kj && !com.bytedance.sdk.component.adexpress.Ry.tU.tU.zJ(this.Ry)) {
                    ISU isu3 = this.QM;
                    StringBuilder sb3 = new StringBuilder("choice ad data null is ");
                    sb3.append(this.Ry == null);
                    isu3.Ry(103, sb3.toString());
                    return;
                }
            } else if (zJ() == 9 && !com.bytedance.sdk.component.adexpress.Ry.tU.tU.tU(this.Ry)) {
                ISU isu4 = this.QM;
                StringBuilder sb4 = new StringBuilder("data null is ");
                sb4.append(this.Ry == null);
                isu4.Ry(103, sb4.toString());
                return;
            }
            this.AC.QlQ().Ry(this.BOt);
            if (this.BOt) {
                try {
                    this.zJ.yN();
                    this.AC.QlQ();
                    com.bytedance.sdk.component.utils.jOT.Ry(this.zJ.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                    return;
                } catch (Exception e10) {
                    QlQ.Ry().QlQ(this.zJ);
                    ISU isu5 = this.QM;
                    isu5.Ry(102, "load exception is " + e10.getMessage());
                    return;
                }
            }
            com.bytedance.sdk.component.QM.LbE Ry = Ry();
            Ry.yN();
            this.AC.QlQ();
            Ry.a_(this.jC);
            return;
        }
        ISU isu6 = this.QM;
        StringBuilder sb5 = new StringBuilder("SSWebview null is ");
        sb5.append(Ry() == null);
        sb5.append(" or Webview is null");
        isu6.Ry(102, sb5.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void BOt() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void QM() {
    }

    public void Ry(boolean z10) {
        this.yN = z10;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.jOT
    public void Ry(final fzd fzdVar) {
        if (fzdVar == null) {
            if (this.QM != null) {
                this.QM.Ry(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zJ = fzdVar.zJ();
        final float LbE = (float) fzdVar.LbE();
        final float QlQ = (float) fzdVar.QlQ();
        if (zJ() == 0 && (LbE <= 0.0f || QlQ <= 0.0f)) {
            if (this.QM != null) {
                ISU isu = this.QM;
                isu.Ry(105, "width is " + LbE + "height is " + QlQ);
                return;
            }
            return;
        }
        this.tU = zJ;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Ry(fzdVar, LbE, QlQ);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.QlQ.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.this.Ry(fzdVar, LbE, QlQ);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(fzd fzdVar, float f10, float f11) {
        fzdVar.jOT();
        boolean z10 = this.tU;
        if (z10 && !this.yN) {
            Ry(f10, f11);
            Ry(this.LbE);
            if (this.QM != null) {
                this.QM.Ry(Ry(), fzdVar);
                return;
            }
            return;
        }
        if (!z10) {
            QlQ.Ry().QlQ(this.zJ);
        }
        Ry(fzdVar.jOT(), fzdVar.BOt());
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.jOT
    public void Ry(View view, int i10, com.bytedance.sdk.component.adexpress.zJ zJVar) {
        jC jCVar = this.jOT;
        if (jCVar != null) {
            jCVar.Ry(view, i10, zJVar);
        }
    }

    private void Ry(float f10, float f11) {
        this.AC.QlQ().QlQ();
        if (zJ() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) Ry().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            Ry().setLayoutParams(layoutParams);
            return;
        }
        int Ry = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.KN, f10);
        int Ry2 = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.KN, f11);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) Ry().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(Ry, Ry2);
        }
        layoutParams2.width = Ry;
        layoutParams2.height = Ry2;
        Ry().setLayoutParams(layoutParams2);
    }

    private void Ry(int i10, String str) {
        if (this.QM != null) {
            this.QM.Ry(i10, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.Ry
    public void Ry(Activity activity) {
        if (this.fzd == 0 || activity == null || activity.hashCode() != this.fzd) {
            return;
        }
        LbE();
        BOt();
    }

    public void Ry(JSONObject jSONObject) {
        this.Ry = jSONObject;
    }
}
