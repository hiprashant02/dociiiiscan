package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import com.bytedance.sdk.openadsdk.core.iy;
import com.ironsource.b9;
import com.vungle.ads.internal.presenter.i;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU extends com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject> {
    private final String Ry;
    private final iy tU;

    public ISU(String str, iy iyVar) {
        this.tU = iyVar;
        this.Ry = str;
    }

    public static void Ry(FtF ftF, iy iyVar) {
        ftF.Ry("appInfo", new ISU("appInfo", iyVar));
        ftF.Ry("adInfo", new ISU("adInfo", iyVar));
        ftF.Ry("sendLog", new ISU("sendLog", iyVar));
        ftF.Ry("playable_style", new ISU("playable_style", iyVar));
        ftF.Ry("getTemplateInfo", new ISU("getTemplateInfo", iyVar));
        ftF.Ry("getTeMaiAds", new ISU("getTeMaiAds", iyVar));
        ftF.Ry(b9.h.f23636o, new ISU(b9.h.f23636o, iyVar));
        ftF.Ry("getScreenSize", new ISU("getScreenSize", iyVar));
        ftF.Ry("getCloseButtonInfo", new ISU("getCloseButtonInfo", iyVar));
        ftF.Ry("getVolume", new ISU("getVolume", iyVar));
        ftF.Ry("removeLoading", new ISU("removeLoading", iyVar));
        ftF.Ry("sendReward", new ISU("sendReward", iyVar));
        ftF.Ry("subscribe_app_ad", new ISU("subscribe_app_ad", iyVar));
        ftF.Ry("download_app_ad", new ISU("download_app_ad", iyVar));
        ftF.Ry("cancel_download_app_ad", new ISU("cancel_download_app_ad", iyVar));
        ftF.Ry("unsubscribe_app_ad", new ISU("unsubscribe_app_ad", iyVar));
        ftF.Ry("landscape_click", new ISU("landscape_click", iyVar));
        ftF.Ry("clickEvent", new ISU("clickEvent", iyVar));
        ftF.Ry("renderDidFinish", new ISU("renderDidFinish", iyVar));
        ftF.Ry("dynamicTrack", new ISU("dynamicTrack", iyVar));
        ftF.Ry("skipVideo", new ISU("skipVideo", iyVar));
        ftF.Ry("muteVideo", new ISU("muteVideo", iyVar));
        ftF.Ry("changeVideoState", new ISU("changeVideoState", iyVar));
        ftF.Ry("getCurrentVideoState", new ISU("getCurrentVideoState", iyVar));
        ftF.Ry("send_temai_product_ids", new ISU("send_temai_product_ids", iyVar));
        ftF.Ry("getMaterialMeta", new ISU("getMaterialMeta", iyVar));
        ftF.Ry("endcard_load", new ISU("endcard_load", iyVar));
        ftF.Ry("pauseWebView", new ISU("pauseWebView", iyVar));
        ftF.Ry("pauseWebViewTimers", new ISU("pauseWebViewTimers", iyVar));
        ftF.Ry("webview_time_track", new ISU("webview_time_track", iyVar));
        ftF.Ry("openPrivacy", new ISU("openPrivacy", iyVar));
        ftF.Ry("openAdLandPageLinks", new ISU("openAdLandPageLinks", iyVar));
        ftF.Ry("getNativeSiteCustomData", new ISU("getNativeSiteCustomData", iyVar));
        ftF.Ry(i.CLOSE, new ISU(i.CLOSE, iyVar));
    }

    @Override // com.bytedance.sdk.component.Ry.QlQ
    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        iy.tU tUVar = new iy.tU();
        tUVar.Ry = "call";
        tUVar.zJ = this.Ry;
        tUVar.LbE = jSONObject;
        return this.tU.Ry(tUVar, 3);
    }
}
