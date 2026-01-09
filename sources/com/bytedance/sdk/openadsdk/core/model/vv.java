package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.text.TextUtils;
import c4.b;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.List;
import java.util.Map;
import k4.a;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class vv {
    protected boolean Ry;
    public static final String zJ = a.a("_", new CharSequence[]{"is", xD.eJ()});
    public static final String LbE = a.a("_", new CharSequence[]{"is", xD.eJ(), "sample"});
    public static final String QlQ = a.a("_", new CharSequence[]{xD.eJ(), "strategy"});
    protected static int QM = 330;
    private long BOt = 0;
    protected boolean tU = false;
    protected boolean KN = com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry;
    protected int ISU = com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU;
    protected String jC = com.bytedance.sdk.openadsdk.pIU.Ry.zJ.zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private String AC;
        private String BOt;
        private String ISU;
        private String KN;
        private String LbE;
        private String QM;
        private String QlQ;
        private String Ry;
        private String fzd;
        private List<Integer> jC;
        private String jOT;
        private String tU;
        private String yN;
        private String zJ;

        public static com.bytedance.sdk.component.adexpress.Ry.zJ.LbE Ry(Ry ry, String str) {
            return com.bytedance.sdk.component.adexpress.Ry.zJ.LbE.Ry().Ry(ry.KN()).tU(ry.ISU()).zJ(ry.jC()).LbE(ry.QM()).QlQ(ry.QlQ()).KN(str);
        }

        public static com.bytedance.sdk.openadsdk.core.jOT.KN.Ry tU(Ry ry, String str) {
            return new com.bytedance.sdk.openadsdk.core.jOT.KN.Ry().Ry(ry.KN()).tU(ry.pjf()).zJ(ry.kj()).LbE(ry.FtF()).QlQ(str);
        }

        public String AC() {
            return this.jOT;
        }

        public String BOt() {
            return this.QlQ;
        }

        public String FtF() {
            return this.fzd;
        }

        public String ISU() {
            return this.tU;
        }

        public String KN() {
            return this.Ry;
        }

        public String LbE() {
            return this.QM;
        }

        public String QM() {
            return this.LbE;
        }

        public String QlQ() {
            return this.KN;
        }

        public boolean fzd() {
            if (!TextUtils.isEmpty(this.BOt) && this.BOt.equals("v3")) {
                return true;
            }
            return false;
        }

        public String jC() {
            return this.zJ;
        }

        public String jOT() {
            return this.ISU;
        }

        public String kj() {
            return this.AC;
        }

        public String pjf() {
            return this.yN;
        }

        public String yN() {
            return this.BOt;
        }

        public List<Integer> zJ() {
            return this.jC;
        }

        public void AC(String str) {
            this.yN = str;
        }

        public void BOt(String str) {
            this.BOt = str;
        }

        public void ISU(String str) {
            this.QlQ = str;
        }

        public void KN(String str) {
            this.LbE = str;
        }

        public void LbE(String str) {
            this.tU = str;
        }

        public void QM(String str) {
            this.jOT = str;
        }

        public void QlQ(String str) {
            this.zJ = str;
        }

        public void jC(String str) {
            this.ISU = str;
        }

        public void jOT(String str) {
            this.AC = str;
        }

        public void yN(String str) {
            this.fzd = str;
        }

        public void zJ(String str) {
            this.Ry = str;
        }

        public void tU(String str) {
            this.KN = str;
        }

        public void Ry(List<Integer> list) {
            this.jC = list;
        }

        public void Ry(String str) {
            this.QM = str;
        }
    }

    public vv() {
        this.Ry = false;
        this.Ry = com.bytedance.sdk.openadsdk.ri.Ry.Ry("is_new_playable", false);
    }

    private static double ISU(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    private static long KN(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public static boolean LbE(vv vvVar) {
        return (vvVar == null || vvVar.Jl() == null || vvVar.Jl().s() != 1) ? false : true;
    }

    public static boolean QlQ(vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        int wJ = vvVar.wJ();
        return vvVar.OT() || wJ == 5 || wJ == 15 || wJ == 50;
    }

    public abstract com.bytedance.sdk.openadsdk.pIU.Ry.tU AA();

    public abstract QlQ AC();

    public abstract void AC(int i10);

    public abstract void AC(String str);

    public abstract int ACI();

    public abstract void ACI(int i10);

    public abstract void ACI(String str);

    public abstract JSONObject AH();

    public abstract boolean AK();

    public abstract int ANN();

    public abstract int APM();

    public abstract boolean BJ();

    public abstract ACI BOt();

    public abstract void BOt(int i10);

    public abstract void BOt(String str);

    public abstract void BOt(boolean z10);

    public abstract String Bgz();

    public abstract boolean Bi();

    public abstract JSONObject CD();

    public abstract String Cn();

    public abstract Map<String, Object> Cps();

    public abstract int DL();

    public abstract yN Dct();

    public abstract int EGJ();

    public abstract kj FBi();

    public abstract String FGr();

    public abstract String FIK();

    public abstract String FKK();

    public abstract boolean FQj();

    public abstract pIU FtF();

    public abstract void FtF(int i10);

    public abstract void FtF(String str);

    public abstract String Fyd();

    public abstract String Gn(String str);

    public abstract void Gn(int i10);

    public abstract boolean Gn();

    public abstract boolean GzA();

    public abstract String HPA();

    public abstract int HVo();

    public abstract String ISU();

    public abstract void ISU(int i10);

    public abstract void ISU(String str);

    public abstract void ISU(boolean z10);

    public abstract int IYK();

    public abstract kp JEU();

    public abstract String Jg();

    public abstract boolean JjF();

    public abstract b Jl();

    public abstract void Jl(int i10);

    public abstract int KMP();

    public abstract void KN(int i10);

    public abstract void KN(String str);

    public abstract void KN(boolean z10);

    public abstract boolean KN();

    public abstract boolean KR();

    public abstract float Kk();

    public abstract long Kuk();

    public abstract boolean LG();

    public abstract String LM();

    public abstract void LbE(int i10);

    public abstract void LbE(JSONObject jSONObject);

    public abstract void LbE(boolean z10);

    public abstract com.bytedance.sdk.openadsdk.core.jOT.KN.Ry LlD();

    public abstract boolean LqB();

    public abstract int MC();

    public abstract void MC(int i10);

    public abstract AdSlot MSB();

    public abstract void MSB(int i10);

    public abstract String My();

    public abstract void NpP(int i10);

    public abstract boolean NpP();

    public abstract boolean OT();

    public abstract String OgT();

    public abstract int PH();

    public abstract boolean Pcd();

    public abstract void QM(int i10);

    public abstract void QM(String str);

    public abstract void QM(boolean z10);

    public boolean QM() {
        return (TextUtils.isEmpty(ISU()) || TextUtils.isEmpty(jC())) ? false : true;
    }

    public abstract JSONObject Qd();

    public abstract void QlQ(int i10);

    public abstract void QlQ(String str);

    public abstract void QlQ(JSONObject jSONObject);

    public abstract void QlQ(boolean z10);

    public abstract boolean QlQ();

    public abstract int RBl();

    public String Ry() {
        return him() == 7 ? "rewarded_video" : "fullscreen_interstitial_ad";
    }

    public abstract void Ry(double d10);

    public abstract void Ry(float f10);

    public abstract void Ry(int i10);

    public abstract void Ry(int i10, int i11);

    public abstract void Ry(b bVar);

    public abstract void Ry(AdSlot adSlot);

    public abstract void Ry(FilterWord filterWord);

    public abstract void Ry(com.bytedance.sdk.openadsdk.core.AC.Ry ry);

    public abstract void Ry(com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry);

    public abstract void Ry(AC ac2);

    public abstract void Ry(ACI aci);

    public abstract void Ry(LbE lbE);

    public abstract void Ry(QM qm2);

    public abstract void Ry(QlQ qlQ);

    public abstract void Ry(jOT jot);

    public abstract void Ry(kj kjVar);

    public abstract void Ry(kp kpVar);

    public abstract void Ry(pIU piu);

    public abstract void Ry(pjf pjfVar);

    public abstract void Ry(utO uto);

    public abstract void Ry(Ry ry);

    public abstract void Ry(yN yNVar);

    public abstract void Ry(zJ zJVar);

    public abstract void Ry(com.bytedance.sdk.openadsdk.pIU.Ry.tU tUVar);

    public abstract void Ry(Map<String, Object> map);

    public abstract void Ry(boolean z10);

    public abstract List<FilterWord> SaP();

    public abstract com.bytedance.sdk.openadsdk.core.AC.Ry Sp();

    public abstract boolean TD();

    public abstract com.bytedance.sdk.openadsdk.core.jOT.KN.Ry UDz();

    public abstract int UMT();

    public abstract List<String> Un();

    public abstract int VgX();

    public abstract void VgX(int i10);

    public abstract void VgX(String str);

    public abstract boolean Vm();

    public abstract String Vr();

    public abstract List<String> WI();

    public abstract int XJ();

    public abstract int XQ();

    public abstract zJ XXD();

    public abstract void XqX();

    public abstract String YHl();

    public abstract JSONObject YUj();

    public abstract long Ya();

    public abstract double Yd();

    public abstract int YrO();

    public abstract void YrO(int i10);

    public abstract List<String> ZRY();

    public abstract void ZU();

    public abstract void aY();

    public abstract int aaW();

    public abstract boolean ai();

    public abstract jOT akK();

    public abstract int bB();

    public abstract int bi();

    public abstract void bi(int i10);

    public abstract void bi(String str);

    public abstract utO cD();

    public abstract void cD(int i10);

    public abstract Ry cm();

    public abstract void cm(int i10);

    public abstract boolean eB();

    public abstract int eJ();

    public abstract void eJ(int i10);

    public abstract void eJ(String str);

    public abstract List<kj> fEc();

    public abstract boolean fS();

    public abstract int fzd();

    public abstract void fzd(int i10);

    public abstract void fzd(String str);

    public abstract int gM();

    public abstract void gM(int i10);

    public abstract boolean gf();

    public abstract int him();

    public abstract boolean hru();

    public abstract MSB iVw();

    public abstract int ib();

    public abstract int il();

    public abstract String iy();

    public abstract void iy(int i10);

    public abstract void iy(String str);

    public abstract String jC();

    public abstract void jC(int i10);

    public abstract void jC(String str);

    public abstract void jC(boolean z10);

    public abstract boolean jIj();

    public abstract String jM();

    public abstract pjf jOT();

    public abstract void jOT(int i10);

    public abstract void jOT(String str);

    public abstract void jOT(boolean z10);

    public abstract void jw();

    public abstract int kV();

    public abstract void kV(int i10);

    public abstract String ka();

    public abstract com.bytedance.sdk.component.QM.tU.Ry kf();

    public abstract int kj();

    public abstract void kj(int i10);

    public abstract void kj(String str);

    public abstract String kp();

    public abstract void kp(int i10);

    public abstract void kp(String str);

    public abstract boolean mG();

    public abstract int mKs();

    public abstract JSONObject mPR();

    public abstract String mUB();

    public abstract b mn();

    public abstract boolean muP();

    public abstract boolean nDo();

    public abstract int nd();

    public abstract boolean np();

    public abstract boolean nvZ();

    public abstract boolean oMC();

    public abstract int pIU();

    public abstract void pIU(int i10);

    public abstract void pIU(String str);

    public abstract kj pNK();

    public abstract long pjf();

    public abstract void pjf(int i10);

    public abstract void pjf(String str);

    public abstract int pl();

    public abstract boolean poV();

    public abstract void pz();

    public abstract int qH();

    public abstract boolean qOv();

    public abstract QM qi();

    public abstract void qi(int i10);

    public abstract boolean qm();

    public abstract int qv();

    public abstract void qv(int i10);

    public abstract void qv(String str);

    public abstract long rEZ();

    public abstract boolean rbi();

    public abstract int ri();

    public abstract void ri(int i10);

    public abstract void ri(String str);

    public abstract String rn();

    public abstract boolean sA();

    public abstract String sI();

    public abstract b tI();

    public abstract void tU(double d10);

    public abstract void tU(int i10);

    public abstract void tU(long j10);

    public abstract void tU(b bVar);

    public abstract void tU(com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry);

    public abstract void tU(kj kjVar);

    public abstract void tU(JSONObject jSONObject);

    public abstract void tU(boolean z10);

    public boolean tU() {
        int ACI = ACI();
        return (qv() != 2 || ACI == 5 || ACI == 6 || ACI == 19 || ACI == 12) ? false : true;
    }

    public abstract boolean thC();

    public abstract String uV();

    public abstract void uV(int i10);

    public abstract boolean uW();

    public abstract int utO();

    public abstract void utO(int i10);

    public abstract void utO(String str);

    public abstract String vIB();

    public abstract int vv();

    public abstract void vv(int i10);

    public abstract void vv(String str);

    public abstract int wJ();

    public abstract int wU();

    public abstract void wb(int i10);

    public abstract boolean wb();

    public abstract String ww();

    public abstract boolean wz();

    public abstract int xD();

    public abstract void xD(int i10);

    public abstract int xcC();

    public abstract boolean yBS();

    public abstract LbE yN();

    public abstract void yN(int i10);

    public abstract void yN(String str);

    public long zJ() {
        return this.BOt;
    }

    public abstract void zJ(int i10);

    public abstract void zJ(long j10);

    public abstract void zJ(b bVar);

    public abstract void zJ(kj kjVar);

    public abstract void zJ(JSONObject jSONObject);

    public abstract void zJ(boolean z10);

    public abstract int zX();

    public static boolean KN(vv vvVar) {
        Object obj;
        if (vvVar == null) {
            return false;
        }
        try {
            Map<String, Object> Cps = vvVar.Cps();
            if (Cps == null || (obj = Cps.get(TTAdConstant.SDK_BIDDING_TYPE)) == null) {
                return false;
            }
            return 2 == Integer.parseInt(obj.toString());
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", th2.getMessage());
            return false;
        }
    }

    public static boolean zJ(vv vvVar) {
        return (vvVar == null || vvVar.Jl() == null || vvVar.Jl().k() != 7 || pIU.ISU(vvVar)) ? false : true;
    }

    public void Ry(long j10) {
        this.BOt = j10;
    }

    public static int LbE(String str) {
        return Ry(zJ(str));
    }

    public static boolean Ry(vv vvVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (Ry(vvVar) || z13 || vvVar == null || vvVar.Jl() == null || TextUtils.isEmpty(vvVar.Jl().a())) {
            return false;
        }
        return zJ(vvVar) ? z12 : (vvVar.Jl() == null || vvVar.Jl().s() != 1) ? z10 : z11;
    }

    public static boolean tU(vv vvVar) {
        return (Ry(vvVar) || zJ(vvVar)) ? false : true;
    }

    public static JSONObject zJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", e10.getMessage());
            }
        }
        return null;
    }

    public static vv LbE() {
        return new qv();
    }

    public static double tU(String str) {
        return ISU(zJ(str));
    }

    public static String tU(Context context, vv vvVar) {
        if (context != null && vvVar != null) {
            try {
                if (vvVar.HVo() == 8 || vvVar.AC().Ry()) {
                    String Ry2 = com.bytedance.sdk.openadsdk.core.act.Ry.Ry(context);
                    if (TextUtils.isEmpty(Ry2)) {
                        return null;
                    }
                    return Ry2;
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", th2.getMessage());
            }
        }
        return null;
    }

    public static boolean Ry(vv vvVar) {
        return (vvVar == null || vvVar.Jl() == null || vvVar.Jl().k() != 1) ? false : true;
    }

    public static com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry(String str, vv vvVar) {
        vvVar.xD(0);
        int mKs = vvVar.mKs();
        int i10 = 3;
        if (mKs == 3) {
            i10 = 4;
        } else if (mKs == 7) {
            i10 = 1;
        } else if (mKs == 8) {
            i10 = 2;
        }
        return new com.bytedance.sdk.openadsdk.core.yN.Ry.tU(str, vvVar.mn(), vvVar.tI(), vvVar.XJ(), vvVar.nd(), i10);
    }

    public static long Ry(String str) {
        return KN(zJ(str));
    }

    public static int Ry(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static String Ry(Context context, vv vvVar) {
        if (context == null || vvVar == null || !((vvVar.mKs() == 8 || vvVar.mKs() == 7) && vvVar.NpP())) {
            return null;
        }
        String tU = tU(context, vvVar);
        if (TextUtils.isEmpty(tU) || com.bytedance.sdk.openadsdk.core.act.Ry.Ry() != 1) {
            return null;
        }
        return tU;
    }
}
