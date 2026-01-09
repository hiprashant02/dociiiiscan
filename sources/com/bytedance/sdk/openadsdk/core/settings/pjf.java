package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.LbE.Ry.fzd;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.QlQ;
import com.bytedance.sdk.openadsdk.core.settings.TTSdkSettings;
import com.bytedance.sdk.openadsdk.core.settings.fzd;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.f4;
import com.ironsource.m5;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectorySlice;
import com.vungle.ads.internal.signals.b;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class pjf implements KN, fzd.Ry {
    private boolean ACI;
    private Set<String> BOt;
    private volatile boolean FtF;
    private final BroadcastReceiver Gn;
    final QlQ.tU<ConcurrentHashMap<String, Integer>> ISU;
    private final QlQ.tU<Map<String, Integer>> VgX;

    /* renamed from: bi  reason: collision with root package name */
    private final Set<String> f10913bi;
    private boolean eJ;
    private final com.bytedance.sdk.openadsdk.core.settings.Ry fzd;
    private QlQ.tU<JSONObject> gM;
    private final QlQ.tU<Set<String>> iy;
    QlQ.tU<com.bytedance.sdk.openadsdk.LbE.Ry.fzd> jC;

    /* renamed from: kj  reason: collision with root package name */
    private final yN f10914kj;
    private QM pIU;
    private final AtomicBoolean pjf;

    /* renamed from: ri  reason: collision with root package name */
    private int f10915ri;
    private final Runnable utO;
    private int vv;
    private final BOt yN;
    public static final String Ry = a.a("_", new CharSequence[]{"bus_con_collect", xD.eJ()});
    public static final String tU = a.a("_", new CharSequence[]{"bus_con", xD.eJ(), xD.ri(), f4.f24321f});
    public static final String zJ = a.a("_", new CharSequence[]{"bus_con", xD.eJ(), xD.ri(), "alpha"});
    private static final String QM = xD.fzd();
    private static final com.bytedance.sdk.component.jC.jC jOT = new com.bytedance.sdk.component.jC.jC("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.tU().QM();
            com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.tU().tU(false);
            com.bytedance.sdk.component.adexpress.Ry.tU.tU.tU();
            com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.tU().zJ();
        }
    };
    public static String LbE = "";
    public static String QlQ = "IABTCF_TCString";
    private static boolean AC = false;

    /* renamed from: kp  reason: collision with root package name */
    private static final ConcurrentLinkedQueue<kj.Ry> f10912kp = new ConcurrentLinkedQueue<>();
    private static final jOT qv = new jOT();
    static final ConcurrentHashMap<String, Integer> KN = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.pjf$11  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass11 extends BroadcastReceiver {
        private final Runnable tU = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.11.1
            @Override // java.lang.Runnable
            public void run() {
                qi.tU(new com.bytedance.sdk.component.jC.jC("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.11.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            pjf.this.tU();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        AnonymousClass11() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            qi.tU(new com.bytedance.sdk.component.jC.jC("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.11.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        pjf.this.Ry(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.ISU.Ry().removeCallbacks(AnonymousClass11.this.tU);
                        com.bytedance.sdk.component.utils.ISU.Ry().postDelayed(AnonymousClass11.this.tU, 10000L);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Ry {
        static final pjf Ry = new pjf();
    }

    public static boolean AH() {
        return AC;
    }

    private int APM() {
        return this.f10914kj.Ry("coppa", -99);
    }

    private Set<String> DL() {
        return (Set) this.f10914kj.Ry("perf_con_applog_send", this.f10913bi, this.iy);
    }

    private long Dct() {
        return this.f10914kj.Ry("last_req_time", 0L);
    }

    private long IYK() {
        long Ry2 = this.f10914kj.Ry("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        if (Ry2 < 0 || Ry2 > b.TWENTY_FOUR_HOURS_MILLIS) {
            return TTAdConstant.AD_MAX_EVENT_TIME;
        }
        return Ry2;
    }

    public static void JjF() {
        Context Ry2;
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ() && (Ry2 = FtF.Ry()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(Ry2.getPackageName());
                intent.setAction("_dataChanged");
                Ry2.sendBroadcast(intent);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", "", th2);
            }
        }
    }

    private static SharedPreferences LbE(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static KN vIB() {
        if (FtF.Ry() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e("Pangle", "context is null", illegalStateException);
            ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
            return qv;
        }
        return Ry.Ry;
    }

    private String wz() {
        return this.f10914kj.Ry("force_language", "");
    }

    private static int zJ(boolean z10) {
        return z10 ? 20 : 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int AC() {
        return this.f10914kj.Ry("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean ACI() {
        return this.f10914kj.Ry("ad_revenue_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String BOt() {
        return this.f10914kj.Ry("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public com.bytedance.sdk.openadsdk.LbE.Ry.fzd CD() {
        return (com.bytedance.sdk.openadsdk.LbE.Ry.fzd) this.f10914kj.Ry("perf_con_track_url_strategy", com.bytedance.sdk.openadsdk.LbE.Ry.fzd.Ry, this.jC);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public long Cn() {
        long Ry2 = this.f10914kj.Ry("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME);
        if (Ry2 < 10000) {
            return 10000L;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int Cps() {
        int Ry2 = this.f10914kj.Ry("bus_con_auto_click_delay", 3000);
        if (Ry2 <= 0) {
            return 3000;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean FBi() {
        if (this.f10914kj.Ry("read_video_from_cache", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int FGr() {
        return this.f10914kj.Ry("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean FKK() {
        return this.f10914kj.Ry("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean FQj() {
        return this.FtF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean FtF() {
        return this.f10914kj.Ry("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean Fyd() {
        if (this.f10914kj.Ry("bus_con_sec_type", Integer.MAX_VALUE) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public ISU Gn() {
        return (ISU) this.f10914kj.Ry("insert_js_config", ISU.Ry, new QlQ.tU<ISU>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.10
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public ISU tU(String str) {
                return new ISU(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int GzA() {
        return this.f10914kj.Ry(tU, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean HVo() {
        return this.f10914kj.Ry("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void ISU() {
        this.f10914kj.Ry().Ry("tt_sdk_settings").Ry("ab_test_param").Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean Jl() {
        int Ry2 = this.fzd.Ry("perf_con_apm", 100);
        if (Ry2 == 0) {
            return false;
        }
        if (Ry2 >= 0 && Ry2 < 100 && Ry2 <= ((int) (Math.random() * 100.0d))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public long KN() {
        return this.f10914kj.Ry("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public JSONObject Kk() {
        return (JSONObject) this.f10914kj.Ry("perf_con_thread_pool_config", new JSONObject(), this.gM);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean Kuk() {
        if (this.f10914kj.Ry("perf_con_use_new_thread_pool", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int LM() {
        return this.f10914kj.Ry("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String MC() {
        return this.f10914kj.Ry(AzureActiveDirectorySlice.DC_PARAMETER, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String MSB() {
        return this.fzd.Ry("apm_url", "pangolin16.sgsnssdk.com");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String NpP() {
        return this.f10914kj.Ry("dyn_draw_engine_url", QM);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public Set<String> OT() {
        return (Set) this.f10914kj.Ry("perf_con_drop2rt_skip_label_list", Collections.emptySet(), QlQ.tU);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean OgT() {
        if (this.f10914kj.Ry("perf_con_apm_native", Integer.MAX_VALUE) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean PH() {
        if (this.f10914kj.Ry("perf_con_is_new_net_thread", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean QM() {
        return !(this.f10914kj.Ry("support_tnc", 1) == 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public float Qd() {
        return this.f10914kj.Ry(zJ, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public JSONObject QlQ() {
        return (JSONObject) this.f10914kj.Ry("digest", null, QlQ.Ry);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean RBl() {
        if (this.f10914kj.Ry("bus_con_video_keep_screen_on", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String SaP() {
        return this.f10914kj.Ry("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean Sp() {
        return this.f10914kj.Ry("privacy_app_reg", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Un() {
        this.ACI = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int VgX() {
        int Ry2 = this.f10914kj.Ry("fetch_tpl_timeout_ctrl", 3000);
        if (Ry2 <= 0) {
            return 3000;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public JSONObject WI() {
        return (JSONObject) this.f10914kj.Ry("video_cache_config", null, QlQ.Ry);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean XXD() {
        if (this.f10914kj.Ry("perf_con_adlog_turn_off_retry_ad", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean YUj() {
        if (this.f10914kj.Ry("bus_con_rewardedfull_link", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int YrO() {
        int Ry2 = this.f10914kj.Ry("privacy_personalized_ad", Integer.MAX_VALUE);
        if (Ry2 != Integer.MAX_VALUE) {
            return Ry2;
        }
        int pjf = xD.pjf();
        if (pjf == 1 || pjf == 2) {
            return 2;
        }
        if (pjf == 3) {
            return 1;
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean ZRY() {
        if (!com.bytedance.sdk.component.adexpress.LbE.tU.Ry(FtF.Ry())) {
            return false;
        }
        return this.f10914kj.Ry("support_rtl", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean akK() {
        if (this.f10914kj.Ry("perf_con_adlog_turn_off_retry_stats", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String bB() {
        return this.f10914kj.Ry("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int bi() {
        int Ry2 = this.f10914kj.Ry("fetch_tpl_second", 0);
        if (Ry2 <= 0) {
            return 0;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean cD() {
        int Ry2 = this.f10914kj.Ry("privacy_ad_enable", Integer.MAX_VALUE);
        if (Ry2 == 1) {
            return true;
        }
        if (Ry2 == 0) {
            return false;
        }
        int pjf = xD.pjf();
        if (pjf == 1 || pjf == 2 || pjf == 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int cm() {
        return this.f10914kj.Ry("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public QM eJ() {
        QM qm2 = this.pIU;
        if (qm2 != null) {
            return qm2;
        }
        QM qm3 = (QM) this.yN.Ry("mediation_init_conf", QM.Ry, new QlQ.tU<QM>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public QM tU(String str) {
                return new QM(str);
            }
        });
        this.pIU = qm3;
        return qm3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String[] fEc() {
        Set<String> set;
        try {
            set = this.BOt;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.f10914kj.Ry("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    this.BOt.add(jSONArray.getString(i10));
                }
            }
            Set<String> Ry2 = yN.Ry(this.BOt);
            this.BOt = Ry2;
            if (Ry2 != null) {
                if (Ry2.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.BOt.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String fS() {
        return this.f10914kj.Ry("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int fzd() {
        DL();
        return this.f10915ri;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean gM() {
        return this.f10914kj.tU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int ib() {
        return this.f10914kj.Ry("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int il() {
        return this.f10914kj.Ry("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int iy(String str) {
        Integer num;
        Map map = (Map) this.f10914kj.Ry("perf_con_applog_rate", null, this.VgX);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean jC() {
        return this.f10914kj.Ry("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public long jM() {
        return this.f10914kj.Ry("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int jOT() {
        return this.f10914kj.Ry("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String kV() {
        return this.f10914kj.Ry("ads_url_new", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int ka() {
        return this.f10914kj.Ry("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int kj() {
        DL();
        return this.vv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean kp() {
        return this.f10914kj.Ry("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean muP() {
        return this.f10914kj.Ry(Ry, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean np() {
        if (this.f10914kj.Ry("bus_con_url_check", 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean nvZ() {
        if (this.f10914kj.Ry("privacy_debug_unlock", 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public long pIU() {
        return this.f10914kj.Ry(IronSourceConstants.EVENTS_DURATION, 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int pNK() {
        int Ry2 = this.f10914kj.Ry("perf_con_webview_cache_count", 0);
        if (Ry2 < 0) {
            return 0;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean pjf() {
        return this.f10914kj.Ry("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean qH() {
        if (this.f10914kj.Ry("global_rate", 1.0f) == 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String qi() {
        return this.f10914kj.Ry("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int qv() {
        return this.f10914kj.Ry("max", 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String ri() {
        return this.f10914kj.Ry("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int rn() {
        int Ry2 = this.f10914kj.Ry("perf_con_webview_cache_count_v3", 0);
        if (Ry2 < 0) {
            return 0;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int sI() {
        return this.f10914kj.Ry("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int uV() {
        return this.f10914kj.Ry("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String utO() {
        return this.f10914kj.Ry("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int vv() {
        return this.f10914kj.Ry("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int wJ() {
        int Ry2 = this.f10914kj.Ry("bus_con_token_thread_count", 4);
        if (Ry2 <= 0 || Ry2 > 30) {
            return 4;
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int wb() {
        return this.f10914kj.Ry("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String xD() {
        return this.f10914kj.Ry("policy_url", "");
    }

    void xcC() {
        if (!fzd.Ry()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.fzd.tU().removeCallbacks(this.utO);
        com.bytedance.sdk.openadsdk.core.fzd.tU().postDelayed(this.utO, IYK());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public Set<String> yN() {
        return DL();
    }

    private pjf() {
        this.BOt = Collections.synchronizedSet(new HashSet());
        this.yN = new BOt();
        this.fzd = new com.bytedance.sdk.openadsdk.core.settings.Ry();
        this.f10914kj = new yN(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.6
            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void Ry() {
                kj.Ry[] ryArr;
                boolean unused = pjf.AC = true;
                if (pjf.f10912kp != null && pjf.f10912kp.size() != 0 && (ryArr = (kj.Ry[]) pjf.f10912kp.toArray()) != null) {
                    for (kj.Ry ry : ryArr) {
                        ry.Ry();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void tU() {
                if (pjf.f10912kp != null && !pjf.f10912kp.isEmpty()) {
                    Iterator it2 = pjf.f10912kp.iterator();
                    while (it2.hasNext()) {
                        ((kj.Ry) it2.next()).tU();
                    }
                }
            }
        });
        this.pjf = new AtomicBoolean(false);
        this.FtF = false;
        this.ACI = false;
        this.vv = 5000;
        this.f10915ri = 10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        this.Gn = anonymousClass11;
        this.utO = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.12
            @Override // java.lang.Runnable
            public void run() {
                pjf.this.LbE(2);
                pjf.this.xcC();
            }
        };
        this.ISU = new QlQ.tU<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.13
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public ConcurrentHashMap<String, Integer> tU(String str) {
                if (TextUtils.isEmpty(str)) {
                    return pjf.KN;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        int optInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && optInt >= 0 && optInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(optInt));
                        }
                    }
                } catch (JSONException e10) {
                    Log.i("TTAD.SdkSettings", e10.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.VgX = new QlQ.tU<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public Map<String, Integer> tU(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap hashMap = new HashMap(jSONObject.length());
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int optInt = jSONObject.optInt(next, 100);
                            if (optInt >= 0 && optInt <= 100) {
                                hashMap.put(next, Integer.valueOf(optInt));
                            } else {
                                hashMap.put(next, 100);
                            }
                        }
                    }
                    return hashMap;
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.tU("get applog rate from sp failed:" + e10.getMessage());
                    return null;
                }
            }
        };
        this.f10913bi = new HashSet();
        this.iy = new QlQ.tU<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public Set<String> tU(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int optInt = jSONObject.optInt("applog_count");
                        if (optInt >= 2 && optInt <= 100) {
                            pjf.this.f10915ri = optInt;
                        }
                        int optInt2 = jSONObject.optInt("applog_interval");
                        if (optInt2 >= 100 && optInt2 <= 30000) {
                            pjf.this.vv = optInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                String string = jSONArray.getString(i10);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e10) {
                        Log.i("TTAD.SdkSettings", e10.getMessage());
                    }
                }
                if (hashSet.size() == 0) {
                    return new HashSet(Arrays.asList("click", m5.f25288v, "insight_log", "mrc_show"));
                }
                return hashSet;
            }
        };
        this.gM = new QlQ.tU<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public JSONObject tU(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", th2.getMessage());
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    return new JSONObject();
                }
                return jSONObject;
            }
        };
        this.jC = new QlQ.tU<com.bytedance.sdk.openadsdk.LbE.Ry.fzd>() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
            /* renamed from: Ry */
            public com.bytedance.sdk.openadsdk.LbE.Ry.fzd tU(String str) {
                com.bytedance.sdk.openadsdk.LbE.Ry.fzd fzdVar = new com.bytedance.sdk.openadsdk.LbE.Ry.fzd();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    fzdVar.Ry(jSONObject.optInt("enable_strategy", 0) == 1);
                    fzdVar.Ry(Ry(jSONObject.optJSONObject("default")));
                    JSONObject optJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            fzdVar.Ry(next, Ry(optJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return fzdVar;
            }

            private fzd.Ry Ry(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new fzd.Ry(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
        try {
            Context Ry2 = FtF.Ry();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                Ry2.registerReceiver(anonymousClass11, intentFilter, 4);
            } else {
                Ry2.registerReceiver(anonymousClass11, intentFilter);
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", "", e10);
        }
    }

    public static String zJ(Context context) {
        SharedPreferences LbE2;
        return (context == null || (LbE2 = LbE(context)) == null) ? "" : LbE2.getString(QlQ, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean AC(String str) {
        try {
            return VgX(str).pIU != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public JSONObject ACI(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.f10914kj.Ry("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", VgX(str).HVo);
                return jSONObject2;
            } catch (JSONException e10) {
                e = e10;
                jSONObject = jSONObject2;
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
                return jSONObject;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int BOt(String str) {
        return VgX(str).jOT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean FtF(String str) {
        return str == null || DeviceUtils.jC(FtF.Ry()) == 0 || VgX(str).yN == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int Gn(String str) {
        return VgX(str).f10920qi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int ISU(String str) {
        return VgX(str).ACI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean KN(String str) {
        return VgX(str).ISU == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int LbE() {
        return this.f10914kj.Ry("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int QM(String str) {
        if (str == null) {
            return 1500;
        }
        return VgX(str).pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean QlQ(String str) {
        int i10 = VgX(str).QlQ;
        if (i10 != 1) {
            return i10 == 2 && com.bytedance.sdk.component.utils.kj.zJ(FtF.Ry()) != 0;
        }
        return com.bytedance.sdk.component.utils.kj.LbE(FtF.Ry());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public tU VgX(String str) {
        return zJ.Ry(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean bi(String str) {
        Set set = (Set) this.f10914kj.Ry("privacy_fields_allowed", Collections.emptySet(), QlQ.tU);
        if (set.isEmpty()) {
            int pjf = xD.pjf();
            if (pjf != 1) {
                if (pjf != 2 && pjf != 3) {
                    return false;
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean jC(String str) {
        return str == null || VgX(str).fzd == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int jOT(String str) {
        return VgX(str).AC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int kp(String str) {
        return VgX(str).VgX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int pIU(String str) {
        return VgX(str).f10916bi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean pjf(String str) {
        return VgX(str).f10919kp == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean qv(String str) {
        return VgX(str).kV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean ri(String str) {
        return VgX(str).eJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean utO(String str) {
        return FtF.LbE().VgX(str).f10918kj == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int vv(String str) {
        return VgX(str).f10921ri;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int yN(String str) {
        return VgX(String.valueOf(str)).jC;
    }

    private static void tU(int i10, boolean z10) {
        Context Ry2 = FtF.Ry();
        if (Ry2 != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(Ry2.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z10);
                intent.putExtra("_source", i10);
                Ry2.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean LbE(String str) {
        return VgX(str).iy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Ry() {
        try {
            zJ.Ry();
            this.f10914kj.zJ();
            this.yN.zJ();
            this.fzd.zJ();
            Context Ry2 = FtF.Ry();
            File file = new File(new File(Ry2.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                Ry2.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int eJ(String str) {
        return VgX(str).utO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean fzd(String str) {
        return yN(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int kj(String str) {
        return VgX(str).BOt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public String zJ() {
        return this.f10914kj.Ry("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void LbE(@TTSdkSettings.FETCH_REQUEST_SOURCE int i10) {
        Ry(i10, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void iy() {
        String wz = wz();
        if (TextUtils.isEmpty(wz)) {
            return;
        }
        if (wz.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.QM.Ry(FtF.Ry(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.QM.Ry(FtF.Ry(), wz, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean zJ(String str) {
        return VgX(str).zJ == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int zJ(int i10) {
        return VgX(String.valueOf(i10)).QM;
    }

    public static int tU(Context context) {
        SharedPreferences LbE2;
        if (context == null || (LbE2 = LbE(context)) == null) {
            return -2;
        }
        if ((LbE2.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE) == Integer.MIN_VALUE && LbE2.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE) == Integer.MIN_VALUE) ? false : true) {
            return LbE2.getInt("IABTCF_gdprApplies", -1);
        }
        return -2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Ry(JSONObject jSONObject, QlQ.Ry ry) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        yN yNVar = this.f10914kj;
        String str = QM;
        String Ry2 = yNVar.Ry("dyn_draw_engine_url", str);
        final String optString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(Ry2) && !TextUtils.isEmpty(optString) && !optString.equals(Ry2)) {
            com.bytedance.sdk.openadsdk.core.fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.8
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.equals(pjf.this.f10914kj.Ry("dyn_draw_engine_url", pjf.QM), optString)) {
                        return;
                    }
                    com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.tU().zJ();
                }
            }, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
        }
        ry.Ry("dyn_draw_engine_url", optString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public synchronized void tU() {
        SystemClock.elapsedRealtime();
        boolean z10 = !this.FtF;
        this.yN.Ry(this.FtF);
        this.fzd.Ry(this.FtF);
        this.f10914kj.Ry(this.FtF);
        zJ.Ry(z10);
        com.bytedance.sdk.openadsdk.core.QM.tU().LbE(APM());
        this.FtF = true;
        SystemClock.elapsedRealtime();
        if (z10) {
            com.bytedance.sdk.openadsdk.core.fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.pjf.7
                @Override // java.lang.Runnable
                public void run() {
                    if (fzd.Ry()) {
                        pjf.this.LbE(1);
                        pjf.this.xcC();
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().tU();
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int Ry(String str) {
        if (str == null) {
            return 0;
        }
        return FtF.LbE().VgX(str).vv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int Ry(String str, boolean z10) {
        if (str == null) {
            return zJ(z10);
        }
        int i10 = VgX(str).Gn;
        return i10 != -1 ? i10 : zJ(z10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int Ry(int i10) {
        return VgX(String.valueOf(i10)).MSB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void tU(JSONObject jSONObject, QlQ.Ry ry) {
        if (jSONObject.has("is_gdpr_user")) {
            int i10 = -1;
            int optInt = jSONObject.optInt("is_gdpr_user", -1);
            if (optInt == -1 || optInt == 1 || optInt == 0) {
                i10 = optInt;
            }
            ry.Ry("isGdprUser", i10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Ry(long j10) {
        this.f10914kj.Ry().Ry("last_req_time", j10).Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Ry(@TTSdkSettings.FETCH_REQUEST_SOURCE int i10, boolean z10) {
        if (!com.bytedance.sdk.openadsdk.core.fzd.QlQ() && i10 != 1 && i10 != 2) {
            if (z10) {
                this.eJ = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.QM.tU().LbE())) {
                return;
            }
            if (this.eJ) {
                this.eJ = false;
                if (!z10) {
                    z10 = true;
                }
            }
            long Dct = Dct();
            long currentTimeMillis = System.currentTimeMillis();
            long IYK = IYK();
            long j10 = currentTimeMillis - Dct;
            if (!z10 && j10 < IYK) {
                com.bytedance.sdk.openadsdk.core.BOt.Ry.Ry();
            } else if (!fzd.Ry()) {
                tU(i10, z10);
            } else if (this.pjf.compareAndSet(false, true)) {
                qi.tU((com.bytedance.sdk.component.jC.jC) new fzd(this, this.f10914kj, this.yN, this.fzd));
                com.bytedance.sdk.openadsdk.core.fzd.tU().removeCallbacks(this.utO);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int tU(String str) {
        Integer num;
        Map map = (Map) this.f10914kj.Ry("perf_con_stats_rate", KN, this.ISU);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public int tU(int i10) {
        return VgX(String.valueOf(i10)).tU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.fzd.Ry
    public void Ry(boolean z10) {
        this.pjf.set(false);
        xcC();
        if (z10) {
            JjF();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public void Ry(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.Gn, intentFilter, 4);
            } else {
                context.registerReceiver(this.Gn, intentFilter);
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.SdkSettings", "", e10);
        }
        if (FQj()) {
            LbE(1);
            xcC();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.KN
    public boolean Ry(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene != PangleEncryptConstant.CryptDataScene.GET_ADS && cryptDataScene != PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
                return this.f10914kj.Ry("perf_con_crypt_V4_applog", false);
            }
            return this.f10914kj.Ry("perf_con_crypt_V4", false);
        }
        return this.f10914kj.Ry("perf_con_crypt_V4_get_ad", false);
    }

    public static void Ry(kj.Ry ry) {
        ConcurrentLinkedQueue<kj.Ry> concurrentLinkedQueue = f10912kp;
        if (concurrentLinkedQueue.contains(ry)) {
            return;
        }
        concurrentLinkedQueue.add(ry);
    }
}
