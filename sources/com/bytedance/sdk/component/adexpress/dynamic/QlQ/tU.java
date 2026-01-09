package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private double ISU;
    private int KN;
    private yN QM;
    private double QlQ;
    private String jC;
    public Map<String, zJ> Ry = new HashMap();
    public Map<String, zJ> tU = new HashMap();
    public Map<String, zJ> zJ = new HashMap();
    private double LbE = Math.random();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry implements Cloneable {
        float Ry;
        boolean tU;
        float zJ;

        Ry() {
        }

        public Object clone() {
            try {
                return (Ry) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0205tU {
        double LbE;
        float QlQ;
        float Ry;
        int tU;
        int zJ;

        C0205tU() {
        }

        static JSONObject Ry(C0205tU c0205tU) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0205tU.Ry);
                jSONObject.put("letterSpacing", c0205tU.tU);
                jSONObject.put("lineHeight", c0205tU.LbE);
                jSONObject.put("maxWidth", c0205tU.QlQ);
                jSONObject.put("fontWeight", c0205tU.zJ);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zJ {
        float Ry;
        float tU;

        public zJ() {
        }

        public zJ(float f10, float f11) {
            this.Ry = f10;
            this.tU = f11;
        }

        public String toString() {
            return "UnitSize{width=" + this.Ry + ", height=" + this.tU + '}';
        }
    }

    public tU(double d10, int i10, double d11, String str, yN yNVar) {
        this.QlQ = d10;
        this.KN = i10;
        this.ISU = d11;
        this.jC = str;
        this.QM = yNVar;
    }

    private zJ KN(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, float f10, float f11) {
        new zJ();
        com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = jCVar.BOt().QlQ();
        jCVar.BOt().zJ();
        QlQ.pNK();
        float ACI = QlQ.ACI();
        int FBi = QlQ.FBi();
        double qH = QlQ.qH();
        int rn2 = QlQ.rn();
        boolean YrO = QlQ.YrO();
        boolean fEc = QlQ.fEc();
        int Jl = QlQ.Jl();
        C0205tU c0205tU = new C0205tU();
        c0205tU.Ry = ACI;
        c0205tU.tU = FBi;
        c0205tU.zJ = rn2;
        c0205tU.LbE = qH;
        c0205tU.QlQ = f10;
        return Ry(jCVar.BOt().zJ(), c0205tU, YrO, fEc, Jl, jCVar);
    }

    private zJ QlQ(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, float f10, float f11) {
        String str = jCVar.zJ() + "_" + f10 + "_" + f11;
        if (this.zJ.containsKey(str)) {
            return this.zJ.get(str);
        }
        zJ KN = KN(jCVar, f10, f11);
        this.zJ.put(str, KN);
        return KN;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU.zJ LbE(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU.LbE(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC, float, float):com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU.zJ Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC r13, float r14, float r15) {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ r0 = r13.BOt()
            java.lang.String r0 = r0.zJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ r0 = r13.BOt()
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN r0 = r0.QlQ()
            java.lang.String r0 = r0.sI()
            if (r0 != 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = new com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ
            r13.<init>(r1, r1)
            return r13
        L23:
            com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ r0 = r13.BOt()
            java.lang.String r0 = r0.tU()
            java.lang.String r2 = "creative-playable-bait"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L39
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = new com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ
            r13.<init>(r1, r1)
            return r13
        L39:
            float r0 = r13.jC()
            float r1 = r13.QM()
            com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ r2 = r13.BOt()
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN r2 = r2.QlQ()
            java.lang.String r3 = r2.bi()
            java.lang.String r2 = r2.VgX()
            int r4 = r13.yN()
            float r4 = (float) r4
            int r5 = r13.fzd()
            float r5 = (float) r5
            float r6 = r13.kj()
            float r7 = r13.pjf()
            java.lang.String r8 = "fixed"
            boolean r9 = android.text.TextUtils.equals(r3, r8)
            java.lang.String r10 = "flex"
            java.lang.String r11 = "auto"
            if (r9 == 0) goto L86
            float r14 = java.lang.Math.min(r0, r14)
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = r12.tU(r13, r0, r1)
            float r13 = r13.tU
        L83:
            float r1 = r13 + r7
            goto Lb7
        L86:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L9f
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = r12.tU(r13, r14, r0)
            float r14 = r13.Ry
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r13 = r13.tU
            goto L83
        L9f:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto Lb6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = r12.tU(r13, r0, r1)
            float r13 = r13.tU
            goto L83
        Lb6:
            r14 = r0
        Lb7:
            java.lang.String r13 = "scale"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto Ld9
            float r13 = r14 - r4
            float r13 = r13 / r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r13 = r13 + r5
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto Ld7
            float r13 = r15 - r5
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r14 = r13 + r4
            goto Led
        Ld7:
            r15 = r13
            goto Led
        Ld9:
            boolean r13 = android.text.TextUtils.equals(r2, r8)
            if (r13 == 0) goto Le5
            float r1 = r1 + r5
            float r15 = java.lang.Math.min(r1, r15)
            goto Led
        Le5:
            boolean r13 = android.text.TextUtils.equals(r2, r10)
            if (r13 == 0) goto Lec
            goto Led
        Lec:
            r15 = r1
        Led:
            com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ r13 = new com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ
            r13.<init>()
            r13.Ry = r14
            r13.tU = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU.Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC, float, float):com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU$zJ");
    }

    public zJ tU(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, float f10, float f11) {
        zJ zJVar = new zJ();
        if (jCVar.BOt().QlQ() == null) {
            return zJVar;
        }
        zJ QlQ = QlQ(jCVar, f10, f11);
        float f12 = QlQ.Ry;
        float f13 = QlQ.tU;
        zJVar.Ry = Math.min(f12, f10);
        zJVar.tU = Math.min(f13, f11);
        return zJVar;
    }

    public zJ zJ(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, float f10, float f11) {
        if (jCVar == null) {
            return null;
        }
        zJ Ry2 = Ry(jCVar);
        if (Ry2 == null || (Ry2.Ry == 0.0f && Ry2.tU == 0.0f)) {
            zJ LbE = LbE(jCVar, f10, f11);
            Ry(jCVar, LbE);
            return LbE;
        }
        return Ry2;
    }

    private zJ zJ(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list, float f10, float f11) {
        float f12;
        LbE(list);
        zJ zJVar = new zJ();
        ArrayList<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> arrayList = new ArrayList();
        ArrayList<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = jCVar.BOt().QlQ();
            if (QlQ.FGr() == 1 || QlQ.FGr() == 2) {
                arrayList.add(jCVar);
            }
            if (QlQ.FGr() != 1 && QlQ.FGr() != 2) {
                arrayList2.add(jCVar);
            }
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : arrayList) {
            zJ(jCVar2, f10, f11);
        }
        if (arrayList2.size() <= 0) {
            return zJVar;
        }
        ArrayList arrayList3 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar3 : arrayList2) {
            arrayList3.add(Float.valueOf(zJ(jCVar3, f10, f11).Ry));
        }
        ArrayList arrayList4 = new ArrayList();
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar4 = arrayList2.get(i10);
            String bi2 = jCVar4.BOt().QlQ().bi();
            float jC = jCVar4.jC();
            boolean equals = TextUtils.equals(bi2, "flex");
            if (TextUtils.equals(bi2, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>> FtF = jCVar4.FtF();
                if (FtF != null && FtF.size() > 0) {
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list2 : FtF) {
                        if (tU(list2)) {
                            equals = true;
                            break;
                        }
                    }
                }
                equals = false;
            }
            Ry ry = new Ry();
            if (!equals) {
                jC = ((Float) arrayList3.get(i10)).floatValue();
            }
            ry.Ry = jC;
            ry.tU = !equals;
            if (equals) {
                f12 = ((Float) arrayList3.get(i10)).floatValue();
            }
            ry.zJ = f12;
            arrayList4.add(ry);
            i10++;
        }
        Ry(arrayList4, f10, arrayList2);
        List<Ry> Ry2 = BOt.Ry(f10, arrayList4);
        float f13 = 0.0f;
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            f13 += Ry2.get(i11).Ry;
            if (((Float) arrayList3.get(i11)).floatValue() != Ry2.get(i11).Ry) {
                LbE(arrayList2.get(i11));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> it2 = arrayList2.iterator();
        int i12 = 0;
        boolean z10 = false;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            i12++;
            if (!tU(it2.next())) {
                z10 = false;
                break;
            } else if (i12 == arrayList2.size()) {
                z10 = true;
            }
        }
        f12 = z10 ? f11 : 0.0f;
        ArrayList<zJ> arrayList5 = new ArrayList();
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar5 = arrayList2.get(i13);
            zJ zJ2 = zJ(jCVar5, Ry2.get(i13).Ry, f11);
            if (!tU(jCVar5)) {
                f12 = Math.max(f12, zJ2.tU);
            }
            arrayList5.add(zJ2);
        }
        ArrayList arrayList6 = new ArrayList();
        for (zJ zJVar2 : arrayList5) {
            arrayList6.add(Float.valueOf(zJVar2.tU));
        }
        if (!z10) {
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar6 = arrayList2.get(i14);
                if (tU(jCVar6) && ((Float) arrayList6.get(i14)).floatValue() != f12) {
                    LbE(jCVar6);
                    zJ(jCVar6, Ry2.get(i14).Ry, f12);
                }
            }
        }
        zJVar.Ry = f13;
        zJVar.tU = f12;
        return zJVar;
    }

    private boolean tU(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list) {
        boolean z10;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>> FtF;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (TextUtils.equals(it2.next().BOt().QlQ().bi(), "flex")) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return true;
        }
        while (true) {
            boolean z11 = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar : list) {
                if (TextUtils.equals(jCVar.BOt().QlQ().bi(), "auto") && (FtF = jCVar.FtF()) != null) {
                    int i10 = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list2 : FtF) {
                        i10++;
                        if (!tU(list2)) {
                            break;
                        } else if (i10 == list2.size()) {
                            z11 = true;
                        }
                    }
                    continue;
                }
            }
            return z11;
        }
    }

    private String QlQ(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        return jCVar.zJ();
    }

    private zJ tU(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list, float f10, float f11) {
        zJ Ry2 = Ry(list);
        if (Ry2 == null || (Ry2.Ry == 0.0f && Ry2.tU == 0.0f)) {
            zJ zJ2 = zJ(list, f10, f11);
            Ry(list, zJ2);
            return zJ2;
        }
        return Ry2;
    }

    private boolean tU(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        if (jCVar == null) {
            return false;
        }
        if (TextUtils.equals(jCVar.BOt().QlQ().VgX(), "flex")) {
            return true;
        }
        return zJ(jCVar);
    }

    private zJ Ry(String str, C0205tU c0205tU, boolean z10, boolean z11, int i10, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        return jOT.Ry(str, jCVar.BOt().tU(), C0205tU.Ry(c0205tU).toString(), z10, z11, i10, jCVar, this.QlQ, this.KN, this.ISU, this.jC, this.QM);
    }

    private void Ry(List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>> list, float f10, float f11) {
        if (list == null || list.size() <= 0) {
            return;
        }
        boolean z10 = false;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list2 : list) {
            if (Ry(list2, false)) {
                z10 = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list3 : list) {
            Ry ry = new Ry();
            boolean Ry2 = Ry(list3, !z10);
            ry.Ry = Ry2 ? 1.0f : tU(list3, f10, f11).tU;
            ry.tU = !Ry2;
            arrayList.add(ry);
        }
        List<Ry> Ry3 = BOt.Ry(f11, arrayList);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((Ry) arrayList.get(i10)).Ry != Ry3.get(i10).Ry) {
                List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list4 = list.get(i10);
                zJ(list4);
                tU(list4, f10, Ry3.get(i10).Ry);
            }
        }
    }

    private void LbE(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        this.Ry.remove(QlQ(jCVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>> FtF = jCVar.FtF();
        if (FtF == null || FtF.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list : FtF) {
            zJ(list);
        }
    }

    private String LbE(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String zJ2 = list.get(i10).zJ();
            if (i10 < list.size() - 1) {
                sb2.append(zJ2);
                sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
            } else {
                sb2.append(zJ2);
            }
        }
        return sb2.toString();
    }

    private boolean Ry(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list, boolean z10) {
        boolean z11;
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = jCVar.BOt().QlQ();
            String VgX = QlQ.VgX();
            if (TextUtils.equals(VgX, "flex") || (z10 && ((TextUtils.equals(QlQ.bi(), "flex") && TextUtils.equals(QlQ.VgX(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ.Ry.get(jCVar.BOt().tU()).intValue() == 7) || TextUtils.equals(VgX, "flex")))) {
                z11 = true;
                break;
            }
        }
        z11 = false;
        if (z11) {
            return true;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : list) {
            if (zJ(jCVar2)) {
                return true;
            }
        }
        return false;
    }

    private boolean zJ(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>> FtF;
        if (!jCVar.ACI() && TextUtils.equals(jCVar.BOt().QlQ().VgX(), "auto") && (FtF = jCVar.FtF()) != null && FtF.size() > 0) {
            if (FtF.size() == 1) {
                for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : FtF.get(0)) {
                    if (!tU(jCVar2)) {
                        return false;
                    }
                }
                return true;
            }
            for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list : FtF) {
                if (Ry(list, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void Ry(List<Ry> list, float f10, List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list2) {
        float f11 = 0.0f;
        for (Ry ry : list) {
            if (ry.tU) {
                f11 += ry.Ry;
            }
        }
        if (f11 > f10) {
            int i10 = 0;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (list.get(i11).tU && list2.get(i11).kp()) {
                    i10++;
                }
            }
            if (i10 > 0) {
                float ceil = (float) (Math.ceil(((f11 - f10) / i10) * 1000.0f) / 1000.0d);
                for (int i12 = 0; i12 < list2.size(); i12++) {
                    Ry ry2 = list.get(i12);
                    if (ry2.tU && list2.get(i12).kp()) {
                        ry2.Ry -= ceil;
                    }
                }
            }
        }
    }

    private void zJ(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.tU.remove(LbE(list));
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar : list) {
            LbE(jCVar);
        }
    }

    public void Ry() {
        this.zJ.clear();
        this.Ry.clear();
        this.tU.clear();
    }

    public zJ Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        return this.Ry.get(QlQ(jCVar));
    }

    public zJ Ry(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list) {
        return this.tU.get(LbE(list));
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, zJ zJVar) {
        this.Ry.put(QlQ(jCVar), zJVar);
    }

    private void Ry(List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> list, zJ zJVar) {
        this.tU.put(LbE(list), zJVar);
    }
}
