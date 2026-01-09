package com.bytedance.sdk.openadsdk.core.AC;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.core.AC.tU.Ry;
import com.bytedance.sdk.openadsdk.core.AC.tU.tU;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    private boolean ACI;
    private vv FtF;
    private String eJ;
    private long pjf;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10846ri;
    private boolean vv;
    private final Ry yN;
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> Ry = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> tU = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> zJ = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> LbE = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> QlQ = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> KN = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> ISU = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> jC = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> QM = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> BOt = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.tU> jOT = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.AC.tU.Ry> AC = new ArrayList();
    private final AtomicBoolean fzd = new AtomicBoolean(false);

    /* renamed from: kj  reason: collision with root package name */
    private final AtomicBoolean f10845kj = new AtomicBoolean(false);

    public LbE(Ry ry) {
        this.yN = ry;
    }

    public void AC(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.BOt.addAll(list);
    }

    public void BOt(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.Ry.addAll(list);
    }

    public void ISU(long j10) {
        Ry(j10, this.jC, null, new zJ.tU("click", this.FtF));
    }

    public void KN(long j10) {
        Ry(j10, this.ISU, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
    }

    public void LbE(long j10) {
        Ry(j10, this.QlQ, null, new zJ.tU("video_progress", this.FtF, 1.0f));
    }

    public void QM(long j10) {
        Ry(j10, this.BOt, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
    }

    public void QlQ(long j10) {
        if (this.f10845kj.compareAndSet(false, true)) {
            Ry(j10, this.KN, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry) {
        Ry(-1L, this.Ry, ry);
    }

    public void jC(long j10) {
        Ry(j10, this.QM, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
    }

    public void jOT(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.QM.addAll(list);
    }

    public void tU(long j10) {
        Ry(j10, this.zJ, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
    }

    public void zJ(long j10) {
        Ry(j10, this.LbE, (com.bytedance.sdk.openadsdk.core.AC.Ry.Ry) null);
    }

    private void tU(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BoxEvent.TYPE, str);
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.FtF, this.eJ, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void ISU(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.jC.addAll(list);
    }

    public void KN(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.ISU.addAll(list);
    }

    public void LbE(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.QlQ.addAll(list);
    }

    public void QM(List<com.bytedance.sdk.openadsdk.core.AC.tU.Ry> list) {
        this.AC.addAll(list);
        Collections.sort(this.AC);
    }

    public void Ry(long j10) {
        if (this.fzd.compareAndSet(false, true)) {
            Ry(j10, this.tU, null, new zJ.tU("show_impression", this.FtF));
        }
    }

    public void jC(List<com.bytedance.sdk.openadsdk.core.AC.tU.tU> list) {
        this.jOT.addAll(list);
        Collections.sort(this.jOT);
    }

    public void zJ(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.LbE.addAll(list);
    }

    private JSONArray zJ() {
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.core.AC.tU.Ry ry : this.AC) {
            jSONArray.put(ry.Ry());
        }
        return jSONArray;
    }

    public void QlQ(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.KN.addAll(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(long r8, long r10, com.bytedance.sdk.openadsdk.core.AC.KN r12) {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.pjf
            long r0 = r0 - r2
            r2 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto Le
            return
        Le:
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L87
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 <= 0) goto L87
            long r0 = java.lang.System.currentTimeMillis()
            r7.pjf = r0
            float r0 = (float) r8
            float r10 = (float) r10
            float r0 = r0 / r10
            java.util.List r4 = r7.Ry(r8, r0)
            r10 = 1048576000(0x3e800000, float:0.25)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r1 = 1
            if (r11 < 0) goto L3f
            boolean r11 = r7.ACI
            if (r11 != 0) goto L3f
            java.lang.String r11 = "firstQuartile"
            r7.tU(r11)
            r7.ACI = r1
            if (r12 == 0) goto L3d
            r11 = 6
            r7.Ry(r12, r11)
        L3d:
            r0 = r10
            goto L70
        L3f:
            r10 = 1056964608(0x3f000000, float:0.5)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 < 0) goto L57
            boolean r11 = r7.vv
            if (r11 != 0) goto L57
            java.lang.String r11 = "midpoint"
            r7.tU(r11)
            r7.vv = r1
            if (r12 == 0) goto L3d
            r11 = 7
            r7.Ry(r12, r11)
            goto L3d
        L57:
            r10 = 1061158912(0x3f400000, float:0.75)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 < 0) goto L70
            boolean r11 = r7.f10846ri
            if (r11 != 0) goto L70
            java.lang.String r11 = "thirdQuartile"
            r7.tU(r11)
            r7.f10846ri = r1
            if (r12 == 0) goto L3d
            r11 = 8
            r7.Ry(r12, r11)
            goto L3d
        L70:
            r10 = 1022739087(0x3cf5c28f, float:0.03)
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 >= 0) goto L78
            r0 = 0
        L78:
            r5 = 0
            com.bytedance.sdk.openadsdk.core.AC.tU.zJ$tU r6 = new com.bytedance.sdk.openadsdk.core.AC.tU.zJ$tU
            java.lang.String r10 = "video_progress"
            com.bytedance.sdk.openadsdk.core.model.vv r11 = r7.FtF
            r6.<init>(r10, r11, r0)
            r1 = r7
            r2 = r8
            r1.Ry(r2, r4, r5, r6)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.AC.LbE.Ry(long, long, com.bytedance.sdk.openadsdk.core.AC.KN):void");
    }

    public void tU(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.zJ.addAll(list);
    }

    private JSONArray tU() {
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.core.AC.tU.tU tUVar : this.jOT) {
            jSONArray.put(tUVar.tU());
        }
        return jSONArray;
    }

    private void Ry(final KN kn2, final int i10) {
        com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AC.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                KN kn3 = kn2;
                if (kn3 != null) {
                    kn3.Ry(i10);
                }
            }
        });
    }

    private void Ry(long j10, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry, zJ.tU tUVar) {
        Ry ry2 = this.yN;
        com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(list, ry, j10, ry2 != null ? ry2.ISU() : null, tUVar);
    }

    private void Ry(long j10, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry) {
        Ry(j10, list, ry, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> Ry(long j10, float f10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.jOT.size(); i10++) {
            com.bytedance.sdk.openadsdk.core.AC.tU.tU tUVar = this.jOT.get(i10);
            if (tUVar.Ry(f10)) {
                arrayList.add(tUVar);
            }
        }
        for (int i11 = 0; i11 < this.AC.size(); i11++) {
            com.bytedance.sdk.openadsdk.core.AC.tU.Ry ry = this.AC.get(i11);
            if (ry.Ry(j10)) {
                arrayList.add(ry);
            }
        }
        return arrayList;
    }

    public void Ry(List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list) {
        this.tU.addAll(list);
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.Ry));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.tU));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.zJ));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.LbE));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.QlQ));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.KN));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.ISU));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.jC));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.QM));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.BOt));
        jSONObject.put("fractionalTrackers", tU());
        jSONObject.put("absoluteTrackers", zJ());
        return jSONObject;
    }

    public void Ry(JSONObject jSONObject) {
        BOt(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("errorTrackers")));
        Ry(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("impressionTrackers")));
        tU(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("pauseTrackers"), true));
        zJ(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("resumeTrackers"), true));
        LbE(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("completeTrackers")));
        QlQ(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("closeTrackers")));
        KN(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("skipTrackers")));
        ISU(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("clickTrackers")));
        jOT(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("muteTrackers"), true));
        AC(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(jSONObject.optJSONArray("unMuteTrackers"), true));
        jC(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.tU(jSONObject.optJSONArray("fractionalTrackers")));
        QM(com.bytedance.sdk.openadsdk.core.AC.tU.zJ.zJ(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void Ry(vv vvVar) {
        this.FtF = vvVar;
    }

    public void Ry(String str) {
        this.eJ = str;
    }

    public void Ry(String str, long j10) {
        if (TextUtils.isEmpty(str) || j10 < 0) {
            return;
        }
        QM(Collections.singletonList(new Ry.C0228Ry(str, j10).Ry()));
    }

    public void Ry(String str, float f10) {
        if (TextUtils.isEmpty(str) || f10 < 0.0f) {
            return;
        }
        jC(Collections.singletonList(new tU.Ry(str, f10).Ry()));
    }

    public void Ry(LbE lbE) {
        BOt(lbE.Ry);
        Ry(lbE.tU);
        tU(lbE.zJ);
        zJ(lbE.LbE);
        LbE(lbE.QlQ);
        QlQ(lbE.KN);
        KN(lbE.ISU);
        ISU(lbE.jC);
        jOT(lbE.QM);
        AC(lbE.BOt);
        jC(lbE.jOT);
        QM(lbE.AC);
    }
}
