package com.bytedance.sdk.openadsdk.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.settings.AC;
import com.bytedance.sdk.openadsdk.pjf.LbE;
import com.bytedance.sdk.openadsdk.pjf.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.vungle.ads.internal.e;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry {
    public static boolean Ry(PAGLoadListener pAGLoadListener) {
        if (AC.Ry()) {
            return false;
        }
        if (pAGLoadListener != null) {
            pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            return true;
        }
        return true;
    }

    public static void Ry(final jC jCVar, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.Ry.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                if (!fzd.QlQ()) {
                    com.bytedance.sdk.component.utils.AC.Ry("AdLoadBaseManager", "please exec TTAdSdk.init before load ad");
                    PAGLoadListener pAGLoadListener2 = PAGLoadListener.this;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10000, "Please exec TTAdSdk.init before load ad");
                        return;
                    }
                    return;
                }
                zJ.Ry(new LbE() { // from class: com.bytedance.sdk.openadsdk.Ry.Ry.1.1
                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                        ry.tU(e.LOAD_AD);
                        ry.zJ(adSlot.getCodeId());
                        ry.LbE(xD.zJ(adSlot.getDurationSlotType()));
                        ry.Ry(BuildConfig.VERSION_NAME);
                        ry.ISU(xD.Ry(adSlot).toString());
                        return ry;
                    }
                });
                qi.LbE(jCVar);
            }
        };
        if (fzd.QlQ()) {
            runnable.run();
        } else {
            fzd.tU().post(runnable);
        }
    }

    public static void Ry(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> extraInfo;
        if (!fzd.QlQ() || pAGRequest == null || builder == null || (extraInfo = pAGRequest.getExtraInfo()) == null) {
            return;
        }
        if (extraInfo.containsKey("ad_id") && extraInfo.get("ad_id") != null) {
            builder.setAdId(extraInfo.get("ad_id").toString());
        }
        if (extraInfo.containsKey("creative_id") && extraInfo.get("creative_id") != null) {
            builder.setCreativeId(extraInfo.get("creative_id").toString());
        }
        if (extraInfo.containsKey("ext") && extraInfo.get("ext") != null) {
            builder.setExt(extraInfo.get("ext").toString());
        }
        if (!extraInfo.containsKey("media_extra") || extraInfo.get("media_extra") == null) {
            return;
        }
        builder.setMediaExtra(extraInfo.get("media_extra").toString());
    }

    public static boolean Ry(String str, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty(str) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, PAGErrorCode.PAGAdErrorCodeSlotIdNULLMsg);
            return true;
        } else if (pAGRequest != null || pAGLoadListener == null) {
            return false;
        } else {
            pAGLoadListener.onError(2, PAGErrorCode.PAGAdErrorCodeRequestNULLMsg);
            return true;
        }
    }
}
