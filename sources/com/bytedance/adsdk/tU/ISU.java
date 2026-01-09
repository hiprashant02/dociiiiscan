package com.bytedance.adsdk.tU;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
/* loaded from: classes.dex */
public class ISU {
    private float AC;
    private Ry ACI;
    private Rect BOt;
    private SparseArray<com.bytedance.adsdk.tU.zJ.LbE> ISU;
    private List<com.bytedance.adsdk.tU.zJ.KN> KN;
    private Map<String, BOt> LbE;
    private List<com.bytedance.adsdk.tU.zJ.zJ.QlQ> QM;
    private Map<String, com.bytedance.adsdk.tU.zJ.zJ> QlQ;
    private boolean fzd;
    private LongSparseArray<com.bytedance.adsdk.tU.zJ.zJ.QlQ> jC;
    private float jOT;
    private zJ pjf;
    private tU vv;
    private float yN;
    private Map<String, List<com.bytedance.adsdk.tU.zJ.zJ.QlQ>> zJ;
    private final ACI Ry = new ACI();
    private final HashSet<String> tU = new HashSet<>();

    /* renamed from: kj  reason: collision with root package name */
    private int f10576kj = 0;
    private String FtF = "";

    /* loaded from: classes.dex */
    public static class Ry {
        public JSONArray ISU;
        public String KN;
        public int LbE;
        public int QlQ;
        public int Ry;
        public Map<String, Object> tU;
        public Map<String, Object> zJ;
    }

    /* loaded from: classes.dex */
    public static class tU {
        public String Ry;
        public int[][] tU;
        public JSONArray zJ;
    }

    /* loaded from: classes.dex */
    public static class zJ {
        public JSONArray ISU;
        public String KN;
        public String LbE;
        public int[] QlQ;
        public int Ry;
        public String tU;
        public String zJ;
    }

    public float AC() {
        return this.yN;
    }

    public tU BOt() {
        return this.vv;
    }

    public float FtF() {
        return this.AC - this.jOT;
    }

    public float ISU() {
        return this.AC;
    }

    public float KN() {
        return this.jOT;
    }

    public Rect LbE() {
        return this.BOt;
    }

    public String QM() {
        return this.FtF;
    }

    public float QlQ() {
        return (FtF() / this.yN) * 1000.0f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void Ry(Rect rect, float f10, float f11, float f12, List<com.bytedance.adsdk.tU.zJ.zJ.QlQ> list, LongSparseArray<com.bytedance.adsdk.tU.zJ.zJ.QlQ> longSparseArray, Map<String, List<com.bytedance.adsdk.tU.zJ.zJ.QlQ>> map, Map<String, BOt> map2, SparseArray<com.bytedance.adsdk.tU.zJ.LbE> sparseArray, Map<String, com.bytedance.adsdk.tU.zJ.zJ> map3, List<com.bytedance.adsdk.tU.zJ.KN> list2, zJ zJVar, String str, Ry ry, tU tUVar) {
        this.BOt = rect;
        this.jOT = f10;
        this.AC = f11;
        this.yN = f12;
        this.QM = list;
        this.jC = longSparseArray;
        this.zJ = map;
        this.LbE = map2;
        this.ISU = sparseArray;
        this.QlQ = map3;
        this.KN = list2;
        this.pjf = zJVar;
        this.FtF = str;
        this.ACI = ry;
        this.vv = tUVar;
    }

    public SparseArray<com.bytedance.adsdk.tU.zJ.LbE> fzd() {
        return this.ISU;
    }

    public zJ jC() {
        return this.pjf;
    }

    public Ry jOT() {
        return this.ACI;
    }

    public Map<String, com.bytedance.adsdk.tU.zJ.zJ> kj() {
        return this.QlQ;
    }

    public Map<String, BOt> pjf() {
        return this.LbE;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int tU() {
        return this.f10576kj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        for (com.bytedance.adsdk.tU.zJ.zJ.QlQ qlQ : this.QM) {
            sb2.append(qlQ.Ry("\t"));
        }
        return sb2.toString();
    }

    public List<com.bytedance.adsdk.tU.zJ.zJ.QlQ> yN() {
        return this.QM;
    }

    public ACI zJ() {
        return this.Ry;
    }

    public void tU(boolean z10) {
        this.Ry.Ry(z10);
    }

    public com.bytedance.adsdk.tU.zJ.KN zJ(String str) {
        int size = this.KN.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.bytedance.adsdk.tU.zJ.KN kn2 = this.KN.get(i10);
            if (kn2.Ry(str)) {
                return kn2;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<com.bytedance.adsdk.tU.zJ.zJ.QlQ> tU(String str) {
        return this.zJ.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void Ry(String str) {
        this.tU.add(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void Ry(boolean z10) {
        this.fzd = z10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void Ry(int i10) {
        this.f10576kj += i10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean Ry() {
        return this.fzd;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public com.bytedance.adsdk.tU.zJ.zJ.QlQ Ry(long j10) {
        return this.jC.get(j10);
    }

    public float Ry(float f10) {
        return com.bytedance.adsdk.tU.KN.QlQ.Ry(this.jOT, this.AC, f10);
    }
}
