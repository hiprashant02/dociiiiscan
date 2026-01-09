package com.bytedance.sdk.component.Ry;

import android.webkit.WebView;
import com.bytedance.sdk.component.Ry.LbE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class FtF {
    static kp Ry;
    private volatile boolean KN;
    private final BOt LbE;
    private final List<fzd> QlQ;
    private final Ry tU;
    private final WebView zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FtF(BOt bOt) {
        ArrayList arrayList = new ArrayList();
        this.QlQ = arrayList;
        this.KN = false;
        this.LbE = bOt;
        if (bOt.jC && Ry != null) {
            throw null;
        }
        if (bOt.Ry != null) {
            Ry ry = bOt.tU;
            if (ry == null) {
                this.tU = new Gn();
            } else {
                this.tU = ry;
            }
        } else {
            this.tU = bOt.tU;
        }
        this.tU.Ry(bOt, (eJ) null);
        this.zJ = bOt.Ry;
        arrayList.add(bOt.BOt);
        qv.Ry(bOt.ISU);
    }

    public static BOt Ry(WebView webView) {
        return new BOt(webView);
    }

    private void tU() {
        if (this.KN) {
            QM.Ry(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public FtF Ry(String str, QlQ<?, ?> qlQ) {
        return Ry(str, (String) null, qlQ);
    }

    public FtF Ry(String str, String str2, QlQ<?, ?> qlQ) {
        tU();
        this.tU.ISU.Ry(str, qlQ);
        return this;
    }

    public FtF Ry(String str, LbE.tU tUVar) {
        return Ry(str, (String) null, tUVar);
    }

    public FtF Ry(String str, String str2, LbE.tU tUVar) {
        tU();
        this.tU.ISU.Ry(str, tUVar);
        return this;
    }

    public void Ry() {
        if (this.KN) {
            return;
        }
        this.tU.tU();
        this.KN = true;
        Iterator<fzd> it2 = this.QlQ.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
