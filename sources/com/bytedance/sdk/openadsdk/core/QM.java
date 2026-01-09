package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import w3.a;
/* loaded from: classes.dex */
public class QM {
    private static boolean ACI = false;
    public static yN Ry;
    public static final Set<String> tU = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.QM.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private boolean AC;
    private String BOt;
    private Integer FtF;
    private int ISU;
    private String KN;
    private String LbE;
    private String QM;
    private String QlQ;
    private String eJ;
    private Bitmap fzd;
    private boolean jC;
    private int jOT;

    /* renamed from: kj  reason: collision with root package name */
    private Integer f10848kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.yN.zJ.zJ f10849kp;
    private volatile ConcurrentHashMap<String, LbE.Ry> pIU;
    private Integer pjf;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10850ri;
    private int vv;
    private boolean yN;
    private boolean zJ;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static final QM Ry = new QM();
    }

    public static boolean kp() {
        return ACI;
    }

    public static void pIU() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            ACI = true;
        }
    }

    public String AC() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("sp_global_file", "keywords", null);
        }
        return this.QM;
    }

    public boolean ACI() {
        return "com.union_test.internationad".equals(xD.QlQ());
    }

    public int BOt() {
        int Ry2 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_coppa", -99);
        this.vv = Ry2;
        if (Ry2 == -99) {
            this.vv = jC();
        }
        return this.vv;
    }

    public boolean FtF() {
        return tU.contains(this.LbE);
    }

    public int ISU() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_icon_id", "icon_id", 0);
        }
        return this.ISU;
    }

    public String KN() {
        if (TextUtils.isEmpty(this.KN)) {
            this.KN = Ry(FtF.Ry());
        }
        return this.KN;
    }

    public String LbE() {
        if (TextUtils.isEmpty(this.LbE)) {
            String Ry2 = Ry("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(Ry2)) {
                this.LbE = Ry2;
            }
        }
        return this.LbE;
    }

    public int QM() {
        Integer num = this.pjf;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "tt_gdpr", -1);
    }

    public String QlQ() {
        String str = this.QlQ;
        if (str != null) {
            return str;
        }
        String Ry2 = Ry("mediation_info", Long.MAX_VALUE);
        this.QlQ = Ry2;
        if (Ry2 == null) {
            this.QlQ = "";
        }
        return this.QlQ;
    }

    public void eJ() {
        try {
            if (this.pIU != null && this.pIU.size() == 0) {
                this.pIU = null;
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public com.bytedance.sdk.openadsdk.core.yN.zJ.zJ fzd() {
        if (this.f10849kp == null) {
            this.f10849kp = new com.bytedance.sdk.openadsdk.core.yN.zJ.zJ(10, 8);
        }
        return this.f10849kp;
    }

    public int jC() {
        Integer num = this.f10848kj;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "sdk_coppa", -1);
    }

    public boolean jOT() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "is_paid", false);
        }
        return this.jC;
    }

    public boolean kj() {
        return true;
    }

    public Bitmap pjf() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return com.bytedance.sdk.component.utils.LbE.Ry(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("sp_global_file", "pause_icon", null));
        }
        return this.fzd;
    }

    public int ri() {
        Integer num = this.FtF;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_ccpa", -1);
    }

    public String vv() {
        if (!TextUtils.isEmpty(this.eJ)) {
            return this.eJ;
        }
        String Ry2 = com.bytedance.sdk.openadsdk.utils.BOt.Ry();
        this.eJ = Ry2;
        if (!TextUtils.isEmpty(Ry2)) {
            return this.eJ;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.BOt.Ry(valueOf);
        this.eJ = valueOf;
        return valueOf;
    }

    public String yN() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("sp_global_file", "extra_data", null);
        }
        return this.BOt;
    }

    private QM() {
        this.zJ = false;
        this.jOT = 0;
        this.AC = true;
        this.yN = false;
        this.fzd = null;
        this.f10848kj = null;
        this.pjf = null;
        this.FtF = null;
        this.vv = 0;
        this.pIU = null;
        try {
            a.a(FtF.Ry());
        } catch (Throwable unused) {
        }
    }

    public static void Ry(yN yNVar) {
        Ry = yNVar;
    }

    public static QM tU() {
        return Ry.Ry;
    }

    public boolean zJ() {
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "sdk_activate_init", true);
    }

    public boolean Ry() {
        return this.f10850ri;
    }

    public void tU(boolean z10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "sdk_activate_init", Boolean.valueOf(z10));
    }

    public void zJ(final int i10) {
        if (i10 == 1) {
            i10 = 0;
        } else if (i10 == 0) {
            i10 = 1;
        }
        if (i10 == 0 || i10 == 1 || i10 == -1) {
            final Integer num = this.pjf;
            if (num == null || num.intValue() != i10) {
                this.pjf = Integer.valueOf(i10);
                if (!com.bytedance.sdk.openadsdk.utils.qi.QlQ()) {
                    tU(num, i10);
                } else {
                    fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QM.3
                        @Override // java.lang.Runnable
                        public void run() {
                            QM.this.tU(num, i10);
                        }
                    });
                }
            }
        }
    }

    private static JSONObject BOt(String str) {
        String tU2 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("sp_global_file", str, null);
        if (TextUtils.isEmpty(tU2)) {
            return null;
        }
        try {
            return new JSONObject(tU2);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", e10.getMessage());
            return null;
        }
    }

    public static boolean ISU(String str) {
        return (TextUtils.isEmpty(str) || !com.bytedance.sdk.openadsdk.utils.qv.Ry || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    private static void QM(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        yN yNVar = Ry;
        if (yNVar != null) {
            yNVar.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    private static void jC(String str) {
        yN yNVar;
        if (TextUtils.isEmpty(str) && (yNVar = Ry) != null) {
            yNVar.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public void KN(final int i10) {
        if (i10 == 0 || i10 == 1 || i10 == -1) {
            final Integer num = this.FtF;
            if (num == null || num.intValue() != i10) {
                this.FtF = Integer.valueOf(i10);
                if (!com.bytedance.sdk.openadsdk.utils.qi.QlQ()) {
                    zJ(num, i10);
                } else {
                    fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QM.5
                        @Override // java.lang.Runnable
                        public void run() {
                            QM.this.zJ(num, i10);
                        }
                    });
                }
            }
        }
    }

    public void Ry(boolean z10) {
        this.f10850ri = z10;
    }

    public void tU(String str) {
        this.QlQ = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Ry("mediation_info", str);
    }

    public void QlQ(int i10) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "title_bar_theme", Integer.valueOf(i10));
        }
        this.jOT = i10;
    }

    public void Ry(String str) {
        jC(str);
        this.LbE = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Ry("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().LbE(7);
    }

    public void LbE(int i10) {
        if (i10 != 0 && i10 != 1) {
            i10 = -99;
        }
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_coppa", Integer.valueOf(i10));
        this.vv = i10;
    }

    public void tU(final int i10) {
        if (i10 == 0 || i10 == 1 || i10 == -1) {
            final Integer num = this.f10848kj;
            if (num == null || num.intValue() != i10) {
                this.f10848kj = Integer.valueOf(i10);
                if (!com.bytedance.sdk.openadsdk.utils.qi.QlQ()) {
                    Ry(num, i10);
                } else {
                    fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QM.2
                        @Override // java.lang.Runnable
                        public void run() {
                            QM.this.Ry(num, i10);
                        }
                    });
                }
            }
        }
    }

    public static Pair<String, Long> LbE(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject BOt = BOt(str);
            if (BOt == null) {
                return null;
            }
            return new Pair<>(BOt.getString("value"), Long.valueOf(BOt.getLong("time")));
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", e10.getMessage());
            return null;
        }
    }

    public LbE.Ry QlQ(String str) {
        try {
            if (this.pIU == null || str == null) {
                return null;
            }
            return this.pIU.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void zJ(final String str) {
        QM(str);
        if (com.bytedance.sdk.openadsdk.utils.qi.QlQ()) {
            fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QM.4
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "extra_data", str);
                    }
                }
            });
        } else if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", "extra_data", str);
        }
        this.BOt = str;
    }

    private String Ry(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    public void KN(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                com.bytedance.sdk.openadsdk.zJ.BOt.Ry(6, str);
            } else if (this.pIU != null) {
                this.pIU.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(Integer num, int i10) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "tt_gdpr", -1) != i10) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "tt_gdpr", Integer.valueOf(i10));
                com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(4, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "tt_gdpr", Integer.valueOf(i10));
        com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(4, true);
    }

    public void Ry(int i10) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_icon_id", "icon_id", Integer.valueOf(i10));
        }
        this.ISU = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(Integer num, int i10) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_ccpa", -1) != i10) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_ccpa", Integer.valueOf(i10));
                com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(5, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "global_ccpa", Integer.valueOf(i10));
        com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(5, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(Integer num, int i10) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "sdk_coppa", -1) != i10) {
                com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "sdk_coppa", Integer.valueOf(i10));
                com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(3, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_privacy", "sdk_coppa", Integer.valueOf(i10));
        com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(3, true);
    }

    public void zJ(boolean z10) {
        this.zJ = z10;
    }

    public static void Ry(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", e10.getMessage());
        }
    }

    public static String Ry(String str, long j10) {
        JSONObject BOt;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            BOt = BOt(str);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.GlobalInfo", e10.getMessage());
        }
        if (BOt == null) {
            return null;
        }
        if (System.currentTimeMillis() - BOt.getLong("time") <= j10) {
            return BOt.getString("value");
        }
        return null;
    }

    public void Ry(String str, LbE.Ry ry) {
        try {
            if (TextUtils.isEmpty(str) || ry == null) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                com.bytedance.sdk.openadsdk.zJ.BOt.Ry(6, str, ry);
                return;
            }
            if (this.pIU == null) {
                synchronized (QM.class) {
                    if (this.pIU == null) {
                        this.pIU = new ConcurrentHashMap<>();
                    }
                }
            }
            if (this.pIU != null) {
                this.pIU.put(str, ry);
            }
        } catch (Throwable unused) {
        }
    }
}
