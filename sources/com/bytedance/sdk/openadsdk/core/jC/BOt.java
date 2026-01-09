package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.LbE.BOt;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.cc;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public class BOt extends com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ {
    private com.bytedance.sdk.component.adexpress.tU.yN BOt;
    public ArrayList<Integer> Ry;
    private final com.bytedance.sdk.openadsdk.core.model.vv tU;

    public BOt(Context context, iy iyVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.openadsdk.LbE.jOT jot, com.bytedance.sdk.component.adexpress.tU.yN yNVar) {
        super(context, iyVar, vvVar.FKK(), jot, false);
        this.Ry = new ArrayList<>();
        this.tU = vvVar;
        this.BOt = yNVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.webkit.WebResourceResponse LbE() {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.QM r0 = com.bytedance.sdk.openadsdk.core.QM.tU()
            int r0 = r0.ISU()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.FtF.Ry()
            android.content.res.Resources r2 = r2.getResources()
            if (r2 == 0) goto L25
            java.io.InputStream r0 = r2.openRawResource(r0)     // Catch: android.content.res.Resources.NotFoundException -> L1b
            goto L26
        L1b:
            r0 = move-exception
            java.lang.String r2 = "ExpressClient"
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.utils.AC.Ry(r2, r0)
        L25:
            r0 = r1
        L26:
            if (r0 == 0) goto L35
            android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse
            com.bytedance.sdk.component.adexpress.LbE.BOt$Ry r2 = com.bytedance.sdk.component.adexpress.LbE.BOt.Ry.IMAGE
            java.lang.String r2 = r2.Ry()
            java.lang.String r3 = "UTF-8"
            r1.<init>(r2, r3, r0)
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jC.BOt.LbE():android.webkit.WebResourceResponse");
    }

    private WebResourceResponse QlQ(String str) {
        InputStream Ry;
        if (TextUtils.isEmpty(str) || (Ry = com.bytedance.sdk.openadsdk.core.LbE.Ry.Ry().Ry(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", Ry);
        Ry(webResourceResponse);
        return webResourceResponse;
    }

    private String zJ() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.tU;
        if (vvVar != null) {
            if (vvVar.cm() != null) {
                return this.tU.cm().yN();
            }
            if (this.tU.cD() != null) {
                return "v3";
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Ry() {
        /*
            r5 = this;
            java.util.ArrayList<java.lang.Integer> r0 = r5.Ry
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = -1
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r3 = r1.intValue()
            r4 = 3
            if (r3 == r4) goto L27
            int r3 = r1.intValue()
            r4 = 2
            if (r3 == r4) goto L27
            int r3 = r1.intValue()
            if (r3 != r2) goto L6
        L27:
            int r0 = r1.intValue()
            return r0
        L2c:
            java.lang.String r0 = r5.zJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L37
            return r2
        L37:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jC.BOt.Ry():int");
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.ISU = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.jC = false;
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("ExpressClient", "shouldInterceptRequest error1", th2);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.Ry.tU.Ry Ry = Ry(webView, str);
            Ry(currentTimeMillis, System.currentTimeMillis(), str, (Ry == null || Ry.Ry() == null) ? 2 : 1);
            if (Ry != null && Ry.tU() != 5) {
                Ry.tU();
                this.Ry.add(Integer.valueOf(Ry.tU()));
            }
            if (Ry != null && Ry.Ry() != null) {
                return Ry.Ry();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("ExpressClient", "shouldInterceptRequest error2", th2);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private com.bytedance.sdk.component.adexpress.Ry.tU.Ry Ry(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.kj kjVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.jC.Ry.tU.Ry)) {
            vv.Ry cm2 = this.tU.cm();
            if (cm2 != null && !TextUtils.isEmpty(str) && str.equals(cm2.LbE())) {
                com.bytedance.sdk.component.adexpress.Ry.tU.Ry ry = new com.bytedance.sdk.component.adexpress.Ry.tU.Ry();
                ry.Ry(5);
                WebResourceResponse QlQ = QlQ(str);
                ry.Ry(QlQ);
                com.bytedance.sdk.openadsdk.core.LbE.Ry.Ry().Ry(QlQ != null);
                return ry;
            }
            BOt.Ry Ry = com.bytedance.sdk.component.adexpress.LbE.BOt.Ry(str);
            if (Ry != BOt.Ry.IMAGE) {
                Iterator<com.bytedance.sdk.openadsdk.core.model.kj> it2 = this.tU.fEc().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.core.model.kj next = it2.next();
                    if (!TextUtils.isEmpty(next.Ry()) && !TextUtils.isEmpty(str)) {
                        String Ry2 = next.Ry();
                        if (Ry2.startsWith(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
                            Ry2 = Ry2.replaceFirst(AuthenticationConstants.HTTPS_PROTOCOL_STRING, "http");
                        }
                        if ((str.startsWith(AuthenticationConstants.HTTPS_PROTOCOL_STRING) ? str.replaceFirst(AuthenticationConstants.HTTPS_PROTOCOL_STRING, "http") : str).equals(Ry2)) {
                            kjVar = next;
                            break;
                        }
                    }
                }
            }
            if (Ry != BOt.Ry.IMAGE && kjVar == null) {
                return com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(str, Ry, "", zJ());
            }
            com.bytedance.sdk.component.adexpress.Ry.tU.Ry ry2 = new com.bytedance.sdk.component.adexpress.Ry.tU.Ry();
            ry2.Ry(5);
            ry2.Ry(Ry(str, com.bytedance.sdk.openadsdk.core.jC.Ry.tU.Ry(this.tU, str)));
            return ry2;
        }
        com.bytedance.sdk.component.adexpress.Ry.tU.Ry ry3 = new com.bytedance.sdk.component.adexpress.Ry.tU.Ry();
        ry3.Ry(5);
        ry3.Ry(LbE());
        return ry3;
    }

    private WebResourceResponse Ry(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream Ry = com.bytedance.sdk.openadsdk.QM.LbE.Ry(str, str2);
            if (Ry != null) {
                WebResourceResponse webResourceResponse2 = new WebResourceResponse(BOt.Ry.IMAGE.Ry(), cc.N, Ry);
                try {
                    Ry(webResourceResponse2);
                    return webResourceResponse2;
                } catch (Throwable th2) {
                    th = th2;
                    webResourceResponse = webResourceResponse2;
                    com.bytedance.sdk.component.utils.AC.Ry("ExpressClient", "get image WebResourceResponse error", th);
                    return webResourceResponse;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void Ry(long j10, long j11, String str, int i10) {
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.KN;
        if (jot == null || jot.tU() == null) {
            return;
        }
        BOt.Ry Ry = com.bytedance.sdk.component.adexpress.LbE.BOt.Ry(str);
        if (Ry == BOt.Ry.HTML) {
            this.KN.tU().Ry(str, j10, j11, i10);
        } else if (Ry == BOt.Ry.JS) {
            this.KN.tU().tU(str, j10, j11, i10);
        }
    }

    private void Ry(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(hashMap);
    }
}
