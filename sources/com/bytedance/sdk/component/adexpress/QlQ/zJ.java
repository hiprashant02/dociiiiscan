package com.bytedance.sdk.component.adexpress.QlQ;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class zJ {
    private WeakReference<tU> Ry;

    public zJ(tU tUVar) {
        this.Ry = new WeakReference<>(tUVar);
    }

    public void Ry(tU tUVar) {
        this.Ry = new WeakReference<>(tUVar);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get();
        }
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            return this.Ry.get().adInfo();
        }
        return "";
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            return this.Ry.get().appInfo();
        }
        return "";
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().changeVideoState(str);
        }
    }

    @JavascriptInterface
    public void chooseAdResult(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().chooseAdResult(str);
        }
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().clickEvent(str);
        }
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().dynamicTrack(str);
        }
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            return this.Ry.get().getCurrentVideoState();
        }
        return "";
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            return this.Ry.get().getData(str);
        }
        return "";
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            return this.Ry.get().getTemplateInfo();
        }
        return "";
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().initRenderFinish();
        }
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().muteVideo(str);
        }
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().renderDidFinish(str);
        }
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().Ry(str);
        }
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<tU> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            this.Ry.get().skipVideo();
        }
    }
}
