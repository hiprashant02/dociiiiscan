package com.bytedance.sdk.openadsdk.LbE.QlQ.Ry;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import b4.a;
import c4.b;
import c4.c;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.BOt;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.KN;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.LbE;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.QM;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.QlQ;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.fzd;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.jC;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.tU;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.yN;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private static final Map<a, kj> Ry = Collections.synchronizedMap(new WeakHashMap());

    public static void LbE(a aVar, kj.Ry ry) {
        kj kjVar;
        if (aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        tU tUVar = new tU();
        tUVar.Ry(ry.tU());
        tUVar.tU(zJ);
        tUVar.Ry(ry.LbE());
        tUVar.tU(ry.QlQ());
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE), tUVar);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "endcard_skip", jSONObject);
        } catch (JSONException e10) {
            AC.Ry("TTAD.VideoEventManager", "", e10);
        }
    }

    public static void QlQ(a aVar, kj.Ry ry) {
        kj kjVar;
        if (aVar == null || ry == null || ry.QM() <= 0 || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE != null && QlQ != null) {
            long zJ = ry.zJ();
            yN yNVar = new yN();
            yNVar.Ry(ry.tU());
            yNVar.tU(zJ);
            yNVar.Ry(ry.QM());
            JSONObject Ry2 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
            int i10 = LbE.LbE;
            if (i10 > 0) {
                try {
                    Ry2.put("play_time", i10);
                } catch (JSONException e10) {
                    AC.Ry("TTAD.VideoEventManager", "", e10);
                }
            }
            com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry2, yNVar);
            ry2.Ry(ry.BOt());
            Ry(ry2, "play_buffer");
        }
    }

    public static void zJ(a aVar, kj.Ry ry) {
        kj kjVar;
        if (aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        fzd fzdVar = new fzd(ry.AC());
        fzdVar.Ry(ry.tU());
        fzdVar.tU(zJ);
        JSONObject Ry3 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry3.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry3, fzdVar);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "play_error", jSONObject);
        } catch (JSONException e11) {
            AC.Ry("TTAD.VideoEventManager", "", e11);
        }
        Ry.remove(aVar);
    }

    public static JSONObject Ry(vv vvVar, String str, int i10, c cVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(BoxEvent.FIELD_SESSION_ID, str);
            }
            if (i10 > 0) {
                jSONObject.put("play_type", String.valueOf(i10));
            }
            if (vvVar != null) {
                b Jl = vvVar.Jl();
                if (Jl != null) {
                    jSONObject.put("video_resolution", Jl.n());
                    jSONObject.put("video_size", Long.valueOf(Jl.p()));
                    jSONObject.put("video_url", Jl.B());
                    jSONObject.put("player_type", cVar.kj());
                    jSONObject.put("video_encode_type", cVar.jOT() ? 1 : 0);
                }
                jSONObject.put("dp_creative_type", vvVar.zX());
            }
        } catch (JSONException e10) {
            AC.Ry("TTAD.VideoEventManager", "", e10);
        }
        return jSONObject;
    }

    public static void tU(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry<QM> ry) {
        zJ.Ry("load_video_cancel", ry);
    }

    public static void tU(a aVar, kj.Ry ry) {
        kj kjVar;
        if (aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        if (zJ <= 0 || Ry2 <= 0) {
            return;
        }
        QlQ qlQ = new QlQ();
        qlQ.Ry(ry.tU());
        qlQ.tU(zJ);
        JSONObject Ry3 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry3.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry3, qlQ);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "feed_continue", jSONObject);
        } catch (JSONException e11) {
            AC.Ry("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry<BOt> ry) {
        zJ.Ry("load_video_error", ry);
    }

    public static void Ry(vv vvVar, a aVar, c cVar) {
        if (vvVar == null || aVar == null || cVar == null) {
            return;
        }
        String Ry2 = pIU.Ry();
        int i10 = CacheDirFactory.getICacheDir(vvVar.XJ()).Ry(cVar) ? 1 : 2;
        Ry.put(aVar, new kj(SystemClock.elapsedRealtime(), Ry2, i10, cVar, vvVar));
        JSONObject Ry3 = Ry(vvVar, Ry2, i10, cVar);
        String Ry4 = xD.Ry(vvVar);
        try {
            int i11 = cVar.LbE;
            if (i11 > 0) {
                Ry3.put("play_time", i11);
            }
            Ry3.put("is_mute", cVar.jC() ? 1 : 0);
        } catch (JSONException e10) {
            AC.Ry("TTAD.VideoEventManager", "", e10);
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(vvVar, Ry4, Ry3, null);
        ry.Ry(cVar.kj() == -1);
        Ry(ry, "play_start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String LbE(c cVar) {
        return new File(cVar.tU(), cVar.fzd()).getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long zJ(c cVar) {
        if (cVar == null) {
            return 0L;
        }
        b eJ = cVar.jOT() ? cVar.eJ() : cVar.ri();
        if (eJ != null) {
            return Double.valueOf(eJ.h() * 1000.0d).longValue();
        }
        return 0L;
    }

    public static void tU(a aVar, kj.Ry ry, ISU isu) {
        if (aVar == null || ry == null) {
            return;
        }
        QlQ(aVar, ry);
        kj kjVar = Ry.get(aVar);
        if (kjVar == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        KN kn2 = new KN();
        kn2.tU(ry.tU());
        kn2.Ry(zJ);
        kn2.Ry(ry.jC());
        JSONObject Ry3 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry3.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry3, kn2);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "feed_over", jSONObject, isu);
        } catch (JSONException e11) {
            AC.Ry("TTAD.VideoEventManager", "", e11);
        }
        Ry.remove(aVar);
    }

    public static void Ry(Context context, a aVar, kj.Ry ry, ISU isu) {
        kj kjVar;
        if (context == null || aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        if (!ry.BOt()) {
            Ry(QlQ, LbE, ry);
        }
        jC jCVar = new jC();
        jCVar.Ry(ry.jOT() ? 1 : 0);
        jCVar.tU(CacheDirFactory.getICacheDir(QlQ.XJ()).tU(LbE));
        jCVar.Ry(SystemClock.elapsedRealtime() - kjVar.Ry());
        JSONObject Ry2 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry2.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry2, jCVar);
        ry2.Ry(ry.BOt());
        Ry(ry2, "feed_play", isu);
    }

    public static void Ry(a aVar, kj.Ry ry) {
        kj kjVar;
        if (aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        if (zJ <= 0 || Ry2 <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.ISU isu = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.ISU();
        isu.Ry(ry.tU());
        isu.tU(zJ);
        JSONObject Ry3 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry3.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry3, isu);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "feed_pause", jSONObject);
        } catch (JSONException e11) {
            AC.Ry("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void Ry(a aVar, kj.Ry ry, ISU isu) {
        kj kjVar;
        if (aVar == null || ry == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        long Ry2 = ry.Ry();
        long zJ = ry.zJ();
        LbE lbE = new LbE();
        lbE.tU(ry.tU());
        lbE.Ry(zJ);
        lbE.Ry(ry.ISU());
        lbE.tU(ry.jC());
        JSONObject Ry3 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        int i10 = LbE.LbE;
        if (i10 > 0) {
            try {
                Ry3.put("play_time", i10);
            } catch (JSONException e10) {
                AC.Ry("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry3, lbE);
        ry2.Ry(ry.BOt());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Ry2);
            jSONObject.put("percent", ry.KN());
            Ry(ry2, "feed_break", jSONObject, isu);
        } catch (JSONException e11) {
            AC.Ry("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void Ry(a aVar, boolean z10) {
        kj kjVar;
        if (aVar == null || (kjVar = Ry.get(aVar)) == null) {
            return;
        }
        c LbE = kjVar.LbE();
        vv QlQ = kjVar.QlQ();
        if (LbE == null || QlQ == null) {
            return;
        }
        JSONObject Ry2 = Ry(QlQ, kjVar.tU(), kjVar.zJ(), LbE);
        try {
            int i10 = LbE.LbE;
            if (i10 > 0) {
                Ry2.put("play_time", i10);
            }
            Ry2.put("is_mute", z10 ? 1 : 0);
        } catch (JSONException e10) {
            AC.Ry("TTAD.VideoEventManager", "", e10);
        }
        Ry(new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry(QlQ, xD.Ry(QlQ), Ry2, null), "mute_state_change");
    }

    private static void Ry(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry, String str) {
        Ry(ry, str, (JSONObject) null, (ISU) null);
    }

    private static void Ry(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry, String str, JSONObject jSONObject) {
        Ry(ry, str, jSONObject, (ISU) null);
    }

    private static void Ry(com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry, String str, ISU isu) {
        Ry(ry, str, (JSONObject) null, isu);
    }

    private static void Ry(final com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry ry, String str, final JSONObject jSONObject, final ISU isu) {
        if (ry == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ry.QlQ() && !TextUtils.isEmpty(ry.tU())) {
            String tU = ry.tU();
            tU.hashCode();
            if (tU.equals("stream") || tU.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), ry.Ry(), ry.tU(), str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.1
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                ISU isu2;
                try {
                    JSONObject zJ = com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.zJ();
                    if (com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.LbE() != null) {
                        com.bytedance.sdk.openadsdk.LbE.QlQ.tU.Ry.this.LbE().Ry(zJ);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (isu2 = isu) != null) {
                        isu2.Ry(zJ);
                    }
                    jSONObject.put("ad_extra_data", zJ.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static void Ry(final vv vvVar, final c cVar, final kj.Ry ry) {
        zJ.Ry();
        zJ.Ry("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                int i10;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", Ry.zJ(c.this));
                jSONObject.put("player_duration", ry.zJ());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", c.this.yN());
                jSONObject.put("path", Ry.LbE(c.this));
                jSONObject.put("player_type", c.this.kj());
                com.bytedance.sdk.openadsdk.fzd.Ry.LbE Ry2 = com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("pangle_video_play_state");
                vv vvVar2 = vvVar;
                if (vvVar2 != null) {
                    i10 = vvVar2.mKs();
                } else {
                    i10 = 0;
                }
                return Ry2.Ry(i10).tU(jSONObject.toString());
            }
        });
    }
}
