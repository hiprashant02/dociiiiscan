package com.bytedance.sdk.openadsdk.core.widget.Ry;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.iy;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class tU implements Ry {
    private final MessageQueue LbE;
    private final boolean QlQ;
    iy Ry;
    private com.bytedance.sdk.component.QM.LbE tU;
    private final AtomicInteger zJ;

    public tU(int i10, boolean z10, MessageQueue messageQueue) {
        this.zJ = new AtomicInteger(i10);
        this.QlQ = z10;
        this.LbE = messageQueue;
    }

    private void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null || lbE.getWebView() == null) {
            return;
        }
        try {
            zJ.Ry(FtF.Ry()).Ry(false).Ry(lbE.getWebView());
            lbE.setVerticalScrollBarEnabled(false);
            lbE.setHorizontalScrollBarEnabled(false);
            zJ.Ry(lbE);
            lbE.BOt();
            lbE.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE.getWebView(), (int) BuildConfig.VERSION_CODE));
            lbE.setMixedContentMode(0);
            lbE.setJavaScriptEnabled(true);
            lbE.setJavaScriptCanOpenWindowsAutomatically(true);
            lbE.setDomStorageEnabled(true);
            lbE.setDatabaseEnabled(true);
            lbE.setCacheMode(-1);
            lbE.setAllowFileAccess(false);
            lbE.setSupportZoom(true);
            lbE.setBuiltInZoomControls(true);
            lbE.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            lbE.setUseWideViewPort(true);
        } catch (Throwable th2) {
            AC.Ry("WebViewPool", th2.toString());
        }
    }

    public void tU() {
        if (this.zJ.get() <= 0) {
            return;
        }
        Objects.toString(this.zJ);
        String LbE = com.bytedance.sdk.component.adexpress.Ry.tU.tU.LbE(null);
        if (this.QlQ) {
            String LbE2 = com.bytedance.sdk.component.adexpress.Ry.tU.tU.LbE("v3");
            if (LbE != null && LbE.equals(LbE2)) {
                return;
            }
            LbE = LbE2;
        }
        if (TextUtils.isEmpty(LbE)) {
            return;
        }
        try {
            com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(new MutableContextWrapper(FtF.Ry()));
            this.tU = lbE;
            if (lbE.getWebView() == null) {
                return;
            }
            this.tU.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.Ry.tU.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            Ry(this.tU);
            Uri build = Uri.parse(LbE).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            iy iyVar = new iy(this.tU.getContext());
            this.Ry = iyVar;
            iyVar.tU(this.tU).Ry(this).Ry(this.tU);
            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().Ry(this.tU, this.Ry);
            this.tU.a_(build.toString());
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.Ry
    public void Ry() {
        MessageQueue messageQueue;
        if (this.QlQ) {
            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().tU(this.tU);
        } else {
            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().zJ(this.tU);
        }
        try {
            this.zJ.get();
            this.zJ.decrementAndGet();
            if (this.zJ.get() <= 0 || (messageQueue = this.LbE) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.Ry.tU.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new tU(tU.this.zJ.get(), tU.this.QlQ, tU.this.LbE).tU();
                    return false;
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
