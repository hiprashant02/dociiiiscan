package com.bytedance.sdk.component.adexpress.QlQ;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.Ry.Gn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class QlQ {
    private static int KN = 10;
    private static volatile QlQ QM = null;
    private static final byte[] QlQ = new byte[0];
    private static int jC = 10;
    private final AtomicBoolean ISU = new AtomicBoolean(false);
    private List<com.bytedance.sdk.component.QM.LbE> Ry = new ArrayList();
    private List<com.bytedance.sdk.component.QM.LbE> tU = new ArrayList();
    private Map<Integer, zJ> zJ = new HashMap();
    private Map<Integer, LbE> LbE = new HashMap();

    private QlQ() {
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        if (zJ != null) {
            KN = zJ.BOt();
            jC = zJ.jOT();
        }
    }

    private void ISU(com.bytedance.sdk.component.QM.LbE lbE) {
        try {
            lbE.removeAllViews();
            lbE.zJ();
            lbE.setWebChromeClient(null);
            lbE.setWebViewClient(null);
            lbE.setDownloadListener(null);
            lbE.setJavaScriptEnabled(true);
            lbE.setCacheMode(-1);
            lbE.setSupportZoom(false);
            lbE.setUseWideViewPort(true);
            lbE.setJavaScriptCanOpenWindowsAutomatically(true);
            lbE.setDomStorageEnabled(true);
            lbE.setBuiltInZoomControls(false);
            lbE.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            lbE.setLoadWithOverviewMode(false);
            lbE.setDefaultTextEncodingName("UTF-8");
            lbE.setDefaultFontSize(16);
        } catch (Throwable unused) {
        }
    }

    public static QlQ Ry() {
        if (QM == null) {
            synchronized (QlQ.class) {
                if (QM == null) {
                    QM = new QlQ();
                }
            }
        }
        return QM;
    }

    public void KN(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        zJ zJVar = this.zJ.get(Integer.valueOf(lbE.hashCode()));
        if (zJVar != null) {
            zJVar.Ry(null);
        }
        lbE.b_("SDK_INJECT_GLOBAL");
    }

    public void LbE(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        if (this.Ry.size() >= KN) {
            try {
                Context context = lbE.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                lbE.AC();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        } else if (this.Ry.contains(lbE)) {
        } else {
            try {
                Context context2 = lbE.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    lbE.setRecycler(true);
                    this.Ry.add(lbE);
                    zJ();
                }
            } catch (Throwable th3) {
                zJ();
                th3.getMessage();
            }
        }
    }

    public boolean QlQ(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return false;
        }
        try {
            Context context = lbE.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            lbE.AC();
            return true;
        } catch (Throwable th2) {
            th2.getMessage();
            return true;
        }
    }

    public void tU(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        ISU(lbE);
        lbE.b_("SDK_INJECT_GLOBAL");
        KN(lbE);
        Ry(lbE);
    }

    public void zJ(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        ISU(lbE);
        lbE.b_("SDK_INJECT_GLOBAL");
        KN(lbE);
        LbE(lbE);
    }

    public com.bytedance.sdk.component.QM.LbE tU(Context context, String str) {
        if (zJ() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.LbE.QlQ.Ry(str) && zJ() <= 1) {
            zJ();
            return null;
        }
        com.bytedance.sdk.component.QM.LbE remove = this.Ry.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            Context context2 = remove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                remove.setRecycler(false);
                zJ();
            }
            return remove;
        } catch (Throwable unused) {
            zJ();
            return null;
        }
    }

    public int zJ() {
        return this.Ry.size();
    }

    public com.bytedance.sdk.component.QM.LbE Ry(Context context, String str) {
        if (LbE() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.LbE.QlQ.Ry(str) && LbE() <= 1) {
            LbE();
            return null;
        }
        com.bytedance.sdk.component.QM.LbE remove = this.tU.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            Context context2 = remove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                remove.setRecycler(false);
                LbE();
            }
            return remove;
        } catch (Throwable unused) {
            LbE();
            return null;
        }
    }

    public int LbE() {
        return this.tU.size();
    }

    public void tU() {
        for (com.bytedance.sdk.component.QM.LbE lbE : this.Ry) {
            if (lbE != null) {
                try {
                    Context context = lbE.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    lbE.AC();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.Ry.clear();
        for (com.bytedance.sdk.component.QM.LbE lbE2 : this.tU) {
            if (lbE2 != null) {
                try {
                    Context context2 = lbE2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    lbE2.AC();
                } catch (Throwable th3) {
                    th3.getMessage();
                }
            }
        }
        this.tU.clear();
    }

    public void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        if (this.tU.size() >= jC) {
            try {
                Context context = lbE.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                lbE.AC();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        } else if (this.tU.contains(lbE)) {
        } else {
            try {
                Context context2 = lbE.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    lbE.setRecycler(true);
                    this.tU.add(lbE);
                    LbE();
                }
            } catch (Throwable th3) {
                LbE();
                th3.getMessage();
            }
        }
    }

    public void tU(int i10) {
        synchronized (QlQ) {
            jC = i10;
        }
    }

    public void Ry(com.bytedance.sdk.component.QM.LbE lbE, tU tUVar) {
        if (lbE == null || tUVar == null) {
            return;
        }
        zJ zJVar = this.zJ.get(Integer.valueOf(lbE.hashCode()));
        if (zJVar != null) {
            zJVar.Ry(tUVar);
        } else {
            zJVar = new zJ(tUVar);
            this.zJ.put(Integer.valueOf(lbE.hashCode()), zJVar);
        }
        lbE.Ry(zJVar, "SDK_INJECT_GLOBAL");
    }

    public void Ry(WebView webView, Gn gn2, String str) {
        if (webView == null || gn2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        LbE lbE = this.LbE.get(Integer.valueOf(webView.hashCode()));
        if (lbE != null) {
            lbE.Ry(gn2);
        } else {
            lbE = new LbE(gn2);
            this.LbE.put(Integer.valueOf(webView.hashCode()), lbE);
        }
        webView.addJavascriptInterface(lbE, str);
    }

    public void Ry(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        LbE lbE = this.LbE.get(Integer.valueOf(webView.hashCode()));
        if (lbE != null) {
            lbE.Ry(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void Ry(int i10) {
        synchronized (QlQ) {
            KN = i10;
        }
    }
}
