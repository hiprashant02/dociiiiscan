package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import c4.b;
import com.box.androidsdk.content.models.BoxError;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxSharedLink;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.ironsource.b9;
import com.ironsource.mediationsdk.metadata.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class qv extends vv {
    private int ACI;
    private ACI AH;
    private pjf AK;
    private String ANN;
    private JSONObject APM;
    private JSONObject CD;
    private AdSlot Cn;
    private volatile boolean Dct;
    private boolean FBi;
    private boolean FGr;
    private b FQj;
    private int FtF;
    private int Fyd;
    private String Gn;
    private String GzA;
    private int HVo;
    private int IYK;
    private long Jl;
    private int Kk;
    private String LM;
    private String LqB;
    private String MC;
    private jOT MSB;
    private QlQ My;
    private String NpP;
    private int OT;
    private JSONObject OgT;
    private int PH;
    private AC Qd;
    private int RBl;
    private pIU TD;
    private utO UMT;
    private Map<String, Object> Un;
    private String VgX;
    private int WI;
    private String XJ;
    private com.bytedance.sdk.openadsdk.core.AC.Ry XqX;
    private String YHl;
    private int Ya;
    private JSONObject Yd;
    private vv.Ry ZRY;

    /* renamed from: ai  reason: collision with root package name */
    private boolean f10896ai;

    /* renamed from: bi  reason: collision with root package name */
    private String f10897bi;
    private boolean eB;
    private String eJ;
    private int fEc;
    private int gM;

    /* renamed from: gf  reason: collision with root package name */
    private String f10899gf;
    private boolean hru;

    /* renamed from: ib  reason: collision with root package name */
    private int f10900ib;
    private String iy;
    public long jOT;

    /* renamed from: ka  reason: collision with root package name */
    private String f10902ka;

    /* renamed from: kp  reason: collision with root package name */
    private String f10905kp;
    private int mG;
    private String mKs;
    private boolean mPR;
    private kp mUB;

    /* renamed from: mn  reason: collision with root package name */
    private int f10906mn;
    private String muP;
    private String nDo;

    /* renamed from: nd  reason: collision with root package name */
    private int f10907nd;
    private String np;
    private b nvZ;
    private boolean pNK;
    private int pjf;
    private LbE poV;
    private int pz;
    private b qH;
    private boolean qOv;

    /* renamed from: qi  reason: collision with root package name */
    private zJ f10908qi;
    private int rEZ;

    /* renamed from: ri  reason: collision with root package name */
    private kj f10909ri;

    /* renamed from: rn  reason: collision with root package name */
    private boolean f10910rn;
    private com.bytedance.sdk.openadsdk.core.jOT.KN.Ry sA;
    private yN tI;
    private String thC;
    private String uV;
    private com.bytedance.sdk.openadsdk.core.jOT.KN.Ry uW;
    private String utO;
    private kj vv;
    private int wJ;
    private String wz;
    private int xD;
    private int xcC;
    private int yBS;
    private boolean zX;
    private final List<kj> AC = new ArrayList();
    private final List<String> yN = new ArrayList();
    private final List<FilterWord> fzd = new ArrayList();

    /* renamed from: kj  reason: collision with root package name */
    private final MSB f10904kj = MSB.zJ();
    public boolean BOt = false;
    private List<String> pIU = new ArrayList();
    private List<String> qv = new ArrayList();
    private String kV = "0";

    /* renamed from: cm  reason: collision with root package name */
    private String f10898cm = "";

    /* renamed from: wb  reason: collision with root package name */
    private int f10911wb = 0;
    private int cD = 2;
    private int YrO = 0;
    private int sI = 0;
    private int FKK = 1;
    private QM jM = new QM();
    private int XXD = -200;
    private int akK = 0;
    private int SaP = 1;
    private int Kuk = 0;
    private int fS = 0;
    private int Cps = 0;

    /* renamed from: il  reason: collision with root package name */
    private int f10901il = 1;
    private int YUj = 1;
    private float bB = 100.0f;
    private int Sp = 2;
    private int JjF = 1;
    private int vIB = 0;
    private int DL = -1;

    /* renamed from: kf  reason: collision with root package name */
    private long f10903kf = -1;
    private int him = 0;
    private boolean HPA = false;
    private int Vr = 0;
    private int LG = 50;
    private int iVw = -1;
    private com.bytedance.sdk.openadsdk.pIU.Ry.tU FIK = null;

    public static boolean ISU(vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        int wJ = vvVar.wJ();
        return vvVar.OT() || wJ == 5 || wJ == 15 || wJ == 50;
    }

    private static double KN(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    private com.bytedance.sdk.openadsdk.core.jOT.KN.Ry Xn() {
        vv.Ry cm2 = cm();
        if (cm2 == null) {
            return null;
        }
        return vv.Ry.tU(cm2, String.valueOf(UMT()));
    }

    private com.bytedance.sdk.openadsdk.core.jOT.KN.Ry cYx() {
        utO cD = cD();
        if (cD == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.jOT.KN.Ry LbE = new com.bytedance.sdk.openadsdk.core.jOT.KN.Ry().Ry(cD.Ry()).tU(cD.tU()).zJ(cD.zJ()).LbE(cD.LbE());
        return LbE.QlQ(UMT() + "_v3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public com.bytedance.sdk.openadsdk.pIU.Ry.tU AA() {
        return this.FIK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public QlQ AC() {
        return this.My;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int ACI() {
        return this.FtF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public JSONObject AH() {
        return this.APM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean AK() {
        List<Integer> zJ;
        if (cm() != null && (zJ = cm().zJ()) != null && zJ.contains(57)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int ANN() {
        return this.gM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int APM() {
        return this.f10907nd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean BJ() {
        return this.hru;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public ACI BOt() {
        return this.AH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Bgz() {
        return this.jC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean Bi() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public JSONObject CD() {
        return this.CD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Cn() {
        return this.MC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public Map<String, Object> Cps() {
        return this.Un;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int DL() {
        return this.fEc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public yN Dct() {
        return this.tI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int EGJ() {
        try {
            JSONObject mPR = mPR();
            if (mPR == null) {
                return 0;
            }
            return mPR.optInt("rec_clk", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public JSONObject Eg() {
        return this.Yd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public kj FBi() {
        return this.vv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String FGr() {
        return this.f10905kp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String FIK() {
        return this.LqB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String FKK() {
        return this.kV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean FQj() {
        if (this.yBS == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public pIU FtF() {
        return this.TD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Fyd() {
        return this.uV;
    }

    public int GU() {
        return this.rEZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean Gn() {
        return this.Kuk == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean GzA() {
        if (OT() || JOB() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String HPA() {
        zJ XXD = XXD();
        if (XXD != null && !TextUtils.isEmpty(XXD.Ry())) {
            return XXD.Ry();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int HVo() {
        return this.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int IYK() {
        return this.f10906mn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public kp JEU() {
        return this.mUB;
    }

    public int JOB() {
        return this.YrO;
    }

    public int Jd() {
        return this.wJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Jg() {
        JSONObject mPR;
        if (this.thC == null && (mPR = mPR()) != null) {
            this.thC = mPR.optString("cid", "");
        }
        return this.thC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean JjF() {
        if (this.him == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public b Jl() {
        return this.nvZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int KMP() {
        return this.Vr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean KR() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public float Kk() {
        if (this.bB <= 0.0f) {
            this.bB = 100.0f;
        }
        return (this.bB * 1000.0f) / 1000.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public long Kuk() {
        return this.Jl;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[RETURN] */
    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LG() {
        /*
            r3 = this;
            boolean r0 = r3.gf()
            r1 = 0
            if (r0 != 0) goto L2f
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r2 = 100
            int r0 = r0.nextInt(r2)
            boolean r2 = r3.OT()
            if (r2 == 0) goto L21
            com.bytedance.sdk.openadsdk.core.model.yN r2 = r3.tI
            if (r2 == 0) goto L2a
            int r2 = r2.tU()
            goto L2b
        L21:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.pIU.tU(r3)
            if (r2 != 0) goto L2a
            int r2 = r3.Ya
            goto L2b
        L2a:
            r2 = r1
        L2b:
            if (r0 >= r2) goto L2f
            r0 = 1
            return r0
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.qv.LG():boolean");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String LM() {
        return this.GzA;
    }

    public String LY() {
        return this.LM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void LbE(int i10) {
        this.cD = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public com.bytedance.sdk.openadsdk.core.jOT.KN.Ry LlD() {
        return this.uW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean LqB() {
        if (mKs() == 7) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int MC() {
        return this.WI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public AdSlot MSB() {
        return this.Cn;
    }

    public int Ms() {
        return this.f10901il;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String My() {
        return this.mKs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean NpP() {
        return mQ() == 100 || this.FtF == 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean OT() {
        int i10 = this.him;
        if ((i10 == 1 || i10 == 3) && Sp() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String OgT() {
        return this.utO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int PH() {
        return this.RBl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean Pcd() {
        if (this.DL <= 0) {
            this.DL = mKs();
        }
        int i10 = this.DL;
        if ((i10 == 7 || i10 == 8) && !ISU(this) && vv() != 21 && this.pz == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean QM() {
        return (TextUtils.isEmpty(ISU()) || TextUtils.isEmpty(jC())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public JSONObject Qd() {
        JSONObject zJ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", HVo());
            jSONObject.put(vv.LbE, GU());
            jSONObject.put("interaction_method", vv());
            jSONObject.put(vv.zJ, nn());
            jSONObject.put(vv.QlQ, qH());
            jSONObject.put("target_url", rn());
            jSONObject.put("app_log_url", jM());
            jSONObject.put("gecko_id", LM());
            jSONObject.put(BoxFile.FIELD_EXTENSION, AH());
            jSONObject.put("ad_id", FKK());
            jSONObject.put(BoxEvent.FIELD_SOURCE, Fyd());
            jSONObject.put("app_name", iIS());
            jSONObject.put("screenshot", fS());
            jSONObject.put("dislike_control", JOB());
            jSONObject.put("play_bar_show_time", xD());
            jSONObject.put("play_bar_style", kV());
            jSONObject.put("if_block_lp", YTP());
            jSONObject.put("cache_sort", Ms());
            jSONObject.put("if_sp_cache", YZd());
            jSONObject.put("render_control", qv());
            jSONObject.put("mrc_report", this.IYK);
            jSONObject.put("isMrcReportFinish", this.Dct);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(b9.h.G0, eJ());
            jSONObject2.put("other", ri());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("reward_name", kp());
            jSONObject3.put("reward_amount", pIU());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(ISU()) && !TextUtils.isEmpty(jC())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", ISU());
                jSONObject4.put("adchoices_url", jC());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            kj FBi = FBi();
            if (FBi != null && !TextUtils.isEmpty(FBi.Ry())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", FBi.Ry());
                jSONObject5.put("height", FBi.zJ());
                jSONObject5.put("width", FBi.tU());
                jSONObject.put(b9.h.H0, jSONObject5);
            }
            kj pNK = pNK();
            if (pNK != null && !TextUtils.isEmpty(pNK.Ry())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", pNK.Ry());
                jSONObject6.put("height", pNK.zJ());
                jSONObject6.put("width", pNK.tU());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject CD = CD();
            if (CD != null) {
                jSONObject.put("session_params", CD);
            }
            QM qi2 = qi();
            if (qi2 != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", qi2.Ry);
                jSONObject7.put("click_upper_non_content_area", qi2.tU);
                jSONObject7.put("click_lower_content_area", qi2.zJ);
                jSONObject7.put("click_lower_non_content_area", qi2.LbE);
                jSONObject7.put("click_button_area", qi2.QlQ);
                jSONObject7.put("click_video_area", qi2.KN);
                jSONObject.put("click_area", jSONObject7);
            }
            QlQ AC = AC();
            if (AC != null) {
                jSONObject.put("arbitrage_interceptor_params", AC.jC());
            }
            AdSlot MSB = MSB();
            if (MSB != null) {
                jSONObject.put("adslot", MSB.toJsonObj());
            }
            List<kj> fEc = fEc();
            if (fEc != null) {
                JSONArray jSONArray = new JSONArray();
                for (kj kjVar : fEc) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", kjVar.Ry());
                    jSONObject8.put("height", kjVar.zJ());
                    jSONObject8.put("width", kjVar.tU());
                    jSONObject8.put("image_preview", kjVar.KN());
                    jSONObject8.put("image_key", kjVar.ISU());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> WI = WI();
            if (WI != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : WI) {
                    jSONArray2.put(str);
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> Un = Un();
            if (Un != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str2 : Un) {
                    jSONArray3.put(str2);
                }
                jSONObject.put("click_url", jSONArray3);
            }
            List<String> ZRY = ZRY();
            if (ZRY != null) {
                JSONArray jSONArray4 = new JSONArray();
                for (String str3 : ZRY) {
                    jSONArray4.put(str3);
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", FGr());
            jSONObject.put(b9.h.D0, ka());
            jSONObject.put(BoxItem.FIELD_DESCRIPTION, OgT());
            jSONObject.put("ext", Cn());
            jSONObject.put("image_mode", wJ());
            jSONObject.put("cover_click_area", mQ());
            jSONObject.put("intercept_flag", Jd());
            jSONObject.put("button_text", sI());
            jSONObject.put("ad_logo", ao());
            jSONObject.put("video_adaptation", gM());
            jSONObject.put("feed_video_opentype", utO());
            jSONObject.put(b9.h.f23634n, il());
            jSONObject.put("aspect_ratio", Kk());
            zJ XXD = XXD();
            if (XXD != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", XXD.tU());
                jSONObject9.put(b9.h.V, XXD.zJ());
                jSONObject9.put(BoxSharedLink.FIELD_DOWNLOAD_URL, XXD.Ry());
                jSONObject9.put("score", XXD.LbE());
                jSONObject9.put("comment_num", XXD.QlQ());
                jSONObject9.put("app_size", XXD.KN());
                jSONObject9.put("app_category", XXD.ISU());
                jSONObject.put("app", jSONObject9);
            }
            jOT akK = akK();
            if (akK != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", akK.Ry());
                jSONObject10.put("fallback_url", akK.tU());
                jSONObject10.put("fallback_type", akK.zJ());
                jSONObject.put("deep_link", jSONObject10);
            }
            kp JEU = JEU();
            if (JEU != null && (zJ = JEU.zJ()) != null) {
                jSONObject.put("oem", zJ);
            }
            List<FilterWord> SaP = SaP();
            if (SaP != null) {
                JSONArray jSONArray5 = new JSONArray();
                for (FilterWord filterWord : SaP) {
                    JSONObject tU = tU(filterWord);
                    if (tU != null) {
                        jSONArray5.put(tU);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            FtF().Ry(jSONObject);
            jSONObject.put("count_down", er());
            jSONObject.put("expiration_time", Kuk());
            b mn2 = mn();
            if (mn2 != null) {
                jSONObject.put("video", mn2.b());
            }
            b tI = tI();
            if (tI != null) {
                jSONObject.put("h265_video", tI.b());
            }
            jSONObject.put("video_encode_type", nd());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", YrO());
            jSONObject.put("download_conf", jSONObject11);
            if (Cps() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = Cps().entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            vv.Ry cm2 = cm();
            if (cm2 != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", cm2.KN());
                jSONObject13.put("md5", cm2.ISU());
                jSONObject13.put("url", cm2.jC());
                jSONObject13.put("data", cm2.QM());
                jSONObject13.put("diff_data", cm2.BOt());
                jSONObject13.put("version", cm2.QlQ());
                jSONObject13.put("dynamic_creative", cm2.jOT());
                jSONObject13.put("engine_version", cm2.yN());
                jSONObject13.put("ugen_data", cm2.FtF());
                jSONObject13.put("ugen_md5", cm2.pjf());
                jSONObject13.put("ugen_url", cm2.kj());
                jSONObject.put("tpl_info", jSONObject13);
            }
            utO uto = this.UMT;
            if (uto != null) {
                jSONObject.put("tpl_info_v3", uto.KN());
            }
            jSONObject.put("dynamic_creative", Eg());
            jSONObject.put("creative_extra", uV());
            jSONObject.put("market_url", LY());
            jSONObject.put("auction_price", iy());
            jSONObject.put("ad_info", rN());
            jSONObject.put("is_package_open", bB());
            jSONObject.put("playable_duration_time", ib());
            jSONObject.put("playable_endcard_close_time", PH());
            jSONObject.put("endcard_close_time", RBl());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", VgX());
            jSONObject14.put("backup_render_control", bi());
            jSONObject14.put("reserve_time", APM());
            jSONObject14.put("render_thread", IYK());
            jSONObject.put("render", jSONObject14);
            if (this.AH == null) {
                ACI aci = new ACI();
                this.AH = aci;
                aci.Ry("");
                this.AH.Ry(10L);
                this.AH.tU(20L);
                this.AH.zJ(10L);
                this.AH.LbE(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.AH.Ry());
            jSONObject15.put("straight_lp_showtime", this.AH.tU());
            jSONObject15.put("onlyagg_loading_maxtime", this.AH.zJ());
            jSONObject15.put("straight_agg_showtime", this.AH.LbE());
            jSONObject15.put("loading_text", this.AH.QlQ());
            pjf pjfVar = this.AK;
            if (pjfVar != null) {
                jSONObject15 = pjfVar.Ry(jSONObject15);
            }
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", fzd());
            jSONObject16.put("splash_layout_id", kj());
            jSONObject16.put("load_wait_time", pjf());
            jSONObject.put("splash_control", jSONObject16);
            if (JjF()) {
                jSONObject.put("dsp_html", this.wz);
            }
            if (OT()) {
                jSONObject.put("vast_json", this.XqX.BOt());
            }
            jSONObject.put("dsp_material_type", zX());
            jSONObject.put("deep_link_appname", this.f10897bi);
            jSONObject.put("landing_page_download_clicktype", this.gM);
            yN yNVar = this.tI;
            if (yNVar != null) {
                jSONObject.put("dsp_style", yNVar.QlQ());
            }
            jSONObject.put("jump_probability", this.Ya);
            jSONObject.put("identificationOverlayContent", this.nDo);
            if (this.sA != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("endcard", this.sA.Ry(this.uW));
                jSONObject.put("ugen", jSONObject17);
            }
            jSONObject.put("preload_h5_type", KMP());
            jSONObject.put("hasReportShow", this.hru);
            jSONObject.put("endcard_creative", this.f10899gf);
            jSONObject.put("image_stay", this.pz);
            JSONObject jSONObject18 = new JSONObject();
            jSONObject18.put(a.f25795j, this.KN);
            jSONObject18.put("wait_time", this.ISU);
            jSONObject18.put("label", this.jC);
            jSONObject.put("ev", jSONObject18);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean QlQ() {
        return this.FBi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int RBl() {
        return this.OT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(boolean z10) {
        this.FBi = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public List<FilterWord> SaP() {
        return this.fzd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public com.bytedance.sdk.openadsdk.core.AC.Ry Sp() {
        return this.XqX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean TD() {
        if (this.IYK == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public com.bytedance.sdk.openadsdk.core.jOT.KN.Ry UDz() {
        return this.sA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int UMT() {
        JSONObject mPR = mPR();
        if (mPR == null) {
            return 0;
        }
        return mPR.optInt("rit", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public List<String> Un() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void VgX(String str) {
        this.nDo = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean Vm() {
        return this.qOv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Vr() {
        JSONObject mPR;
        String str = this.XJ;
        if (TextUtils.isEmpty(str) && (mPR = mPR()) != null) {
            str = mPR.optString("req_id", "");
            gM(str);
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public List<String> WI() {
        return this.pIU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int XJ() {
        return this.vIB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int XQ() {
        return this.LG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public zJ XXD() {
        return this.f10908qi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void XqX() {
        this.Dct = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String YHl() {
        return this.f10897bi;
    }

    public int YTP() {
        return this.Kuk;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public JSONObject YUj() {
        JSONObject Qd = Qd();
        JSONObject ACI = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().ACI(String.valueOf(UMT()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(Qd);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put(BoxError.FIELD_REQUEST_ID, "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", ACI);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", "toJsonObjPlus", e10.getMessage());
        }
        return jSONObject;
    }

    public int YZd() {
        return this.Kk;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public long Ya() {
        if (this.f10903kf < 0) {
            JSONObject mPR = mPR();
            if (mPR != null) {
                this.f10903kf = mPR.optLong("ad_id", 0L);
            } else {
                this.f10903kf = 0L;
            }
        }
        return this.f10903kf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public double Yd() {
        return KN(mPR());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void YrO(int i10) {
        this.pz = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public List<String> ZRY() {
        return this.yN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ZU() {
        this.zX = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void aY() {
        this.eB = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int aaW() {
        Map<String, Object> map = this.Un;
        if (map != null) {
            try {
                Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
                if (obj != null) {
                    return Integer.parseInt(obj.toString());
                }
                return 0;
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean ai() {
        yN yNVar;
        if (!OT() || gf() || (yNVar = this.tI) == null || yNVar.Ry() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public jOT akK() {
        return this.MSB;
    }

    public int ao() {
        return this.SaP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int bB() {
        return this.f10900ib;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void bi(String str) {
        this.f10899gf = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void cD(int i10) {
        this.LG = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void cm(int i10) {
        this.Ya = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean eB() {
        if (MSB() == null || MSB().getDurationSlotType() != 8 || !JjF()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int eJ() {
        return this.Sp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vv vvVar = (vv) obj;
            if (this.kV.equals(vvVar.FKK()) && this.MC.equals(vvVar.Cn())) {
                return true;
            }
        }
        return false;
    }

    public int er() {
        return this.Fyd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public List<kj> fEc() {
        return this.AC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean fS() {
        return this.FGr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int fzd() {
        LbE lbE = this.poV;
        if (lbE == null) {
            return 2;
        }
        return lbE.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int gM() {
        return this.fS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean gf() {
        if (this.f10904kj.Ry > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int him() {
        return this.DL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean hru() {
        int i10 = this.FtF;
        if ((i10 == 2 || i10 == 1) && 3 == this.pjf) {
            return true;
        }
        return false;
    }

    public String iIS() {
        return this.iy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public MSB iVw() {
        return this.f10904kj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int ib() {
        int i10 = this.PH;
        if (i10 > 0) {
            return i10;
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int il() {
        if (this.YUj != 2) {
            this.YUj = 1;
        }
        return this.YUj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String iy() {
        return this.muP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String jC() {
        return this.ANN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean jIj() {
        return this.zX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String jM() {
        return this.NpP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public pjf jOT() {
        return this.AK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jw() {
        b bVar = this.nvZ;
        if (bVar != null && !TextUtils.isEmpty(bVar.a())) {
            try {
                if (this.nvZ.a().contains("style_id")) {
                    this.qOv = true;
                    this.LqB = Uri.parse(this.nvZ.a()).getQueryParameters("style_id").get(0);
                    return;
                }
                this.qOv = false;
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int kV() {
        if (OT()) {
            return 5;
        }
        if (Kk() != 100.0f || qv() == 2) {
            return 0;
        }
        return this.akK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String ka() {
        return this.Gn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public com.bytedance.sdk.component.QM.tU.Ry kf() {
        com.bytedance.sdk.component.QM.tU.Ry ry = new com.bytedance.sdk.component.QM.tU.Ry();
        ry.Ry(this.WI);
        ry.tU(this.kV);
        ry.Ry(Cn());
        return ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int kj() {
        if (AK()) {
            return 5;
        }
        if (JjF()) {
            return 4;
        }
        LbE lbE = this.poV;
        if (lbE == null) {
            return 1;
        }
        return lbE.tU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String kp() {
        return this.f10898cm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean mG() {
        return this.mPR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int mKs() {
        if (this.DL < 0) {
            JSONObject mPR = mPR();
            if (mPR != null) {
                this.DL = mPR.optInt("ad_slot_type", 0);
            } else {
                this.DL = 0;
            }
        }
        return this.DL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public JSONObject mPR() {
        if (this.OgT == null) {
            try {
                if (!TextUtils.isEmpty(this.MC)) {
                    this.OgT = new JSONObject(this.MC);
                }
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", e10.getMessage());
            }
        }
        return this.OgT;
    }

    public int mQ() {
        return this.HVo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String mUB() {
        return this.nDo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public b mn() {
        return this.qH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean muP() {
        if (this.AC.isEmpty()) {
            return false;
        }
        if (this.xD == 4 && this.AC.size() < 3) {
            return false;
        }
        for (kj kjVar : this.AC) {
            if (!kjVar.QlQ()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean nDo() {
        if (mKs() != 3 && mKs() != 4) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int nd() {
        return this.xcC;
    }

    public int nn() {
        return this.yBS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean np() {
        return this.HPA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean nvZ() {
        if (this.rEZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean oMC() {
        return this.f10896ai;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int pIU() {
        return this.f10911wb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public kj pNK() {
        return this.f10909ri;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public long pjf() {
        LbE lbE = this.poV;
        if (lbE == null) {
            return 0L;
        }
        return lbE.zJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int pl() {
        if (this.iVw < 0) {
            try {
                JSONObject mPR = mPR();
                if (mPR != null) {
                    this.iVw = mPR.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.iVw = 0;
                }
            } catch (Throwable unused) {
                this.iVw = 0;
            }
        }
        return this.iVw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean poV() {
        b bVar = this.nvZ;
        if (bVar == null || bVar.J() != 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void pz() {
        this.f10904kj.QlQ();
        ISU(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int qH() {
        return this.mG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean qOv() {
        if (mKs() == 8) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public QM qi() {
        return this.jM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean qm() {
        return this.eB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int qv() {
        int i10 = this.FtF;
        if (i10 == 5 || i10 == 6 || i10 == 33) {
            return 1;
        }
        if (eB()) {
            return 2;
        }
        return this.cD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public long rEZ() {
        return this.jOT;
    }

    public String rN() {
        return this.np;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean rbi() {
        return this.KN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int ri() {
        return this.JjF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String rn() {
        return this.eJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean sA() {
        if (mKs() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String sI() {
        if (!TextUtils.isEmpty(this.VgX)) {
            return this.VgX;
        }
        Context Ry = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        int HVo = HVo();
        if (HVo != 2 && HVo != 3) {
            if (HVo != 4) {
                if (HVo != 8) {
                    return this.VgX;
                }
            } else if (Ry != null) {
                return com.bytedance.sdk.component.utils.vv.Ry(Ry, "tt_video_download_apk");
            } else {
                return this.VgX;
            }
        }
        if (Ry != null) {
            return com.bytedance.sdk.component.utils.vv.Ry(Ry, "tt_video_mobile_go_detail");
        }
        return this.VgX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public b tI() {
        return this.FQj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(boolean z10) {
        this.pNK = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean thC() {
        if (OT() && !gf()) {
            int nextInt = new Random().nextInt(100);
            yN yNVar = this.tI;
            if (yNVar != null && nextInt < yNVar.zJ()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String uV() {
        return this.f10902ka;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean uW() {
        if (mKs() == 5) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void utO(String str) {
        this.mKs = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String vIB() {
        return this.wz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int vv() {
        return this.ACI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int wJ() {
        return this.xD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int wU() {
        return this.ISU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void wb(int i10) {
        this.Vr = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String ww() {
        return this.f10899gf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean wz() {
        return this.Dct;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int xD() {
        return this.XXD;
    }

    public com.bytedance.sdk.component.adexpress.Ry.zJ.LbE xNj() {
        vv.Ry cm2 = cm();
        if (cm2 == null) {
            return null;
        }
        return vv.Ry.Ry(cm2, String.valueOf(UMT()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int xcC() {
        JSONObject jSONObject = this.APM;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.optInt("easy_playable_skip_duration", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean yBS() {
        return this.BOt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public LbE yN() {
        return this.poV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(boolean z10) {
        this.f10910rn = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int zX() {
        return this.him;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void AC(int i10) {
        this.wJ = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ACI(int i10) {
        this.rEZ = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void BOt(int i10) {
        this.SaP = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void FtF(int i10) {
        this.WI = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Gn(int i10) {
        this.YrO = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Jl(int i10) {
        this.ISU = (i10 < 0 || i10 > 30) ? 6 : 6;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean KN() {
        return this.pNK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void LbE(boolean z10) {
        this.FGr = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void MC(int i10) {
        this.him = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void MSB(int i10) {
        this.fEc = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void NpP(int i10) {
        this.gM = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QM(boolean z10) {
        this.f10896ai = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QlQ(String str) {
        this.YHl = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(QlQ qlQ) {
        this.My = qlQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int VgX() {
        return this.sI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int YrO() {
        AC ac2 = this.Qd;
        if (ac2 == null) {
            return 0;
        }
        return ac2.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int bi() {
        return this.FKK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public utO cD() {
        return this.UMT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public vv.Ry cm() {
        return this.ZRY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void eJ(int i10) {
        this.mG = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void fzd(int i10) {
        this.f10901il = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void gM(int i10) {
        this.IYK = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void iy(int i10) {
        this.OT = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jC(boolean z10) {
        this.hru = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jOT(int i10) {
        this.akK = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void kp(int i10) {
        this.xD = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void pIU(int i10) {
        this.Fyd = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void pjf(int i10) {
        this.HVo = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void qi(int i10) {
        this.f10906mn = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ri(int i10) {
        this.yBS = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry) {
        this.uW = ry;
        com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry(ry, "endcard");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void uV(int i10) {
        this.xcC = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public int utO() {
        return this.Cps;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void vv(int i10) {
        this.pjf = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public boolean wb() {
        vv.Ry ry = this.ZRY;
        if (ry != null) {
            return !TextUtils.isEmpty(ry.yN());
        }
        int i10 = this.sI;
        return i10 == 9 || i10 == 10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void xD(int i10) {
        this.vIB = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void yN(int i10) {
        this.XXD = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(int i10) {
        this.f10911wb = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void AC(String str) {
        this.iy = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ACI(String str) {
        this.kV = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void BOt(String str) {
        this.f10902ka = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void FtF(String str) {
        this.VgX = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String Gn(String str) {
        JSONObject mPR = mPR();
        return mPR != null ? mPR.optString("rit", str) : str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public String ISU() {
        return this.YHl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void KN(String str) {
        this.ANN = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void LbE(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.pjf = 4;
        this.kV = jSONObject.optString("id");
        this.uV = jSONObject.optString(BoxEvent.FIELD_SOURCE);
        zJ zJVar = new zJ();
        this.f10908qi = zJVar;
        zJVar.zJ(jSONObject.optString("pkg_name"));
        this.f10908qi.tU(jSONObject.optString("name"));
        this.f10908qi.Ry(jSONObject.optString(BoxSharedLink.FIELD_DOWNLOAD_URL));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QM(String str) {
        this.muP = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QlQ(int i10) {
        this.Kuk = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(ACI aci) {
        this.AH = aci;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void VgX(int i10) {
        this.PH = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void bi(int i10) {
        this.RBl = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void eJ(String str) {
        this.GzA = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void fzd(String str) {
        this.f10905kp = str;
    }

    public void gM(String str) {
        this.XJ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void iy(String str) {
        if (TextUtils.isEmpty(str)) {
            this.jC = com.bytedance.sdk.openadsdk.pIU.Ry.zJ.zJ;
        } else {
            this.jC = str;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jC(String str) {
        this.np = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jOT(String str) {
        this.uV = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void kp(String str) {
        this.LM = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void pIU(String str) {
        this.wz = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void pjf(String str) {
        this.utO = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ri(String str) {
        this.MC = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void utO(int i10) {
        this.f10900ib = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void vv(String str) {
        this.NpP = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void yN(String str) {
        this.eJ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(kj kjVar) {
        this.AC.add(kjVar);
    }

    private String kV(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(str);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("MaterialMeta", "generate icon key error", th2.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void BOt(boolean z10) {
        this.tU = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ISU(boolean z10) {
        this.mPR = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void KN(int i10) {
        this.Cps = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QM(int i10) {
        this.fS = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QlQ(JSONObject jSONObject) {
        this.APM = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(pjf pjfVar) {
        this.AK = pjfVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jC(int i10) {
        this.FKK = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void jOT(boolean z10) {
        this.KN = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void kj(int i10) {
        this.Kk = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void qv(int i10) {
        this.YUj = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(int i10) {
        this.FtF = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(JSONObject jSONObject) {
        this.CD = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ISU(String str) {
        this.f10898cm = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void KN(boolean z10) {
        this.BOt = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void QlQ(boolean z10) {
        this.HPA = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry) {
        this.sA = ry;
        com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry(ry, "endcard");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void kj(String str) {
        this.Gn = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void qv(String str) {
        this.f10897bi = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(double d10) {
        if (d10 != 2.0d && d10 != 1.0d) {
            this.Sp = 2;
        } else {
            this.Sp = (int) d10;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(b bVar) {
        this.FQj = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void ISU(int i10) {
        this.sI = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void zJ(long j10) {
        this.jOT = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(LbE lbE) {
        this.poV = lbE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void kV(int i10) {
        this.f10907nd = Math.max(0, i10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(JSONObject jSONObject) {
        this.Yd = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(pIU piu) {
        this.TD = piu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(kj kjVar) {
        this.f10909ri = kjVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(int i10) {
        Ry(i10, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(long j10) {
        this.Jl = j10;
    }

    private JSONObject tU(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    for (FilterWord filterWord2 : filterWord.getOptions()) {
                        jSONArray.put(tU(filterWord2));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(int i10, int i11) {
        this.ACI = i10;
        this.FtF = i10;
        if (this.Cn == null) {
            this.FtF = 0;
            return;
        }
        if (i11 <= 0) {
            i11 = mKs();
        }
        if (this.Cn.getNativeAdType() != 3 && this.Cn.getDurationSlotType() != 3 && i11 != 3) {
            if (this.Cn.getNativeAdType() != 7 && this.Cn.getNativeAdType() != 8 && this.Cn.getDurationSlotType() != 7 && this.Cn.getDurationSlotType() != 8 && i11 != 7 && i11 != 8) {
                if (pIU.tU(this)) {
                    this.FtF = 4;
                    return;
                }
                if (this.ACI == 4 && !pIU.tU(this)) {
                    this.FtF = 0;
                }
                if (i10 >= 5) {
                    this.FtF = 0;
                    return;
                } else if (this.ACI == 2 && HVo() != 3) {
                    this.FtF = 0;
                    return;
                } else if (i10 == 0 || (i10 == 1 && HVo() != 3)) {
                    this.FtF = 0;
                    return;
                } else {
                    return;
                }
            } else if (pIU.zJ(this)) {
                this.FtF = 12;
                return;
            } else if (pIU.tU(this)) {
                this.FtF = 9;
                return;
            } else {
                if (this.ACI == 5 && !FtF.LbE(this)) {
                    this.FtF = 7;
                }
                if (this.ACI == 6 && !FtF.tU(this)) {
                    this.FtF = 7;
                }
                if (this.ACI == 8 && mQ() != 100) {
                    this.FtF = 7;
                }
                if (this.ACI == 19 && TextUtils.isEmpty(this.eJ)) {
                    this.FtF = 7;
                }
                if (this.ACI == 20 && TextUtils.isEmpty(this.eJ)) {
                    this.FtF = 7;
                }
                if (this.ACI == 38 && !FtF.zJ(this)) {
                    this.FtF = 7;
                }
                if (i10 < 5) {
                    this.FtF = 7;
                    return;
                }
                return;
            }
        }
        this.FtF = 14;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void tU(b bVar) {
        this.qH = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(double d10) {
        if (d10 != 2.0d && d10 != 1.0d) {
            this.JjF = 1;
        } else {
            this.JjF = (int) d10;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(QM qm2) {
        this.jM = qm2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(AdSlot adSlot) {
        this.Cn = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(vv.Ry ry) {
        this.ZRY = ry;
        com.bytedance.sdk.component.adexpress.Ry.zJ.LbE xNj = xNj();
        if (xNj != null && !wb()) {
            com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(xNj);
        }
        if (ry == null || TextUtils.isEmpty(ry.kj())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry(Xn(), "ad");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(utO uto) {
        this.UMT = uto;
        if (uto == null || TextUtils.isEmpty(uto.zJ())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry(cYx(), "adv3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(b bVar) {
        this.nvZ = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(AC ac2) {
        this.Qd = ac2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(kj kjVar) {
        Ry(kjVar, vv.QM);
        String kV = kV(kjVar.Ry());
        if (!TextUtils.isEmpty(kV)) {
            kjVar.tU(kV);
        }
        this.vv = kjVar;
    }

    private void Ry(kj kjVar, int i10) {
        if (kjVar != null) {
            try {
                if (TextUtils.isEmpty(kjVar.Ry())) {
                    return;
                }
                if (kjVar.tU() == 0 && kjVar.zJ() == 0) {
                    kjVar.Ry(i10);
                    kjVar.tU(i10);
                } else if (kjVar.tU() == 0) {
                    if (kjVar.zJ() > i10) {
                        kjVar.tU(i10);
                        kjVar.Ry(i10);
                        return;
                    }
                    kjVar.Ry(kjVar.zJ());
                } else if (kjVar.zJ() == 0) {
                    if (kjVar.tU() > i10) {
                        kjVar.tU(i10);
                        kjVar.Ry(i10);
                        return;
                    }
                    kjVar.tU(kjVar.tU());
                } else if (kjVar.tU() > kjVar.zJ()) {
                    if (kjVar.tU() > i10) {
                        kjVar.tU((int) (i10 / (kjVar.tU() / kjVar.zJ())));
                        kjVar.Ry(i10);
                    }
                } else if (kjVar.zJ() > i10) {
                    kjVar.Ry((int) (i10 * (kjVar.tU() / kjVar.zJ())));
                    kjVar.tU(i10);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(zJ zJVar) {
        this.f10908qi = zJVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(jOT jot) {
        this.MSB = jot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(FilterWord filterWord) {
        this.fzd.add(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(Map<String, Object> map) {
        this.Un = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(float f10) {
        this.bB = f10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(com.bytedance.sdk.openadsdk.core.AC.Ry ry) {
        this.XqX = ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(yN yNVar) {
        this.tI = yNVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(kp kpVar) {
        this.mUB = kpVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.vv
    public void Ry(com.bytedance.sdk.openadsdk.pIU.Ry.tU tUVar) {
        this.FIK = tUVar;
    }
}
