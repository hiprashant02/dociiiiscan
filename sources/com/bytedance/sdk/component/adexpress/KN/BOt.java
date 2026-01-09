package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class BOt extends com.bytedance.adsdk.tU.KN {
    private Map<String, Bitmap> Ry;
    private String tU;

    /* loaded from: classes.dex */
    private static class Ry implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private final Map<String, Bitmap> LbE;
        private final WeakReference<BOt> Ry;
        private final com.bytedance.adsdk.tU.BOt tU;
        private final String zJ;

        public Ry(BOt bOt, com.bytedance.adsdk.tU.BOt bOt2, String str, Map<String, Bitmap> map) {
            this.Ry = new WeakReference<>(bOt);
            this.tU = bOt2;
            this.zJ = str;
            this.LbE = map;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(jot.tU(), this.tU.Ry(), this.tU.tU(), false);
            this.LbE.put(this.zJ, createScaledBitmap);
            BOt bOt = this.Ry.get();
            if (bOt != null) {
                bOt.Ry(this.tU.jC(), createScaledBitmap);
            }
        }
    }

    public BOt(Context context) {
        super(context);
        this.Ry = new HashMap();
    }

    public void jC() {
        if (TextUtils.isEmpty(this.tU)) {
            return;
        }
        setProgress(0.0f);
        Ry(true);
        setAnimationFromUrl(this.tU);
        setImageAssetDelegate(new com.bytedance.adsdk.tU.LbE() { // from class: com.bytedance.sdk.component.adexpress.KN.BOt.1
            @Override // com.bytedance.adsdk.tU.LbE
            public Bitmap Ry(final com.bytedance.adsdk.tU.BOt bOt) {
                final String jC = bOt.jC();
                String BOt = bOt.BOt();
                String QM = bOt.QM();
                if (TextUtils.equals(jC, "image_0") && TextUtils.equals(QM, "Lark20201123-180048_2.png")) {
                    QM = "hand.png";
                }
                Bitmap bitmap = (Bitmap) BOt.this.Ry.get(jC);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(BOt) || !TextUtils.isEmpty(QM)) {
                    if (!TextUtils.isEmpty(QM) && TextUtils.isEmpty(BOt)) {
                        BOt = QM;
                    } else if (!TextUtils.isEmpty(QM) && !TextUtils.isEmpty(BOt)) {
                        BOt = BOt + QM;
                    } else {
                        BOt = "";
                    }
                }
                if (TextUtils.isEmpty(BOt)) {
                    return null;
                }
                com.bytedance.sdk.component.QlQ.BOt Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().QlQ().Ry(BOt).Ry(new com.bytedance.sdk.component.QlQ.jC() { // from class: com.bytedance.sdk.component.adexpress.KN.BOt.1.1
                    @Override // com.bytedance.sdk.component.QlQ.jC
                    public Bitmap Ry(Bitmap bitmap2) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, bOt.Ry(), bOt.tU(), false);
                        BOt.this.Ry.put(jC, createScaledBitmap);
                        return createScaledBitmap;
                    }
                });
                BOt bOt2 = BOt.this;
                Ry2.Ry(new Ry(bOt2, bOt, jC, bOt2.Ry));
                return (Bitmap) BOt.this.Ry.get(jC);
            }
        });
        Ry();
    }

    public void setImageLottieTosPath(String str) {
        this.tU = str;
    }

    public void setAnimationsLoop(boolean z10) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setLottieAdDescMaxLength(int i10) {
    }

    public void setLottieAdTitleMaxLength(int i10) {
    }

    public void setLottieAppNameMaxLength(int i10) {
    }
}
