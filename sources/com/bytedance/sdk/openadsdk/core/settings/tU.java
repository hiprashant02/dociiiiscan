package com.bytedance.sdk.openadsdk.core.settings;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public int AC;
    public int ACI;
    public int BOt;
    public int FtF;
    public List<jC> Fyd;
    public int Gn;
    public JSONObject HVo;
    public int ISU;
    public List<jC> Jl;
    public int KN;
    public int LbE;
    public int MC;
    public int MSB;
    public int NpP;
    public int QM;
    public int QlQ;
    public String Ry;
    public int VgX;
    public String YrO;

    /* renamed from: bi  reason: collision with root package name */
    public int f10916bi;
    public String cD;

    /* renamed from: cm  reason: collision with root package name */
    public int f10917cm;
    public boolean eJ;
    public int fzd;
    public boolean gM;
    public boolean iy;
    public int jC;
    public int jOT;
    public boolean kV;

    /* renamed from: kj  reason: collision with root package name */
    public int f10918kj;

    /* renamed from: kp  reason: collision with root package name */
    public int f10919kp;
    public List<String> pIU;
    public int pjf;

    /* renamed from: qi  reason: collision with root package name */
    public int f10920qi;
    public int qv;

    /* renamed from: ri  reason: collision with root package name */
    public int f10921ri;
    public int tU;
    public int uV;
    public int utO;
    public int vv;

    /* renamed from: wb  reason: collision with root package name */
    public long f10922wb;
    public boolean xD;
    public int yN;
    public int zJ;

    public tU(JSONObject jSONObject) {
        this.tU = 1;
        this.zJ = 1;
        this.LbE = 2;
        this.QlQ = 1;
        this.KN = 100;
        this.ISU = 0;
        this.jC = 2;
        this.QM = 1;
        this.BOt = 3;
        this.jOT = 30;
        this.AC = 30;
        this.yN = 1;
        this.fzd = 1;
        this.f10918kj = 2;
        this.pjf = 1500;
        this.FtF = 2;
        this.ACI = IronSourceConstants.BN_AUCTION_REQUEST;
        this.vv = 0;
        this.f10921ri = 5;
        this.eJ = false;
        this.f10919kp = 0;
        this.qv = 2;
        this.Gn = -1;
        this.utO = 0;
        this.VgX = 0;
        this.f10916bi = 5;
        this.iy = true;
        this.gM = false;
        this.kV = false;
        this.f10920qi = 0;
        this.MSB = -1;
        this.xD = false;
        this.uV = 60000;
        this.NpP = 2;
        this.MC = 1000;
        this.f10917cm = 1;
        this.Jl = new ArrayList();
        this.Fyd = new ArrayList();
        new JSONObject();
        this.HVo = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.Ry = jSONObject.optString("code_id");
        this.tU = jSONObject.optInt("auto_play", 1);
        this.MSB = jSONObject.optInt("endcard_close_time", -1);
        this.zJ = jSONObject.optInt("voice_control", 1);
        this.LbE = jSONObject.optInt("rv_preload", 2);
        this.QlQ = jSONObject.optInt("nv_preload", 1);
        this.KN = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.ISU = jSONObject.optInt("skip_time_displayed", 0);
        this.jC = jSONObject.optInt("video_skip_result", 2);
        this.QM = jSONObject.optInt("reg_creative_control", 1);
        this.BOt = jSONObject.optInt("play_bar_show_time", 3);
        int optInt = jSONObject.optInt("rv_skip_time", 30);
        this.jOT = optInt;
        if (optInt < 0) {
            this.jOT = 30;
        }
        this.yN = jSONObject.optInt("voice_control", 2);
        this.fzd = jSONObject.optInt("if_show_win", 1);
        this.f10918kj = jSONObject.optInt("sp_preload", 2);
        this.pjf = jSONObject.optInt("stop_time", 1500);
        this.FtF = jSONObject.optInt("native_playable_delay", 2);
        this.ACI = jSONObject.optInt("time_out_control", -1);
        this.Gn = jSONObject.optInt("playable_close_time", -1);
        this.vv = jSONObject.optInt("playable_reward_type", 0);
        this.f10919kp = jSONObject.optInt("reward_is_callback", 0);
        int optInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.f10921ri = optInt2;
        if (optInt2 < 0) {
            this.f10921ri = 5;
        }
        Ry(jSONObject.optJSONArray("parent_tpl_ids"));
        this.qv = jSONObject.optInt("slot_type", 2);
        this.eJ = jSONObject.optBoolean("close_on_click", false);
        this.utO = jSONObject.optInt("allow_system_back", 0);
        this.VgX = jSONObject.optInt("splash_skip_time", 0);
        this.f10916bi = jSONObject.optInt("splash_image_count_down_time", 5);
        this.gM = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.kV = jSONObject.optBoolean("splash_close_on_click", false);
        int optInt3 = jSONObject.optInt("splash_load_strategy", 0);
        this.f10920qi = optInt3;
        if (optInt3 < 0 || optInt3 > 1) {
            this.f10920qi = 0;
        }
        this.iy = jSONObject.optBoolean("allow_mediaview_click", true);
        int optInt4 = jSONObject.optInt("total_time_out", 60000);
        this.uV = optInt4;
        if (optInt4 <= 0 || optInt4 > 1800000) {
            this.uV = 60000;
        }
        int optInt5 = jSONObject.optInt("req_parallel_num", 2);
        this.NpP = optInt5;
        if (optInt5 <= 0 || optInt5 > 4) {
            this.NpP = 2;
        }
        this.MC = jSONObject.optInt("bidding_token_tmax", 1000);
        int optInt6 = jSONObject.optInt("ad_load_type", 1);
        this.f10917cm = optInt6;
        if (optInt6 <= 0 || optInt6 > 2) {
            this.f10917cm = 1;
        }
        boolean optBoolean = jSONObject.optBoolean("is_mediation", false);
        this.xD = optBoolean;
        if (optBoolean) {
            pjf.vIB().Un();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("mediation_config");
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                String optString = optJSONObject.optString("adn_name");
                String optString2 = optJSONObject.optString("adn_slot_id");
                int optInt7 = optJSONObject.optInt("ad_expired_time", 3600000);
                int optInt8 = optJSONObject.optInt("req_bidding_type", 2);
                String optString3 = optJSONObject.optString("rit_cpm");
                int optInt9 = optJSONObject.optInt("show_sort");
                int optInt10 = optJSONObject.optInt("layer_time_out", 2000);
                int i11 = (optInt10 <= 0 || optInt10 > 60000) ? 2000 : optInt10;
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("server_params");
                if (optInt8 == 2) {
                    arrayList.add(new jC(optString, optString2, optInt7, optInt8, optString3, optInt9, i11, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                } else if (optInt8 == 0) {
                    arrayList2.add(new jC(optString, optString2, optInt7, optInt8, optString3, optInt9, i11, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                }
            }
            this.Jl = arrayList;
            this.Fyd = arrayList2;
            Collections.sort(arrayList);
            Collections.sort(this.Fyd);
        }
        if (!Ry(this.zJ)) {
            this.zJ = 1;
        }
        if (!Ry(this.yN)) {
            this.yN = 1;
        }
        this.f10922wb = jSONObject.optLong("waterfall_id");
        String optString4 = jSONObject.optString("waterfall_version");
        this.cD = optString4;
        this.YrO = optString4;
        this.AC = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    private static boolean Ry(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public void Ry(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.pIU = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                this.pIU.add(jSONArray.get(i10).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }

    public tU(String str, int i10) {
        this.tU = 1;
        this.zJ = 1;
        this.LbE = 2;
        this.QlQ = 1;
        this.KN = 100;
        this.ISU = 0;
        this.jC = 2;
        this.QM = 1;
        this.BOt = 3;
        this.jOT = 30;
        this.AC = 30;
        this.yN = 1;
        this.fzd = 1;
        this.f10918kj = 2;
        this.pjf = 1500;
        this.FtF = 2;
        this.ACI = IronSourceConstants.BN_AUCTION_REQUEST;
        this.vv = 0;
        this.f10921ri = 5;
        this.eJ = false;
        this.f10919kp = 0;
        this.qv = 2;
        this.Gn = -1;
        this.utO = 0;
        this.VgX = 0;
        this.f10916bi = 5;
        this.iy = true;
        this.gM = false;
        this.kV = false;
        this.f10920qi = 0;
        this.MSB = -1;
        this.xD = false;
        this.uV = 60000;
        this.NpP = 2;
        this.MC = 1000;
        this.f10917cm = 1;
        this.Jl = new ArrayList();
        this.Fyd = new ArrayList();
        this.HVo = new JSONObject();
        this.Ry = str;
        this.zJ = i10;
    }
}
