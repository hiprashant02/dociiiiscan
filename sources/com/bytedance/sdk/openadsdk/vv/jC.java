package com.bytedance.sdk.openadsdk.vv;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.ironsource.b9;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    private final Handler AC;
    private boolean ACI;
    private int AH;
    private String ANN;
    private int APM;
    private Runnable BOt;
    private JSONObject CD;
    private WebView Cn;
    private int Cps;
    private String DL;
    private int Dct;
    private int FBi;
    private int FGr;
    private int FKK;
    private int FQj;
    private boolean FtF;
    private int Fyd;
    private String Gn;
    private Map<String, String> GzA;
    private boolean HVo;
    private final String ISU;
    private int IYK;
    private int JjF;
    private int Jl;
    private final String KN;
    private String Kk;
    private zJ Kuk;
    private com.bytedance.sdk.openadsdk.vv.Ry LM;
    public final String LbE;
    private volatile boolean LqB;
    private long MC;
    private long MSB;
    private long NpP;
    private float OT;
    private long OgT;
    private JSONObject PH;
    private Runnable QM;
    private JSONObject Qd;
    public final String QlQ;
    private float RBl;
    public final String Ry;
    private KN SaP;
    private float Sp;
    private int TD;
    private boolean UMT;
    private int Un;
    private long VgX;
    private int WI;
    private boolean XJ;
    private Ry XXD;
    private int XqX;
    private boolean YHl;
    private String YUj;
    private List<JSONObject> Ya;
    private String YrO;
    private int ZRY;
    private Context akK;
    private String bB;

    /* renamed from: bi  reason: collision with root package name */
    private int f10987bi;
    private String cD;

    /* renamed from: cm  reason: collision with root package name */
    private String f10988cm;
    private String eJ;
    private boolean fEc;
    private int fS;
    private Runnable fzd;
    private long gM;
    private boolean him;

    /* renamed from: ib  reason: collision with root package name */
    private String f10989ib;

    /* renamed from: il  reason: collision with root package name */
    private String f10990il;
    private long iy;
    private final Handler jC;
    private int jM;
    private Runnable jOT;
    private long kV;

    /* renamed from: ka  reason: collision with root package name */
    private long f10991ka;

    /* renamed from: kf  reason: collision with root package name */
    private boolean f10992kf;

    /* renamed from: kj  reason: collision with root package name */
    private tU f10993kj;

    /* renamed from: kp  reason: collision with root package name */
    private boolean f10994kp;
    private String mKs;
    private String mPR;

    /* renamed from: mn  reason: collision with root package name */
    private boolean f10995mn;
    private String muP;
    private boolean nDo;

    /* renamed from: nd  reason: collision with root package name */
    private boolean f10996nd;
    private String np;
    private int nvZ;
    private boolean pIU;
    private int pNK;
    private boolean pjf;
    private String poV;
    private int qH;
    private volatile boolean qOv;

    /* renamed from: qi  reason: collision with root package name */
    private long f10997qi;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private String f10998ri;

    /* renamed from: rn  reason: collision with root package name */
    private String f10999rn;
    private ViewTreeObserver.OnGlobalLayoutListener sA;
    private JSONObject sI;
    private boolean tI;
    public final String tU;
    private long uV;
    private int uW;
    private long utO;
    private int vIB;
    private Set<String> vv;
    private WeakReference<View> wJ;

    /* renamed from: wb  reason: collision with root package name */
    private String f11000wb;
    private int wz;
    private long xD;
    private int xcC;
    private Runnable yN;
    public final String zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private jC(Context context, WebView webView, zJ zJVar, com.bytedance.sdk.openadsdk.vv.Ry ry, Ry ry2) {
        this.KN = "playable_stuck_check_ping";
        this.ISU = "playable_apply_media_permission_callback";
        this.jC = new Handler(Looper.getMainLooper());
        this.AC = new Handler(Looper.getMainLooper());
        this.pjf = true;
        this.FtF = true;
        this.ACI = true;
        this.Ry = "PL_sdk_playable_global_viewable";
        this.tU = "PL_sdk_page_screen_blank";
        this.zJ = "PL_sdk_playable_destroy_analyze_summary";
        this.LbE = "PL_sdk_playable_hardware_dialog_cancel";
        this.QlQ = "PL_sdk_playable_hardware_dialog_setting";
        this.vv = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.f10998ri = null;
        this.eJ = "embeded_ad";
        this.f10994kp = true;
        this.pIU = true;
        this.qv = false;
        this.Gn = "";
        this.utO = 10L;
        this.VgX = 10L;
        this.f10987bi = 700;
        this.iy = 0L;
        this.gM = 0L;
        this.kV = -1L;
        this.f10997qi = -1L;
        this.MSB = -1L;
        this.xD = -1L;
        this.uV = -1L;
        this.NpP = -1L;
        this.MC = -1L;
        this.f10988cm = "";
        this.f11000wb = "";
        this.cD = "";
        this.YrO = "";
        this.Jl = 0;
        this.Fyd = 0;
        this.HVo = false;
        this.nvZ = 0;
        this.FQj = -1;
        this.qH = 0;
        this.FBi = 0;
        this.pNK = 0;
        this.f10999rn = null;
        this.fEc = false;
        this.FGr = 0;
        this.WI = 0;
        this.Un = 0;
        this.ZRY = 0;
        this.f10991ka = 0L;
        this.OgT = 0L;
        this.FKK = -2;
        this.jM = 0;
        this.fS = 0;
        this.Cps = 0;
        this.CD = new JSONObject();
        this.GzA = new HashMap();
        this.Qd = new JSONObject();
        this.f10989ib = "";
        this.RBl = 0.0f;
        this.OT = 0.0f;
        this.f10996nd = false;
        this.YHl = false;
        this.him = false;
        this.Ya = new ArrayList();
        this.nDo = true;
        this.LqB = true;
        this.qOv = true;
        this.sA = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.vv.jC.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) jC.this.wJ.get();
                    if (view != null) {
                        jC.this.tU(view);
                    }
                } catch (Throwable th2) {
                    ISU.Ry("PlayablePlugin", "onSizeChanged error", th2);
                }
            }
        };
        this.uW = -1;
        this.FKK = 0;
        this.XXD = ry2;
        this.Cn = webView;
        QM.Ry(webView);
        Ry(webView);
        Ry(context, zJVar, ry);
    }

    static /* synthetic */ int AC(jC jCVar) {
        int i10 = jCVar.Jl;
        jCVar.Jl = i10 + 1;
        return i10;
    }

    private void cD() {
        Runnable runnable;
        Runnable runnable2;
        this.f10993kj.Ry(System.currentTimeMillis());
        Handler handler = this.AC;
        if (handler != null) {
            int i10 = this.FKK;
            if (i10 == 0 && (runnable2 = this.yN) != null) {
                handler.post(runnable2);
            } else if ((i10 == 1 || i10 == 2) && (runnable = this.fzd) != null) {
                handler.post(runnable);
            }
            this.f10993kj.Ry(500);
        }
    }

    private void cm() {
        this.f10993kj = new tU(this, this.f10987bi);
        this.QM = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.5
            @Override // java.lang.Runnable
            public void run() {
                if (jC.this.f10994kp) {
                    jC.this.f10994kp = false;
                    jC.this.jC.removeCallbacks(jC.this.BOt);
                    jC.this.Ry(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.BOt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.6
            @Override // java.lang.Runnable
            public void run() {
                if (jC.this.f10994kp) {
                    jC.this.f10994kp = false;
                    jC.this.LqB = false;
                    jC.this.jC.removeCallbacks(jC.this.QM);
                    jC.this.Ry(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.yN = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.7
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (jC.this.Cn != null) {
                    jC.this.Cn.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.vv.jC.7.1
                        @Override // android.webkit.ValueCallback
                        /* renamed from: Ry */
                        public void onReceiveValue(String str) {
                            if (jC.this.f10993kj != null) {
                                jC.this.f10993kj.Ry(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (jC.this.AC != null) {
                    jC.this.AC.postDelayed(this, 500L);
                }
            }
        };
        this.fzd = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.8
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                jC.this.Ry("playable_stuck_check_ping", new JSONObject());
                if (jC.this.AC != null) {
                    jC.this.AC.postDelayed(this, 500L);
                }
            }
        };
        this.jOT = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.9
            @Override // java.lang.Runnable
            public void run() {
                if (jC.this.OgT > 0) {
                    if (jC.this.OgT - jC.this.f10991ka <= jC.this.f10987bi) {
                        jC.this.kV();
                        jC.this.f10991ka = 0L;
                        jC.this.OgT = 0L;
                        return;
                    }
                    jC.this.tU(1, "Clicking on the hot zone causes the program to freeze.");
                    return;
                }
                jC.this.tU(1, "Clicking on the hot zone causes the program to freeze.");
            }
        };
    }

    private void wb() {
        String str;
        if (this.Qd == null || (str = this.YUj) == null || str.contains("/cid_")) {
            return;
        }
        String optString = this.Qd.optString("cid");
        if (!TextUtils.isEmpty(optString)) {
            String host = Uri.parse(this.YUj).getHost();
            if (TextUtils.isEmpty(host)) {
                this.YUj += "/cid_" + optString;
                return;
            }
            this.YUj = this.YUj.replace(host, host + "/cid_" + optString);
        }
    }

    static /* synthetic */ int yN(jC jCVar) {
        int i10 = jCVar.Fyd;
        jCVar.Fyd = i10 + 1;
        return i10;
    }

    public JSONObject ACI() {
        if (this.CD.isNull("width")) {
            View view = this.wJ.get();
            if (view == null) {
                return this.CD;
            }
            tU(view);
        }
        return this.CD;
    }

    public com.bytedance.sdk.openadsdk.vv.Ry FtF() {
        return this.LM;
    }

    public void Gn() {
        if (this.LM != null) {
            Ry ry = Ry.LAND_PAGE;
        }
    }

    public int MC() {
        return this.uW;
    }

    public void MSB() {
        this.fS = 0;
        this.Cps = 0;
        this.Sp = 0.0f;
        this.JjF = 0;
        this.vIB = 0;
        this.xcC = 0;
        this.AH = 0;
        this.TD = 0;
        this.XqX = 0;
        this.wz = 0;
        this.APM = 0;
        this.IYK = 0;
        this.Dct = 0;
    }

    public String NpP() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public void VgX() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.uV > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.uV);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.MSB > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.MSB);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            zJ("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void bi() {
        tU tUVar;
        this.OgT = System.currentTimeMillis();
        int i10 = this.FKK;
        if ((i10 == 1 || i10 == 2) && (tUVar = this.f10993kj) != null) {
            tUVar.Ry(System.currentTimeMillis());
        }
    }

    public void eJ() {
        com.bytedance.sdk.openadsdk.vv.Ry ry = this.LM;
        if (ry != null) {
            ry.tU();
        }
    }

    public JSONObject fzd() {
        boolean Ry2;
        boolean Ry3;
        try {
            boolean z10 = true;
            if (Build.VERSION.SDK_INT >= 33) {
                Ry2 = QlQ.Ry(this.akK, "android.permission.READ_MEDIA_IMAGES");
                Ry3 = true;
            } else {
                Ry2 = QlQ.Ry(this.akK, "android.permission.READ_EXTERNAL_STORAGE");
                Ry3 = QlQ.Ry(this.akK, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", Ry2);
            jSONObject.put("isHasWrite", Ry3);
            if (!Ry2 || !Ry3) {
                z10 = false;
            }
            jSONObject.put("result", z10);
            return jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "getCameraPermission error", th2);
            return new JSONObject();
        }
    }

    public void gM() {
        this.qOv = false;
        this.jC.removeCallbacks(this.BOt);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.MSB > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.MSB);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            zJ("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void iy() {
        int i10;
        int i11 = this.FKK;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            if (this.LqB) {
                this.jC.postDelayed(this.QM, this.utO * 1000);
            }
            if ((this.qOv && AC(this.YUj)) || (i10 = this.FKK) == 1 || i10 == 2) {
                this.jC.postDelayed(this.BOt, this.VgX * 1000);
            }
        }
    }

    public void kV() {
        if (!this.pIU) {
            return;
        }
        this.NpP = System.currentTimeMillis();
        if (this.XXD == Ry.FEED_AWEME) {
            if (this.XJ && this.jM == 3) {
                tU tUVar = this.f10993kj;
                if (tUVar != null && tUVar.tU()) {
                    cD();
                } else if (this.f10993kj == null) {
                    this.f10993kj = new tU(this, this.f10987bi);
                    cD();
                }
            }
        } else if (this.XJ && this.jM == 2) {
            tU tUVar2 = this.f10993kj;
            if (tUVar2 != null && tUVar2.tU()) {
                cD();
            } else if (this.f10993kj == null) {
                this.f10993kj = new tU(this, this.f10987bi);
                cD();
            }
        }
    }

    public JSONObject kj() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.XXD.ordinal());
            jSONObject.put("safe_area_top_height", this.RBl);
            jSONObject.put("safe_area_bottom_height", this.OT);
            jSONObject.put("playable_enter_from", this.FBi);
            jSONObject.put("playable_retry_count", this.qH);
            jSONObject.put("playable_card_session", this.f10988cm);
            jSONObject.put("playable_video_session", this.f11000wb);
            jSONObject.put("playable_network_type", pjf());
            jSONObject.put("aweme_id", this.YrO);
            return jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "playableInfo error", th2);
            return new JSONObject();
        }
    }

    public void kp() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.uV > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.uV);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.MSB > 0) {
                long currentTimeMillis = System.currentTimeMillis() - this.MSB;
                this.MC = currentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", currentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            zJ("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void pIU() {
        this.FQj = 2;
    }

    public String pjf() {
        com.bytedance.sdk.openadsdk.vv.Ry ry;
        if (TextUtils.isEmpty(this.cD) && (ry = this.LM) != null) {
            this.cD = ry.Ry().toString();
        }
        return this.cD;
    }

    public void qi() {
        try {
            tU tUVar = this.f10993kj;
            if (tUVar != null) {
                tUVar.Ry();
            }
            Handler handler = this.AC;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th2) {
            th2.toString();
        }
    }

    public void qv() {
        this.fEc = true;
    }

    public JSONObject ri() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.Sp);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.JjF);
            jSONObject2.put("height", this.vIB);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.AH);
            jSONObject3.put("y", this.xcC);
            jSONObject3.put("width", this.TD);
            jSONObject3.put("height", this.XqX);
            jSONObject.put(b9.h.K, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.APM);
            jSONObject4.put("y", this.wz);
            jSONObject4.put("width", this.IYK);
            jSONObject4.put("height", this.Dct);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "getViewport error", th2);
        }
        return jSONObject;
    }

    public int uV() {
        if (this.f10997qi != -1 && this.XJ) {
            return 2;
        }
        return 1;
    }

    public void utO() {
        if (this.LM != null) {
            Ry ry = Ry.LAND_PAGE;
        }
    }

    public JSONObject vv() {
        return this.Qd;
    }

    public void xD() {
        if (this.him) {
            return;
        }
        this.him = true;
        this.gM = 0L;
        this.FtF = true;
        MSB();
        try {
            View view = this.wJ.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.sA);
            }
        } catch (Throwable unused) {
        }
        try {
            this.SaP.tU();
        } catch (Throwable unused2) {
        }
        try {
            tU tUVar = this.f10993kj;
            if (tUVar != null) {
                tUVar.Ry();
                this.f10993kj = null;
            }
            Handler handler = this.AC;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th2) {
            th2.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.YUj)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.Jl);
                jSONObject.put("playable_hit_times", this.Fyd);
                int i10 = this.Jl;
                if (i10 > 0) {
                    jSONObject.put("playable_hit_ratio", this.Fyd / (i10 * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                zJ("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.YUj)) {
                if (this.kV != -1) {
                    this.iy += System.currentTimeMillis() - this.kV;
                    this.kV = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.iy);
                zJ("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused4) {
        }
        this.LqB = false;
        this.qOv = false;
        this.jC.removeCallbacks(this.QM);
        this.jC.removeCallbacks(this.BOt);
        this.jC.removeCallbacksAndMessages(null);
    }

    private boolean AC(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public JSONObject BOt() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f10995mn);
            return jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "getPlayableClickStatus error", th2);
            return new JSONObject();
        }
    }

    public String ISU() {
        return this.DL;
    }

    public String KN() {
        return this.muP;
    }

    public String LbE() {
        return this.Kk;
    }

    public boolean QM() {
        return this.XJ;
    }

    public String QlQ() {
        return this.f10990il;
    }

    public boolean jC() {
        return this.f10992kf;
    }

    public Set<String> jOT() {
        return this.SaP.Ry();
    }

    public JSONObject yN() {
        try {
            boolean Ry2 = QlQ.Ry(this.akK, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", Ry2);
            return jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "getCameraPermission error", th2);
            return new JSONObject();
        }
    }

    public JSONObject zJ() {
        return this.PH;
    }

    public JSONObject AC() {
        try {
            boolean Ry2 = QlQ.Ry(this.akK, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", Ry2);
            return jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "getCameraPermission error", th2);
            return new JSONObject();
        }
    }

    public jC ISU(String str) {
        Uri parse;
        String scheme;
        int indexOf;
        String decode;
        this.f10989ib = str;
        try {
            parse = Uri.parse(str);
            scheme = parse.getScheme();
        } catch (Throwable unused) {
        }
        if (!"http".equalsIgnoreCase(scheme) && !AuthenticationConstants.HTTPS_PROTOCOL_STRING.equalsIgnoreCase(scheme)) {
            String host = parse.getHost();
            if (!b9.h.K.equalsIgnoreCase(host) && (host == null || !host.contains(b9.h.K))) {
                if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.FKK == -1) {
                        tU(2);
                    } else {
                        tU(1);
                    }
                }
                this.YUj = str;
                return this;
            }
            tU(0);
            String queryParameter = parse.getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter) && (decode = Uri.decode(queryParameter)) != null) {
                int indexOf2 = decode.indexOf(MsalUtils.QUERY_STRING_SYMBOL);
                str = indexOf2 != -1 ? decode.substring(0, indexOf2) : decode;
            }
            this.YUj = str;
            return this;
        }
        tU(0);
        if (str != null && (indexOf = str.indexOf(MsalUtils.QUERY_STRING_SYMBOL)) != -1) {
            str = str.substring(0, indexOf);
        }
        this.YUj = str;
        return this;
    }

    public jC KN(String str) {
        this.eJ = str;
        return this;
    }

    public jC LbE(String str) {
        this.muP = str;
        return this;
    }

    public void QM(String str) {
        WebView webView;
        boolean z10 = this.jM == -1;
        this.jM = 2;
        if (!z10) {
            this.bB = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.xD = currentTimeMillis;
                long j10 = this.MSB;
                jSONObject.put("playable_html_load_start_duration", j10 != -1 ? currentTimeMillis - j10 : 0L);
                jSONObject.put("playable_has_show", uV());
            } catch (Throwable th2) {
                ISU.Ry("PlayablePlugin", "reportUrlLoadFinish error", th2);
            }
            zJ("PL_sdk_html_load_finish", jSONObject);
        }
        this.LqB = false;
        this.jC.removeCallbacks(this.QM);
        try {
            if (this.FKK == 0) {
                if (this.pjf && (webView = this.Cn) != null) {
                    this.pjf = false;
                    webView.evaluateJavascript(NpP(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.vv.jC.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                kV();
            }
        } catch (Throwable th3) {
            ISU.Ry("PlayablePlugin", "crashMonitor error", th3);
        }
    }

    public jC QlQ(String str) {
        this.DL = str;
        return this;
    }

    public JSONObject jC(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            jSONObject2.put("result", QlQ.tU(this.akK, "android.permission.RECORD_AUDIO"));
        } else if (optInt != 2) {
            if (optInt == 3) {
                jSONObject2.put("result", QlQ.Ry(this.akK));
            }
            return jSONObject2;
        } else {
            jSONObject2.put("result", QlQ.tU(this.akK, "android.permission.CAMERA"));
        }
        return jSONObject2;
    }

    public void jOT(String str) {
        this.jC.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.3
            @Override // java.lang.Runnable
            public void run() {
                jC.yN(jC.this);
            }
        });
    }

    public jC zJ(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.PH = jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "setPlayableStyle error", th2);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.fS == view.getWidth() && this.Cps == view.getHeight()) {
                return;
            }
            this.fS = view.getWidth();
            this.Cps = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.fS);
            jSONObject.put("height", this.Cps);
            Ry("resize", jSONObject);
            this.CD = jSONObject;
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "resetViewDataJsonByView error", th2);
        }
    }

    public void KN(JSONObject jSONObject) {
        tU(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    public jC LbE(boolean z10) {
        this.f10995mn = z10;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f10995mn);
            Ry("change_playable_click", jSONObject);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "setPlayableClick error", th2);
        }
        return this;
    }

    public void QlQ(JSONObject jSONObject) {
        this.sI = jSONObject;
        this.pNK++;
        qi();
        this.jC.removeCallbacks(this.jOT);
        if (this.pIU) {
            this.NpP = System.currentTimeMillis();
            this.f10991ka = System.currentTimeMillis();
            this.OgT = 0L;
            int i10 = this.FKK;
            if (i10 == 0) {
                WebView webView = this.Cn;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.vv.jC.10
                        @Override // android.webkit.ValueCallback
                        /* renamed from: Ry */
                        public void onReceiveValue(String str) {
                            jC.this.OgT = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i10 == 1 || i10 == 2) {
                Ry("playable_stuck_check_ping", new JSONObject());
            }
            this.jC.postDelayed(this.jOT, this.f10987bi);
        }
    }

    private void Ry(Context context, zJ zJVar, com.bytedance.sdk.openadsdk.vv.Ry ry) {
        this.f10998ri = UUID.randomUUID().toString();
        this.akK = context;
        this.LM = ry;
        this.Kuk = zJVar;
        BOt.Ry(ry);
        this.SaP = new KN(this);
        cm();
        if (this.Cn == null) {
            this.uW = 4;
            this.jC.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.4
                @Override // java.lang.Runnable
                public void run() {
                    jC.this.Ry(5, "webview is null");
                }
            });
        }
    }

    public void BOt(String str) {
        this.jC.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.jC.2
            @Override // java.lang.Runnable
            public void run() {
                jC.AC(jC.this);
            }
        });
    }

    public void KN(boolean z10) {
        this.UMT = z10;
    }

    public jC zJ(boolean z10) {
        if (this.uW == -1 || this.XJ == z10) {
            return this;
        }
        this.XJ = z10;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.XJ) {
                jSONObject.put("playable_background_show_type", this.WI);
            }
        } catch (JSONException unused) {
        }
        zJ(this.XJ ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.f10997qi == -1 && this.XJ) {
            this.f10997qi = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("render_type", this.uW == 1 ? 1 : 2);
                int i10 = this.uW;
                if (i10 != -1) {
                    jSONObject2.put("webview_state", i10);
                }
            } catch (JSONException unused2) {
            }
            zJ("PL_sdk_page_show", jSONObject2);
        }
        if (this.f10997qi != -1 && !this.XJ && !this.f10996nd) {
            this.f10996nd = true;
        }
        if (this.XJ) {
            this.kV = System.currentTimeMillis();
        } else if (this.kV != -1) {
            this.iy += System.currentTimeMillis() - this.kV;
            this.kV = -1L;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("viewStatus", this.XJ);
            Ry(b9.g.V, jSONObject3);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "setViewable error", th2);
        }
        if (this.XJ) {
            kV();
        } else {
            qi();
        }
        return this;
    }

    public void LbE(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f10999rn = jSONObject.optString("section");
        }
    }

    public void jC(String str) {
        this.jM = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.MSB = currentTimeMillis;
            long j10 = this.f10997qi;
            jSONObject.put("playable_page_show_duration", j10 != -1 ? currentTimeMillis - j10 : 0L);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "reportUrlLoadStart error", th2);
        }
        zJ("PL_sdk_html_load_start", jSONObject);
        this.LqB = true;
        this.qOv = true;
        if (this.nDo) {
            iy();
            this.LqB = false;
            this.qOv = false;
        }
        if (this.FtF) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (QlQ.Ry(this.akK, QlQ.AC)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (QlQ.tU(this.akK, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (QlQ.Ry(this.akK, QlQ.jOT)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (QlQ.Ry(this.akK, QlQ.BOt)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (QlQ.Ry(this.akK, QlQ.QM)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (QlQ.Ry(this.akK, QlQ.jC)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (QlQ.tU(this.akK, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (QlQ.Ry(this.akK, QlQ.ISU)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (QlQ.Ry(this.akK)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                zJ("PL_sdk_hardware_detect", jSONObject2);
                this.FtF = false;
            } catch (Throwable th3) {
                ISU.Ry("PlayablePlugin", "Hardware detect error", th3);
            }
        }
    }

    private String LbE(String str, String str2) {
        String format = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.YUj = format;
        return format;
    }

    public JSONObject LbE(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (ISU.Ry() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject Ry2 = this.SaP.Ry(str, jSONObject);
        if (ISU.Ry()) {
            System.currentTimeMillis();
            if (Ry2 != null) {
                Ry2.toString();
            }
        }
        return Ry2;
    }

    public Map<String, String> tU() {
        return this.GzA;
    }

    public jC tU(String str) {
        this.Kk = str;
        return this;
    }

    public void Ry(View view) {
        if (view == null) {
            return;
        }
        try {
            this.wJ = new WeakReference<>(view);
            tU(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.sA);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "setViewForScreenSize error", th2);
        }
    }

    public jC tU(boolean z10) {
        this.tI = z10;
        return this;
    }

    public jC tU(long j10) {
        if (j10 <= 0) {
            this.VgX = 10L;
        } else {
            this.VgX = j10;
        }
        return this;
    }

    private void QlQ(String str, JSONObject jSONObject) {
        try {
            int i10 = this.FKK;
            if (i10 == 0) {
                if (this.XXD != Ry.LAND_PAGE && !AC(this.YUj)) {
                    wb();
                }
                jSONObject.put("playable_url", this.YUj);
            } else {
                if (i10 != 3 && i10 != 4) {
                    if (i10 == 1 || i10 == 2) {
                        jSONObject.put("playable_url", zJ(this.ANN, this.poV));
                    }
                }
                jSONObject.put("playable_url", LbE(this.mPR, this.mKs));
            }
            jSONObject.put("playable_render_type", this.FKK);
            if (this.LM != null) {
                if (this.FKK == 0 && (this.XXD != Ry.LAND_PAGE || AC(this.YUj))) {
                    this.LM.Ry(jSONObject);
                } else if (this.FKK != 0) {
                    this.LM.Ry(jSONObject);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void tU(JSONObject jSONObject) {
        if (this.LM != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public Context Ry() {
        return this.akK;
    }

    public jC Ry(String str, String str2) {
        this.GzA.put(str, str2);
        return this;
    }

    public void tU(String str, String str2) {
        Bitmap Ry2;
        if (TextUtils.isEmpty(str2) || (Ry2 = QlQ.Ry(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.akK.getContentResolver(), Ry2, str, "");
    }

    public void QM(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean optBoolean = jSONObject.optBoolean("success", true);
            if (optBoolean) {
                this.jM = 3;
                kV();
            } else {
                this.jM = -2;
            }
            if (optBoolean || !this.f10994kp) {
                return;
            }
            this.f10994kp = false;
            this.LqB = false;
            this.qOv = false;
            this.jC.removeCallbacks(this.QM);
            this.jC.removeCallbacks(this.BOt);
            Ry(4, "CaseRenderFail");
        }
    }

    public jC Ry(String str) {
        this.f10990il = str;
        return this;
    }

    public jC Ry(boolean z10) {
        this.f10992kf = z10;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.f10992kf);
            Ry("volumeChange", jSONObject);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "setIsMute error", th2);
        }
        return this;
    }

    public JSONObject ISU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt != 1) {
            if (optInt != 2) {
                return optInt != 3 ? jSONObject2 : fzd();
            }
            return yN();
        }
        return AC();
    }

    public jC tU(int i10) {
        this.FKK = i10;
        return this;
    }

    public void tU(int i10, String str) {
        this.FQj = i10;
        if (this.sI == null) {
            this.sI = new JSONObject();
        }
        try {
            this.sI.put("playable_stuck_type", i10);
            this.sI.put("playable_stuck_reason", str);
            if (this.NpP > 0) {
                this.sI.put("playable_stuck_duration", System.currentTimeMillis() - this.NpP);
            } else {
                this.sI.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        zJ("PL_sdk_page_stuck", this.sI);
        qi();
        if (this.LM == null || i10 != 2) {
            return;
        }
        this.sI = new JSONObject();
    }

    public jC Ry(long j10) {
        if (j10 <= 0) {
            this.utO = 10L;
        } else {
            this.utO = j10;
        }
        return this;
    }

    public jC QlQ(boolean z10) {
        this.nDo = z10;
        return this;
    }

    public void Ry(int i10) {
        this.uW = i10;
    }

    public void Ry(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.vv.Ry ry = this.LM;
        if (ry == null || ry.tU(jSONObject) || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        int optInt = jSONObject.optInt("resource_type", -1);
        String optString2 = jSONObject.optString("resource_name", "playable_media");
        if (optInt == 1) {
            tU(optString2, optString);
        }
    }

    public jC zJ(JSONObject jSONObject) {
        this.Qd = jSONObject;
        return this;
    }

    private void zJ(int i10, String str) {
        com.bytedance.sdk.openadsdk.vv.Ry ry = this.LM;
        if (ry != null) {
            ry.Ry(i10, str);
        }
    }

    public void Ry(String str, JSONObject jSONObject) {
        if (ISU.Ry() && jSONObject != null) {
            jSONObject.toString();
        }
        zJ zJVar = this.Kuk;
        if (zJVar != null) {
            zJVar.Ry(str, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        QlQ(str, jSONObject);
    }

    private String zJ(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.np) && !TextUtils.isEmpty(this.f10989ib)) {
            Uri parse = Uri.parse(this.f10989ib);
            String host = parse.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = parse.getQueryParameter("surl");
                queryParameter2 = parse.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme(parse.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                appendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.np = appendQueryParameter.toString();
        }
        return this.np;
    }

    public jC Ry(float f10) {
        this.Sp = f10;
        return this;
    }

    protected void Ry(int i10, String str) {
        qi();
        zJ(i10, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i10);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "reportRenderFatal error", th2);
        }
        zJ("PL_sdk_global_faild", jSONObject);
    }

    public void Ry(int i10, String str, String str2) {
        this.jM = -1;
        this.bB = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i10);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", uV());
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "onWebReceivedError error", th2);
        }
        zJ("PL_sdk_html_load_error", jSONObject);
        if (this.f10994kp) {
            this.f10994kp = false;
            this.LqB = false;
            this.qOv = false;
            this.jC.removeCallbacks(this.QM);
            this.jC.removeCallbacks(this.BOt);
            Ry(1, "ContainerLoadFail");
        }
    }

    public void zJ(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.HVo && this.Fyd > 0) {
                this.HVo = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.UMT ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.XJ);
            jSONObject.put("playable_session_id", this.f10998ri);
            int i10 = this.FKK;
            if (i10 == 0) {
                if (this.XXD != Ry.LAND_PAGE && !AC(this.YUj)) {
                    wb();
                }
                jSONObject.put("playable_url", this.YUj);
            } else {
                if (i10 != 3 && i10 != 4) {
                    if (i10 == 1 || i10 == 2) {
                        jSONObject.put("playable_url", zJ(this.ANN, this.poV));
                    }
                }
                jSONObject.put("playable_url", LbE(this.mPR, this.mKs));
            }
            jSONObject.put("playable_full_url", this.f10989ib);
            jSONObject.put("playable_replay_count", this.nvZ);
            jSONObject.put("playable_is_prerender", this.tI);
            jSONObject.put("playable_is_preload", this.HVo);
            jSONObject.put("playable_render_type", this.FKK);
            jSONObject.put("playable_scenes_type", this.XXD.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.ANN) ? "" : this.ANN);
            if (!TextUtils.isEmpty(this.poV)) {
                str2 = this.poV;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.mPR);
            jSONObject.put("playable_minigamelite_schema", this.mKs);
            jSONObject.put("playable_is_debug", this.YHl);
            jSONObject.put("playable_retry_count", this.qH);
            jSONObject.put("playable_enter_from", this.FBi);
            jSONObject.put("playable_sequence", this.pNK);
            jSONObject.put("playable_current_section", this.f10999rn);
            jSONObject.put("is_playable_finish", this.fEc);
            jSONObject.put("playable_card_session", this.f10988cm);
            jSONObject.put("playable_video_session", this.f11000wb);
            jSONObject.put("playable_network_type", pjf());
            jSONObject.put("playable_lynx_version", this.Gn);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put("tag", this.eJ);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.Qd.opt("cid"));
            jSONObject2.put("log_extra", this.Qd.opt("log_extra"));
            int i11 = this.FKK;
            if (i11 != -1 && i11 != -2) {
                if (this.LM != null) {
                    List<JSONObject> list = this.Ya;
                    if (list != null && !list.isEmpty()) {
                        for (JSONObject jSONObject3 : this.Ya) {
                            JSONObject optJSONObject = jSONObject3.optJSONObject("ad_extra_data");
                            if (optJSONObject != null) {
                                optJSONObject.put("playable_render_type", this.FKK);
                                optJSONObject.put("playable_url", this.YUj);
                            }
                            this.LM.Ry(optJSONObject);
                        }
                        this.Ya.clear();
                    }
                    if (this.FKK == 0 && (this.XXD != Ry.LAND_PAGE || AC(this.YUj))) {
                        this.LM.Ry(jSONObject);
                        return;
                    } else if (this.FKK != 0) {
                        this.LM.Ry(jSONObject);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (this.Ya == null) {
                this.Ya = new ArrayList();
            }
            this.Ya.add(jSONObject2);
        } catch (Throwable th2) {
            ISU.Ry("PlayablePlugin", "reportEvent error", th2);
        }
    }

    public void Ry(boolean z10, String str, int i10) {
        if (z10) {
            this.jM = -1;
            this.bB = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i10);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", uV());
            } catch (Throwable th2) {
                ISU.Ry("PlayablePlugin", "onWebReceivedHttpError error", th2);
            }
            zJ("PL_sdk_html_load_error", jSONObject);
            if (this.f10994kp) {
                this.f10994kp = false;
                this.LqB = false;
                this.qOv = false;
                this.jC.removeCallbacks(this.QM);
                this.jC.removeCallbacks(this.BOt);
                Ry(1, "ContainerLoadFail");
            }
        }
    }

    private jC(Context context, int i10, zJ zJVar, com.bytedance.sdk.openadsdk.vv.Ry ry) {
        this.KN = "playable_stuck_check_ping";
        this.ISU = "playable_apply_media_permission_callback";
        this.jC = new Handler(Looper.getMainLooper());
        this.AC = new Handler(Looper.getMainLooper());
        this.pjf = true;
        this.FtF = true;
        this.ACI = true;
        this.Ry = "PL_sdk_playable_global_viewable";
        this.tU = "PL_sdk_page_screen_blank";
        this.zJ = "PL_sdk_playable_destroy_analyze_summary";
        this.LbE = "PL_sdk_playable_hardware_dialog_cancel";
        this.QlQ = "PL_sdk_playable_hardware_dialog_setting";
        this.vv = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.f10998ri = null;
        this.eJ = "embeded_ad";
        this.f10994kp = true;
        this.pIU = true;
        this.qv = false;
        this.Gn = "";
        this.utO = 10L;
        this.VgX = 10L;
        this.f10987bi = 700;
        this.iy = 0L;
        this.gM = 0L;
        this.kV = -1L;
        this.f10997qi = -1L;
        this.MSB = -1L;
        this.xD = -1L;
        this.uV = -1L;
        this.NpP = -1L;
        this.MC = -1L;
        this.f10988cm = "";
        this.f11000wb = "";
        this.cD = "";
        this.YrO = "";
        this.Jl = 0;
        this.Fyd = 0;
        this.HVo = false;
        this.nvZ = 0;
        this.FQj = -1;
        this.qH = 0;
        this.FBi = 0;
        this.pNK = 0;
        this.f10999rn = null;
        this.fEc = false;
        this.FGr = 0;
        this.WI = 0;
        this.Un = 0;
        this.ZRY = 0;
        this.f10991ka = 0L;
        this.OgT = 0L;
        this.FKK = -2;
        this.jM = 0;
        this.fS = 0;
        this.Cps = 0;
        this.CD = new JSONObject();
        this.GzA = new HashMap();
        this.Qd = new JSONObject();
        this.f10989ib = "";
        this.RBl = 0.0f;
        this.OT = 0.0f;
        this.f10996nd = false;
        this.YHl = false;
        this.him = false;
        this.Ya = new ArrayList();
        this.nDo = true;
        this.LqB = true;
        this.qOv = true;
        this.sA = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.vv.jC.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) jC.this.wJ.get();
                    if (view != null) {
                        jC.this.tU(view);
                    }
                } catch (Throwable th2) {
                    ISU.Ry("PlayablePlugin", "onSizeChanged error", th2);
                }
            }
        };
        this.uW = -1;
        this.FKK = i10;
        this.XXD = Ry.LAND_PAGE;
        Ry(context, zJVar, ry);
    }

    public static jC Ry(Context context, WebView webView, zJ zJVar, com.bytedance.sdk.openadsdk.vv.Ry ry) {
        if (zJVar == null || ry == null) {
            return null;
        }
        if (webView == null) {
            return new jC(context, 0, zJVar, ry);
        }
        return new jC(context, webView, zJVar, ry, Ry.LAND_PAGE);
    }
}
