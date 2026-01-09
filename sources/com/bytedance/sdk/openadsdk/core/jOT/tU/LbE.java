package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import com.vungle.ads.internal.presenter.i;
/* loaded from: classes.dex */
public class LbE extends com.bytedance.adsdk.ugeno.QM.zJ.Ry {
    public LbE(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.QM.zJ.Ry
    public String ISU(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -282781070:
                if (str.equals("unmuted")) {
                    c10 = 0;
                    break;
                }
                break;
            case -191501435:
                if (str.equals("feedback")) {
                    c10 = 1;
                    break;
                }
                break;
            case -84569050:
                if (str.equals("right_arrow")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3327403:
                if (str.equals("logo")) {
                    c10 = 3;
                    break;
                }
                break;
            case 94756344:
                if (str.equals(i.CLOSE)) {
                    c10 = 4;
                    break;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "tt_reward_full_unmute";
            case 1:
                return "tt_reward_full_feedback";
            case 2:
                return "tt_skip_btn";
            case 3:
                return "tt_ad_logo";
            case 4:
                return "tt_close_btn";
            case 5:
                return "tt_reward_full_mute";
            default:
                return null;
        }
    }
}
