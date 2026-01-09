package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class pIU {
    public static ConcurrentHashMap<Integer, pIU> Ry = new ConcurrentHashMap<>();
    private String KN;
    private int LbE;
    private int QlQ;
    private String tU = "";
    private String zJ = "";

    private void KN() {
        this.tU = "";
        this.zJ = "";
        this.LbE = 0;
        this.QlQ = 0;
    }

    public int LbE() {
        return this.LbE;
    }

    public int QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.KN;
    }

    public String tU() {
        return this.tU;
    }

    public String zJ() {
        return this.zJ;
    }

    public static void zJ(int i10) {
        pIU piu;
        if (i10 == 0) {
            return;
        }
        if (Ry == null) {
            Ry = new ConcurrentHashMap<>();
        }
        if (!Ry.containsKey(Integer.valueOf(i10)) || (piu = Ry.get(Integer.valueOf(i10))) == null) {
            return;
        }
        piu.tU(1);
    }

    public void Ry(int i10) {
        this.LbE = i10;
    }

    public void tU(int i10) {
        this.QlQ = i10;
    }

    public static void tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null || TextUtils.isEmpty(vvVar.Cn())) {
            return;
        }
        Integer valueOf = Integer.valueOf(vvVar.UMT());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (Ry == null) {
            Ry = new ConcurrentHashMap<>();
        }
        pIU piu = Ry.containsKey(valueOf) ? Ry.get(valueOf) : null;
        if (piu == null) {
            piu = new pIU();
        }
        String Vr = vvVar.Vr();
        if (TextUtils.isEmpty(Vr) || !Vr.equals(piu.Ry())) {
            piu.KN();
            piu.Ry(vvVar);
            Ry.put(valueOf, piu);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar != null) {
            String Vr = vvVar.Vr();
            if (!TextUtils.isEmpty(Vr)) {
                this.KN = Vr;
            }
            String rn2 = vvVar.rn();
            if (TextUtils.isEmpty(rn2) && vvVar.OT()) {
                rn2 = vvVar.Sp().QM();
            }
            if (!TextUtils.isEmpty(rn2)) {
                String[] split = rn2.split("/");
                if (split.length >= 3) {
                    this.tU = split[2];
                }
            }
            if (vvVar.XXD() == null || TextUtils.isEmpty(vvVar.XXD().zJ())) {
                return;
            }
            this.zJ = vvVar.XXD().zJ();
        }
    }

    public static void zJ(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        pIU piu;
        if (vvVar == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(vvVar.UMT());
        if (valueOf.intValue() == 0) {
            return;
        }
        if (Ry == null) {
            Ry = new ConcurrentHashMap<>();
        }
        if (!Ry.containsKey(valueOf) || (piu = Ry.get(valueOf)) == null) {
            return;
        }
        piu.Ry(1);
    }
}
