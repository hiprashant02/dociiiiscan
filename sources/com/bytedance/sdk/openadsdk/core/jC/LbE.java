package com.bytedance.sdk.openadsdk.core.jC;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class LbE {
    private static int tU;
    private static volatile LbE zJ;
    private final List<QlQ> Ry = new ArrayList();

    public static LbE Ry() {
        if (zJ == null) {
            synchronized (LbE.class) {
                if (zJ == null) {
                    zJ = new LbE();
                }
            }
        }
        return zJ;
    }

    public QlQ tU() {
        QlQ remove;
        if (zJ() > 0 && (remove = this.Ry.remove(0)) != null) {
            return remove;
        }
        return null;
    }

    public int zJ() {
        return this.Ry.size();
    }

    public void zJ(QlQ qlQ) {
        if (qlQ == null || qlQ.getWebView() == null) {
            return;
        }
        if (qlQ.getParent() != null) {
            ((ViewGroup) qlQ.getParent()).removeView(qlQ);
        }
        try {
            qlQ.removeAllViews();
            qlQ.zJ();
            qlQ.setWebChromeClient(null);
            qlQ.setWebViewClient(null);
            qlQ.setDownloadListener(null);
            qlQ.setDefaultTextEncodingName("UTF-8");
            qlQ.setAllowFileAccess(false);
            qlQ.setJavaScriptEnabled(true);
            qlQ.setCacheMode(-1);
            qlQ.setDatabaseEnabled(true);
            qlQ.setSupportZoom(false);
            qlQ.getWebView().setLayerType(0, null);
            qlQ.setBackgroundColor(0);
            qlQ.getWebView().setHorizontalScrollBarEnabled(false);
            qlQ.getWebView().setHorizontalScrollbarOverlay(false);
            qlQ.getWebView().setVerticalScrollBarEnabled(false);
            qlQ.getWebView().setVerticalScrollbarOverlay(false);
            com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(qlQ);
            qlQ.BOt();
            qlQ.setMixedContentMode(0);
        } catch (Exception unused) {
        }
    }

    public void tU(QlQ qlQ) {
        if (qlQ != null) {
            if (this.Ry.size() >= tU) {
                qlQ.AC();
            } else if (this.Ry.contains(qlQ)) {
            } else {
                zJ(qlQ);
                this.Ry.add(qlQ);
            }
        }
    }

    public void Ry(QlQ qlQ) {
        if (qlQ != null) {
            tU(qlQ);
        }
    }
}
