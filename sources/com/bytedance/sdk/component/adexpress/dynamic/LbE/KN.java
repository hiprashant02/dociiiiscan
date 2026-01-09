package com.bytedance.sdk.component.adexpress.dynamic.LbE;

import com.box.androidsdk.content.models.BoxOrder;
import com.ironsource.b9;
import com.ironsource.cc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN {
    private double AC;
    private String ACI;
    private int AH;
    private String ANN;
    private int APM;
    private float BOt;
    private int CD;
    private String Cn;
    private int Cps;
    private boolean DL;
    private String Dct;
    private boolean FBi;
    private String FGr;
    private int FKK;
    private int FQj;
    private String FtF;
    private boolean Fyd;
    private boolean Gn;
    private boolean GzA;
    private int HVo;
    private float ISU;
    private boolean IYK;
    private JSONObject JjF;
    private int Jl;
    private float KN;
    private int Kk;
    private int Kuk;
    private int LM;
    private float LbE;
    private int MC;
    private String MSB;
    private int NpP;
    private String OT;
    private int OgT;
    private JSONObject PH;
    private float QM;
    private boolean Qd;
    private boolean QlQ;
    private int RBl;
    private float Ry;
    private int SaP;
    private boolean Sp;
    private int TD;
    private int Un;
    private int VgX;
    private JSONObject WI;
    private int XJ;
    private int XXD;
    private int XqX;
    private long YHl = -1;
    private int YUj;
    private double YrO;
    private boolean ZRY;
    private String akK;
    private boolean bB;

    /* renamed from: bi  reason: collision with root package name */
    private double f10693bi;
    private int cD;

    /* renamed from: cm  reason: collision with root package name */
    private int f10694cm;
    private String eJ;
    private boolean fEc;
    private List<Ry> fS;
    private String fzd;
    private String gM;

    /* renamed from: ib  reason: collision with root package name */
    private JSONObject f10695ib;

    /* renamed from: il  reason: collision with root package name */
    private int f10696il;
    private double iy;
    private float jC;
    private int jM;
    private double jOT;
    private String kV;

    /* renamed from: ka  reason: collision with root package name */
    private int f10697ka;

    /* renamed from: kf  reason: collision with root package name */
    private int f10698kf;

    /* renamed from: kj  reason: collision with root package name */
    private String f10699kj;

    /* renamed from: kp  reason: collision with root package name */
    private String f10700kp;

    /* renamed from: mn  reason: collision with root package name */
    private String f10701mn;
    private boolean muP;

    /* renamed from: nd  reason: collision with root package name */
    private int f10702nd;
    private double np;
    private boolean nvZ;
    private String pIU;
    private boolean pNK;
    private String pjf;
    private String poV;
    private String qH;

    /* renamed from: qi  reason: collision with root package name */
    private String f10703qi;
    private String qv;

    /* renamed from: ri  reason: collision with root package name */
    private String f10704ri;

    /* renamed from: rn  reason: collision with root package name */
    private boolean f10705rn;
    private int sI;
    private String tI;
    private float tU;
    private boolean uV;
    private int utO;
    private int vIB;
    private String vv;
    private boolean wJ;

    /* renamed from: wb  reason: collision with root package name */
    private int f10706wb;
    private String wz;
    private String xD;
    private int xcC;
    private String yN;
    private float zJ;

    public static KN Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        KN kn2 = new KN();
        kn2.tU(jSONObject.optString("adType", "embeded"));
        kn2.kj(jSONObject.optString("clickArea", "creative"));
        kn2.pjf(jSONObject.optString("clickTigger", "click"));
        kn2.zJ(jSONObject.optString("fontFamily", "PingFangSC"));
        kn2.LbE(jSONObject.optString("textAlign", "left"));
        kn2.QlQ(jSONObject.optString(b9.h.S, "#999999"));
        kn2.KN(jSONObject.optString("bgColor", b9.h.T));
        kn2.ISU(jSONObject.optString("bgImgUrl", ""));
        kn2.VgX(jSONObject.optString("bgImgData", ""));
        kn2.jC(jSONObject.optString("borderColor", "#000000"));
        kn2.QM(jSONObject.optString("borderStyle", "solid"));
        kn2.BOt(jSONObject.optString("heightMode", "auto"));
        kn2.jOT(jSONObject.optString("widthMode", "fixed"));
        kn2.AC(jSONObject.optString("interactText", ""));
        kn2.zJ(jSONObject.optBoolean("isShowBgControl", false));
        kn2.yN(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            kn2.ISU(optJSONObject.optInt("translateY", 0));
            kn2.jC(optJSONObject.optInt("translateX", 0));
            kn2.LbE(optJSONObject.optDouble("scaleX", 0.0d));
            kn2.QlQ(optJSONObject.optDouble("scaleY", 0.0d));
        }
        kn2.fzd(jSONObject.optString("interactType", ""));
        kn2.QlQ(jSONObject.optInt("interactSlideDirection", -1));
        kn2.FtF(jSONObject.optString("justifyHorizontal", "space-around"));
        kn2.ACI(jSONObject.optString("justifyVertical", "flex-start"));
        kn2.tU(jSONObject.optDouble("timingStart"));
        kn2.zJ(jSONObject.optDouble("timingEnd"));
        kn2.LbE((float) jSONObject.optDouble("width", 0.0d));
        kn2.zJ((float) jSONObject.optDouble("height", 0.0d));
        kn2.Ry((float) jSONObject.optDouble("borderRadius", 0.0d));
        kn2.tU((float) jSONObject.optDouble("borderSize", 0.0d));
        kn2.tU(jSONObject.optBoolean("interactValidate", false));
        kn2.QM((float) jSONObject.optDouble("fontSize", 0.0d));
        kn2.QlQ((float) jSONObject.optDouble("paddingBottom", 0.0d));
        kn2.KN((float) jSONObject.optDouble("paddingLeft", 0.0d));
        kn2.ISU((float) jSONObject.optDouble("paddingRight", 0.0d));
        kn2.jC((float) jSONObject.optDouble("paddingTop", 0.0d));
        kn2.LbE(jSONObject.optBoolean("lineFeed", false));
        kn2.QM(jSONObject.optInt("lineCount", 0));
        kn2.KN(jSONObject.optDouble("lineHeight", 1.2d));
        kn2.fzd(jSONObject.optInt("letterSpacing", 0));
        kn2.QlQ(jSONObject.optBoolean("isDataFixed", false));
        kn2.kj(jSONObject.optInt("fontWeight"));
        kn2.KN(jSONObject.optBoolean("lineLimit"));
        kn2.pjf(jSONObject.optInt(b9.h.L));
        kn2.vv(jSONObject.optString("align"));
        kn2.ISU(jSONObject.optBoolean("useLeft"));
        kn2.jC(jSONObject.optBoolean("useRight"));
        kn2.QM(jSONObject.optBoolean("useTop"));
        kn2.BOt(jSONObject.optBoolean("useBottom"));
        kn2.ri(jSONObject.optString("data"));
        kn2.tU(jSONObject.optJSONObject("i18n"));
        kn2.AC(jSONObject.optInt("marginLeft"));
        kn2.yN(jSONObject.optInt("marginRight"));
        kn2.BOt(jSONObject.optInt("marginTop"));
        kn2.jOT(jSONObject.optInt("marginBottom"));
        kn2.FtF(jSONObject.optInt("tagMaxCount"));
        kn2.jOT(jSONObject.optBoolean("allowTextFlow"));
        kn2.ACI(jSONObject.optInt("textFlowType"));
        kn2.vv(jSONObject.optInt("textFlowDuration"));
        kn2.ri(jSONObject.optInt("left"));
        kn2.eJ(jSONObject.optInt("right"));
        kn2.kp(jSONObject.optInt("top"));
        kn2.pIU(jSONObject.optInt("bottom"));
        kn2.eJ(jSONObject.optString("alignItems", "flex-start"));
        kn2.kp(jSONObject.optString(BoxOrder.FIELD_DIRECTION, ""));
        kn2.Ry(jSONObject.optBoolean("loop", false));
        kn2.qv(jSONObject.optInt("zIndex"));
        kn2.iy(jSONObject.optInt("interactVisibleTime"));
        kn2.Gn(jSONObject.optInt("interactHiddenTime"));
        kn2.yN(jSONObject.optBoolean("interactEnableMask"));
        kn2.fzd(jSONObject.optBoolean("interactWontHide"));
        kn2.Ry(jSONObject.optString("bgGradient"));
        kn2.kV(jSONObject.optInt("areaType"));
        kn2.qi(jSONObject.optInt("interactSlideThreshold", 0));
        kn2.uV(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.LbE.tU() ? 0 : 120));
        kn2.ACI(jSONObject.optBoolean("openPlayableLandingPage", false));
        kn2.zJ(jSONObject.optJSONObject("video"));
        kn2.LbE(jSONObject.optJSONObject("image"));
        kn2.MSB(jSONObject.optInt("borderShadowExtent"));
        kn2.kj(jSONObject.optBoolean("bgGauseBlur"));
        kn2.xD(jSONObject.optInt("bgGauseBlurRadius"));
        kn2.pjf(jSONObject.optBoolean("showTimeProgress", false));
        kn2.FtF(jSONObject.optBoolean("showPlayButton", false));
        kn2.Ry(jSONObject.optDouble("bgColorCg", 0.0d));
        kn2.KN(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        kn2.tU(jSONObject.optInt("borderTopLeftRadius", 0));
        kn2.Ry(jSONObject.optInt("borderTopRightRadius", 0));
        kn2.LbE(jSONObject.optInt("borderBottomLeftRadius", 0));
        kn2.zJ(jSONObject.optInt("borderBottomRightRadius", 0));
        kn2.QlQ(jSONObject.optJSONObject("interactI18n"));
        kn2.qv(jSONObject.optString("imageObjectFit"));
        kn2.Gn(jSONObject.optString("interactTitle"));
        kn2.gM(jSONObject.optInt("interactTextPositionTop"));
        kn2.pIU(jSONObject.optString("imageLottieTosPath"));
        kn2.AC(jSONObject.optBoolean("animationsLoop"));
        kn2.utO(jSONObject.optInt("lottieAppNameMaxLength"));
        kn2.bi(jSONObject.optInt("lottieAdDescMaxLength"));
        kn2.VgX(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("animations");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                    Ry ry = new Ry();
                    ry.zJ(jSONObject2.optString("animationType"));
                    ry.Ry(jSONObject2.optDouble("animationDuration"));
                    ry.tU(jSONObject2.optDouble("animationScaleX"));
                    ry.zJ(jSONObject2.optDouble("animationScaleY"));
                    ry.LbE(jSONObject2.optString("animationTimeFunction"));
                    ry.LbE(jSONObject2.optDouble("animationDelay"));
                    ry.KN(jSONObject2.optInt("animationIterationCount"));
                    ry.QlQ(jSONObject2.optString("animationDirection"));
                    ry.QlQ(jSONObject2.optDouble("animationInterval"));
                    ry.Ry(jSONObject2.optInt("animationBorderWidth"));
                    ry.Ry(jSONObject2.optLong(b9.h.W));
                    ry.tU(jSONObject2.optInt("animationEffectWidth"));
                    ry.zJ(jSONObject2.optInt("animationSwing", 1));
                    ry.LbE(jSONObject2.optInt("animationTranslateX"));
                    ry.QlQ(jSONObject2.optInt("animationTranslateY"));
                    ry.tU(jSONObject2.optString("animationRippleBackgroundColor"));
                    ry.Ry(jSONObject2.optString("animationScaleDirection"));
                    ry.ISU(jSONObject2.optInt("animationFadeStart"));
                    ry.jC(jSONObject2.optInt("animationFadeEnd"));
                    ry.KN(jSONObject2.optString("animationFillMode"));
                    ry.QM(jSONObject2.optInt("animationBounceHeight"));
                    if (kn2.vv() > 0.0d) {
                        ry.LbE(ry.fzd() + kn2.vv());
                    }
                    arrayList.add(ry);
                }
                kn2.Ry(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                kn2.utO(jSONObject.optString("triggerSlideDirection", "0"));
                kn2.Ry(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception unused) {
        }
        return kn2;
    }

    private void VgX(String str) {
        this.ANN = str;
    }

    public float AC() {
        return this.tU;
    }

    public float ACI() {
        return this.BOt;
    }

    public boolean AH() {
        return this.muP;
    }

    public int APM() {
        return this.YUj;
    }

    public String BOt() {
        return this.poV;
    }

    public int CD() {
        return this.SaP;
    }

    public int Cn() {
        return this.OgT;
    }

    public String Cps() {
        return this.Cn;
    }

    public JSONObject DL() {
        return this.PH;
    }

    public boolean Dct() {
        return this.bB;
    }

    public int FBi() {
        return this.Jl;
    }

    public int FGr() {
        return this.FQj;
    }

    public JSONObject FKK() {
        return this.WI;
    }

    public int FQj() {
        return this.cD;
    }

    public float FtF() {
        return this.QM;
    }

    public int Fyd() {
        return this.MC;
    }

    public String Gn() {
        return this.ANN;
    }

    public int GzA() {
        return this.f10698kf;
    }

    public int HVo() {
        return this.f10694cm;
    }

    public int ISU() {
        return this.RBl;
    }

    public String IYK() {
        return this.OT;
    }

    public int JjF() {
        return this.Cps;
    }

    public int Jl() {
        return this.NpP;
    }

    public JSONObject KN() {
        return this.JjF;
    }

    public String Kk() {
        return this.Dct;
    }

    public int Kuk() {
        return this.XXD;
    }

    public int LM() {
        return this.jM;
    }

    public int LbE() {
        return this.TD;
    }

    public String MC() {
        return this.kV;
    }

    public int MSB() {
        return this.VgX;
    }

    public String NpP() {
        return this.gM;
    }

    public List<Ry> OT() {
        return this.fS;
    }

    public boolean OgT() {
        return this.fEc;
    }

    public String PH() {
        return this.wz;
    }

    public int QM() {
        return this.vIB;
    }

    public int Qd() {
        return this.XJ;
    }

    public int QlQ() {
        return this.XqX;
    }

    public int RBl() {
        return this.APM;
    }

    public int SaP() {
        return this.FKK;
    }

    public int Sp() {
        List<Ry> list = this.fS;
        if (list != null) {
            for (Ry ry : list) {
                if ("translate".equals(ry.QM()) && ry.ISU() < 0) {
                    return -ry.ISU();
                }
            }
            return 0;
        }
        return 0;
    }

    public int TD() {
        return this.Kk;
    }

    public boolean Un() {
        return this.FBi;
    }

    public String WI() {
        return this.qH;
    }

    public void XJ() {
        Ry(this, this.f10695ib);
    }

    public boolean XXD() {
        return this.ZRY;
    }

    public boolean XqX() {
        return this.GzA;
    }

    public int YUj() {
        return this.f10702nd;
    }

    public boolean YrO() {
        return this.uV;
    }

    public boolean ZRY() {
        return this.pNK;
    }

    public int akK() {
        return this.f10697ka;
    }

    public boolean bB() {
        return this.IYK;
    }

    public String bi() {
        return this.f10700kp;
    }

    public String cD() {
        return this.xD;
    }

    public String cm() {
        return this.f10703qi;
    }

    public String eJ() {
        return this.f10699kj;
    }

    public boolean fEc() {
        return this.nvZ;
    }

    public String fS() {
        return this.akK;
    }

    public float fzd() {
        return this.KN;
    }

    public String gM() {
        return this.qv;
    }

    public boolean ib() {
        return this.Sp;
    }

    public int il() {
        return this.LM;
    }

    public String iy() {
        return this.pIU;
    }

    public double jC() {
        return this.np;
    }

    public int jM() {
        return this.Un;
    }

    public float jOT() {
        return this.Ry;
    }

    public boolean kV() {
        return this.Gn;
    }

    public boolean ka() {
        return this.f10705rn;
    }

    public String kf() {
        return this.f10701mn;
    }

    public float kj() {
        return this.ISU;
    }

    public String kp() {
        return this.pjf;
    }

    public String mn() {
        return this.tI;
    }

    public boolean muP() {
        return this.DL;
    }

    public void nd() {
        Ry(this, this.PH);
    }

    public int np() {
        return this.Kuk;
    }

    public int nvZ() {
        return this.f10706wb;
    }

    public String pIU() {
        return this.FtF;
    }

    public boolean pNK() {
        return this.Fyd;
    }

    public float pjf() {
        return this.jC;
    }

    public double qH() {
        return this.YrO;
    }

    public int qi() {
        return this.utO;
    }

    public String qv() {
        return this.ACI;
    }

    public double ri() {
        return this.AC;
    }

    public int rn() {
        return this.HVo;
    }

    public String sI() {
        return this.FGr;
    }

    public long tI() {
        return this.YHl;
    }

    public int tU() {
        return this.xcC;
    }

    public double uV() {
        return this.iy;
    }

    public String utO() {
        return this.vv;
    }

    public int vIB() {
        return this.CD;
    }

    public double vv() {
        return this.jOT;
    }

    public int wJ() {
        return this.sI;
    }

    public String wb() {
        return this.MSB;
    }

    public boolean wz() {
        return this.Qd;
    }

    public double xD() {
        return this.f10693bi;
    }

    public int xcC() {
        return this.f10696il;
    }

    public boolean yN() {
        return this.QlQ;
    }

    public int zJ() {
        return this.AH;
    }

    public void AC(String str) {
        this.pIU = str;
    }

    public void ACI(String str) {
        this.xD = str;
    }

    public void BOt(String str) {
        this.eJ = str;
    }

    public void FtF(String str) {
        this.MSB = str;
    }

    public void Gn(int i10) {
        this.LM = i10;
    }

    public void ISU(float f10) {
        this.jC = f10;
    }

    public void KN(int i10) {
        this.vIB = i10;
    }

    public void LbE(int i10) {
        this.XqX = i10;
    }

    public void MSB(int i10) {
        this.f10696il = i10;
    }

    public void QM(float f10) {
        this.BOt = f10;
    }

    public void QlQ(int i10) {
        this.RBl = i10;
    }

    public String VgX() {
        return this.eJ;
    }

    public void bi(int i10) {
        this.f10702nd = i10;
    }

    public void eJ(int i10) {
        this.FKK = i10;
    }

    public void fzd(String str) {
        this.gM = str;
    }

    public void gM(int i10) {
        this.APM = i10;
    }

    public void iy(int i10) {
        this.Kuk = i10;
    }

    public void jC(float f10) {
        this.QM = f10;
    }

    public void jOT(String str) {
        this.f10700kp = str;
    }

    public void kV(int i10) {
        this.Cps = i10;
    }

    public void kj(String str) {
        this.kV = str;
    }

    public void kp(int i10) {
        this.jM = i10;
    }

    public void pIU(int i10) {
        this.XXD = i10;
    }

    public void pjf(String str) {
        this.f10703qi = str;
    }

    public void qi(int i10) {
        this.CD = i10;
    }

    public void qv(int i10) {
        this.SaP = i10;
    }

    public void ri(String str) {
        this.FGr = str;
    }

    public void tU(int i10) {
        this.AH = i10;
    }

    public void uV(int i10) {
        this.YUj = i10;
    }

    public void utO(int i10) {
        this.f10698kf = i10;
    }

    public void vv(String str) {
        this.qH = str;
    }

    public void xD(int i10) {
        this.Kk = i10;
    }

    public void yN(String str) {
        this.qv = str;
    }

    public void zJ(int i10) {
        this.TD = i10;
    }

    public void AC(int i10) {
        this.f10706wb = i10;
    }

    public void ACI(int i10) {
        this.f10697ka = i10;
    }

    public void BOt(int i10) {
        this.MC = i10;
    }

    public void FtF(int i10) {
        this.Un = i10;
    }

    public void Gn(String str) {
        this.f10701mn = str;
    }

    public void ISU(String str) {
        this.ACI = str;
    }

    public void KN(float f10) {
        this.ISU = f10;
    }

    public void LbE(float f10) {
        this.LbE = f10;
    }

    public void QM(String str) {
        this.f10704ri = str;
    }

    public void QlQ(float f10) {
        this.KN = f10;
    }

    public void VgX(int i10) {
        this.XJ = i10;
    }

    public void eJ(String str) {
        this.akK = str;
    }

    public void fzd(int i10) {
        this.Jl = i10;
    }

    public void jC(String str) {
        this.vv = str;
    }

    public void jOT(int i10) {
        this.f10694cm = i10;
    }

    public void kj(int i10) {
        this.HVo = i10;
    }

    public void kp(String str) {
        this.Cn = str;
    }

    public void pIU(String str) {
        this.Dct = str;
    }

    public void pjf(int i10) {
        this.FQj = i10;
    }

    public void qv(String str) {
        this.wz = str;
    }

    public void ri(int i10) {
        this.sI = i10;
    }

    public void tU(float f10) {
        this.tU = f10;
    }

    public void utO(String str) {
        this.tI = str;
    }

    public void vv(int i10) {
        this.OgT = i10;
    }

    public void yN(int i10) {
        this.cD = i10;
    }

    public void zJ(float f10) {
        this.zJ = f10;
    }

    public void AC(boolean z10) {
        this.DL = z10;
    }

    public void ACI(boolean z10) {
        this.bB = z10;
    }

    public void BOt(boolean z10) {
        this.fEc = z10;
    }

    public void FtF(boolean z10) {
        this.Qd = z10;
    }

    public void ISU(int i10) {
        this.utO = i10;
    }

    public void KN(String str) {
        this.FtF = str;
    }

    public void LbE(String str) {
        this.f10699kj = str;
    }

    public void QM(int i10) {
        this.NpP = i10;
    }

    public void QlQ(String str) {
        this.pjf = str;
    }

    public void fzd(boolean z10) {
        this.Sp = z10;
    }

    public void jC(int i10) {
        this.VgX = i10;
    }

    public void jOT(boolean z10) {
        this.ZRY = z10;
    }

    public void kj(boolean z10) {
        this.muP = z10;
    }

    public void pjf(boolean z10) {
        this.GzA = z10;
    }

    public void tU(boolean z10) {
        this.QlQ = z10;
    }

    public void yN(boolean z10) {
        this.IYK = z10;
    }

    public void zJ(double d10) {
        this.AC = d10;
    }

    public void ISU(boolean z10) {
        this.FBi = z10;
    }

    public void KN(double d10) {
        this.YrO = d10;
    }

    public void LbE(double d10) {
        this.f10693bi = d10;
    }

    public void QM(boolean z10) {
        this.f10705rn = z10;
    }

    public void QlQ(double d10) {
        this.iy = d10;
    }

    public void jC(boolean z10) {
        this.pNK = z10;
    }

    public void tU(double d10) {
        this.jOT = d10;
    }

    public void zJ(String str) {
        this.fzd = str;
    }

    public void KN(boolean z10) {
        this.nvZ = z10;
    }

    public void LbE(boolean z10) {
        this.uV = z10;
    }

    public void QlQ(boolean z10) {
        this.Fyd = z10;
    }

    public void tU(String str) {
        this.yN = str;
    }

    public void zJ(boolean z10) {
        this.Gn = z10;
    }

    public void LbE(JSONObject jSONObject) {
        this.PH = jSONObject;
    }

    public void QlQ(JSONObject jSONObject) {
        this.JjF = jSONObject;
    }

    public void tU(JSONObject jSONObject) {
        this.WI = jSONObject;
    }

    public void zJ(JSONObject jSONObject) {
        this.f10695ib = jSONObject;
    }

    public boolean Ry() {
        return this.wJ;
    }

    public void Ry(boolean z10) {
        this.wJ = z10;
    }

    public void Ry(int i10) {
        this.xcC = i10;
    }

    public void Ry(double d10) {
        this.np = d10;
    }

    public void Ry(String str) {
        this.poV = str;
    }

    public void Ry(float f10) {
        this.Ry = f10;
    }

    public void Ry(List<Ry> list) {
        this.fS = list;
    }

    public void Ry(long j10) {
        this.YHl = j10;
    }

    private void Ry(KN kn2, JSONObject jSONObject) {
        if (kn2 == null || jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.hashCode();
            char c10 = 65535;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        c10 = '\n';
                        break;
                    }
                    break;
                case -1224696685:
                    if (next.equals("fontFamily")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        c10 = '\f';
                        break;
                    }
                    break;
                case -1065511464:
                    if (next.equals("textAlign")) {
                        c10 = '\r';
                        break;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        c10 = 14;
                        break;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        c10 = 15;
                        break;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        c10 = 16;
                        break;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        c10 = 17;
                        break;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        c10 = 18;
                        break;
                    }
                    break;
                case -962590849:
                    if (next.equals(BoxOrder.FIELD_DIRECTION)) {
                        c10 = 19;
                        break;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        c10 = 20;
                        break;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        c10 = 21;
                        break;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        c10 = 22;
                        break;
                    }
                    break;
                case -734428249:
                    if (next.equals("fontWeight")) {
                        c10 = 23;
                        break;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        c10 = 24;
                        break;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        c10 = 25;
                        break;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        c10 = 26;
                        break;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        c10 = 27;
                        break;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        c10 = 28;
                        break;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        c10 = 29;
                        break;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        c10 = 30;
                        break;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        c10 = 31;
                        break;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        c10 = ' ';
                        break;
                    }
                    break;
                case 115029:
                    if (next.equals("top")) {
                        c10 = '!';
                        break;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        c10 = '\"';
                        break;
                    }
                    break;
                case 3317767:
                    if (next.equals("left")) {
                        c10 = '#';
                        break;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        c10 = '$';
                        break;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        c10 = '%';
                        break;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        c10 = '&';
                        break;
                    }
                    break;
                case 94842723:
                    if (next.equals(b9.h.S)) {
                        c10 = '\'';
                        break;
                    }
                    break;
                case 108511772:
                    if (next.equals("right")) {
                        c10 = '(';
                        break;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        c10 = ')';
                        break;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        c10 = '*';
                        break;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        c10 = '+';
                        break;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        c10 = ',';
                        break;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        c10 = '-';
                        break;
                    }
                    break;
                case 365601008:
                    if (next.equals("fontSize")) {
                        c10 = '.';
                        break;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        c10 = '/';
                        break;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        c10 = '0';
                        break;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        c10 = '1';
                        break;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        c10 = '2';
                        break;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        c10 = '3';
                        break;
                    }
                    break;
                case 747804969:
                    if (next.equals(b9.h.L)) {
                        c10 = '4';
                        break;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        c10 = '5';
                        break;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        c10 = '6';
                        break;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        c10 = '7';
                        break;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        c10 = '8';
                        break;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        c10 = '9';
                        break;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        c10 = ':';
                        break;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        c10 = ';';
                        break;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        c10 = '<';
                        break;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        c10 = cc.T;
                        break;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        c10 = '>';
                        break;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        c10 = '?';
                        break;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        c10 = '@';
                        break;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        c10 = 'A';
                        break;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        c10 = 'B';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    kn2.zJ(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    kn2.kj(jSONObject.optString(next));
                    break;
                case 2:
                    kn2.utO(jSONObject.optString(next));
                    break;
                case 3:
                    kn2.ISU(jSONObject.optString(next));
                    break;
                case 4:
                    kn2.QM(jSONObject.optInt(next));
                    break;
                case 5:
                    kn2.ACI(jSONObject.optBoolean(next));
                    break;
                case 6:
                    kn2.KN(jSONObject.optBoolean(next));
                    break;
                case 7:
                    kn2.yN(jSONObject.optString(next));
                    break;
                case '\b':
                    kn2.KN((float) jSONObject.optDouble(next));
                    break;
                case '\t':
                    kn2.tU(jSONObject.optString(next));
                    break;
                case '\n':
                    kn2.pIU(jSONObject.optInt(next));
                    break;
                case 11:
                    kn2.zJ(jSONObject.optString(next));
                    break;
                case '\f':
                    kn2.zJ((float) jSONObject.optDouble(next));
                    break;
                case '\r':
                    kn2.LbE(jSONObject.optString(next));
                    break;
                case 14:
                    kn2.eJ(jSONObject.optString(next));
                    break;
                case 15:
                    kn2.tU(jSONObject.optBoolean(next));
                    break;
                case 16:
                    kn2.BOt(jSONObject.optInt(next));
                    break;
                case 17:
                    kn2.BOt(jSONObject.optBoolean(next));
                    break;
                case 18:
                    kn2.Ry(jSONObject.optLong(next));
                    break;
                case 19:
                    kn2.kp(jSONObject.optString(next));
                    break;
                case 20:
                    kn2.FtF(jSONObject.optInt(next));
                    break;
                case 21:
                    kn2.Gn(jSONObject.optInt(next));
                    break;
                case 22:
                    kn2.QM(jSONObject.optBoolean(next));
                    break;
                case 23:
                    kn2.kj(jSONObject.optInt(next));
                    break;
                case 24:
                    kn2.qv(jSONObject.optInt(next));
                    break;
                case 25:
                    kn2.tU(jSONObject.optDouble(next));
                    break;
                case 26:
                    kn2.KN(jSONObject.optDouble(next));
                    break;
                case 27:
                    kn2.vv(jSONObject.optInt(next));
                    break;
                case 28:
                    kn2.jC(jSONObject.optBoolean(next));
                    break;
                case 29:
                    kn2.jOT(jSONObject.optInt(next));
                    break;
                case 30:
                    kn2.KN(jSONObject.optString(next));
                    break;
                case 31:
                    kn2.ISU(jSONObject.optBoolean(next));
                    break;
                case ' ':
                    kn2.jOT(jSONObject.optString(next));
                    break;
                case '!':
                    kn2.kp(jSONObject.optInt(next));
                    break;
                case '\"':
                    kn2.ri(jSONObject.optString(next));
                    break;
                case '#':
                    kn2.ri(jSONObject.optInt(next));
                    break;
                case '$':
                    kn2.Ry(jSONObject.optBoolean(next));
                    break;
                case '%':
                    kn2.jC((float) jSONObject.optDouble(next));
                    break;
                case '&':
                    kn2.vv(jSONObject.optString(next));
                    break;
                case '\'':
                    kn2.QlQ(jSONObject.optString(next));
                    break;
                case '(':
                    kn2.eJ(jSONObject.optInt(next));
                    break;
                case ')':
                    kn2.LbE((float) jSONObject.optDouble(next));
                    break;
                case '*':
                    kn2.zJ(jSONObject.optDouble(next));
                    break;
                case '+':
                    kn2.QlQ((float) jSONObject.optDouble(next));
                    break;
                case ',':
                    kn2.jOT(jSONObject.optBoolean(next));
                    break;
                case '-':
                    kn2.fzd(jSONObject.optBoolean(next));
                    break;
                case '.':
                    kn2.QM((float) jSONObject.optDouble(next));
                    break;
                case '/':
                    kn2.ACI(jSONObject.optString(next));
                    break;
                case '0':
                    kn2.iy(jSONObject.optInt(next));
                    break;
                case '1':
                    kn2.ISU((float) jSONObject.optDouble(next));
                    break;
                case '2':
                    kn2.jC(jSONObject.optString(next));
                    break;
                case '3':
                    kn2.QM(jSONObject.optString(next));
                    break;
                case '4':
                    kn2.pjf(jSONObject.optInt(next));
                    break;
                case '5':
                    kn2.QlQ(jSONObject.optBoolean(next));
                    break;
                case '6':
                    kn2.yN(jSONObject.optInt(next));
                    break;
                case '7':
                    kn2.FtF(jSONObject.optString(next));
                    break;
                case '8':
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject == null) {
                        break;
                    } else {
                        kn2.ISU(optJSONObject.optInt("translateY", 0));
                        kn2.jC(optJSONObject.optInt("translateX", 0));
                        kn2.LbE(optJSONObject.optDouble("scaleX", 0.0d));
                        kn2.QlQ(optJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                case '9':
                    kn2.LbE(jSONObject.optBoolean(next));
                    break;
                case ':':
                    kn2.AC(jSONObject.optString(next));
                    break;
                case ';':
                    kn2.fzd(jSONObject.optString(next));
                    break;
                case '<':
                    kn2.Ry((float) jSONObject.optDouble(next));
                    break;
                case '=':
                    kn2.pjf(jSONObject.optString(next));
                    break;
                case '>':
                    kn2.BOt(jSONObject.optString(next));
                    break;
                case '?':
                    kn2.ACI(jSONObject.optInt(next));
                    break;
                case '@':
                    kn2.tU((float) jSONObject.optDouble(next));
                    break;
                case 'A':
                    kn2.AC(jSONObject.optInt(next));
                    break;
                case 'B':
                    kn2.fzd(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
