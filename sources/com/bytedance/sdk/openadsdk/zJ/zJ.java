package com.bytedance.sdk.openadsdk.zJ;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.Gn;
import com.bytedance.sdk.openadsdk.zJ.AC;
import com.bytedance.sdk.openadsdk.zJ.LbE;
import java.util.List;
/* loaded from: classes.dex */
public class zJ implements Gn {
    private boolean LbE;
    private Gn.Ry QlQ;
    public AC Ry;
    private final Context tU;
    private LbE zJ;

    public zJ(Context context, String str, List<FilterWord> list, String str2, String str3) {
        if (!(context instanceof Activity)) {
            com.bytedance.sdk.component.utils.AC.tU("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.tU = context;
        Ry(str, list, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        Context context = this.tU;
        if ((context instanceof Activity) && (!((Activity) context).isFinishing()) && !this.Ry.isShowing()) {
            this.Ry.show();
        }
    }

    private void Ry(String str, List<FilterWord> list, String str2, String str3) {
        this.zJ = new LbE(this.tU, str, list, str3);
        AC ac2 = new AC(this.tU, this.zJ.getDislikeManager());
        this.Ry = ac2;
        ac2.Ry(str, str2);
        this.Ry.Ry(str3);
        this.Ry.Ry(new AC.Ry() { // from class: com.bytedance.sdk.openadsdk.zJ.zJ.1
            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void Ry() {
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void tU() {
                zJ.this.Ry();
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void zJ() {
                zJ.this.Ry();
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.AC.Ry
            public void Ry(int i10, FilterWord filterWord, String str4) {
                zJ.this.zJ.onSuggestionSubmit(str4);
                zJ.this.Ry();
            }
        });
        this.zJ.Ry(new LbE.Ry() { // from class: com.bytedance.sdk.openadsdk.zJ.zJ.2
            @Override // com.bytedance.sdk.openadsdk.zJ.LbE.Ry
            public void Ry() {
                zJ.this.Ry(true);
                if (zJ.this.zJ != null && zJ.this.zJ.isShowing()) {
                    zJ.this.zJ.hide();
                }
                zJ.this.LbE();
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.LbE.Ry
            public void tU() {
                com.bytedance.sdk.component.utils.AC.Ry("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (zJ.this.QlQ != null) {
                        zJ.this.QlQ.Ry();
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAdDislikeImpl", "dislike callback cancel error: ", th2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.zJ.LbE.Ry
            public void Ry(int i10, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && zJ.this.QlQ != null) {
                        zJ.this.QlQ.Ry(i10, filterWord.getName());
                    }
                    com.bytedance.sdk.component.utils.AC.Ry("TTAdDislikeImpl", "onDislikeSelected: " + i10 + ", " + filterWord.getName());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAdDislikeImpl", "dislike callback selected error: ", th2);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.Gn
    public void tU() {
        LbE lbE = this.zJ;
        if (lbE != null) {
            lbE.destroy();
        }
    }

    public boolean zJ() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Gn
    public void Ry() {
        Context context = this.tU;
        if (!((context instanceof Activity) && !((Activity) context).isFinishing()) || this.zJ.isShowing()) {
            return;
        }
        this.zJ.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Gn
    public void Ry(Gn.Ry ry) {
        this.QlQ = ry;
    }

    public void Ry(String str) {
        LbE lbE = this.zJ;
        if (lbE != null) {
            lbE.Ry(str);
        }
    }

    public void Ry(boolean z10) {
        this.LbE = z10;
    }
}
