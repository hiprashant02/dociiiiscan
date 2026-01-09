package com.bytedance.sdk.component.Ry;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.Ry.jOT;
import java.util.LinkedHashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class BOt {
    fzd BOt;
    boolean ISU;
    boolean KN;
    jC LbE;
    yN QM;
    Context QlQ;
    WebView Ry;
    boolean fzd;
    boolean jC;

    /* renamed from: kj  reason: collision with root package name */
    boolean f10690kj;
    jOT.Ry pjf;
    Ry tU;
    String zJ = "IESJSBridge";
    String jOT = "host";
    final Set<String> AC = new LinkedHashSet();
    final Set<String> yN = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public BOt(WebView webView) {
        this.Ry = webView;
    }

    private void zJ() {
        if ((this.Ry != null || this.fzd || this.tU != null) && ((!TextUtils.isEmpty(this.zJ) || this.Ry == null) && this.LbE != null)) {
            return;
        }
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    }

    public BOt Ry(Ry ry) {
        this.tU = ry;
        return this;
    }

    public BOt tU(boolean z10) {
        this.ISU = z10;
        return this;
    }

    public BOt Ry(String str) {
        this.zJ = str;
        return this;
    }

    public FtF tU() {
        zJ();
        return new FtF(this);
    }

    public BOt Ry(AC ac2) {
        this.LbE = jC.Ry(ac2);
        return this;
    }

    public BOt Ry(boolean z10) {
        this.KN = z10;
        return this;
    }

    public BOt Ry() {
        this.f10690kj = true;
        return this;
    }

    BOt() {
    }
}
