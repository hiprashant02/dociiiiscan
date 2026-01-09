package com.bytedance.sdk.openadsdk.core.AC;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import i4.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class KN {
    final Set<Pair<View, FriendlyObstructionPurpose>> Ry = new HashSet();
    private ISU tU;

    private KN() {
        QlQ.Ry(FtF.Ry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ISU() {
        ISU isu = this.tU;
        if (isu != null) {
            try {
                isu.LbE();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KN() {
        if (this.tU != null) {
            try {
                Ry((View) null, (FriendlyObstructionPurpose) null);
                this.tU.tU();
            } catch (Throwable unused) {
            }
        }
    }

    private Handler QlQ() {
        return com.bytedance.sdk.component.utils.ISU.tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jC() {
        ISU isu = this.tU;
        if (isu != null) {
            try {
                isu.zJ();
            } catch (Throwable unused) {
            }
        }
    }

    public void LbE() {
        if (a.a()) {
            jC();
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.8
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.jC();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(WebView webView) {
        try {
            if (this.tU == null) {
                this.tU = jC.Ry(webView);
            }
        } catch (Throwable th2) {
            AC.tU("createWebViewSession failed : ".concat(String.valueOf(th2)));
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createWebViewSession");
            hashMap.put("message", th2.getMessage());
            QlQ.Ry(hashMap);
        }
    }

    public void zJ() {
        if (a.a()) {
            ISU();
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.7
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.ISU();
                }
            });
        }
    }

    public static KN Ry() {
        return new KN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(View view, Set<BOt> set) {
        try {
            if (this.tU == null) {
                this.tU = jC.Ry(view, set);
            }
        } catch (Throwable th2) {
            AC.tU("createVideoSession failed : ".concat(String.valueOf(th2)));
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createVideoSession");
            hashMap.put("message", th2.getMessage());
            QlQ.Ry(hashMap);
        }
    }

    public void Ry(final WebView webView) {
        if (webView == null || this.tU != null) {
            return;
        }
        if (a.a()) {
            tU(webView);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.1
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(webView);
                }
            });
        }
    }

    public void Ry(final View view, final Set<BOt> set) {
        if (this.tU != null || view == null || set == null) {
            return;
        }
        if (a.a()) {
            tU(view, set);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.4
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(view, set);
                }
            });
        }
    }

    public void tU() {
        if (a.a()) {
            KN();
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.5
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.KN();
                }
            });
        }
    }

    public void Ry(final boolean z10, final float f10) {
        if (a.a()) {
            tU(z10, f10);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.6
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(z10, f10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(boolean z10, float f10) {
        if (this.tU != null) {
            try {
                Ry((View) null, (FriendlyObstructionPurpose) null);
                this.tU.Ry(z10, f10);
            } catch (Throwable unused) {
            }
        }
    }

    public void Ry(final View view, final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (a.a()) {
            tU(view, friendlyObstructionPurpose);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.9
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        ISU isu = this.tU;
        try {
            if (isu == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.Ry.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                isu.Ry(view, friendlyObstructionPurpose);
            }
            if (this.Ry.size() > 0) {
                isu.Ry(this.Ry);
                this.Ry.clear();
            }
        } catch (Throwable unused) {
        }
    }

    public void Ry(final long j10, final boolean z10) {
        if (a.a()) {
            tU(j10, z10);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.10
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(j10, z10);
                }
            });
        }
    }

    public void Ry(final boolean z10) {
        if (a.a()) {
            tU(z10);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.2
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(z10);
                }
            });
        }
    }

    public void tU(long j10, boolean z10) {
        ISU isu = this.tU;
        if (isu != null) {
            try {
                isu.Ry(((float) j10) / 1000.0f, z10);
            } catch (Throwable unused) {
            }
        }
    }

    public void Ry(final int i10) {
        if (a.a()) {
            tU(i10);
        } else {
            QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.KN.3
                @Override // java.lang.Runnable
                public void run() {
                    KN.this.tU(i10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(boolean z10) {
        ISU isu = this.tU;
        if (isu != null) {
            try {
                isu.Ry(z10);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(int i10) {
        ISU isu = this.tU;
        if (isu != null) {
            try {
                isu.tU(i10);
            } catch (Throwable unused) {
            }
        }
    }
}
