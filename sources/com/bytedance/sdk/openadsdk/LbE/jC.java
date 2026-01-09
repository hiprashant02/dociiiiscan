package com.bytedance.sdk.openadsdk.LbE;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class jC {
    private long BOt;
    private int ISU;
    private int KN;
    private final boolean QlQ;
    private final vv Ry;
    private final WebView jC;
    private String QM = "landingpage";
    private final Map<Integer, Long> tU = new HashMap();
    private final List<Integer> zJ = new ArrayList();
    private final Map<Integer, String> LbE = new HashMap();

    public jC(vv vvVar, WebView webView, boolean z10) {
        this.Ry = vvVar;
        this.jC = webView;
        this.QlQ = z10;
    }

    public void Ry(String str, int i10) {
        if (this.QlQ) {
            i10++;
        }
        if (Ry(true)) {
            zJ.Ry(this.Ry, this.QM, this.KN, str, i10);
            this.LbE.put(Integer.valueOf(this.KN), str);
            this.BOt = SystemClock.elapsedRealtime();
        }
    }

    public void tU(String str) {
        String str2 = this.LbE.get(Integer.valueOf(this.KN));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i10 = this.KN;
        if (i10 > 0) {
            zJ.Ry(this.Ry, this.QM, i10, str3, str, 1);
        }
    }

    public void zJ(String str) {
        this.QM = str;
    }

    private void tU(boolean z10) {
        try {
            WebBackForwardList copyBackForwardList = this.jC.copyBackForwardList();
            if (copyBackForwardList != null) {
                if (z10) {
                    int currentIndex = copyBackForwardList.getCurrentIndex() + 1;
                    this.KN = currentIndex;
                    if (this.QlQ) {
                        this.KN = currentIndex + 1;
                        return;
                    }
                    return;
                }
                int currentIndex2 = copyBackForwardList.getCurrentIndex() + 1;
                this.ISU = currentIndex2;
                if (this.QlQ) {
                    this.ISU = currentIndex2 + 1;
                }
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("ArbitrageLandingLog", th2.toString());
        }
    }

    public void Ry(String str) {
        if (Ry(false)) {
            zJ.Ry(this.Ry, this.QM, this.KN, str, (float) (SystemClock.elapsedRealtime() - this.BOt));
        }
    }

    public void Ry(WebView webView, String str) {
        vv vvVar = this.Ry;
        if (vvVar == null || !com.bytedance.sdk.component.QM.tU.Ry(vvVar.AC().zJ(), str)) {
            return;
        }
        String str2 = this.LbE.get(Integer.valueOf(this.KN));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        zJ.Ry(this.Ry, this.QM, this.KN, str2, str, 2);
    }

    private boolean Ry(boolean z10) {
        int i10 = z10 ? this.KN : this.ISU;
        tU(z10);
        int i11 = z10 ? this.KN : this.ISU;
        return i11 > 0 && i11 != i10;
    }
}
