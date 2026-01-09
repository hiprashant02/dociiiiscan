package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.VgX;
import com.bytedance.sdk.openadsdk.core.settings.QlQ;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.qv;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectorySlice;
import com.vungle.ads.internal.signals.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN extends kj {
    static final ArrayList<String> LbE = new ArrayList<>(Arrays.asList("ja", "en", "ko", "zh", "th", "vi", "id", "ru", "ar", "fr", "de", "it", "es", "hi", "pt", "zh-Hant", "ms", "pl", "tr"));
    private Set<String> QlQ;
    public boolean zJ;

    public yN(kj.Ry ry) {
        super("tt_sdk_settings.prop", ry);
        this.QlQ = Collections.synchronizedSet(new HashSet());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ
    public void Ry(JSONObject jSONObject) {
        int optInt;
        QlQ.Ry Ry = Ry();
        JSONObject QlQ = pjf.vIB().QlQ();
        JSONObject optJSONObject = jSONObject.optJSONObject("digest");
        this.zJ = (optJSONObject == null || QlQ == null || !optJSONObject.toString().equals(QlQ.toString())) ? false : true;
        if (optJSONObject != null) {
            Ry.Ry("digest", optJSONObject.toString());
        } else {
            Ry.Ry("digest");
        }
        Ry.Ry("data_time", jSONObject.optLong("data_time"));
        if (jSONObject.has("req_inter_min")) {
            long optLong = jSONObject.optLong("req_inter_min", 10L) * 60 * 1000;
            if (optLong < 0 || optLong > b.TWENTY_FOUR_HOURS_MILLIS) {
                optLong = TTAdConstant.AD_MAX_EVENT_TIME;
            }
            Ry.Ry("req_inter_min", optLong);
        }
        if (jSONObject.has("lp_new_style")) {
            Ry.Ry("landingpage_new_style", jSONObject.optInt("lp_new_style", Integer.MAX_VALUE));
        }
        if (jSONObject.has("blank_detect_rate")) {
            int optInt2 = jSONObject.optInt("blank_detect_rate", 30);
            Ry.Ry("blank_detect_rate", (optInt2 < 0 || optInt2 > 100) ? 30 : 30);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("feq_policy");
        if (optJSONObject2 != null) {
            if (optJSONObject2.has(IronSourceConstants.EVENTS_DURATION)) {
                Ry.Ry(IronSourceConstants.EVENTS_DURATION, optJSONObject2.optLong(IronSourceConstants.EVENTS_DURATION) * 1000);
            }
            if (optJSONObject2.has("max")) {
                Ry.Ry("max", optJSONObject2.optInt("max"));
            }
        }
        if (jSONObject.has("vbtt")) {
            Ry.Ry("vbtt", jSONObject.optInt("vbtt", 5));
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("abtest");
        if (optJSONObject3 != null) {
            if (optJSONObject3.has("version")) {
                Ry.Ry("ab_test_version", optJSONObject3.optString("version"));
            }
            if (optJSONObject3.has("param")) {
                Ry.Ry("ab_test_param", optJSONObject3.optString("param"));
            }
        } else {
            pjf.vIB().ISU();
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("log_rate_conf");
        if (optJSONObject4 != null && optJSONObject4.has("global_rate")) {
            Ry.Ry("global_rate", (float) optJSONObject4.optDouble("global_rate", 1.0d));
        }
        if (jSONObject.has("pyload_h5")) {
            Ry.Ry("pyload_h5", jSONObject.optString("pyload_h5"));
        }
        if (jSONObject.has("pure_pyload_h5")) {
            Ry.Ry("playableLoadH5Url", jSONObject.optString("pure_pyload_h5"));
        }
        if (jSONObject.has("ads_url")) {
            Ry.Ry("ads_url_new", jSONObject.optString("ads_url"));
        }
        if (jSONObject.has("app_log_url")) {
            Ry.Ry("app_log_url", jSONObject.optString("app_log_url"));
        }
        if (jSONObject.has("coppa")) {
            int optInt3 = jSONObject.optInt("coppa", -99);
            com.bytedance.sdk.openadsdk.core.QM.tU().LbE(optInt3);
            Ry.Ry("coppa", optInt3);
        }
        if (jSONObject.has("privacy_url")) {
            Ry.Ry("policy_url", jSONObject.optString("privacy_url"));
        }
        if (jSONObject.has("consent_url")) {
            Ry.Ry("consent_url", jSONObject.optString("consent_url"));
        }
        if (jSONObject.has("ivrv_downward")) {
            Ry.Ry("ivrv_downward", jSONObject.optInt("ivrv_downward", 0));
        }
        if (jSONObject.has(AzureActiveDirectorySlice.DC_PARAMETER)) {
            Ry.Ry(AzureActiveDirectorySlice.DC_PARAMETER, jSONObject.optString(AzureActiveDirectorySlice.DC_PARAMETER));
        }
        pjf.vIB().Ry(jSONObject, Ry);
        pjf.vIB().tU(jSONObject, Ry);
        if (jSONObject.has("if_both_open")) {
            Ry.Ry("if_both_open", jSONObject.optInt("if_both_open", 0));
        }
        if (jSONObject.has("support_tnc")) {
            Ry.Ry("support_tnc", jSONObject.optInt("support_tnc", 1));
        }
        if (jSONObject.has("insert_js_config")) {
            Ry.Ry("insert_js_config", jSONObject.optString("insert_js_config", ""));
        }
        if (jSONObject.has("max_tpl_cnts")) {
            Ry.Ry("max_tpl_cnts", jSONObject.optInt("max_tpl_cnts", 100));
        }
        JSONObject optJSONObject5 = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject5 != null) {
            if (optJSONObject5.has("force_language")) {
                String optString = optJSONObject5.optString("force_language");
                if (!TextUtils.isEmpty(optString) && LbE.contains(optString)) {
                    Ry.Ry("force_language", optString);
                }
            }
            if (optJSONObject5.has("fetch_tpl_timeout_ctrl")) {
                Ry.Ry("fetch_tpl_timeout_ctrl", optJSONObject5.optInt("fetch_tpl_timeout_ctrl", 3000));
            }
            if (optJSONObject5.has("fetch_tpl_second")) {
                Ry.Ry("fetch_tpl_second", optJSONObject5.optInt("fetch_tpl_second", 0));
            }
            if (optJSONObject5.has("support_gzip")) {
                Ry.Ry("support_gzip", optJSONObject5.optBoolean("support_gzip", false));
            }
            if (optJSONObject5.has("aes_key")) {
                Ry.Ry("aes_key", optJSONObject5.optString("aes_key"));
            }
            if (optJSONObject5.has("support_rtl")) {
                Ry.Ry("support_rtl", optJSONObject5.optBoolean("support_rtl", false));
            }
            if (optJSONObject5.has("ad_revenue_enable")) {
                Ry.Ry("ad_revenue_enable", optJSONObject5.optBoolean("ad_revenue_enable", true));
            }
            if (optJSONObject5.has("gecko_hosts")) {
                try {
                    this.QlQ.clear();
                    JSONArray optJSONArray = optJSONObject5.optJSONArray("gecko_hosts");
                    if (optJSONArray != null && optJSONArray.length() != 0) {
                        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                            this.QlQ.add(optJSONArray.getString(i10));
                        }
                    }
                    this.QlQ = Ry(this.QlQ);
                    Ry.Ry("gecko_hosts", optJSONArray.toString());
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU("GeckoLog: settings json error ".concat(String.valueOf(th2)));
                }
            }
        }
        if (jSONObject.has("read_video_from_cache")) {
            Ry.Ry("read_video_from_cache", jSONObject.optInt("read_video_from_cache", 1));
        }
        zJ.Ry(jSONObject.optJSONArray("ad_slot_conf_list"));
        JSONObject optJSONObject6 = jSONObject.optJSONObject("privacy");
        if (optJSONObject6 != null) {
            if (optJSONObject6.has("ad_enable")) {
                Ry.Ry("privacy_ad_enable", optJSONObject6.optInt("ad_enable", Integer.MAX_VALUE));
            }
            if (optJSONObject6.has("personalized_ad")) {
                Ry.Ry("privacy_personalized_ad", optJSONObject6.optInt("personalized_ad", Integer.MAX_VALUE));
            }
            if (optJSONObject6.has("sladar_enable")) {
                Ry.Ry("privacy_sladar_enable", optJSONObject6.optInt("sladar_enable", Integer.MAX_VALUE));
            }
            if (optJSONObject6.has("app_log_enable")) {
                Ry.Ry("privacy_app_log_enable", optJSONObject6.optInt("app_log_enable", Integer.MAX_VALUE));
            }
            if (optJSONObject6.has("debug_unlock")) {
                Ry.Ry("privacy_debug_unlock", optJSONObject6.optInt("debug_unlock", Integer.MAX_VALUE));
            }
            if (optJSONObject6.has("fields_allowed")) {
                String optString2 = optJSONObject6.optString("fields_allowed", "");
                if (!TextUtils.isEmpty(optString2)) {
                    Ry.Ry("privacy_fields_allowed", optString2);
                } else {
                    Ry.Ry("privacy_fields_allowed");
                }
            }
            if (optJSONObject6.has("app_reg")) {
                int optInt4 = optJSONObject6.optInt("app_reg", 1);
                if (optInt4 == 0 && VgX.Ry().ISU() == 1) {
                    qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.yN.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(FtF.Ry(), "Appid is not registered on pangle media platform", 1).show();
                        }
                    });
                }
                Ry.Ry("privacy_app_reg", optInt4 != 0);
            }
        }
        if (jSONObject.has("video_cache_config")) {
            Ry.Ry("video_cache_config", jSONObject.optString("video_cache_config"));
        }
        if (jSONObject.has("loaded_recall_time")) {
            int optInt5 = jSONObject.optInt("loaded_recall_time", 0);
            if (optInt5 != 0 && optInt5 != 1) {
                optInt5 = 0;
            }
            Ry.Ry("loadedCallbackOpportunity", optInt5);
        }
        if (jSONObject.has("load_strategy")) {
            int optInt6 = jSONObject.optInt("load_strategy", 0);
            if (optInt6 != 0 && optInt6 != 1) {
                optInt6 = 0;
            }
            Ry.Ry("load_callback_strategy", optInt6);
        }
        if (jSONObject.has("splash_video_load_strategy")) {
            int optInt7 = jSONObject.optInt("splash_video_load_strategy", 0);
            Ry.Ry("splash_video_load_strategy", (optInt7 < 0 || optInt7 > 3) ? 0 : 0);
        }
        if (jSONObject.has("allow_blind_mode_request_ad")) {
            Ry.Ry("allow_blind_mode_request_ad", jSONObject.optBoolean("allow_blind_mode_request_ad", false));
        }
        JSONObject optJSONObject7 = jSONObject.optJSONObject("bus_con");
        if (optJSONObject7 != null) {
            if (optJSONObject7.has("bus_con_send_log_type")) {
                Ry.Ry("bus_con_send_log_type", optJSONObject7.optInt("bus_con_send_log_type", 1));
            }
            if (optJSONObject7.has("bus_con_sec_type")) {
                Ry.Ry("bus_con_sec_type", optJSONObject7.optInt("bus_con_sec_type", Integer.MAX_VALUE));
            }
            if (optJSONObject7.has("bus_con_dislike_report_raw")) {
                Ry.Ry("bus_con_dislike_report_raw", optJSONObject7.optBoolean("bus_con_dislike_report_raw", false));
            }
            if (optJSONObject7.has("bus_con_adshow_check_enable")) {
                Ry.Ry("bus_con_adshow_check_enable", optJSONObject7.optBoolean("bus_con_adshow_check_enable", true));
            }
            if (optJSONObject7.has("bus_con_tnc_interval")) {
                Ry.Ry("bus_con_tnc_interval", optJSONObject7.optLong("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME));
            }
            if (optJSONObject7.has("bus_con_token_thread_count")) {
                Ry.Ry("bus_con_token_thread_count", optJSONObject7.optInt("bus_con_token_thread_count", 4));
            }
            if (optJSONObject7.has("bus_con_video_keep_screen_on")) {
                Ry.Ry("bus_con_video_keep_screen_on", optJSONObject7.optInt("bus_con_video_keep_screen_on", 1));
            }
            if (optJSONObject7.has("bus_con_auto_click_delay")) {
                Ry.Ry("bus_con_auto_click_delay", optJSONObject7.optInt("bus_con_auto_click_delay", 3000));
            }
            if (optJSONObject7.has("bus_con_express_host")) {
                Ry.Ry("bus_con_express_host", optJSONObject7.optString("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/"));
            }
            if (optJSONObject7.has("bus_con_rewardedfull_link")) {
                Ry.Ry("bus_con_rewardedfull_link", optJSONObject7.optInt("bus_con_rewardedfull_link", 0));
            }
            if (optJSONObject7.has("bus_con_check_clz")) {
                Ry.Ry("bus_con_check_clz", optJSONObject7.optString("bus_con_check_clz", ""));
            }
            if (optJSONObject7.has("bus_con_url_check")) {
                Ry.Ry("bus_con_url_check", optJSONObject7.optInt("bus_con_url_check", 1));
            }
            if (optJSONObject7.has("bus_con_behavior_count")) {
                Ry.Ry("bus_con_behavior_count", optJSONObject7.optInt("bus_con_behavior_count", 300));
            }
            String str = pjf.Ry;
            if (optJSONObject7.has(str)) {
                Ry.Ry(str, optJSONObject7.optBoolean(str, false));
            }
            String str2 = pjf.tU;
            if (optJSONObject7.has(str2)) {
                Ry.Ry(str2, optJSONObject7.optInt(str2, 10000));
            }
            String str3 = pjf.zJ;
            if (optJSONObject7.has(str3)) {
                Ry.Ry(str3, (float) optJSONObject7.optDouble(str3, 1.0d));
            }
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject optJSONObject8 = jSONObject.optJSONObject("perf_con");
                if (optJSONObject8 != null) {
                    if (optJSONObject8.has("perf_con_stats_rate")) {
                        String optString3 = optJSONObject8.optString("perf_con_stats_rate");
                        if (!TextUtils.isEmpty(optString3)) {
                            Ry.Ry("perf_con_stats_rate", optString3);
                        }
                    }
                    if (optJSONObject8.has("perf_con_applog_send")) {
                        String optString4 = optJSONObject8.optString("perf_con_applog_send");
                        if (!TextUtils.isEmpty(optString4)) {
                            Ry.Ry("perf_con_applog_send", optString4);
                        }
                    }
                    if (optJSONObject8.has("perf_con_apm_native")) {
                        Ry.Ry("perf_con_apm_native", optJSONObject8.optInt("perf_con_apm_native"));
                    }
                    if (optJSONObject8.has("perf_con_webview_preload_cache")) {
                        Ry.Ry("perf_con_webview_preload_cache", optJSONObject8.optInt("perf_con_webview_preload_cache"));
                    }
                    if (optJSONObject8.has("perf_con_webview_preload_cache_v3")) {
                        Ry.Ry("perf_con_webview_preload_cache_v3", optJSONObject8.optInt("perf_con_webview_preload_cache_v3"));
                    }
                    if (optJSONObject8.has("perf_con_webview_cache_count")) {
                        Ry.Ry("perf_con_webview_cache_count", optJSONObject8.optInt("perf_con_webview_cache_count", 0));
                    }
                    if (optJSONObject8.has("perf_con_webview_cache_count_v3")) {
                        Ry.Ry("perf_con_webview_cache_count_v3", optJSONObject8.optInt("perf_con_webview_cache_count_v3", 0));
                    }
                    if (optJSONObject8.has("perf_con_thread_stack_size") && (optInt = optJSONObject8.optInt("perf_con_thread_stack_size")) >= -524288 && optInt <= 0) {
                        Ry.Ry("perf_con_thread_stack_size", optInt);
                    }
                    if (optJSONObject8.has("perf_con_use_new_thread_pool")) {
                        Ry.Ry("perf_con_use_new_thread_pool", optJSONObject8.optInt("perf_con_use_new_thread_pool", 0));
                    }
                    if (optJSONObject8.has("perf_con_thread_pool_config")) {
                        String optString5 = optJSONObject8.optString("perf_con_thread_pool_config");
                        if (!TextUtils.isEmpty(optString5)) {
                            Ry.Ry("perf_con_thread_pool_config", optString5);
                        }
                    }
                    if (optJSONObject8.has("perf_con_is_new_net_thread")) {
                        Ry.Ry("perf_con_is_new_net_thread", optJSONObject8.optInt("perf_con_is_new_net_thread", 0));
                    }
                    if (optJSONObject8.has("perf_con_use_prop")) {
                        qv.Ry(optJSONObject8.optInt("perf_con_use_prop", 1));
                    }
                    if (optJSONObject8.has("perf_con_adlog_expire_time")) {
                        Ry.Ry("perf_con_adlog_expire_time", optJSONObject8.optLong("perf_con_adlog_expire_time"));
                    }
                    if (optJSONObject8.has("perf_con_adlog_turn_off_retry_ad")) {
                        Ry.Ry("perf_con_adlog_turn_off_retry_ad", optJSONObject8.optLong("perf_con_adlog_turn_off_retry_ad"));
                    }
                    if (optJSONObject8.has("perf_con_adlog_turn_off_retry_stats")) {
                        Ry.Ry("perf_con_adlog_turn_off_retry_stats", optJSONObject8.optLong("perf_con_adlog_turn_off_retry_stats"));
                    }
                    if (optJSONObject8.has("perf_con_applog_rate")) {
                        Ry.Ry("perf_con_applog_rate", optJSONObject8.optString("perf_con_applog_rate"));
                    }
                    if (optJSONObject8.has("perf_con_track_url_strategy")) {
                        Ry.Ry("perf_con_track_url_strategy", optJSONObject8.optString("perf_con_track_url_strategy"));
                    }
                    if (optJSONObject8.has("perf_con_drawable_code")) {
                        Ry.Ry("perf_con_drawable_code", optJSONObject8.optInt("perf_con_drawable_code", 0));
                    }
                    if (optJSONObject8.has("perf_con_close_button_delay_check_time")) {
                        Ry.Ry("perf_con_close_button_delay_check_time", optJSONObject8.optInt("perf_con_close_button_delay_check_time", -1));
                    }
                    if (optJSONObject8.has("perf_con_drop2rt_skip_label_list")) {
                        Ry.Ry("perf_con_drop2rt_skip_label_list", optJSONObject8.optString("perf_con_drop2rt_skip_label_list"));
                    }
                    if (optJSONObject8.has("perf_con_crypt_V4_get_ad")) {
                        Ry.Ry("perf_con_crypt_V4_get_ad", optJSONObject8.optBoolean("perf_con_crypt_V4_get_ad", false));
                    }
                    if (optJSONObject8.has("perf_con_crypt_V4_applog")) {
                        Ry.Ry("perf_con_crypt_V4_applog", optJSONObject8.optBoolean("perf_con_crypt_V4_applog", false));
                    }
                    if (optJSONObject8.has("perf_con_crypt_V4")) {
                        Ry.Ry("perf_con_crypt_V4", optJSONObject8.optBoolean("perf_con_crypt_V4", false));
                    }
                }
            } catch (Throwable th3) {
                com.bytedance.sdk.component.utils.AC.Ry("SettingsDefaultRepository", th3.getMessage());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("app_common_config", optJSONObject5);
            jSONObject2.put("perf_con", jSONObject.optJSONObject("perf_con"));
            jSONObject2.put("bus_con", jSONObject.optJSONObject("bus_con"));
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("SettingsDefaultRepository", "coreSettingJson", e10.getMessage());
        }
        Ry.Ry("core_settings", jSONObject2.toString());
        if (jSONObject.has("dual_event_url")) {
            Ry.Ry("dual_event_url", jSONObject.optString("dual_event_url"));
        }
        Ry.Ry();
        pjf.vIB().iy();
        LbE();
    }

    public static Set<String> Ry(Set<String> set) {
        try {
            if (set == null) {
                return new HashSet();
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet;
        } catch (Throwable unused) {
            return new HashSet();
        }
    }
}
