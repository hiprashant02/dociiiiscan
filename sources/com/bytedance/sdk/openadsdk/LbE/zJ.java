package com.bytedance.sdk.openadsdk.LbE;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.openadsdk.LbE.Ry;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.pIU;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.m5;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    @DungeonFlag
    private static void LbE(final vv vvVar, final String str, final String str2, final JSONObject jSONObject) {
        if (vvVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (vvVar.BJ() && m5.f25288v.equals(str)) {
            return;
        }
        if (m5.f25288v.equals(str)) {
            vvVar.jC(true);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        Ry(new com.bytedance.sdk.component.jC.jC("onShow") { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.49
            @Override // java.lang.Runnable
            public void run() {
                final String str3;
                if (com.bytedance.sdk.openadsdk.core.FtF.LbE().FKK()) {
                    str3 = com.bytedance.sdk.openadsdk.core.QM.Ry.Ry.Ry((Application) com.bytedance.sdk.openadsdk.core.FtF.Ry()).Ry(str2, DeviceUtils.Ry(), vvVar.UMT());
                } else {
                    str3 = "none";
                }
                zJ.Ry(currentTimeMillis, vvVar, str2, str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.49.1
                    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                    public JSONObject Ry() {
                        Object obj;
                        Object obj2;
                        try {
                            pIU.tU(vvVar);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                AnonymousClass49 anonymousClass49 = AnonymousClass49.this;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("interaction_method", vvVar.vv());
                                    AnonymousClass49 anonymousClass492 = AnonymousClass49.this;
                                    jSONObject.put("real_interaction_method", vvVar.ACI());
                                    jSONObject.put("video_skip_result", com.bytedance.sdk.openadsdk.core.FtF.LbE().yN(String.valueOf(vvVar.UMT())));
                                    jSONObject.put("au_show", str3);
                                    AnonymousClass49 anonymousClass493 = AnonymousClass49.this;
                                    com.bytedance.sdk.openadsdk.vv.Ry.Ry.Ry(vvVar, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                } else {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("interaction_method", vvVar.vv());
                                    jSONObject4.put("real_interaction_method", vvVar.ACI());
                                    jSONObject4.put("video_skip_result", com.bytedance.sdk.openadsdk.core.FtF.LbE().yN(String.valueOf(vvVar.UMT())));
                                    jSONObject4.put("au_show", str3);
                                    com.bytedance.sdk.openadsdk.vv.Ry.Ry.Ry(vvVar, jSONObject4);
                                    jSONObject2.put("ad_extra_data", jSONObject4.toString());
                                }
                                jSONObject2.putOpt("log_extra", vvVar.Cn());
                                float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - vvVar.Yd()).floatValue();
                                if (floatValue <= 0.0f) {
                                    floatValue = 0.0f;
                                }
                                jSONObject2.putOpt("show_time", Float.valueOf(floatValue));
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(vvVar.MC()));
                                String iy = vvVar.iy();
                                if (!TextUtils.isEmpty(iy) && !TextUtils.isEmpty(iy)) {
                                    jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(iy) * 100000.0f));
                                }
                                if (vvVar.Cps() != null && (obj = vvVar.Cps().get(TTAdConstant.SDK_BIDDING_TYPE)) != null && Integer.parseInt(obj.toString()) == 2 && (obj2 = vvVar.Cps().get("price")) != null) {
                                    jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj2.toString()) * 100000.0d));
                                    return jSONObject2;
                                }
                                return jSONObject2;
                            } catch (Exception unused) {
                                return jSONObject2;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if (m5.f25288v.equals(str)) {
                    if (!vvVar.TD()) {
                        if (vvVar.eB()) {
                            com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(vvVar.WI(), new zJ.tU("show_urls", vvVar));
                        } else {
                            zJ.Ry(vvVar);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        int optInt = jSONObject2.optInt("dynamic_show_type");
                        if (vvVar.EGJ() == 1 && (optInt == 7 || optInt == 10)) {
                            com.bytedance.sdk.component.utils.ISU.Ry().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.49.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("auto_click", true);
                                        AnonymousClass49 anonymousClass49 = AnonymousClass49.this;
                                        zJ.tU(vvVar, str2, "click", jSONObject3);
                                    } catch (Exception unused) {
                                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Cps());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.QM.zJ.Ry(vvVar, str3);
                }
            }
        });
    }

    public static void QlQ(vv vvVar, final com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry, final String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.31
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.zJ());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.LbE());
                    jSONObject2.put("arbi_start_x", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.QlQ());
                    jSONObject2.put("arbi_start_y", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.KN());
                    jSONObject2.put("click_duration", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.ISU());
                    jSONObject2.put("is_trigger_jump", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.jC());
                    jSONObject2.put("click_type", String.valueOf(com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.vv()));
                    if (com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.Ry() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.Ry());
                        jSONObject3.put("hit_extra", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.tU());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    eJ.tU("TTAD.AdEvent", "onWebBehaviorClick", th2.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Ry() {
        try {
            Class.forName(zJ.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void tU(vv vvVar, String str, final long j10) {
        if (vvVar != null && j10 > 0 && j10 < 200000) {
            Ry(System.currentTimeMillis(), vvVar, str, "video_click_duration", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.3
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j10);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void zJ(vv vvVar, String str, final long j10) {
        Ry(System.currentTimeMillis(), vvVar, str, "load_feeling_duration", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.6
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", th2.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    public static void QlQ(vv vvVar, String str, JSONObject jSONObject) {
        LbE(vvVar, "activity_recreate", str, jSONObject);
    }

    public static void Ry(vv vvVar, String str, final int i10) {
        Ry(System.currentTimeMillis(), vvVar, str, "open_url_h5", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.1
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i10));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void tU(vv vvVar, String str, final int i10) {
        Ry(System.currentTimeMillis(), vvVar, str, "check_meta", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.7
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().np());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void zJ(vv vvVar, String str, final int i10) {
        Ry(System.currentTimeMillis(), vvVar, str, "check_meta_more", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.8
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().np());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    /* loaded from: classes.dex */
    public static class Ry {
        public static void Ry(String str, final JSONObject jSONObject, vv vvVar) {
            String Ry = xD.Ry(vvVar);
            if (Ry == null) {
                return;
            }
            zJ.Ry(System.currentTimeMillis(), vvVar, Ry + "_landingpage", str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.Ry.1
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable th2) {
                        Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th2);
                    }
                    return jSONObject2;
                }
            });
        }

        public static void Ry(final int i10, final int i11, vv vvVar) {
            String Ry = xD.Ry(vvVar);
            if (Ry == null) {
                return;
            }
            zJ.Ry(System.currentTimeMillis(), vvVar, Ry + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.Ry.2
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("all_times", i11);
                        jSONObject2.put("hit_times", i10);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th2) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th2);
                    }
                    return jSONObject;
                }
            });
        }

        public static void Ry(final long j10, final vv vvVar, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            zJ.Ry(System.currentTimeMillis(), vvVar, str, "landingpage_init", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.Ry.3
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    int i10;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int Ry = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(ILoader.this, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        String str3 = vv.zJ;
                        int i11 = 1;
                        if (vvVar.FQj()) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        jSONObject3.put(str3, i10);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject2.put("url", vvVar.rn());
                        jSONObject2.put("channel_name", vvVar.LM());
                        if (TextUtils.isEmpty(vvVar.LM()) || Ry <= 0) {
                            i11 = 0;
                        }
                        jSONObject2.put("interceptor_status", i11);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("resource_count", Ry);
                        jSONObject2.put("resource_info", jSONObject4);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                    } catch (Throwable th2) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th2);
                    }
                    return jSONObject;
                }
            });
        }

        public static void Ry(final int i10, final int i11, final int i12, final int i13, final vv vvVar, String str, final int i14) {
            if (str == null || TextUtils.isEmpty(vvVar.LM())) {
                return;
            }
            zJ.Ry(System.currentTimeMillis(), vvVar, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.Ry.4
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    int i15;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("next_url", vv.this.rn());
                        jSONObject2.put("channel_name", vv.this.LM());
                        if (i10 <= 0) {
                            i15 = 0;
                        } else {
                            i15 = 2;
                        }
                        jSONObject2.put("preload_status", i15);
                        jSONObject2.put("first_page", i14);
                        jSONObject2.put("preload_h5_type", vv.this.KMP());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("channel_response", i10);
                        jSONObject3.put("failResourceCount", i11);
                        jSONObject3.put("successCount", i12);
                        jSONObject3.put("failCount", i13);
                        jSONObject2.put("resource_info", jSONObject3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th2) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th2);
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Ry(final vv vvVar, String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.12
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (vv.zJ(vv.this)) {
                        if (vv.this.UDz() != null) {
                            jSONObject2.putOpt("url", vv.this.UDz().zJ());
                            jSONObject2.putOpt("id", vv.this.UDz().Ry());
                            jSONObject2.putOpt("md5", vv.this.UDz().tU());
                        }
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", vv.this.Jl().a());
                        jSONObject2.putOpt("style_id", vv.this.FIK());
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void tU(final vv vvVar, String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "picture_click", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.14
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", vv.this.MSB().getNativeAdType());
                    jSONObject.put("interaction_method", vv.this.vv());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void zJ(final vv vvVar, String str) {
        if (vvVar == null || !vv.zJ(vvVar) || vvVar.UDz() == null) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_show", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.26
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", vv.this.UDz().zJ());
                    jSONObject2.putOpt("id", vv.this.UDz().Ry());
                    jSONObject2.putOpt("md5", vv.this.UDz().tU());
                    if (vv.this.Jl() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(vv.this.Jl().k()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(final vv vvVar, String str, final long j10) {
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.22
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (vv.zJ(vv.this)) {
                        if (vv.this.UDz() != null) {
                            jSONObject2.putOpt("url", vv.this.UDz().zJ());
                            jSONObject2.putOpt("id", vv.this.UDz().Ry());
                            jSONObject2.putOpt("md5", vv.this.UDz().tU());
                        }
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", vv.this.Jl().a());
                        jSONObject2.putOpt("style_id", vv.this.FIK());
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void tU(vv vvVar, String str, String str2, final JSONObject jSONObject) {
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.19
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(final vv vvVar, String str, final long j10, final int i10, final String str2, final String str3) {
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.33
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (vv.zJ(vv.this)) {
                        if (vv.this.UDz() != null) {
                            jSONObject2.putOpt("url", vv.this.UDz().zJ());
                            jSONObject2.putOpt("id", vv.this.UDz().Ry());
                            jSONObject2.putOpt("md5", vv.this.UDz().tU());
                        }
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", vv.this.Jl().a());
                        jSONObject2.putOpt("style_id", vv.this.FIK());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject2.putOpt("error_url", str3);
                        }
                        if (vv.this.Jl() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject2.put("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void tU(final long j10, final vv vvVar, String str, final String str2) {
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.25
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                    if (vv.zJ(vvVar)) {
                        if (vvVar.UDz() != null) {
                            jSONObject2.putOpt("url", vvVar.UDz().zJ());
                            jSONObject2.putOpt("id", vvVar.UDz().Ry());
                            jSONObject2.putOpt("md5", vvVar.UDz().tU());
                        }
                        jSONObject2.putOpt("from", str2);
                        if (vvVar.Jl() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", vvVar.Jl().a());
                        jSONObject2.put("style_id", vvVar.FIK());
                        if (vvVar.Jl() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void zJ(vv vvVar, final com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry, final String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.29
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.zJ());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.LbE());
                    jSONObject2.put("arbi_stay_duration", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.fzd());
                    jSONObject2.put("browsing_percentage", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.kj());
                    jSONObject2.put("out_focus_scene", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.pjf());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    eJ.tU("TTAD.AdEvent", "onWebBehaviorStay", th2.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void LbE(final vv vvVar, final String str, final int i10) {
        Ry(System.currentTimeMillis(), vvVar, str, "material_status", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.13
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("trigger_type", i10);
                    jSONObject3.put("image_mode", vvVar.wJ());
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject.toString();
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(final vv vvVar, String str, final long j10, final int i10, final int i11) {
        Ry(System.currentTimeMillis(), vvVar, str, "load", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.44
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(vv.this.vv()));
                    jSONObject2.put("first_page", i11);
                    jSONObject2.put("preload_h5_type", vv.this.KMP());
                    int i12 = i10;
                    if (i12 >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i12));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, Math.min(j10, (long) TTAdConstant.AD_MAX_EVENT_TIME));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void tU(vv vvVar, final com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry, final String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.28
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.zJ());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.LbE());
                    jSONObject2.put("arbi_load_duration", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.ACI());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    eJ.tU("TTAD.AdEvent", "onWebBehaviorLoad", th2.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void zJ(vv vvVar, final String str, final String str2, final JSONObject jSONObject) {
        if (vvVar == null || jSONObject == null) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.37
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void LbE(vv vvVar, final com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry, final String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.30
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.zJ());
                    jSONObject2.put("current_url_index", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.LbE());
                    jSONObject2.put("trigger_scroll_x", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.QM());
                    jSONObject2.put("trigger_scroll_y", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.BOt());
                    jSONObject2.put("arbi_offset_y", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.jOT());
                    jSONObject2.put("scroll_type", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.AC());
                    jSONObject2.put("scroll_duration", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.yN());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    eJ.tU("TTAD.AdEvent", "onWebBehaviorScroll", th2.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(String str, vv vvVar, String str2, final Map<String, Object> map) {
        Ry(System.currentTimeMillis(), vvVar, str2, str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.47
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void tU(vv vvVar, String str, String str2, final JSONObject jSONObject, final long j10) {
        if (vvVar == null || jSONObject == null) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.36
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void zJ(vv vvVar, final String str, final JSONObject jSONObject) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.KN, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.39
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = tU.Ry;
                return jSONObject2;
            }
        });
    }

    public static void LbE(vv vvVar, String str, JSONObject jSONObject) {
        if (vvVar == null) {
            return;
        }
        Ry(vvVar, str, -1L, jSONObject);
    }

    public static void Ry(long j10, vv vvVar, String str, String str2, final JSONObject jSONObject, ISU isu, com.bytedance.sdk.openadsdk.LbE.tU.Ry ry) {
        Ry(j10, vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.48
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                return jSONObject;
            }
        });
    }

    public static void tU(vv vvVar, final String str, final JSONObject jSONObject) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.QlQ, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.38
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = tU.Ry;
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void Ry(vv vvVar, String str, JSONObject jSONObject) {
        LbE(vvVar, m5.f25288v, str, jSONObject);
    }

    public static void tU(vv vvVar, String str, int i10, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i10);
        } catch (JSONException unused) {
        }
        tU(vvVar, str, "download_app_ad_track", jSONObject);
    }

    public static void Ry(vv vvVar) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.AC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(vvVar.WI(), true), 1, vvVar.FKK());
    }

    @DungeonFlag
    public static void Ry(final String str, final vv vvVar, final String str2, final ISU isu) {
        if (vvVar == null || isu == null || !isu.Ry()) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.50
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                int i10;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, str);
                    ISU isu2 = isu;
                    if (isu2 != null && isu2.tU() != null) {
                        JSONObject tU = isu.tU();
                        if (str2.equals("open_ad")) {
                            if (vvVar.AK()) {
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            tU.put("is_icon_only", i10);
                        }
                        jSONObject.put("ad_extra_data", tU.toString());
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(final vv vvVar, final String str, final MSB msb) {
        if (vvVar == null) {
            return;
        }
        final long LbE = msb.LbE();
        Ry(System.currentTimeMillis(), vvVar, str, "stay_duration", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.2
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                int i10;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", LbE);
                    jSONObject.put("click_time", msb.Ry);
                    if (str.equals("open_ad")) {
                        if (vvVar.AK()) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        jSONObject.put("is_icon_only", i10);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, final String str, final int i10, final String str2, final long j10, final boolean z10, final int i11, final long j11) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.LbE, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.4
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i10);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j10);
                    jSONObject.put("arbi_trigger_start", z10);
                    jSONObject.put("arbi_convert_count", i11);
                    jSONObject.put("loading_start_timestamp", j11);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, String str, final long j10, final boolean z10) {
        Ry(System.currentTimeMillis(), vvVar, str, "lp_loading", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.5
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                int i10;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (z10) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    jSONObject.put("if_lp_loading_success", i10);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, final String str, final int i10, final String str2, final int i11) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.Ry, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.9
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i10);
                    jSONObject.put("arbi_current_url", str2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("new_index", i11);
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, final String str, final int i10, final String str2, final float f10) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.tU, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.10
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i10);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f10);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, final String str, final int i10, final String str2, final String str3, final int i11) {
        Ry(System.currentTimeMillis(), vvVar, str, tU.zJ, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.11
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i10);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("load_url", str3);
                    jSONObject.put("url_flag", i11);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void Ry(final String str, final vv vvVar, final com.bytedance.sdk.openadsdk.core.model.BOt bOt, final String str2, final boolean z10, final Map<String, Object> map, final int i10) {
        final long currentTimeMillis = System.currentTimeMillis();
        Ry(new com.bytedance.sdk.component.jC.jC("onClick") { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.15
            @Override // java.lang.Runnable
            public void run() {
                vv vvVar2 = vvVar;
                if (vvVar2 == null) {
                    return;
                }
                zJ.Ry(currentTimeMillis, vvVar2, str2, str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.15.1
                    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                    public JSONObject Ry() {
                        int i11;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.BOt bOt2 = bOt;
                            if (bOt2 != null) {
                                JSONObject Ry2 = bOt2.Ry();
                                Ry2.put("is_valid", z10);
                                int i12 = i10;
                                if (i12 > 0 && i12 <= 2) {
                                    Ry2.put("user_behavior_type", i12);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey(IronSourceConstants.EVENTS_DURATION)) {
                                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, map.get(IronSourceConstants.EVENTS_DURATION));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!IronSourceConstants.EVENTS_DURATION.equals(entry.getKey())) {
                                            Ry2.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                Ry2.put("interaction_method", vvVar.vv());
                                if (str2.equals("open_ad")) {
                                    if (vvVar.AK()) {
                                        i11 = 1;
                                    } else {
                                        i11 = 0;
                                    }
                                    Ry2.put("is_icon_only", i11);
                                }
                                jSONObject.put("ad_extra_data", Ry2.toString());
                            }
                            jSONObject.putOpt("log_extra", vvVar.Cn());
                            float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - vvVar.Yd()).floatValue();
                            if (floatValue <= 0.0f) {
                                floatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(floatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(vvVar.MC()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.AC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(vvVar.Un(), true), 2, vvVar.FKK());
                }
                if ("click".equals(str)) {
                    pIU.zJ(vvVar);
                }
            }
        });
    }

    public static void Ry(vv vvVar, String str, String str2, final JSONObject jSONObject) {
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.16
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        if (jSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, jSONObject.get(IronSourceConstants.EVENTS_DURATION));
                        }
                    } catch (Exception e10) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", e10.getMessage());
                    }
                    return jSONObject2;
                }
                return null;
            }
        });
        if ("click".equals(str2)) {
            pIU.zJ(vvVar);
        }
    }

    public static void Ry(vv vvVar, String str, final int i10, final long j10) {
        Ry(System.currentTimeMillis(), vvVar, str, "video_choose", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.17
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("video_choose", i10);
                    jSONObject2.put("video_choose_duration", j10);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.toString());
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(vv vvVar, String str, final String str2, final long j10, final int i10, JSONObject jSONObject, final ISU isu) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.18
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                ISU isu2;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(IronSourceConstants.EVENTS_DURATION, j10);
                    jSONObject3.put("percent", i10);
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (isu2 = isu) != null) {
                        isu2.Ry(jSONObject2);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void Ry(vv vvVar, String str, String str2, final JSONObject jSONObject, final long j10) {
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.20
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(final vv vvVar, String str, String str2, final Map<String, Object> map) {
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.21
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        Object obj = map.get(IronSourceConstants.EVENTS_DURATION);
                        if (obj instanceof Long) {
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, obj);
                        }
                    }
                    jSONObject2.put("dp_creative_type", vvVar.zX());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void Ry(long j10, vv vvVar, String str, String str2) {
        Ry(j10, vvVar, str, str2, (com.bytedance.sdk.openadsdk.fzd.zJ.Ry) null);
    }

    @DungeonFlag
    public static void Ry(final long j10, final vv vvVar, final String str, final String str2, final com.bytedance.sdk.openadsdk.fzd.zJ.Ry ry) {
        if (vvVar == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || Ry(vvVar.pl(), str2)) {
            return;
        }
        Ry(new com.bytedance.sdk.component.jC.jC(str2) { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.23
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry ry2 = ry;
                    if (ry2 != null) {
                        jSONObject = ry2.Ry();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.putOpt("log_extra", vvVar.Cn());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(vvVar.MC()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new Ry.C0218Ry(j10, vvVar).tU(str).zJ(str2).QlQ(vvVar.FKK()).jC(vvVar.Jg()).Ry(vvVar.jM()).Ry(jSONObject).ISU(vvVar.Vr()).Ry((com.bytedance.sdk.openadsdk.LbE.tU.Ry) null);
            }
        });
    }

    public static void Ry(vv vvVar, String str, final String str2, final com.bytedance.sdk.openadsdk.fzd.zJ.Ry ry) {
        Ry(System.currentTimeMillis(), vvVar, str, "playable_track", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.24
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry ry2 = com.bytedance.sdk.openadsdk.fzd.zJ.Ry.this;
                    if (ry2 != null) {
                        jSONObject = ry2.Ry();
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("is_new_playable", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("pag_json_data", jSONObject.toString());
                    jSONObject3.put("playable_event", str2);
                    jSONObject2.put("ad_extra_data", jSONObject3.toString());
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(vv vvVar, final com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry, final String str) {
        Ry(System.currentTimeMillis(), vvVar, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.27
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.zJ());
                    jSONObject2.put("keyword", com.bytedance.sdk.openadsdk.fzd.Ry.Ry.this.FtF());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th2) {
                    eJ.tU("TTAD.AdEvent", "onWebBehaviorKeyword", th2.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(final long j10, final vv vvVar, String str) {
        if (vvVar == null || !vv.zJ(vvVar) || vvVar.UDz() == null) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str, "endcard_close", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.32
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", vv.this.UDz().zJ());
                    jSONObject2.putOpt("id", vv.this.UDz().Ry());
                    jSONObject2.putOpt("md5", vv.this.UDz().tU());
                    if (vv.this.Jl() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(vv.this.Jl().k()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(vv vvVar, String str, final String str2) {
        Ry(System.currentTimeMillis(), vvVar, str, "show_error", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.34
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(vv vvVar, String str, String str2, final long j10, final JSONObject jSONObject) {
        if (vvVar == null || jSONObject == null) {
            return;
        }
        Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.35
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j10);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", e10.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(String str, long j10) {
        com.bytedance.sdk.openadsdk.core.ISU.zJ.Ry(str, j10);
    }

    @DungeonFlag
    public static void Ry(final vv vvVar, final String str, final String str2, final String str3, final long j10, final long j11, final JSONObject jSONObject, final boolean z10) {
        if (vvVar == null || Ry(vvVar.pl(), str3)) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        Ry(new com.bytedance.sdk.component.jC.jC("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.40
            @Override // java.lang.Runnable
            public void run() {
                JSONArray optJSONArray;
                String jM = vvVar.jM();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String optString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(optString)) {
                            jSONObject2 = new JSONObject(optString);
                        }
                        if (!"click".equals(str3)) {
                            jSONObject2.put(b9.h.G, DeviceUtils.QlQ(com.bytedance.sdk.openadsdk.core.FtF.Ry()).toString());
                        }
                        if ("click".equals(str3)) {
                            if (z10) {
                                jSONObject2.put("click_scence", 1);
                            } else if (com.bytedance.sdk.openadsdk.core.model.pIU.tU(vvVar)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (vvVar.KR()) {
                            try {
                                JSONObject optJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (optJSONObject == null) {
                                    optJSONObject = new JSONObject();
                                }
                                optJSONObject.put("is_new_playable", 1);
                                if (vvVar.Bi()) {
                                    optJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", optJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("tag", str2);
                        int optInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z10 && optInt == 2) {
                            jM = jSONObject2.optString("app_log_url");
                        }
                        int i10 = 0;
                        if ("click".equals(str3)) {
                            pIU.zJ(vvVar);
                            float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - vv.tU(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (floatValue <= 0.0f) {
                                floatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(floatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.AC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()))) {
                                if (z10 && optInt == 2) {
                                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (optJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i10 < optJSONArray2.length()) {
                                            arrayList.add(optJSONArray2.optString(i10));
                                            i10++;
                                        }
                                        com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(arrayList, true), 2, String.valueOf(j10));
                                    }
                                } else {
                                    vv vvVar2 = vvVar;
                                    if (vvVar2 != null) {
                                        com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(vvVar2.Un(), true), 2, vvVar.FKK());
                                    }
                                }
                            }
                        } else if (m5.f25288v.equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.AC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry())) && z10 && optInt == 2 && (optJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i10 < optJSONArray.length()) {
                                arrayList2.add(optJSONArray.optString(i10));
                                i10++;
                            }
                            com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.pIU.Ry.Ry(arrayList2, true), 1, String.valueOf(j10));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new Ry.C0218Ry(currentTimeMillis, vvVar).LbE(str).tU(str2).zJ(str3).QlQ(String.valueOf(j10)).KN(String.valueOf(j11)).Ry(jM).Ry(jSONObject).jC(vvVar.Jg()).ISU(vvVar.Vr()).Ry((com.bytedance.sdk.openadsdk.LbE.tU.Ry) null);
            }
        });
    }

    public static void Ry(vv vvVar, String str, final long j10, final JSONObject jSONObject) {
        Ry(System.currentTimeMillis(), vvVar, "open_ad", str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.41
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j11 = j10;
                    if (j11 != -1) {
                        jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j11);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } else {
                        jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", e10.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void Ry(final com.bytedance.sdk.component.jC.jC jCVar) {
        if (jCVar == null) {
            return;
        }
        if (qi.QlQ()) {
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.42
                @Override // java.lang.Runnable
                public void run() {
                    qi.tU(com.bytedance.sdk.component.jC.jC.this, 10);
                }
            });
        } else if (!qi.KN()) {
            qi.tU(jCVar, 10);
        } else {
            jCVar.run();
        }
    }

    public static void Ry(final com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar) {
        if (tUVar == null || tUVar.tU() == null) {
            return;
        }
        final vv tU = tUVar.tU();
        final int HVo = tU.HVo();
        if (HVo == 2 || HVo == 8 || (xD.LbE(tU) && tU.Ry.LbE.equals(tUVar.Ry()))) {
            Ry(System.currentTimeMillis(), tU, tUVar.zJ(), "open_browser", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.43
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int LbE = com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.LbE();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("count", xD.fzd(com.bytedance.sdk.openadsdk.core.FtF.Ry()));
                        jSONObject2.put("interceptor", LbE);
                        jSONObject2.put("success", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.QlQ());
                        jSONObject2.put("link", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.Ry());
                        jSONObject2.put("interaction_type", HVo);
                        jSONObject2.put("real_interaction_type", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.ISU());
                        if (com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.LbE() == 9) {
                            jSONObject2.put("is_act_signals_api_available", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.jC());
                            jSONObject2.put("is_act_signals_callback", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.QM());
                        }
                        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.KN())) {
                            jSONObject2.put("exception_msg", com.bytedance.sdk.openadsdk.fzd.Ry.tU.this.KN());
                        }
                        if (LbE == 2 || LbE == 5) {
                            jSONObject2.put("meta", tU.Qd().toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Exception e10) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", e10.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Ry(vv vvVar, String str, int i10, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i10);
        } catch (JSONException unused) {
        }
        tU(vvVar, str, "open_ad_land_page_links", jSONObject);
    }

    public static void Ry(vv vvVar, String str, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final int i10, final Map<String, Object> map) {
        Ry(System.currentTimeMillis(), vvVar, str, "start_show_plb", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.45
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z10);
                    jSONObject2.put("force", z11);
                    jSONObject2.put("isFromLandingPage", z12);
                    jSONObject2.put("finishing", z13);
                    jSONObject2.put("from", i10);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Ry(final vv vvVar, final boolean z10, String str, final String str2, final long j10, final String str3, final String str4, final int i10, final String str5) {
        Ry(System.currentTimeMillis(), vvVar, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.LbE.zJ.46
            /* JADX WARN: Can't wrap try/catch for region: R(11:1|(1:(2:2|3))|(2:5|(11:7|(9:42|11|(1:(1:(1:17))(2:29|(1:31)))(2:32|(2:34|(1:36))(2:37|(1:39)))|18|(1:20)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24)(11:43|(9:45|11|(0)(0)|18|(0)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24))(11:46|(9:48|11|(0)(0)|18|(0)|21|22|23|24)|10|11|(0)(0)|18|(0)|21|22|23|24)|49|50|51|52|22|23|24|(1:(1:53))) */
            /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x008e A[Catch: all -> 0x00fe, TryCatch #2 {all -> 0x00fe, blocks: (B:3:0x000e, B:25:0x0052, B:27:0x005a, B:39:0x00cd, B:41:0x00ec, B:42:0x00f6, B:28:0x0070, B:30:0x0078, B:31:0x008e, B:33:0x0092, B:35:0x009a, B:36:0x00b0, B:38:0x00b8, B:10:0x0025, B:13:0x002f, B:16:0x0039), top: B:55:0x000e }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[Catch: all -> 0x00fe, TryCatch #2 {all -> 0x00fe, blocks: (B:3:0x000e, B:25:0x0052, B:27:0x005a, B:39:0x00cd, B:41:0x00ec, B:42:0x00f6, B:28:0x0070, B:30:0x0078, B:31:0x008e, B:33:0x0092, B:35:0x009a, B:36:0x00b0, B:38:0x00b8, B:10:0x0025, B:13:0x002f, B:16:0x0039), top: B:55:0x000e }] */
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public org.json.JSONObject Ry() {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.LbE.zJ.AnonymousClass46.Ry():org.json.JSONObject");
            }
        });
    }

    private static boolean Ry(int i10, String str) {
        int iy;
        try {
            Set<String> OT = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().OT();
            if ((i10 == 1 && OT != null && OT.contains(str)) || (iy = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().iy(str)) == 0) {
                return true;
            }
            if (iy != 100) {
                return ((int) ((Math.random() * 100.0d) + 1.0d)) > iy;
            }
            return false;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdEvent", th2.getMessage());
            return false;
        }
    }
}
