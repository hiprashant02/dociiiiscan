package com.bytedance.sdk.openadsdk.kj;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.ironsource.m5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements Comparable<Ry> {
    private int ISU;
    private int QlQ;
    private long fzd;
    private final String tU;
    private int zJ;
    private final ArrayList<Long> Ry = new ArrayList<>();
    private final ArrayList<Long> LbE = new ArrayList<>();
    private final ArrayList<Long> KN = new ArrayList<>();
    private final ArrayList<Long> jC = new ArrayList<>();
    private final HashMap<String, tU> QM = new HashMap<>();
    private int BOt = 0;
    private int jOT = 0;
    private final HashMap<String, tU> AC = new HashMap<>();
    private int yN = 0;

    /* renamed from: kj  reason: collision with root package name */
    private final ArrayList<String> f10968kj = new ArrayList<>();

    public Ry(String str) {
        this.tU = str;
    }

    private void tU(JSONObject jSONObject, JSONObject jSONObject2) {
        int i10;
        int i11;
        int i12;
        long j10;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] AC = com.bytedance.sdk.openadsdk.KN.Ry.Ry().AC();
        long j11 = 60000;
        if (AC != null) {
            int i13 = 0;
            while (i13 < AC.length) {
                int i14 = AC[i13];
                long j12 = elapsedRealtime - (i14 * j11);
                Iterator<String> it2 = this.AC.keySet().iterator();
                long j13 = 0;
                while (it2.hasNext()) {
                    String next = it2.next();
                    Iterator<String> it3 = it2;
                    tU tUVar = this.AC.get(next);
                    if (tUVar != null) {
                        long Ry = tUVar.Ry(j12, elapsedRealtime);
                        j13 += Ry;
                        if (Ry <= 0 && i13 == AC.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it2 = it3;
                }
                if (j13 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i14)), j13);
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                    long optInt = jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i14))) + j13;
                    if (optInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i14)), optInt);
                    }
                } else {
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                }
                i13++;
                hashSet4 = hashSet2;
                hashSet5 = hashSet3;
                j11 = 60000;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] yN = com.bytedance.sdk.openadsdk.KN.Ry.Ry().yN();
        if (yN != null) {
            int i15 = 0;
            while (i15 < yN.length) {
                int i16 = yN[i15];
                long j14 = elapsedRealtime - (i16 * 60000);
                Iterator<String> it4 = this.QM.keySet().iterator();
                int i17 = 0;
                long j15 = 0;
                while (it4.hasNext()) {
                    String next2 = it4.next();
                    Iterator<String> it5 = it4;
                    tU tUVar2 = this.QM.get(next2);
                    if (tUVar2 != null) {
                        long Ry2 = tUVar2.Ry(j14, elapsedRealtime);
                        j15 += Ry2;
                        if (Ry2 > 20000) {
                            i17++;
                        }
                        if (Ry2 <= 0 && i15 == yN.length - 1) {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                            hashSet7 = hashSet;
                            it4 = it5;
                        }
                    }
                    hashSet = hashSet7;
                    hashSet7 = hashSet;
                    it4 = it5;
                }
                HashSet hashSet8 = hashSet7;
                if (j15 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i16)), j15);
                    j10 = elapsedRealtime;
                    long optInt2 = jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i16))) + j15;
                    if (optInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i16)), optInt2);
                    }
                } else {
                    j10 = elapsedRealtime;
                }
                if (i17 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i16)), i17);
                    int optInt3 = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i16))) + i17;
                    if (optInt3 != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i16)), optInt3);
                    }
                }
                i15++;
                hashSet7 = hashSet8;
                elapsedRealtime = j10;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it6 = hashSet6.iterator();
            while (it6.hasNext()) {
                this.AC.remove((String) it6.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it7 = hashSet9.iterator();
            while (it7.hasNext()) {
                this.QM.remove((String) it7.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().kj() && (i12 = this.BOt) != 0) {
            jSONObject.put("v_stay_t_s", i12);
            int optInt4 = jSONObject2.optInt("v_stay_t_s") + this.BOt;
            if (optInt4 != 0) {
                jSONObject2.put("v_stay_t_s", optInt4);
            }
        }
        if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().fzd() && (i11 = this.yN) != 0) {
            jSONObject.put("lp_stay_t_s", i11);
            int optInt5 = jSONObject2.optInt("lp_stay_t_s") + this.yN;
            if (optInt5 != 0) {
                jSONObject2.put("lp_stay_t_s", optInt5);
            }
        }
        if (!com.bytedance.sdk.openadsdk.KN.Ry.Ry().FtF() || (i10 = this.jOT) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i10);
        int optInt6 = jSONObject2.optInt("v_30p_play_c_s") + this.jOT;
        if (optInt6 != 0) {
            jSONObject2.put("v_30p_play_c_s", optInt6);
        }
    }

    public void Ry(String str, String str2) {
        tU tUVar;
        tU tUVar2;
        tU tUVar3;
        tU tUVar4;
        tU tUVar5;
        tU tUVar6;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1908685858:
                if (str.equals("landingContinue")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1769688545:
                if (str.equals("landingPause")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1766371189:
                if (str.equals("landingStart")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1643912491:
                if (str.equals("feed_over")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1643892427:
                if (str.equals("feed_play")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3529469:
                if (str.equals(m5.f25288v)) {
                    c10 = 5;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c10 = 6;
                    break;
                }
                break;
            case 533457448:
                if (str.equals("feed_continue")) {
                    c10 = 7;
                    break;
                }
                break;
            case 566194974:
                if (str.equals("feed_break")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 578633749:
                if (str.equals("feed_pause")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 695109002:
                if (str.equals("landingFinish")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 702698279:
                if (str.equals("videoPercent30")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1338624943:
                if (str.equals("videoForceBreak")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 1671642405:
                if (str.equals("dislike")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 1912965437:
                if (str.equals("play_error")) {
                    c10 = 14;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (TextUtils.isEmpty(str2) || (tUVar = this.AC.get(str2)) == null) {
                    return;
                }
                tUVar.LbE(SystemClock.elapsedRealtime());
                return;
            case 1:
                if (TextUtils.isEmpty(str2) || (tUVar2 = this.AC.get(str2)) == null) {
                    return;
                }
                tUVar2.zJ(SystemClock.elapsedRealtime());
                return;
            case 2:
                if (TextUtils.isEmpty(str2) || this.AC.get(str2) != null) {
                    return;
                }
                tU tUVar7 = new tU();
                this.AC.put(str2, tUVar7);
                tUVar7.Ry(SystemClock.elapsedRealtime());
                return;
            case 3:
            case '\b':
            case '\f':
            case 14:
                if (TextUtils.isEmpty(str2) || (tUVar3 = this.QM.get(str2)) == null || tUVar3.Ry() == tU.QlQ) {
                    return;
                }
                tUVar3.tU(SystemClock.elapsedRealtime());
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().kj()) {
                    this.BOt = (int) (this.BOt + tUVar3.Ry(this.fzd, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            case 4:
                this.KN.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().jC()) {
                    this.ISU++;
                }
                if (TextUtils.isEmpty(str2) || this.QM.get(str2) != null) {
                    return;
                }
                tU tUVar8 = new tU();
                this.QM.put(str2, tUVar8);
                tUVar8.Ry(SystemClock.elapsedRealtime());
                return;
            case 5:
                this.Ry.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().KN()) {
                    this.zJ++;
                    return;
                }
                return;
            case 6:
                if (this.f10968kj.contains(str2)) {
                    return;
                }
                if (this.f10968kj.size() > 50) {
                    this.f10968kj.subList(0, 25).clear();
                }
                this.f10968kj.add(str2);
                this.LbE.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().ISU()) {
                    this.QlQ++;
                    return;
                }
                return;
            case 7:
                if (TextUtils.isEmpty(str2) || (tUVar4 = this.QM.get(str2)) == null) {
                    return;
                }
                tUVar4.LbE(SystemClock.elapsedRealtime());
                return;
            case '\t':
                if (TextUtils.isEmpty(str2) || (tUVar5 = this.QM.get(str2)) == null) {
                    return;
                }
                tUVar5.zJ(SystemClock.elapsedRealtime());
                return;
            case '\n':
                if (TextUtils.isEmpty(str2) || (tUVar6 = this.AC.get(str2)) == null || tUVar6.Ry() == tU.QlQ) {
                    return;
                }
                tUVar6.tU(SystemClock.elapsedRealtime());
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().fzd()) {
                    this.yN = (int) (this.yN + tUVar6.Ry(this.fzd, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            case 11:
                if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().FtF()) {
                    this.jOT++;
                    return;
                }
                return;
            case '\r':
                this.jC.add(Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            default:
                return;
        }
    }

    public JSONObject Ry(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Ry(jSONObject2, jSONObject);
            tU(jSONObject2, jSONObject);
        } catch (Throwable th2) {
            AC.tU(th2.getMessage());
        }
        return jSONObject2;
    }

    public String tU() {
        return this.tU;
    }

    private void Ry(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j10, JSONObject jSONObject2) {
        int size = arrayList.size() - 1;
        int i10 = 0;
        for (int i11 : iArr) {
            long j11 = j10 - (i11 * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j11) {
                i10++;
                size--;
            }
            if (i10 != 0) {
                jSONObject.put(str + i11, i10);
                int optInt = jSONObject2.optInt(str + i11) + i10;
                if (optInt != 0) {
                    jSONObject2.put(str + i11, optInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        int i10;
        int i11;
        int i12;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Ry("show_c_", jSONObject, this.Ry, com.bytedance.sdk.openadsdk.KN.Ry.Ry().QM(), elapsedRealtime, jSONObject2);
        Ry("click_c_", jSONObject, this.LbE, com.bytedance.sdk.openadsdk.KN.Ry.Ry().BOt(), elapsedRealtime, jSONObject2);
        Ry("v_play_c_", jSONObject, this.KN, com.bytedance.sdk.openadsdk.KN.Ry.Ry().jOT(), elapsedRealtime, jSONObject2);
        Ry("dislike_c_", jSONObject, this.jC, com.bytedance.sdk.openadsdk.KN.Ry.Ry().pjf(), elapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().KN() && (i12 = this.zJ) != 0) {
            jSONObject.put("show_c_s", i12);
            int optInt = jSONObject2.optInt("show_c_s") + this.zJ;
            if (optInt != 0) {
                jSONObject2.put("show_c_s", optInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.KN.Ry.Ry().ISU() && (i11 = this.QlQ) != 0) {
            jSONObject.put("click_c_s", i11);
            int optInt2 = jSONObject2.optInt("click_c_s") + this.QlQ;
            if (optInt2 != 0) {
                jSONObject2.put("click_c_s", optInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.KN.Ry.Ry().jC() || (i10 = this.ISU) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i10);
        int optInt3 = jSONObject2.optInt("v_play_c_s") + this.ISU;
        if (optInt3 != 0) {
            jSONObject2.put("v_play_c_s", optInt3);
        }
    }

    public void Ry() {
        this.fzd = SystemClock.elapsedRealtime();
        this.jOT = 0;
        this.QlQ = 0;
        this.zJ = 0;
        this.yN = 0;
        this.BOt = 0;
        this.ISU = 0;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(Ry ry) {
        return ry.zJ - this.zJ;
    }
}
