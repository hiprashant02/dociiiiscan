package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSharedLink;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.m5;
import com.ironsource.sdk.controller.f;
import com.ironsource.zk;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectorySlice;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class iy implements com.bytedance.sdk.component.adexpress.QlQ.tU, qv.Ry, com.bytedance.sdk.openadsdk.BOt.tU {
    private static final Map<String, Boolean> jC;
    private String AC;
    private JSONObject ACI;
    private String BOt;
    private zJ FQj;
    private com.bytedance.sdk.openadsdk.core.model.vv FtF;
    private Context Fyd;
    private com.bytedance.sdk.openadsdk.AC.LbE Gn;
    private com.bytedance.sdk.openadsdk.core.yN.LbE.tU HVo;
    private com.bytedance.sdk.openadsdk.core.widget.KN ISU;
    private boolean Jl;
    private String KN;
    private WeakReference<com.bytedance.sdk.component.QM.LbE> LbE;
    private String MC;
    private com.bytedance.sdk.component.Ry.FtF NpP;
    private com.bytedance.sdk.openadsdk.BOt.zJ QM;
    protected Map<String, Object> Ry;
    private com.bytedance.sdk.openadsdk.core.tU.LbE VgX;
    private boolean YrO;

    /* renamed from: bi  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.AC.tU f10852bi;
    private com.bytedance.sdk.openadsdk.AC.KN cD;
    private JSONObject eJ;
    private String fzd;
    private com.bytedance.sdk.openadsdk.AC.QM iy;
    private WeakReference<View> jOT;
    private List<com.bytedance.sdk.openadsdk.core.model.vv> kV;

    /* renamed from: kj  reason: collision with root package name */
    private int f10854kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.BOt.LbE f10855kp;
    private Ry nvZ;
    private com.bytedance.sdk.openadsdk.AC.Ry pIU;

    /* renamed from: qi  reason: collision with root package name */
    private HashMap<String, BOt> f10856qi;
    private com.bytedance.sdk.openadsdk.AC.QlQ qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.jC.fzd f10857ri;
    boolean tU;
    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ uV;
    private JSONObject utO;
    private com.bytedance.sdk.component.adexpress.tU.jOT vv;

    /* renamed from: wb  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.widget.Ry.Ry f10858wb;
    private int yN;
    private boolean pjf = true;
    private boolean gM = true;
    private boolean MSB = false;
    private boolean xD = false;
    boolean zJ = false;

    /* renamed from: cm  reason: collision with root package name */
    private boolean f10853cm = false;
    private final com.bytedance.sdk.component.utils.qv QlQ = new com.bytedance.sdk.component.utils.qv(Looper.getMainLooper(), this);

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();
    }

    /* loaded from: classes.dex */
    public static class tU {
        public JSONObject LbE;
        public int QlQ;
        public String Ry;
        public String tU;
        public String zJ;
    }

    /* loaded from: classes.dex */
    private static class zJ implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.jC.fzd Ry;
        private final JSONObject tU;

        public zJ(com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar, JSONObject jSONObject) {
            this.Ry = fzdVar;
            this.tU = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            iy.tU(this.Ry, this.tU);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        jC = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public iy(Context context) {
        this.Fyd = context;
    }

    private void AC(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.AC.tU tUVar = this.f10852bi;
        if (tUVar == null || jSONObject == null) {
            return;
        }
        tUVar.Ry(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private void ACI() {
        com.bytedance.sdk.openadsdk.AC.QM qm2 = this.iy;
        if (qm2 == null) {
            return;
        }
        qm2.tU();
    }

    private void BOt(JSONObject jSONObject) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.pIU.jOT(this.FtF))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.pIU.jOT(this.FtF));
    }

    private void FtF() {
        com.bytedance.sdk.openadsdk.AC.QM qm2 = this.iy;
        if (qm2 == null) {
            return;
        }
        qm2.Ry();
    }

    private void QM(JSONObject jSONObject) {
        if (this.YrO) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
            if ((vvVar instanceof com.bytedance.sdk.openadsdk.core.model.ri) && ((com.bytedance.sdk.openadsdk.core.model.ri) vvVar).rN()) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("adInfos", jSONArray);
                for (com.bytedance.sdk.openadsdk.core.model.vv vvVar2 : ((com.bytedance.sdk.openadsdk.core.model.ri) this.FtF).Jd()) {
                    JSONObject jSONObject2 = new JSONObject();
                    Ry(jSONObject2, vvVar2);
                    jSONArray.put(jSONObject2);
                }
                return;
            }
        }
        Ry(jSONObject, this.FtF);
    }

    @JProtect
    private JSONObject eJ() {
        return tU(this.FtF);
    }

    @JProtect
    private JSONObject fzd() {
        View view;
        com.bytedance.sdk.component.QM.LbE lbE;
        try {
            view = this.jOT.get();
            lbE = this.LbE.get();
        } catch (Throwable unused) {
        }
        if (view != null && lbE != null) {
            int[] tU2 = uV.tU(view);
            int[] tU3 = uV.tU((View) lbE);
            if (tU2 != null && tU3 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", uV.LbE(FtF.Ry(), tU2[0] - tU3[0]));
                jSONObject.put("y", uV.LbE(FtF.Ry(), tU2[1] - tU3[1]));
                jSONObject.put("w", uV.LbE(FtF.Ry(), view.getWidth()));
                jSONObject.put("h", uV.LbE(FtF.Ry(), view.getHeight()));
                jSONObject.put("isExist", true);
                return jSONObject;
            }
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
            return null;
        }
        com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "setCloseButtonInfo error closeButton is null");
        return null;
    }

    private void jOT(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ;
        if (jSONObject == null || (qlQ = this.uV) == null) {
            return;
        }
        qlQ.tU(jSONObject);
    }

    private static List<String> kj() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private boolean kp() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
        if (vvVar == null || vvVar.CD() == null || com.bytedance.sdk.openadsdk.core.model.pIU.tU(this.FtF) || this.MSB || this.FtF.CD().optInt("parent_type") != 2) {
            return false;
        }
        int mKs = this.FtF.mKs();
        if (mKs != 8 && mKs != 7) {
            return false;
        }
        this.MSB = true;
        return true;
    }

    private void pIU() {
        if (this.QM == null) {
            this.QM = com.bytedance.sdk.openadsdk.BOt.Ry.Ry(this, this.FtF);
        }
    }

    private Context pjf() {
        WeakReference<com.bytedance.sdk.component.QM.LbE> weakReference = this.LbE;
        Activity Ry2 = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.tU.Ry(this.LbE.get());
        return Ry2 == null ? this.Fyd : Ry2;
    }

    private void ri() {
        if (this.Fyd == null || TextUtils.isEmpty(FtF.LbE().xD())) {
            return;
        }
        TTWebsiteActivity.Ry(this.Fyd, this.FtF, this.MC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vv() {
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
        if (fzdVar != null) {
            fzdVar.Ry();
        }
    }

    private WebView yN() {
        com.bytedance.sdk.component.QM.LbE lbE;
        WeakReference<com.bytedance.sdk.component.QM.LbE> weakReference = this.LbE;
        if (weakReference == null || (lbE = weakReference.get()) == null) {
            return null;
        }
        return lbE.getWebView();
    }

    public void ISU() {
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
        if (fzdVar != null) {
            fzdVar.tU();
        }
    }

    public void KN() {
        com.bytedance.sdk.openadsdk.AC.tU tUVar;
        if (this.Jl && (tUVar = this.f10852bi) != null) {
            tUVar.Ry();
            return;
        }
        Context context = this.Fyd;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.ri.Ry((Activity) context)) {
            ((Activity) this.Fyd).finish();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            QM(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            tU(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.iy.2
                @Override // java.lang.Runnable
                public void run() {
                    iy.this.yN(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void chooseAdResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("video_choose");
            long optLong = jSONObject.optLong("video_choose_duration");
            com.bytedance.sdk.openadsdk.AC.KN kn2 = this.cD;
            if (kn2 != null) {
                kn2.Ry(optInt, optLong);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.iy.3
                @Override // java.lang.Runnable
                public void run() {
                    iy.this.QlQ(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            FtF(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        fzd(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.eJ.toString();
        }
        try {
            JSONObject Ry2 = com.bytedance.sdk.openadsdk.core.jC.Ry.tU.Ry(this.eJ, new JSONObject(str));
            if (Ry2 == null) {
                return this.eJ.toString();
            }
            return Ry2.toString();
        } catch (Exception unused) {
            return this.eJ.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public String getTemplateInfo() {
        Ry("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.eJ;
            if (jSONObject != null) {
                jSONObject.put("setting", eJ());
                com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
                if (vvVar != null) {
                    this.eJ.put(BoxFile.FIELD_EXTENSION, vvVar.AH());
                }
            }
            Ry("getTemplateInfo", false);
            return this.eJ.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.iy.5
            @Override // java.lang.Runnable
            public void run() {
                if (iy.this.f10858wb != null) {
                    iy.this.f10858wb.Ry();
                }
            }
        });
    }

    public boolean jC() {
        return this.f10853cm;
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            zJ zJVar = this.FQj;
            if (zJVar != null) {
                com.bytedance.sdk.openadsdk.utils.qi.tU(zJVar);
            }
            zJ zJVar2 = new zJ(this.f10857ri, jSONObject);
            this.FQj = zJVar2;
            com.bytedance.sdk.openadsdk.utils.qi.Ry(zJVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            kj(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.iy.4
            @Override // java.lang.Runnable
            public void run() {
                iy.this.vv();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject eJ(JSONObject jSONObject) {
        if (this.Ry != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString("ad_extra_data", null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                for (Map.Entry<String, Object> entry : this.Ry.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.tU(e10.toString());
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jC(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return QM();
        }
        return true;
    }

    @JProtect
    private void kj(JSONObject jSONObject) {
        int i10;
        double d10;
        double d11;
        JSONObject optJSONObject;
        boolean z10;
        double d12;
        com.bytedance.sdk.openadsdk.AC.KN kn2;
        iy iyVar = this;
        if (iyVar.vv == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = iyVar.uV;
        if (qlQ != null) {
            qlQ.pjf();
        }
        com.bytedance.sdk.component.adexpress.tU.fzd fzdVar = new com.bytedance.sdk.component.adexpress.tU.fzd();
        fzdVar.Ry(1);
        try {
            boolean optBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("AdSize");
            if (optJSONObject2 != null) {
                d10 = optJSONObject2.optDouble("width");
                d11 = optJSONObject2.optDouble("height");
            } else {
                d10 = 0.0d;
                d11 = 0.0d;
            }
            optJSONObject = jSONObject.optJSONObject("videoInfo");
            if (optJSONObject != null) {
                try {
                    double optDouble = optJSONObject.optDouble("x");
                    double optDouble2 = optJSONObject.optDouble("y");
                    z10 = optBoolean;
                    double optDouble3 = optJSONObject.optDouble("width");
                    double optDouble4 = optJSONObject.optDouble("height");
                    if (iyVar.pjf(optJSONObject)) {
                        d12 = d11;
                        fzdVar.Ry((float) optJSONObject.optDouble("borderRadiusTopLeft"));
                        fzdVar.tU((float) optJSONObject.optDouble("borderRadiusTopRight"));
                        fzdVar.zJ((float) optJSONObject.optDouble("borderRadiusBottomLeft"));
                        fzdVar.LbE((float) optJSONObject.optDouble("borderRadiusBottomRight"));
                    } else {
                        d12 = d11;
                    }
                    fzdVar.zJ(optDouble);
                    fzdVar.LbE(optDouble2);
                    fzdVar.QlQ(optDouble3);
                    fzdVar.KN(optDouble4);
                } catch (Exception unused) {
                    i10 = 101;
                    iyVar = this;
                    fzdVar.tU(i10);
                    fzdVar.Ry(jC.Ry(i10));
                    iyVar.vv.Ry(fzdVar);
                }
            } else {
                z10 = optBoolean;
                d12 = d11;
            }
        } catch (Exception unused2) {
        }
        try {
            String optString = jSONObject.optString("msg", jC.Ry(101));
            int optInt = jSONObject.optInt("code", 101);
            try {
                fzdVar.Ry(z10);
                fzdVar.Ry(d10);
                fzdVar.tU(d12);
                fzdVar.Ry(optString);
                fzdVar.tU(optInt);
                iyVar = this;
                iyVar.vv.Ry(fzdVar);
                if (optJSONObject == null || (kn2 = iyVar.cD) == null) {
                    return;
                }
                kn2.Ry(fzdVar);
            } catch (Exception unused3) {
                iyVar = this;
                i10 = 101;
                fzdVar.tU(i10);
                fzdVar.Ry(jC.Ry(i10));
                iyVar.vv.Ry(fzdVar);
            }
        } catch (Exception unused4) {
            iyVar = this;
            i10 = 101;
            fzdVar.tU(i10);
            fzdVar.Ry(jC.Ry(i10));
            iyVar.vv.Ry(fzdVar);
        }
    }

    public boolean LbE() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
        return vvVar != null && vvVar.Gn();
    }

    public iy QlQ(String str) {
        this.fzd = str;
        return this;
    }

    private void ACI(JSONObject jSONObject) {
        if (jSONObject == null || this.f10855kp == null) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                this.f10855kp.Ry(true, optJSONArray);
            } else {
                this.f10855kp.Ry(false, null);
            }
        } catch (Exception unused) {
            this.f10855kp.Ry(false, null);
        }
    }

    private void FtF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri parse = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(parse.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.FtF.Ry(parse, this);
            }
        } catch (Exception unused) {
        }
    }

    private void ISU(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                tU tUVar = new tU();
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null) {
                        tUVar.Ry = optJSONObject.optString("__msg_type", null);
                        tUVar.tU = optJSONObject.optString("__callback_id", null);
                        tUVar.zJ = optJSONObject.optString("func");
                        tUVar.LbE = optJSONObject.optJSONObject("params");
                        tUVar.QlQ = optJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(tUVar.Ry) && !TextUtils.isEmpty(tUVar.zJ)) {
                    Message obtainMessage = this.QlQ.obtainMessage(11);
                    obtainMessage.obj = tUVar;
                    this.QlQ.sendMessage(obtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    private boolean vv(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", tU(this.kV));
        } catch (Exception unused) {
        }
        return true;
    }

    public void AC() {
        Ry ry = this.nvZ;
        if (ry != null) {
            ry.Ry();
        }
    }

    public void BOt() {
        kp();
    }

    public iy LbE(String str) {
        this.AC = str;
        return this;
    }

    public boolean QlQ() {
        return this.zJ;
    }

    public void jOT() {
        com.bytedance.sdk.openadsdk.BOt.zJ zJVar = this.QM;
        if (zJVar != null) {
            zJVar.Ry();
        }
        zJ zJVar2 = this.FQj;
        if (zJVar2 != null) {
            com.bytedance.sdk.openadsdk.utils.qi.tU(zJVar2);
            this.FQj = null;
        }
        this.Fyd = null;
        this.HVo = null;
    }

    public iy zJ(String str) {
        this.BOt = str;
        return this;
    }

    private boolean pjf(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private void ri(JSONObject jSONObject) {
        WebView yN;
        if (jSONObject == null || (yN = yN()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.jOT.Ry(yN, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yN(JSONObject jSONObject) {
        if (this.f10857ri != null && jSONObject != null) {
            try {
                this.f10857ri.Ry(jSONObject.optInt("stateType", -1));
            } catch (Exception unused) {
            }
        }
    }

    public void LbE(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("zoom_type", 1);
        JSONObject optJSONObject = jSONObject.optJSONObject("videoInfo");
        com.bytedance.sdk.component.adexpress.tU.fzd fzdVar = new com.bytedance.sdk.component.adexpress.tU.fzd();
        if (optJSONObject != null) {
            double optDouble = optJSONObject.optDouble("x");
            double optDouble2 = optJSONObject.optDouble("y");
            double optDouble3 = optJSONObject.optDouble("width");
            double optDouble4 = optJSONObject.optDouble("height");
            fzdVar.zJ(optDouble);
            fzdVar.LbE(optDouble2);
            fzdVar.QlQ(optDouble3);
            fzdVar.KN(optDouble4);
        }
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar2 = this.f10857ri;
        if (fzdVar2 != null) {
            fzdVar2.Ry(optInt, fzdVar);
        }
    }

    public void QlQ(JSONObject jSONObject) {
        String str;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.eJ.Ry("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String optString = jSONObject.optString(f.b.f27260c);
            int optInt = jSONObject.optInt("areaType", 1);
            String optString2 = jSONObject.optString("clickAreaType");
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            double d19 = 0.0d;
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("down_x", 0.0d);
                d12 = optJSONObject.optDouble("down_y", 0.0d);
                double optDouble2 = optJSONObject.optDouble("up_x", 0.0d);
                double optDouble3 = optJSONObject.optDouble("up_y", 0.0d);
                double optDouble4 = optJSONObject.optDouble("down_time", 0.0d);
                double optDouble5 = optJSONObject.optDouble("up_time", 0.0d);
                double optDouble6 = optJSONObject.optDouble("button_x", 0.0d);
                double optDouble7 = optJSONObject.optDouble("button_y", 0.0d);
                double optDouble8 = optJSONObject.optDouble("button_width", 0.0d);
                double optDouble9 = optJSONObject.optDouble("button_height", 0.0d);
                jSONObject2 = optJSONObject.optJSONObject("rectInfo");
                d18 = optDouble9;
                d19 = optDouble;
                d11 = optDouble2;
                d13 = optDouble4;
                d14 = optDouble5;
                d15 = optDouble6;
                d16 = optDouble7;
                d17 = optDouble8;
                str = optString;
                d10 = optDouble3;
            } else {
                str = optString;
                d10 = 0.0d;
                d11 = 0.0d;
                d12 = 0.0d;
                d13 = 0.0d;
                d14 = 0.0d;
                d15 = 0.0d;
                d16 = 0.0d;
                d17 = 0.0d;
                d18 = 0.0d;
                jSONObject2 = null;
            }
            com.bytedance.sdk.openadsdk.core.model.fzd Ry2 = new fzd.Ry().LbE((float) d19).zJ((float) d12).tU((float) d11).Ry((float) d10).tU((long) d13).Ry((long) d14).zJ((int) d15).LbE((int) d16).QlQ((int) d17).KN((int) d18).Ry(optString2).Ry((SparseArray<zJ.Ry>) null).Ry(true).tU(optInt).Ry(jSONObject2).Ry(jSONObject.optInt("clickAreaCategory", -1)).tU(optJSONObject).Ry();
            com.bytedance.sdk.component.adexpress.tU.jOT jot = this.vv;
            if (jot != null) {
                jot.Ry(null, optInt, Ry2);
            }
            Ry(str, optInt, Ry2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.tU.jOT jot2 = this.vv;
            if (jot2 != null) {
                jot2.Ry(null, -1, null);
            }
        }
    }

    public iy tU(String str) {
        this.KN = str;
        return this;
    }

    public com.bytedance.sdk.openadsdk.core.model.vv zJ() {
        return this.FtF;
    }

    public void KN(String str) {
        this.MC = str;
    }

    public void jC(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.Ry YTP;
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
        if (!(vvVar instanceof com.bytedance.sdk.openadsdk.core.model.ri) || (YTP = ((com.bytedance.sdk.openadsdk.core.model.ri) vvVar).YTP()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.vv> LbE = YTP.LbE();
        if (optInt < 0 || optInt >= LbE.size()) {
            return;
        }
        Ry(LbE.get(optInt), this.MC, false);
        com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar = this.HVo;
        if (tUVar != null) {
            tUVar.LbE();
        }
    }

    public iy tU(com.bytedance.sdk.component.QM.LbE lbE) {
        this.LbE = new WeakReference<>(lbE);
        return this;
    }

    public void zJ(JSONObject jSONObject) {
        ACI.Ry(pjf(), this.Fyd instanceof Activity, jSONObject, this.FtF, this.MC, this.yN, yN(), this.ISU);
    }

    public void KN(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.vv Ry2 = com.bytedance.sdk.openadsdk.core.tU.Ry(jSONObject);
        if (Ry2 != null) {
            boolean QlQ = com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.FtF);
            Ry(Ry2, QlQ ? xD.tU(this.yN) : this.MC, !QlQ);
        }
    }

    public iy tU(boolean z10) {
        this.xD = z10;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.core.widget.Ry.Ry ry) {
        this.f10858wb = ry;
        return this;
    }

    public void tU() {
        com.bytedance.sdk.component.Ry.FtF ftF = this.NpP;
        if (ftF == null) {
            return;
        }
        ftF.Ry();
        this.NpP = null;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.core.widget.KN kn2) {
        this.ISU = kn2;
        return this;
    }

    boolean QM() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
        return vvVar != null && vvVar.YrO() == 1;
    }

    public iy Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        WebView webView = lbE.getWebView();
        if (webView == null) {
            return this;
        }
        try {
            com.bytedance.sdk.component.Ry.FtF tU2 = com.bytedance.sdk.component.Ry.FtF.Ry(webView).Ry(new com.bytedance.sdk.openadsdk.jOT.Ry()).Ry("ToutiaoJSBridge").Ry(new com.bytedance.sdk.component.Ry.AC() { // from class: com.bytedance.sdk.openadsdk.core.iy.1
                @Override // com.bytedance.sdk.component.Ry.AC
                public <T> T Ry(String str, Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.Ry.AC
                public <T> String Ry(T t10) {
                    return null;
                }
            }).Ry(QM.tU().FtF()).tU(true).Ry().tU();
            this.NpP = tU2;
            com.bytedance.sdk.openadsdk.jOT.Ry.ISU.Ry(tU2, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.Ry.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.tU.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.zJ.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.KN.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.QM.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.jOT.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.BOt.Ry(this.NpP, lbE);
            com.bytedance.sdk.openadsdk.jOT.Ry.jC.Ry(this.NpP, this);
            com.bytedance.sdk.openadsdk.jOT.Ry.QlQ.Ry(this.NpP, this.eJ);
            com.bytedance.sdk.openadsdk.jOT.Ry.LbE.Ry(this.NpP, this);
        } catch (Exception unused) {
        }
        return this;
    }

    public iy tU(int i10) {
        this.yN = i10;
        return this;
    }

    public void zJ(boolean z10) {
        this.zJ = z10;
    }

    private void QM(String str) {
        int indexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView yN = yN();
                    if (yN != null) {
                        com.bytedance.sdk.component.utils.jOT.Ry(yN, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (!str.startsWith("bytedance://private/setresult/") || (indexOf = str.indexOf(38, 30)) <= 0) {
                } else {
                    String substring = str.substring(30, indexOf);
                    String substring2 = str.substring(indexOf + 1);
                    if (!substring.equals("SCENE_FETCHQUEUE") || substring2.length() <= 0) {
                        return;
                    }
                    ISU(substring2);
                }
            } catch (Exception unused) {
            }
        }
    }

    @JProtect
    public static void tU(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (String str : kj()) {
            jSONArray.put(str);
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.tU.Ry());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.tU.QlQ());
        jSONObject.put(zk.f28659b, com.bytedance.sdk.openadsdk.common.tU.tU());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.tU.zJ());
        jSONObject.put(b9.i.W, com.bytedance.sdk.openadsdk.common.tU.LbE());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.tU.KN());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.tU.Ry(FtF.Ry()));
        if (DeviceUtils.tU(FtF.Ry())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", "Android");
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    private void zJ(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", BoxEvent.TYPE);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            ri(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private boolean fzd(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
        if (fzdVar != null && jSONObject != null) {
            double zJ2 = fzdVar.zJ();
            int LbE = this.f10857ri.LbE();
            try {
                jSONObject.put("currentTime", zJ2 / 1000.0d);
                jSONObject.put("state", LbE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public JSONObject ISU(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.FtF;
            if (vvVar instanceof com.bytedance.sdk.openadsdk.core.model.ri) {
                List<com.bytedance.sdk.openadsdk.core.model.vv> LbE = ((com.bytedance.sdk.openadsdk.core.model.ri) vvVar).YTP().LbE();
                for (int i10 = 0; i10 < LbE.size(); i10++) {
                    jSONArray.put(zJ(LbE.get(i10)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void LbE(boolean z10) {
        this.YrO = z10;
    }

    public void zJ(int i10) {
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
        if (fzdVar != null) {
            fzdVar.tU(i10);
        }
    }

    private JSONObject zJ(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put("cid", vvVar.Jg());
        jSONObject2.put("req_id", vvVar.Vr());
        jSONObject2.put("ad_id", vvVar.FKK());
        jSONObject2.put("log_extra", vvVar.Cn());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().ZRY());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", vvVar.ww());
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar, JSONObject jSONObject) {
        if (fzdVar != null && jSONObject != null) {
            try {
                fzdVar.Ry(jSONObject.optBoolean("mute", false));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[Catch: Exception -> 0x00ca, TryCatch #0 {Exception -> 0x00ca, blocks: (B:7:0x000f, B:10:0x0017, B:12:0x001d, B:21:0x005b, B:23:0x0074, B:25:0x008c, B:29:0x0095, B:31:0x009c, B:33:0x00a2, B:36:0x00ad, B:38:0x00b4, B:40:0x00bc, B:43:0x00c7, B:37:0x00b1, B:22:0x0068), top: B:46:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad A[Catch: Exception -> 0x00ca, TRY_ENTER, TryCatch #0 {Exception -> 0x00ca, blocks: (B:7:0x000f, B:10:0x0017, B:12:0x001d, B:21:0x005b, B:23:0x0074, B:25:0x008c, B:29:0x0095, B:31:0x009c, B:33:0x00a2, B:36:0x00ad, B:38:0x00b4, B:40:0x00bc, B:43:0x00c7, B:37:0x00b1, B:22:0x0068), top: B:46:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1 A[Catch: Exception -> 0x00ca, TryCatch #0 {Exception -> 0x00ca, blocks: (B:7:0x000f, B:10:0x0017, B:12:0x001d, B:21:0x005b, B:23:0x0074, B:25:0x008c, B:29:0x0095, B:31:0x009c, B:33:0x00a2, B:36:0x00ad, B:38:0x00b4, B:40:0x00bc, B:43:0x00c7, B:37:0x00b1, B:22:0x0068), top: B:46:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject tU(com.bytedance.sdk.openadsdk.core.model.vv r10) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.settings.KN r1 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            if (r1 != 0) goto Lc
            return r0
        Lc:
            r1 = 0
            if (r10 == 0) goto L14
            int r2 = r10.UMT()     // Catch: java.lang.Exception -> Lca
            goto L15
        L14:
            r2 = r1
        L15:
            if (r10 == 0) goto L1c
            int r3 = r10.mKs()     // Catch: java.lang.Exception -> Lca
            goto L1d
        L1c:
            r3 = r1
        L1d:
            com.bytedance.sdk.openadsdk.core.settings.KN r4 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r5 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            int r4 = r4.BOt(r5)     // Catch: java.lang.Exception -> Lca
            com.bytedance.sdk.openadsdk.core.settings.KN r5 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r6 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            int r5 = r5.vv(r6)     // Catch: java.lang.Exception -> Lca
            com.bytedance.sdk.openadsdk.core.settings.KN r6 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r7 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            boolean r6 = r6.KN(r7)     // Catch: java.lang.Exception -> Lca
            com.bytedance.sdk.openadsdk.core.settings.KN r7 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r8 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            int r7 = r7.yN(r8)     // Catch: java.lang.Exception -> Lca
            r8 = 1
            if (r7 != r8) goto L52
            r7 = r8
            goto L53
        L52:
            r7 = r1
        L53:
            r9 = 7
            if (r3 == r9) goto L68
            r9 = 8
            if (r3 != r9) goto L5b
            goto L68
        L5b:
            com.bytedance.sdk.openadsdk.core.settings.KN r3 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            boolean r2 = r3.zJ(r2)     // Catch: java.lang.Exception -> Lca
            goto L74
        L68:
            com.bytedance.sdk.openadsdk.core.settings.KN r3 = com.bytedance.sdk.openadsdk.core.FtF.LbE()     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            boolean r2 = r3.FtF(r2)     // Catch: java.lang.Exception -> Lca
        L74:
            java.lang.String r3 = "voice_control"
            r0.put(r3, r2)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "rv_skip_time"
            r0.put(r2, r4)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "fv_skip_show"
            r0.put(r2, r6)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "iv_skip_time"
            r0.put(r2, r5)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "show_dislike"
            if (r10 == 0) goto L94
            boolean r3 = r10.GzA()     // Catch: java.lang.Exception -> Lca
            if (r3 == 0) goto L94
            r3 = r8
            goto L95
        L94:
            r3 = r1
        L95:
            r0.put(r2, r3)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "video_adaptation"
            if (r10 == 0) goto La1
            int r3 = r10.gM()     // Catch: java.lang.Exception -> Lca
            goto La2
        La1:
            r3 = r1
        La2:
            r0.put(r2, r3)     // Catch: java.lang.Exception -> Lca
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.FtF.zJ(r10)     // Catch: java.lang.Exception -> Lca
            java.lang.String r3 = "skip_change_to_close"
            if (r2 == 0) goto Lb1
            r0.put(r3, r8)     // Catch: java.lang.Exception -> Lca
            goto Lb4
        Lb1:
            r0.put(r3, r7)     // Catch: java.lang.Exception -> Lca
        Lb4:
            java.lang.String r2 = "bar_render_platform"
            boolean r10 = r10.oMC()     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto Lc7
            com.bytedance.sdk.openadsdk.core.settings.KN r10 = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB()     // Catch: java.lang.Exception -> Lca
            boolean r10 = r10.YUj()     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto Lc7
            r1 = r8
        Lc7:
            r0.put(r2, r1)     // Catch: java.lang.Exception -> Lca
        Lca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.iy.tU(com.bytedance.sdk.openadsdk.core.model.vv):org.json.JSONObject");
    }

    public com.bytedance.sdk.component.Ry.FtF Ry() {
        return this.NpP;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ) {
        this.uV = qlQ;
        return this;
    }

    public iy Ry(boolean z10) {
        this.tU = z10;
        return this;
    }

    public iy Ry(View view) {
        this.jOT = new WeakReference<>(view);
        return this;
    }

    public iy Ry(int i10) {
        this.f10854kj = i10;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        this.FtF = vvVar;
        if (vvVar != null) {
            this.ACI = vvVar.CD();
        }
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.tU tUVar) {
        this.f10852bi = tUVar;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.QM qm2) {
        this.iy = qm2;
        return this;
    }

    public iy Ry(Map<String, Object> map) {
        this.Ry = map;
        return this;
    }

    public iy Ry(com.bytedance.sdk.component.adexpress.tU.jOT jot) {
        this.vv = jot;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar) {
        this.f10857ri = fzdVar;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.core.tU.LbE lbE) {
        this.VgX = lbE;
        return this;
    }

    public iy Ry(JSONObject jSONObject) {
        this.eJ = jSONObject;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.Ry ry) {
        this.pIU = ry;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.QlQ qlQ) {
        this.qv = qlQ;
        return this;
    }

    public void QlQ(boolean z10) {
        this.Jl = z10;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.LbE lbE) {
        this.Gn = lbE;
        return this;
    }

    public iy Ry(List<com.bytedance.sdk.openadsdk.core.model.vv> list) {
        this.kV = list;
        return this;
    }

    public iy Ry(com.bytedance.sdk.openadsdk.AC.KN kn2) {
        this.cD = kn2;
        return this;
    }

    public static void Ry(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        String FKK = vvVar.FKK();
        if (!TextUtils.isEmpty(FKK)) {
            jSONObject.put("cid", FKK);
        }
        String Cn = vvVar.Cn();
        if (!TextUtils.isEmpty(Cn)) {
            jSONObject.put("log_extra", Cn);
        }
        String HPA = vvVar.HPA();
        if (!TextUtils.isEmpty(HPA)) {
            jSONObject.put(BoxSharedLink.FIELD_DOWNLOAD_URL, HPA);
        }
        jSONObject.put(AzureActiveDirectorySlice.DC_PARAMETER, TextUtils.isEmpty(FtF.LbE().MC()) ? FtF.LbE().MC() : "SG");
        jSONObject.put(BoxUser.FIELD_LANGUAGE, AC.tU());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().ZRY());
    }

    public static JSONArray tU(List<com.bytedance.sdk.openadsdk.core.model.vv> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            jSONArray.put(list.get(i10).Qd());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            ri(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public void tU(final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    QM(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.iy.9
                @Override // java.lang.Runnable
                public void run() {
                    long j10;
                    String str;
                    JSONObject jSONObject;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter("tag");
                    iy.this.MC = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (!iy.this.jC(queryParameter3)) {
                        return;
                    }
                    long j11 = 0;
                    try {
                        j10 = Long.parseLong(uri.getQueryParameter("value"));
                    } catch (Exception unused) {
                        j10 = 0;
                    }
                    try {
                        j11 = Long.parseLong(uri.getQueryParameter("ext_value"));
                    } catch (Exception unused2) {
                    }
                    long j12 = j11;
                    JSONObject jSONObject2 = null;
                    try {
                        String queryParameter4 = uri.getQueryParameter("extra");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            JSONObject jSONObject3 = new JSONObject(queryParameter4);
                            try {
                                jSONObject3.putOpt("ua_policy", Integer.valueOf(iy.this.f10854kj));
                            } catch (Throwable unused3) {
                            }
                            jSONObject2 = jSONObject3;
                        }
                    } catch (Throwable unused4) {
                    }
                    if ("click".equals(queryParameter3)) {
                        jSONObject2 = iy.this.eJ(jSONObject2);
                    }
                    if (!"landing_perf_error".equals(queryParameter3) && !"landing_perf_stats".equals(queryParameter3)) {
                        str = iy.this.Ry(queryParameter2, queryParameter3);
                        jSONObject = jSONObject2;
                    } else {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            for (String str2 : uri.getQueryParameterNames()) {
                                try {
                                    if ("extra".equals(str2)) {
                                        jSONObject4.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str2)).optString("ad_extra_data"));
                                    } else {
                                        jSONObject4.put(str2, uri.getQueryParameter(str2));
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str = iy.this.KN;
                            jSONObject = jSONObject4;
                        } catch (Exception unused6) {
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(iy.this.FtF, queryParameter, str, queryParameter3, j10, j12, jSONObject, com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(iy.this.FtF));
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x034d, code lost:
        if (r4 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0398, code lost:
        if (r4 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x039a, code lost:
        r3 = r4;
     */
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject Ry(com.bytedance.sdk.openadsdk.core.iy.tU r23, int r24) {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.iy.Ry(com.bytedance.sdk.openadsdk.core.iy$tU, int):org.json.JSONObject");
    }

    private void Ry(JSONObject jSONObject, boolean z10, String str) {
        com.bytedance.sdk.openadsdk.core.widget.KN kn2;
        if (z10) {
            try {
                String optString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(optString) || new JSONObject(optString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (kn2 = this.ISU) == null) {
                    return;
                }
                kn2.Ry();
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "callAggClickListener faile", th2);
            }
        }
    }

    private boolean Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        int i10;
        String str2;
        if (jSONObject != null) {
            i10 = jSONObject.optInt("landingStyle");
            str = jSONObject.optString("url");
            str2 = jSONObject.optString("fallback_url");
        } else {
            str = null;
            i10 = -1;
            str2 = null;
        }
        boolean z10 = false;
        if (i10 == 1) {
            if (!com.bytedance.sdk.component.utils.kj.Ry(str)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "handleUrl, EX1->: ", e10);
                }
                return z10;
            }
        } else if (i10 == 2) {
            try {
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    jSONObject2.put("empty_url", 1);
                } else if (!com.bytedance.sdk.component.utils.kj.Ry(str2)) {
                    jSONObject2.put("invalid_url", 1);
                }
            } catch (JSONException e11) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "handleUrl, EX2->: ", e11);
            }
            return z10;
        }
        z10 = true;
        return z10;
    }

    private void Ry(String str, boolean z10) {
        if (this.uV == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z10) {
            this.uV.Ry(str);
        } else {
            this.uV.tU(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.tU
    public void Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("time");
            String optString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
            if (fzdVar != null) {
                fzdVar.Ry(optInt, optString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    private void Ry(final tU tUVar, final JSONObject jSONObject) {
        if (tUVar == null) {
            return;
        }
        try {
            Ry(tUVar.LbE, new com.bytedance.sdk.openadsdk.AC.zJ() { // from class: com.bytedance.sdk.openadsdk.core.iy.6
                @Override // com.bytedance.sdk.openadsdk.AC.zJ
                public void Ry(boolean z10, List<com.bytedance.sdk.openadsdk.core.model.vv> list) {
                    if (z10) {
                        try {
                            jSONObject.put("creatives", iy.tU(list));
                            iy.this.tU(tUVar.tU, jSONObject);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    iy.this.tU(tUVar.tU, jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @JProtect
    private boolean Ry(String str, int i10, com.bytedance.sdk.openadsdk.core.model.fzd fzdVar) {
        HashMap<String, BOt> hashMap;
        if (TextUtils.isEmpty(str) || (hashMap = this.f10856qi) == null || hashMap.get(str) == null) {
            return false;
        }
        throw null;
    }

    @JProtect
    public void Ry(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.AC.zJ zJVar) {
        if (zJVar == null) {
            return;
        }
        try {
            final com.bytedance.sdk.openadsdk.AC.zJ zJVar2 = new com.bytedance.sdk.openadsdk.AC.zJ() { // from class: com.bytedance.sdk.openadsdk.core.iy.7
                @Override // com.bytedance.sdk.openadsdk.AC.zJ
                public void Ry(final boolean z10, final List<com.bytedance.sdk.openadsdk.core.model.vv> list) {
                    com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.iy.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zJVar.Ry(z10, list);
                        }
                    });
                }
            };
            if (this.FtF != null && !TextUtils.isEmpty(this.AC)) {
                int mKs = this.FtF.mKs();
                AdSlot MSB = this.FtF.MSB();
                com.bytedance.sdk.openadsdk.core.model.eJ eJVar = new com.bytedance.sdk.openadsdk.core.model.eJ();
                eJVar.KN = true;
                if (this.FtF.cm() != null || this.FtF.cD() != null) {
                    eJVar.jC = 2;
                }
                JSONObject jSONObject2 = this.ACI;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                }
                eJVar.ISU = jSONObject2;
                FtF.zJ().Ry(MSB, eJVar, mKs, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.core.iy.8
                    @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
                    public void Ry(int i10, String str) {
                        zJVar2.Ry(false, null);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
                    public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                        if (ry.LbE() != null && !ry.LbE().isEmpty()) {
                            com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.LbE().get(0);
                            if (vvVar != null) {
                                iy.this.ACI = vvVar.CD();
                            }
                            zJVar2.Ry(true, ry.LbE());
                            return;
                        }
                        zJVar2.Ry(false, null);
                        tUVar.Ry(-3);
                        com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
                    }
                });
                return;
            }
            zJVar2.Ry(false, null);
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AndroidObject", "get ads error", e10);
        }
    }

    public boolean Ry(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("bytedance".equals(uri.getScheme())) {
            return jC.containsKey(uri.getHost());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Ry(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.FtF)) {
            return m5.f25288v.equals(str2) ? xD.Ry(this.yN) : "aggregate_page";
        } else if (com.bytedance.sdk.openadsdk.core.model.pIU.QlQ(this.FtF)) {
            return this.KN;
        } else {
            if (this.f10852bi != null) {
                return xD.Ry(this.yN);
            }
            return this.vv == null ? xD.tU(this.yN) : str;
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof tU) {
                try {
                    Ry((tU) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.tU
    public void Ry(String str, JSONObject jSONObject) {
        zJ(str, jSONObject);
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, boolean z10) {
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(FtF.Ry(), vvVar, str, this.yN);
        ry.Ry(com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(FtF.Ry(), vvVar, str));
        if (!z10) {
            ry.Ry(false);
        }
        ry.onClick(null);
    }

    public void Ry(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.jC.fzd fzdVar = this.f10857ri;
        if (fzdVar != null) {
            fzdVar.Ry(str, jSONObject);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        this.HVo = tUVar;
    }

    public void Ry(Ry ry) {
        this.nvZ = ry;
    }
}
