package com.bytedance.sdk.component.ISU.zJ;

import java.util.Map;
/* loaded from: classes.dex */
public class LbE {
    public boolean Ry = false;
    public boolean tU = true;
    public Map<String, Integer> zJ = null;
    public Map<String, String> LbE = null;
    public int QlQ = 10;
    public int KN = 1;
    public int ISU = 1;
    public int jC = 10;
    public int QM = 1;
    public int BOt = 1;
    public int jOT = 900;
    public int AC = 120;
    public String yN = null;
    public int fzd = 0;

    /* renamed from: kj  reason: collision with root package name */
    public long f10660kj = 0;

    public String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" localEnable: ");
        sb2.append(this.Ry);
        sb2.append(" probeEnable: ");
        sb2.append(this.tU);
        sb2.append(" hostFilter: ");
        Map<String, Integer> map = this.zJ;
        int i11 = 0;
        if (map != null) {
            i10 = map.size();
        } else {
            i10 = 0;
        }
        sb2.append(i10);
        sb2.append(" hostMap: ");
        Map<String, String> map2 = this.LbE;
        if (map2 != null) {
            i11 = map2.size();
        }
        sb2.append(i11);
        sb2.append(" reqTo: ");
        sb2.append(this.QlQ);
        sb2.append("#");
        sb2.append(this.KN);
        sb2.append("#");
        sb2.append(this.ISU);
        sb2.append(" reqErr: ");
        sb2.append(this.jC);
        sb2.append("#");
        sb2.append(this.QM);
        sb2.append("#");
        sb2.append(this.BOt);
        sb2.append(" updateInterval: ");
        sb2.append(this.jOT);
        sb2.append(" updateRandom: ");
        sb2.append(this.AC);
        sb2.append(" httpBlack: ");
        sb2.append(this.yN);
        return sb2.toString();
    }
}
