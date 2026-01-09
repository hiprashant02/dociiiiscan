package com.bytedance.sdk.component.Ry;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
/* loaded from: classes.dex */
public class Gn extends Ry {
    static final /* synthetic */ boolean BOt = true;
    protected WebView QM;
    protected String jC;

    protected void LbE() {
        this.QM.removeJavascriptInterface(this.jC);
    }

    @Override // com.bytedance.sdk.component.Ry.Ry
    protected Context Ry(BOt bOt) {
        Context context = bOt.QlQ;
        if (context != null) {
            return context;
        }
        WebView webView = bOt.Ry;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.Ry.Ry
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.Ry.Ry
    protected void tU(BOt bOt) {
        this.QM = bOt.Ry;
        this.jC = bOt.zJ;
        if (bOt.fzd) {
            return;
        }
        zJ();
    }

    protected void zJ() {
        if (!BOt && this.QM == null) {
            throw new AssertionError();
        }
        this.QM.addJavascriptInterface(this, this.jC);
    }

    @Override // com.bytedance.sdk.component.Ry.Ry
    protected String Ry() {
        return this.QM.getUrl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.Ry.Ry
    public void tU() {
        super.tU();
        LbE();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.Ry.Ry
    public void Ry(String str, pjf pjfVar) {
        if (pjfVar != null && !TextUtils.isEmpty(pjfVar.jC)) {
            String str2 = pjfVar.jC;
            Ry(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.Ry(str, pjfVar);
    }

    @Override // com.bytedance.sdk.component.Ry.Ry
    protected void Ry(String str) {
        Ry(str, "javascript:" + this.jC + "._handleMessageFromToutiao(" + str + ")");
    }

    private void Ry(String str, final String str2) {
        if (this.KN || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.Ry.Gn.1
            @Override // java.lang.Runnable
            public void run() {
                if (Gn.this.KN) {
                    return;
                }
                try {
                    Gn.this.QM.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.LbE.post(runnable);
        } else {
            runnable.run();
        }
    }
}
