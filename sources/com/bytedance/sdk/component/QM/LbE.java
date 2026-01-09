package com.bytedance.sdk.component.QM;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.QM.Ry;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.ri;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE extends FrameLayout {

    /* renamed from: bi  reason: collision with root package name */
    private static zJ f10675bi;
    private View AC;
    private float ACI;
    private boolean BOt;
    private float FtF;
    private AtomicBoolean Gn;
    private long ISU;
    private float KN;
    private boolean LbE;
    private long QM;
    private float QlQ;
    private com.bytedance.sdk.component.QM.tU.Ry Ry;
    private InterfaceC0194LbE VgX;
    private ri eJ;
    private com.bytedance.sdk.component.QM.Ry fzd;
    private long gM;
    private long iy;
    private long jC;
    private volatile WebView jOT;

    /* renamed from: kj  reason: collision with root package name */
    private List<String> f10676kj;

    /* renamed from: kp  reason: collision with root package name */
    private AttributeSet f10677kp;
    private Context pIU;
    private float pjf;
    private AtomicBoolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private tU f10678ri;
    private String tU;
    private AtomicBoolean utO;
    private int vv;
    private Ry.InterfaceC0195Ry yN;
    private JSONObject zJ;

    /* renamed from: com.bytedance.sdk.component.QM.LbE$LbE  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0194LbE {
    }

    /* loaded from: classes.dex */
    public static class Ry extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView != null) {
                webView.post(new Runnable() { // from class: com.bytedance.sdk.component.QM.LbE.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewGroup viewGroup = (ViewGroup) webView.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(webView);
                            }
                            webView.destroy();
                        } catch (Exception unused) {
                        }
                    }
                });
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface tU {
    }

    /* loaded from: classes.dex */
    public interface zJ {
        WebView createWebView(Context context, AttributeSet attributeSet, int i10);
    }

    public LbE(Context context) {
        this(Ry(context), false);
    }

    private void FtF() {
        if (this.eJ == null) {
            this.utO.set(false);
            this.eJ = new ri(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.QM.LbE.1
        };
        this.utO.set(true);
    }

    private static Context Ry(Context context) {
        return context;
    }

    private void kj() {
        if (this.jOT == null) {
            return;
        }
        try {
            this.jOT.removeJavascriptInterface("searchBoxJavaBridge_");
            this.jOT.removeJavascriptInterface("accessibility");
            this.jOT.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    private void pjf() {
        try {
            WebSettings settings = this.jOT.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    public static void setWebViewProvider(zJ zJVar) {
        f10675bi = zJVar;
    }

    private static void zJ(Context context) {
    }

    public void AC() {
        if (this.jOT == null) {
            return;
        }
        try {
            this.jOT.destroy();
        } catch (Throwable unused) {
        }
    }

    public void BOt() {
        try {
            this.jOT.clearHistory();
        } catch (Throwable unused) {
        }
    }

    public boolean ISU() {
        if (this.jOT == null) {
            return false;
        }
        try {
            return this.jOT.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void KN() {
        try {
            this.jOT.goBack();
        } catch (Throwable unused) {
        }
    }

    public void LbE() {
        try {
            this.jOT.reload();
        } catch (Throwable unused) {
        }
    }

    public void QM() {
        if (this.jOT != null) {
            this.jOT.onResume();
        }
    }

    public boolean QlQ() {
        if (this.jOT == null) {
            return false;
        }
        try {
            return this.jOT.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.jOT.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    public void b_(String str) {
        try {
            this.jOT.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.jOT == null) {
            return;
        }
        try {
            this.jOT.computeScroll();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void f_() {
        try {
            this.jOT = Ry(this.f10677kp, 0);
            tU();
            tU(Ry(this.pIU));
        } catch (Throwable th2) {
            AC.Ry("SSWebView.TAG", "initWebview: " + th2.getMessage());
        }
    }

    public void fzd() {
        try {
            this.jOT.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public View getArbitrageLoadingView() {
        return this.AC;
    }

    public int getContentHeight() {
        if (this.jOT == null) {
            return 0;
        }
        try {
            return this.jOT.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.iy;
    }

    public long getLandingPageClickEnd() {
        return this.gM;
    }

    public com.bytedance.sdk.component.QM.tU.Ry getMaterialMeta() {
        return this.Ry;
    }

    public String getOriginalUrl() {
        String url;
        if (this.jOT == null) {
            return null;
        }
        try {
            String originalUrl = this.jOT.getOriginalUrl();
            if (originalUrl != null && originalUrl.startsWith("data:text/html") && (url = this.jOT.getUrl()) != null) {
                if (url.startsWith(com.vungle.ads.internal.model.a.FILE_SCHEME)) {
                    return url;
                }
                return originalUrl;
            }
            return originalUrl;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.jOT == null) {
            return 0;
        }
        try {
            return this.jOT.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    public String getUrl() {
        if (this.jOT == null) {
            return null;
        }
        try {
            return this.jOT.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.jOT == null) {
            return "";
        }
        try {
            return this.jOT.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.jOT;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void jC() {
        try {
            this.jOT.goForward();
        } catch (Throwable unused) {
        }
    }

    public void jOT() {
        if (this.jOT == null) {
            return;
        }
        try {
            this.jOT.onPause();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.qv.set(true);
        if (this.Gn.get() && !this.utO.get()) {
            FtF();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.qv.set(false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent Ry2;
        try {
            Ry(motionEvent);
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.BOt && (Ry2 = Ry(this)) != null) {
                Ry2.requestDisallowInterceptTouchEvent(true);
            }
            return onInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.jOT.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z10) {
        try {
            this.jOT.getSettings().setAllowFileAccess(z10);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setAlpha(float f10) {
        try {
            super.setAlpha(f10);
            this.jOT.setAlpha(f10);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        try {
            this.jOT.setBackgroundColor(i10);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z10) {
        try {
            this.jOT.getSettings().setBuiltInZoomControls(z10);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i10) {
        try {
            this.jOT.getSettings().setCacheMode(i10);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i10) {
        this.vv = i10;
    }

    public void setDatabaseEnabled(boolean z10) {
        try {
            this.jOT.getSettings().setDatabaseEnabled(z10);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f10) {
        this.FtF = f10;
    }

    public void setDefaultFontSize(int i10) {
        try {
            this.jOT.getSettings().setDefaultFontSize(i10);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.jOT.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z10) {
        try {
            this.jOT.getSettings().setDisplayZoomControls(z10);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z10) {
        try {
            this.jOT.getSettings().setDomStorageEnabled(z10);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.jOT.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z10) {
        this.BOt = z10;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z10) {
        try {
            this.jOT.getSettings().setJavaScriptCanOpenWindowsAutomatically(z10);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z10) {
        try {
            this.jOT.getSettings().setJavaScriptEnabled(z10);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z10) {
        this.LbE = z10;
    }

    public void setLandingPageClickBegin(long j10) {
        this.iy = j10;
    }

    public void setLandingPageClickEnd(long j10) {
        this.gM = j10;
    }

    @Override // android.view.View
    public void setLayerType(int i10, Paint paint) {
        try {
            this.jOT.setLayerType(i10, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.jOT.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z10) {
        try {
            this.jOT.getSettings().setLoadWithOverviewMode(z10);
        } catch (Throwable unused) {
        }
    }

    public void setMaterialMeta(com.bytedance.sdk.component.QM.tU.Ry ry) {
        this.Ry = ry;
    }

    public void setMixedContentMode(int i10) {
        try {
            this.jOT.getSettings().setMixedContentMode(i10);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z10) {
        try {
            this.jOT.setNetworkAvailable(z10);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(tU tUVar) {
        this.f10678ri = tUVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        try {
            this.jOT.setOverScrollMode(i10);
            super.setOverScrollMode(i10);
        } catch (Throwable unused) {
        }
    }

    public void setRecycler(boolean z10) {
        if (this.jOT != null && (this.jOT instanceof com.bytedance.sdk.component.QM.zJ)) {
            ((com.bytedance.sdk.component.QM.zJ) this.jOT).setRecycler(z10);
        }
    }

    public void setShakeValue(float f10) {
        this.pjf = f10;
    }

    public void setSupportZoom(boolean z10) {
        try {
            this.jOT.getSettings().setSupportZoom(z10);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.tU = str;
        com.bytedance.sdk.component.QM.Ry ry = this.fzd;
        if (ry != null) {
            ry.Ry(str);
        }
    }

    public void setTouchStateListener(InterfaceC0194LbE interfaceC0194LbE) {
        this.VgX = interfaceC0194LbE;
    }

    public void setUseWideViewPort(boolean z10) {
        try {
            this.jOT.getSettings().setUseWideViewPort(z10);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.jOT.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        try {
            super.setVisibility(i10);
            this.jOT.setVisibility(i10);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.jOT.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof InterfaceC0194LbE) {
                setTouchStateListener((InterfaceC0194LbE) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == null) {
                webViewClient = new Ry();
            }
            this.jOT.setWebViewClient(new QlQ(this.yN, webViewClient, this.f10676kj));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f10) {
        this.ACI = f10;
    }

    public void tU() {
        if (this.jOT != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.jOT.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.jOT, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void yN() {
        try {
            this.jOT.clearView();
        } catch (Throwable unused) {
        }
    }

    public LbE(Context context, boolean z10) {
        super(Ry(context));
        this.QlQ = 0.0f;
        this.KN = 0.0f;
        this.ISU = 0L;
        this.jC = 0L;
        this.QM = 0L;
        this.BOt = false;
        this.pjf = 20.0f;
        this.ACI = 50.0f;
        this.qv = new AtomicBoolean();
        this.Gn = new AtomicBoolean();
        this.utO = new AtomicBoolean();
        this.pIU = context;
        if (z10) {
            return;
        }
        try {
            this.jOT = Ry((AttributeSet) null, 0);
            tU();
        } catch (Throwable unused) {
        }
        tU(Ry(context));
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.jOT.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    public void Ry(boolean z10, int i10, int i11, List<Integer> list, int i12, List<String> list2) {
        if (z10 && this.jOT != null && (this.jOT instanceof com.bytedance.sdk.component.QM.zJ)) {
            this.fzd = new com.bytedance.sdk.component.QM.Ry(this.pIU, i10, i11, list, i12);
            this.f10676kj = list2;
            if (!TextUtils.isEmpty(this.tU)) {
                this.fzd.Ry(this.tU);
            }
            ((com.bytedance.sdk.component.QM.zJ) this.jOT).setArbitrageTouchListener(this.fzd);
            this.yN = this.fzd.Ry();
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.tU;
    }

    public void zJ() {
        try {
            this.jOT.stopLoading();
        } catch (Throwable unused) {
        }
    }

    private static boolean zJ(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    private void tU(Context context) {
        zJ(context);
        pjf();
        kj();
    }

    private static boolean tU(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public void Ry(boolean z10, View view) {
        if (z10) {
            this.AC = view;
            if (view == null || view.getParent() != null) {
                return;
            }
            addView(this.AC, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private WebView Ry(AttributeSet attributeSet, int i10) {
        zJ zJVar = f10675bi;
        if (zJVar != null) {
            return zJVar.createWebView(getContext(), attributeSet, i10);
        }
        if (attributeSet == null) {
            return new WebView(Ry(this.pIU));
        }
        return new WebView(Ry(this.pIU), attributeSet);
    }

    public void Ry(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.jOT.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    public void Ry(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.jOT.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    public void Ry(boolean z10) {
        try {
            this.jOT.clearCache(z10);
        } catch (Throwable unused) {
        }
    }

    protected ViewParent Ry(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (tU(view2) || zJ(view2)) ? parent : Ry(view2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
    }

    public void Ry(Object obj, String str) {
        try {
            this.jOT.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    private void Ry(MotionEvent motionEvent) {
        if (!this.LbE || this.Ry == null) {
            return;
        }
        if ((this.tU != null || this.zJ != null) && motionEvent != null) {
            try {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        this.zJ.put("start_x", String.valueOf(this.QlQ));
                        this.zJ.put("start_y", String.valueOf(this.KN));
                        this.zJ.put("offset_x", String.valueOf(motionEvent.getRawX() - this.QlQ));
                        this.zJ.put("offset_y", String.valueOf(motionEvent.getRawY() - this.KN));
                        this.zJ.put("url", String.valueOf(getUrl()));
                        this.zJ.put("tag", "");
                        this.jC = System.currentTimeMillis();
                        if (this.jOT != null) {
                            this.gM = this.jC;
                        }
                        this.zJ.put("down_time", this.ISU);
                        this.zJ.put("up_time", this.jC);
                        if (com.bytedance.sdk.component.QM.Ry.Ry.Ry().tU() != null) {
                            long j10 = this.QM;
                            long j11 = this.ISU;
                            if (j10 != j11) {
                                this.QM = j11;
                                com.bytedance.sdk.component.QM.Ry.Ry.Ry().tU().Ry(this.Ry, this.tU, "in_web_click", this.zJ, this.jC - this.ISU);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.QlQ = motionEvent.getRawX();
                this.KN = motionEvent.getRawY();
                this.ISU = System.currentTimeMillis();
                this.zJ = new JSONObject();
                if (this.jOT == null) {
                    return;
                }
                this.iy = this.ISU;
            } catch (Throwable unused) {
            }
        }
    }
}
