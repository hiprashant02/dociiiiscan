package com.bytedance.sdk.openadsdk.KN;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.utils.iy;
import com.ironsource.m5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static volatile tU Ry;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.kj.Ry> tU = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.kj.Ry zJ = null;
    private volatile boolean LbE = false;
    private volatile HandlerThread QlQ = null;
    private volatile Handler KN = null;
    private String ISU = "";
    private int jC = 0;
    private volatile long QM = 0;
    private final Runnable BOt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (Ry.Ry().QlQ()) {
                    Set<String> keySet = tU.this.tU.keySet();
                    if (keySet.size() > tU.this.jC) {
                        tU.this.jC = keySet.size();
                    }
                    HashSet hashSet = new HashSet(5);
                    ArrayList arrayList = new ArrayList(keySet.size());
                    arrayList.addAll(tU.this.tU.values());
                    Collections.sort(arrayList);
                    for (int i10 = 0; i10 < arrayList.size() && i10 < 5; i10++) {
                        hashSet.add(((com.bytedance.sdk.openadsdk.kj.Ry) arrayList.get(i10)).tU());
                    }
                    try {
                        for (String str : keySet) {
                            com.bytedance.sdk.openadsdk.kj.Ry ry = (com.bytedance.sdk.openadsdk.kj.Ry) tU.this.tU.get(str);
                            if (ry != null) {
                                JSONObject Ry2 = ry.Ry(jSONObject2);
                                if (hashSet.contains(str)) {
                                    jSONObject.put(str, Ry2);
                                }
                            }
                        }
                        jSONObject.put("common", jSONObject2);
                    } catch (JSONException e10) {
                        AC.tU(e10.getMessage());
                    }
                } else {
                    try {
                        if (tU.this.zJ != null) {
                            jSONObject.put("common", tU.this.zJ.Ry(jSONObject2));
                        }
                    } catch (JSONException e11) {
                        AC.tU(e11.getMessage());
                    }
                }
                tU.this.ISU = jSONObject.toString();
                tU tUVar = tU.this;
                tUVar.Ry(tUVar.BOt, Ry.Ry().LbE());
            } catch (OutOfMemoryError e12) {
                AC.tU(e12.getMessage());
            }
        }
    };

    private tU() {
    }

    private void QlQ() {
        if (!this.LbE) {
            this.LbE = true;
            Ry(this.BOt, Ry.Ry().LbE());
        }
    }

    private void LbE() {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.QM > 10000) {
            zJ.Ry("track_feature_result", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.KN.tU.1
                @Override // com.bytedance.sdk.openadsdk.fzd.tU
                public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                    tU.this.QM = elapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(tU.this.jC));
                    return LbE.tU().Ry("track_feature_result").tU(jSONObject.toString());
                }
            });
        }
    }

    private Handler zJ() {
        if (this.QlQ != null && this.QlQ.isAlive()) {
            if (this.KN == null) {
                synchronized (fzd.class) {
                    if (this.KN == null) {
                        this.KN = new Handler(this.QlQ.getLooper());
                    }
                }
            }
        } else {
            synchronized (fzd.class) {
                if (this.QlQ == null || !this.QlQ.isAlive()) {
                    this.QlQ = new HandlerThread("csj_feature", -1);
                    this.QlQ.start();
                    this.KN = new Handler(this.QlQ.getLooper());
                }
            }
        }
        return this.KN;
    }

    public void tU() {
        try {
            if (Ry.Ry().zJ()) {
                Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Ry.Ry().QlQ()) {
                            for (String str : tU.this.tU.keySet()) {
                                com.bytedance.sdk.openadsdk.kj.Ry ry = (com.bytedance.sdk.openadsdk.kj.Ry) tU.this.tU.get(str);
                                if (ry != null) {
                                    ry.Ry();
                                }
                            }
                        } else if (tU.this.zJ != null) {
                            tU.this.zJ.Ry();
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e10) {
            AC.tU(e10.getMessage());
        }
    }

    private void Ry(Runnable runnable) {
        if (iy.Ry || runnable == null) {
            return;
        }
        try {
            zJ().post(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(Runnable runnable, long j10) {
        if (iy.Ry || runnable == null) {
            return;
        }
        try {
            zJ().postDelayed(runnable, j10);
        } catch (Throwable unused) {
        }
    }

    public static tU Ry() {
        if (Ry == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.zJ.class) {
                if (Ry == null) {
                    Ry = new tU();
                }
            }
        }
        return Ry;
    }

    public void Ry(JSONObject jSONObject) {
        if (Ry.Ry().zJ()) {
            try {
                jSONObject.put("feature_data", this.ISU);
                LbE();
            } catch (JSONException e10) {
                AC.tU(e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Ry.Ry().zJ()) {
                QlQ();
                if (Ry.Ry().QlQ()) {
                    com.bytedance.sdk.openadsdk.kj.Ry ry = this.tU.get(str2);
                    if (ry == null) {
                        ry = new com.bytedance.sdk.openadsdk.kj.Ry(str2);
                    }
                    ry.Ry(str, str3);
                    this.tU.put(str2, ry);
                    return;
                }
                if (this.zJ == null) {
                    this.zJ = new com.bytedance.sdk.openadsdk.kj.Ry(str2);
                }
                this.zJ.Ry(str, str3);
            }
        } catch (OutOfMemoryError e10) {
            AC.tU(e10.getMessage());
        }
    }

    public void Ry(final String str, final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !Ry.Ry().zJ()) {
            return;
        }
        if (!m5.f25288v.equals(str) && !"click".equals(str) && !"dislike".equals(str)) {
            if (Ry.Ry().ACI()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.3
                    @Override // java.lang.Runnable
                    public void run() {
                        tU.this.Ry(str, str2, str3);
                    }
                });
                return;
            }
            return;
        }
        Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.2
            @Override // java.lang.Runnable
            public void run() {
                tU.this.Ry(str, str2, str3);
            }
        });
    }

    public void Ry(final String str, final vv vvVar) {
        if (!TextUtils.isEmpty(str) && Ry.Ry().zJ() && vv.QlQ(vvVar)) {
            if (!Ry.Ry().ACI() || vvVar.him() == 8 || vvVar.him() == 7 || vvVar.him() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String Jg = vvVar.Jg();
                            String Vr = vvVar.Vr();
                            if (!TextUtils.isEmpty(Jg)) {
                                tU.this.Ry(str, Jg, Vr);
                            }
                        }
                    });
                }
            }
        }
    }

    public void Ry(final String str, final vv vvVar, final String str2) {
        if (TextUtils.isEmpty(str) || !Ry.Ry().zJ()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.KN.tU.5
                @Override // java.lang.Runnable
                public void run() {
                    vv vvVar2 = vvVar;
                    if (vvVar2 != null && !TextUtils.isEmpty(vvVar2.Jg())) {
                        tU tUVar = tU.this;
                        String str3 = str;
                        String Jg = vvVar.Jg();
                        tUVar.Ry(str3, Jg, vvVar.Vr() + str2);
                    }
                }
            });
        }
    }
}
