package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.multipro.tU.Ry;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.microsoft.identity.client.internal.MsalUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kV {
    private static boolean Ry = false;

    public static void Ry(boolean z10) {
        Ry = z10;
    }

    public static boolean tU(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, String str2, boolean z10) {
        try {
            Intent Ry2 = Ry(context, str, vvVar, i10, (PAGNativeAd) null, (PangleAd) null, str2, z10, true);
            if (!(context instanceof Activity)) {
                Ry2.addFlags(268435456);
            }
            context.startActivity(Ry2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static com.bytedance.sdk.openadsdk.fzd.Ry.tU Ry(int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar = new com.bytedance.sdk.openadsdk.fzd.Ry.tU();
        tUVar.Ry(tU.Ry.Ry);
        tUVar.Ry(vvVar);
        tUVar.tU(xD.Ry(vvVar));
        tUVar.Ry(i10);
        tUVar.Ry(false);
        tUVar.tU(vvVar.HVo());
        return tUVar;
    }

    public static boolean Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2, boolean z10, int i11) {
        String Ry2;
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(-1, vvVar));
        if (context != null && vvVar != null && i10 != -1) {
            com.bytedance.sdk.openadsdk.core.model.jOT akK = vvVar.akK();
            HashMap hashMap = new HashMap();
            if (vvVar.zX() == 0) {
                hashMap.put("dpl_probability_jump", Boolean.valueOf(i11 >= 11));
            }
            if (i11 != 0 && vvVar.OT()) {
                hashMap.put("dsp_click_type", Integer.valueOf(i11));
            }
            if (akK != null && !TextUtils.isEmpty(akK.Ry())) {
                if (Ry(context, vvVar, i10, str, z10, hashMap)) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(2, vvVar));
                    return true;
                }
                if (akK.zJ() != 2 || vvVar.wJ() == 5 || vvVar.wJ() == 15) {
                    if (akK.zJ() == 1 && !TextUtils.isEmpty(akK.tU())) {
                        Ry2 = akK.tU();
                    } else {
                        Ry2 = Ry(vvVar);
                    }
                } else if (kn2 != null) {
                    if (!kn2.Ry()) {
                        if (kn2.QlQ()) {
                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_fallback_url", hashMap);
                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(3, vvVar));
                            return true;
                        }
                        Ry2 = Ry(akK, vvVar);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(3, vvVar));
                    } else {
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_fallback_url", hashMap);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(3, vvVar));
                        return true;
                    }
                } else {
                    Ry2 = Ry(akK, vvVar);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_fallback_url", hashMap);
            } else {
                Ry2 = Ry(vvVar);
            }
            String str2 = Ry2;
            if (vvVar.zX() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String substring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(4, vvVar));
                return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE.Ry(context, str2, substring, str, vvVar);
            }
            return Ry(context, vvVar, i10, pAGNativeAd, pangleAd, str, z10, str2);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(1, vvVar));
        return false;
    }

    private static String Ry(com.bytedance.sdk.openadsdk.core.model.jOT jot, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (!TextUtils.isEmpty(jot.tU())) {
            return jot.tU();
        }
        return Ry(vvVar);
    }

    private static String Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar.OT() && vvVar.Sp() != null) {
            return vvVar.Sp().QM();
        }
        return vvVar.rn();
    }

    public static boolean Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, String str, boolean z10, Map<String, Object> map) {
        if (vvVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.jOT akK = vvVar.akK();
        if (akK != null && !TextUtils.isEmpty(akK.Ry())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String Ry2 = akK.Ry();
            if (com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry()) {
                return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry(context, Ry2, vvVar, i10, map2, z10);
            }
            Uri parse = Uri.parse(Ry2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            if (xD.jC(context)) {
                xD.tU tU = xD.tU(context, intent);
                if (tU.tU > 0) {
                    if (FtF.LbE().jC()) {
                        xD.Ry(vvVar, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(tU.tU));
                    map2.put("url", Ry2);
                    ComponentName componentName = tU.Ry;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_url_app", map2);
                    try {
                        context.startActivity(intent);
                        com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(map2).Ry(vvVar, str);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("dp_start_act_success", vvVar, str, map2);
                        return true;
                    } catch (Exception e10) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", e10.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        LbE.Ry(vvVar, str, -4, jSONObject);
                        if (!FtF.LbE().jC()) {
                            Ry(context, vvVar.rn(), vvVar, i10, str, z10);
                            com.bytedance.sdk.component.utils.AC.Ry("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e10);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                LbE.Ry(vvVar, str, -3, jSONObject2);
            } else {
                try {
                    if (FtF.LbE().jC()) {
                        xD.Ry(vvVar, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "open_url_app", map2);
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(map2).Ry(vvVar, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        LbE.Ry(vvVar, str, akK == null ? -1 : -2, akK != null ? akK.LbE() : null);
        return false;
    }

    public static boolean Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, boolean z10, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.pIU.tU(vvVar)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(5, vvVar));
            return false;
        }
        int HVo = vvVar.HVo();
        if (HVo != 2 && HVo != 8) {
            com.bytedance.sdk.component.utils.tU.Ry(context, Ry(context, str2, vvVar, i10, pAGNativeAd, pangleAd, str, z10), null);
            Ry = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.ri.Ry(context, str2, vvVar, tU.Ry.Ry);
    }

    public static boolean Ry(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, String str2, boolean z10) {
        try {
            context.startActivity(Ry(context, str, vvVar, i10, (PAGNativeAd) null, (PangleAd) null, str2, z10));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent Ry(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z10) {
        return Ry(context, str, vvVar, i10, pAGNativeAd, pangleAd, str2, z10, false);
    }

    private static Intent Ry(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z10, boolean z11) {
        Intent intent;
        if (!z11 && com.bytedance.sdk.openadsdk.core.model.pIU.tU(vvVar) && (pAGNativeAd != null || pangleAd != null)) {
            intent = new Intent(context, TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", Ry(vvVar, z10));
            String AC = com.bytedance.sdk.openadsdk.core.model.pIU.AC(vvVar);
            if (!TextUtils.isEmpty(AC)) {
                if (AC.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                    str = AC + "&orientation=portrait";
                } else {
                    str = AC + "?orientation=portrait";
                }
            }
        } else {
            intent = (z11 || vvVar.HVo() != 3 || !(vvVar.ACI() == 2 || (vvVar.ACI() == 1 && Ry)) || vvVar.yBS()) ? new Intent(context, TTLandingPageActivity.class) : new Intent(context, TTVideoLandingPageLink2Activity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", vvVar.LM());
        intent.putExtra("web_title", vvVar.ka());
        intent.putExtra("sdk_version", BuildConfig.VERSION_CODE);
        intent.putExtra("adid", vvVar.FKK());
        intent.putExtra("log_extra", vvVar.Cn());
        com.bytedance.sdk.openadsdk.multipro.tU.Ry ry = null;
        intent.putExtra("icon_url", vvVar.FBi() == null ? null : vvVar.FBi().Ry());
        intent.putExtra("event_tag", str2);
        intent.putExtra(BoxEvent.FIELD_SOURCE, i10);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, vvVar.Qd().toString());
        } else {
            qv.Ry().KN();
            qv.Ry().Ry(vvVar);
        }
        if (vvVar.wJ() == 5 || vvVar.wJ() == 15 || vvVar.wJ() == 50) {
            if (pAGNativeAd != null) {
                if (pAGNativeAd instanceof Ry.InterfaceC0257Ry) {
                    ry = ((Ry.InterfaceC0257Ry) pAGNativeAd).KN();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.Ry.tU.Ry.tU) {
                    ry = ((com.bytedance.sdk.openadsdk.Ry.tU.Ry.tU) pAGNativeAd).tU();
                }
                if (ry != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ry.Ry().toString());
                }
            }
            if ((pangleAd instanceof com.bytedance.sdk.openadsdk.core.zJ.KN) && (ry = ((com.bytedance.sdk.openadsdk.core.zJ.KN) pangleAd).zJ()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ry.Ry().toString());
            }
            if (ry != null) {
                intent.putExtra("video_is_auto_play", ry.LbE);
                if (com.bytedance.sdk.component.utils.AC.LbE()) {
                    ry.Ry().toString();
                }
            }
        }
        return intent;
    }

    private static boolean Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, boolean z10) {
        if (z10 && vvVar != null && vvVar.HVo() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.pIU.tU(vvVar);
        }
        return false;
    }
}
