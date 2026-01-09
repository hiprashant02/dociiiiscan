package com.bytedance.sdk.component.QM;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.component.utils.AC;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class zJ extends WebView {
    private Ry KN;
    private boolean LbE;
    private boolean QlQ;
    public long Ry;
    private final HashSet<String> tU;
    private boolean zJ;

    public zJ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tU = new HashSet<>();
        this.Ry = System.currentTimeMillis();
        Ry();
    }

    private void Ry() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new LbE.Ry());
    }

    private void tU() {
        if (this.zJ) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it2 = this.tU.iterator();
        while (it2.hasNext()) {
            super.removeJavascriptInterface(it2.next());
        }
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (!this.zJ && !this.QlQ) {
            super.addJavascriptInterface(obj, str);
            this.tU.add(str);
            return;
        }
        AC.Ry("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z10) {
        if (!this.zJ && !this.QlQ) {
            super.clearCache(z10);
        } else {
            AC.Ry("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.zJ) {
            return;
        }
        this.zJ = true;
        tU();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.zJ && !this.QlQ) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            AC.Ry("TTAD.PangleWebView", "evaluateJavascript: has destroyed or recycler, ".concat(String.valueOf(str)));
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (!this.zJ && !this.QlQ) {
            super.goBack();
        } else {
            AC.Ry("TTAD.PangleWebView", "goBack: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i10) {
        if (!this.zJ && !this.QlQ) {
            super.goBackOrForward(i10);
        } else {
            AC.Ry("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (!this.zJ && !this.QlQ) {
            super.goForward();
        } else {
            AC.Ry("TTAD.PangleWebView", "goForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.zJ && !this.QlQ) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            AC.Ry("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!this.zJ && !this.QlQ) {
            try {
                super.loadUrl(str);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e10) {
                AC.Ry("TTAD.PangleWebView", "loadUrl: ", e10);
                return;
            }
        }
        AC.Ry("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.LbE) {
            destroy();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.zJ && !this.QlQ) {
            super.onDraw(canvas);
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (!this.zJ && !this.QlQ) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (!this.zJ && !this.QlQ) {
            try {
                super.onPause();
                return;
            } catch (Exception e10) {
                AC.Ry("TTAD.PangleWebView", "onPause: ", e10);
                return;
            }
        }
        AC.Ry("TTAD.PangleWebView", "onPause: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (!this.zJ && !this.QlQ) {
            try {
                super.onResume();
                return;
            } catch (Exception e10) {
                AC.Ry("TTAD.PangleWebView", "onResume: ", e10);
                return;
            }
        }
        AC.Ry("TTAD.PangleWebView", "onResume: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (!this.zJ && !this.QlQ) {
            super.pauseTimers();
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (!this.zJ && !this.QlQ) {
            super.reload();
        } else {
            AC.Ry("TTAD.PangleWebView", "reload: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (!this.zJ && !this.QlQ) {
            super.removeJavascriptInterface(str);
            this.tU.remove(str);
        }
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (!this.zJ && !this.QlQ) {
            super.resumeTimers();
        }
    }

    public void setArbitrageTouchListener(Ry ry) {
        this.KN = ry;
    }

    public void setDestroyOnDetached(boolean z10) {
        this.LbE = z10;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        Ry ry = this.KN;
        if (ry == null) {
            super.setOnTouchListener(onTouchListener);
            return;
        }
        ry.Ry(onTouchListener);
        super.setOnTouchListener(this.KN);
    }

    public void setRecycler(boolean z10) {
        this.QlQ = z10;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (!this.zJ && !this.QlQ) {
            try {
                super.stopLoading();
                return;
            } catch (Exception e10) {
                AC.Ry("TTAD.PangleWebView", "stopLoading: ", e10);
                return;
            }
        }
        AC.Ry("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
    }

    public zJ(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.tU = new HashSet<>();
        this.Ry = System.currentTimeMillis();
        Ry();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!this.zJ && !this.QlQ) {
            try {
                super.loadUrl(str, map);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e10) {
                AC.Ry("TTAD.PangleWebView", "loadUrl: ", e10);
                return;
            }
        }
        AC.Ry("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }
}
