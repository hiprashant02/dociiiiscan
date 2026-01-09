package com.bytedance.sdk.component.adexpress.dynamic.LbE;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.b9;
import com.vungle.ads.internal.presenter.i;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class QlQ {
    public static final Map<String, Integer> Ry;
    private String KN;
    private KN LbE;
    private KN QlQ;
    private String tU;
    private String zJ;

    static {
        HashMap hashMap = new HashMap();
        Ry = hashMap;
        hashMap.put("root", 8);
        hashMap.put("footer", 6);
        hashMap.put("empty", 6);
        hashMap.put(b9.h.D0, 0);
        hashMap.put("subtitle", 0);
        hashMap.put(BoxEvent.FIELD_SOURCE, 0);
        hashMap.put("score-count", 0);
        hashMap.put("text_star", 0);
        hashMap.put(b9.h.K0, 0);
        hashMap.put("tag-group", 17);
        hashMap.put("app-version", 0);
        hashMap.put("development-name", 0);
        hashMap.put("privacy-detail", 23);
        hashMap.put("image", 1);
        hashMap.put("image-wide", 1);
        hashMap.put("image-square", 1);
        hashMap.put("image-long", 1);
        hashMap.put("image-splash", 1);
        hashMap.put("image-cover", 1);
        hashMap.put("app-icon", 1);
        hashMap.put("icon-download", 1);
        hashMap.put("logoad", 4);
        hashMap.put("logounion", 5);
        hashMap.put("logo-union", 9);
        hashMap.put("dislike", 3);
        hashMap.put(i.CLOSE, 3);
        hashMap.put("close-fill", 3);
        hashMap.put("webview-close", 22);
        hashMap.put("feedback-dislike", 12);
        hashMap.put("button", 2);
        hashMap.put("downloadWithIcon", 2);
        hashMap.put("downloadButton", 2);
        hashMap.put("fillButton", 2);
        hashMap.put("laceButton", 2);
        hashMap.put("cardButton", 2);
        hashMap.put("colourMixtureButton", 2);
        hashMap.put("arrowButton", 1);
        hashMap.put("download-progress-button", 2);
        hashMap.put("vessel", 6);
        hashMap.put("image-group", 6);
        hashMap.put("custom-component-vessel", 6);
        hashMap.put("carousel", 24);
        hashMap.put("carousel-vessel", 26);
        hashMap.put("leisure-interact", 25);
        hashMap.put("video-hd", 7);
        hashMap.put("video", 7);
        hashMap.put("video-vd", 7);
        hashMap.put("video-sq", 7);
        hashMap.put("muted", 10);
        hashMap.put("star", 11);
        hashMap.put("skip-countdowns", 19);
        hashMap.put("skip-with-countdowns-skip-btn", 21);
        hashMap.put("skip-with-countdowns-video-countdown", 13);
        hashMap.put("skip-with-countdowns-skip-countdown", 20);
        hashMap.put("skip-with-time", 14);
        hashMap.put("skip-with-time-countdown", 13);
        hashMap.put("skip-with-time-skip-btn", 15);
        hashMap.put("skip", 27);
        hashMap.put("timedown", 13);
        hashMap.put(b9.h.H0, 16);
        hashMap.put("scoreCountWithIcon", 6);
        hashMap.put("split-line", 18);
        hashMap.put("creative-playable-bait", 0);
        hashMap.put("score-count-type-2", 0);
        hashMap.put("lottie", 28);
    }

    public KN ISU() {
        return this.QlQ;
    }

    public int KN() {
        return this.LbE.LM();
    }

    public String LbE() {
        return this.KN;
    }

    public KN QlQ() {
        return this.LbE;
    }

    public int Ry() {
        if (TextUtils.isEmpty(this.tU)) {
            return 0;
        }
        if (this.tU.equals("logo")) {
            String str = this.tU + this.zJ;
            this.tU = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.tU.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = Ry;
        if (map.get(this.tU) != null) {
            return map.get(this.tU).intValue();
        }
        return -1;
    }

    public String tU() {
        return this.tU;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.tU + "', data='" + this.zJ + "', value=" + this.LbE + ", themeValue=" + this.QlQ + ", dataExtraInfo='" + this.KN + "'}";
    }

    public String zJ() {
        return this.zJ;
    }

    public void tU(String str) {
        this.zJ = str;
    }

    public void zJ(String str) {
        this.KN = str;
    }

    public void tU(KN kn2) {
        this.QlQ = kn2;
    }

    public void Ry(String str) {
        this.tU = str;
    }

    public void Ry(KN kn2) {
        this.LbE = kn2;
    }
}
