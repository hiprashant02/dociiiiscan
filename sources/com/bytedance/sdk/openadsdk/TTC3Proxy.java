package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.reward.AC;
import com.bytedance.sdk.openadsdk.component.reward.BOt;
import com.bytedance.sdk.openadsdk.component.reward.ISU;
import com.bytedance.sdk.openadsdk.component.reward.QlQ;
import com.bytedance.sdk.openadsdk.component.zJ.tU;
/* loaded from: classes.dex */
public class TTC3Proxy {
    public static void a(Context context) {
        try {
            AC.Ry(context).Ry();
        } catch (Throwable unused) {
        }
        try {
            QlQ.Ry(context).Ry();
        } catch (Throwable unused2) {
        }
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        QlQ.Ry(context).Ry(adSlot, new tU(pAGInterstitialAdLoadListener));
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        AC.Ry(context).Ry(adSlot, new ISU(pAGRewardedAdLoadListener));
    }

    public static void verityPlayable(String str, int i10, String str2, String str3, String str4) {
        BOt.Ry(str, i10, str2, str3, str4);
    }
}
