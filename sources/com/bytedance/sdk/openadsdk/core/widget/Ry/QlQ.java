package com.bytedance.sdk.openadsdk.core.widget.Ry;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.LbE.jOT;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.ri;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ extends LbE.Ry {

    /* renamed from: ri  reason: collision with root package name */
    private static final HashSet<String> f10934ri;
    private boolean AC;
    private JSONObject ACI;
    private BOt BOt;
    private TTCeilingLandingPageActivity.Ry FtF;
    protected boolean ISU;
    protected jOT KN;
    protected final Context LbE;
    protected boolean QM;
    protected final String QlQ;
    private final boolean Ry;
    private String fzd;
    protected boolean jC;
    private Map<String, Object> jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final Stack<String> f10935kj;
    private boolean pjf;
    private String tU;
    private vv vv;
    private com.bytedance.sdk.openadsdk.common.LbE yN;
    protected final iy zJ;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f10934ri = hashSet;
        hashSet.add(BoxRepresentation.TYPE_PNG);
        hashSet.add("ico");
        hashSet.add(BoxRepresentation.TYPE_JPG);
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public QlQ(Context context, iy iyVar, String str, com.bytedance.sdk.openadsdk.common.LbE lbE, jOT jot, boolean z10, boolean z11, TTCeilingLandingPageActivity.Ry ry) {
        this(context, iyVar, str, lbE, jot, z10);
        this.pjf = z11;
        this.FtF = ry;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String LbE(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !f10934ri.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(substring);
    }

    private boolean QlQ(String str) {
        if (!FtF.jC(this.vv)) {
            return false;
        }
        return TextUtils.equals(this.vv.YHl(), str);
    }

    public void Ry(BOt bOt) {
        this.BOt = bOt;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        jOT jot = this.KN;
        if (jot != null) {
            jot.Ry(webView, str, this.Ry);
        }
        com.bytedance.sdk.openadsdk.common.LbE lbE = this.yN;
        if (lbE != null) {
            lbE.tU(webView, str, this.Ry);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        int i10;
        vv vvVar;
        super.onPageStarted(webView, str, bitmap);
        vv vvVar2 = this.vv;
        if (vvVar2 != null && vvVar2.FQj() && com.bytedance.sdk.openadsdk.ri.Ry.Ry("opt_web_index", false)) {
            i10 = xD.Ry(webView);
        } else {
            i10 = -1;
        }
        int i11 = i10;
        jOT jot = this.KN;
        if (jot != null) {
            jot.Ry(webView, str, bitmap, this.Ry, i11);
        }
        com.bytedance.sdk.openadsdk.common.LbE lbE = this.yN;
        if (lbE != null) {
            lbE.zJ(webView, str, this.Ry);
        }
        if (this.Ry && (vvVar = this.vv) != null && vvVar.FQj() && this.vv.AC().tU() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.fzd)) {
                if (this.f10935kj.contains(str)) {
                    while (!str.equals(this.f10935kj.peek())) {
                        this.f10935kj.pop();
                    }
                } else {
                    this.f10935kj.push(str);
                }
            }
            this.fzd = str;
        }
        if (this.jC && !this.QM) {
            this.QM = true;
            zJ.Ry(this.LbE).Ry(true).tU(webView.getSettings().getBuiltInZoomControls()).Ry(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        boolean z10;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.KN != null && webResourceResponse != null) {
            Uri url = webResourceRequest.getUrl();
            String str2 = "";
            if (url == null) {
                str = "";
            } else {
                str = url.toString();
            }
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str2 = requestHeaders.get("accept");
            }
            String str3 = str2;
            if (webResourceRequest.isForMainFrame()) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.KN.Ry(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), str, str3, z10);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.KN != null) {
            int i10 = 0;
            String str = "SslError: unknown";
            String str2 = null;
            if (sslError != null) {
                try {
                    i10 = sslError.getPrimaryError();
                    str = "SslError: ".concat(String.valueOf(sslError));
                    str2 = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str3 = str2;
            this.KN.Ry(webView, i10, str, str3, LbE(str3), true);
        }
    }

    @Override // com.bytedance.sdk.component.QM.LbE.Ry, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().tU();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        String lowerCase;
        jOT jot = this.KN;
        if (jot != null) {
            jot.Ry(str, this.Ry);
        }
        com.bytedance.sdk.openadsdk.common.LbE lbE = this.yN;
        if (lbE != null) {
            lbE.Ry(webView, str, this.Ry);
        }
        if (Ry(webView, str)) {
            return true;
        }
        try {
            parse = Uri.parse(str);
            lowerCase = parse.getScheme().toLowerCase();
        } catch (Throwable unused) {
            iy iyVar = this.zJ;
            if (iyVar != null && iyVar.LbE()) {
                return true;
            }
        }
        if ("bytedance".equals(lowerCase)) {
            com.bytedance.sdk.openadsdk.utils.FtF.Ry(parse, this.zJ);
            return true;
        } else if (zJ(str)) {
            return true;
        } else {
            if (!kj.Ry(str)) {
                if (FtF.jC(this.vv)) {
                    Ry(lowerCase, str);
                    return true;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(parse);
                    intent.addFlags(268435456);
                    com.bytedance.sdk.component.utils.tU.Ry(this.LbE, intent, null);
                } catch (Throwable unused2) {
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public boolean tU(String str) {
        String str2;
        String str3;
        if (this.LbE == null) {
            return false;
        }
        vv vvVar = this.vv;
        if (vvVar == null || vvVar.XXD() == null) {
            str2 = "";
            str3 = "";
        } else {
            str2 = this.vv.XXD().zJ();
            str3 = this.vv.XXD().Ry();
        }
        if (!com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry()) {
            return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.Ry.Ry(str, this.LbE, this.tU, this.vv, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ACI.Ry.Ry.Ry.Ry(this.vv, str2, this.LbE, this.tU, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE.Ry(this.LbE, str3, str2, this.tU, this.vv);
        }
        Context context = this.LbE;
        vv vvVar2 = this.vv;
        return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry(context, str, vvVar2, xD.tU(vvVar2), null, true) || com.bytedance.sdk.openadsdk.ACI.Ry.Ry.QlQ.Ry(this.vv, str2, this.LbE, this.tU, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.ACI.Ry.Ry.QlQ.Ry(this.LbE, str3, str2, this.tU, this.vv);
    }

    public boolean zJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if ("play.google.com".equals(parse.getHost())) {
                if (FtF.jC(this.vv) && this.ACI == null && this.BOt == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.LbE instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(parse);
                intent.setPackage("com.android.vending");
                this.LbE.startActivity(intent);
                tU();
                this.ACI = null;
                this.BOt = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void Ry(Map<String, Object> map) {
        this.jOT = map;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.KN == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.KN.Ry(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), uri, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        jOT jot = this.KN;
        if (jot != null) {
            jot.tU(webView, str, this.Ry);
        }
        com.bytedance.sdk.openadsdk.common.LbE lbE = this.yN;
        if (lbE != null) {
            lbE.Ry(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public void Ry(JSONObject jSONObject) {
        this.ACI = jSONObject;
    }

    public QlQ(Context context, iy iyVar, String str, com.bytedance.sdk.openadsdk.common.LbE lbE, jOT jot, boolean z10) {
        this(context, iyVar, str, jot, z10);
        this.yN = lbE;
    }

    public void Ry(String str) {
        this.tU = str;
    }

    public void Ry(vv vvVar) {
        this.vv = vvVar;
    }

    public QlQ(Context context, iy iyVar, String str, jOT jot, boolean z10) {
        this.ISU = true;
        this.jC = true;
        this.QM = false;
        this.LbE = context;
        this.zJ = iyVar;
        this.QlQ = str;
        this.KN = jot;
        this.Ry = z10;
        this.f10935kj = new Stack<>();
    }

    private void Ry(String str, String str2) {
        if ((QlQ(str) || "market".equals(str)) && ((this.BOt != null || this.ACI != null) && tU(str2))) {
            tU();
        }
        this.BOt = null;
        this.ACI = null;
    }

    private boolean Ry(WebView webView, String str) {
        if (!xD.LbE(this.vv) || this.vv.AC() == null || webView == null) {
            return false;
        }
        int tU = this.vv.AC().tU();
        int size = this.f10935kj.size();
        if (this.pjf) {
            size++;
        }
        if (size + 1 == tU) {
            ri.Ry(this.LbE, str, this.vv, tU.Ry.LbE);
            TTCeilingLandingPageActivity.Ry ry = this.FtF;
            if (ry != null) {
                ry.Ry();
            }
            return true;
        }
        return false;
    }

    public void tU() {
        if (TextUtils.isEmpty(this.tU) || !FtF.ISU(this.vv) || this.AC) {
            return;
        }
        BOt bOt = this.BOt;
        if (bOt != null) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click", this.vv, bOt, this.tU, true, this.jOT, 1);
            this.AC = true;
            return;
        }
        JSONObject jSONObject = this.ACI;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.vv, this.tU, "click", jSONObject);
            this.AC = true;
        }
    }
}
