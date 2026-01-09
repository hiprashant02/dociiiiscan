package com.bytedance.sdk.openadsdk.ACI.Ry.Ry;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.kV;
import com.bytedance.sdk.openadsdk.core.model.jOT;
import com.bytedance.sdk.openadsdk.core.model.kp;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.facebook.spectrum.image.ImageSize;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ implements KN {
    private static Boolean KN;
    public static Boolean Ry;
    private final WeakReference<Context> ISU;
    protected String LbE;
    protected int QlQ;
    protected com.bytedance.sdk.openadsdk.core.model.zJ tU;
    protected vv zJ;

    public QlQ(Context context, vv vvVar, String str) {
        this.ISU = new WeakReference<>(context);
        this.zJ = vvVar;
        this.tU = vvVar.XXD();
        this.LbE = str;
        "====tag===".concat(String.valueOf(str));
        if (FtF.Ry() == null) {
            FtF.tU(context);
        }
    }

    private static boolean ISU() {
        if (KN == null) {
            KN = Boolean.valueOf(xD.jC(FtF.Ry()));
        }
        return KN.booleanValue();
    }

    public boolean KN() {
        kp JEU;
        IPMiBroadcastReceiver Ry2;
        try {
            vv vvVar = this.zJ;
            if (vvVar == null || (JEU = vvVar.JEU()) == null || TextUtils.isEmpty(JEU.tU())) {
                return false;
            }
            if (JEU.Ry() && this.zJ.XXD() != null && !TextUtils.isEmpty(this.zJ.XXD().zJ()) && (Ry2 = IPMiBroadcastReceiver.Ry(tU())) != null) {
                Ry2.Ry(this.zJ.XXD().zJ(), this.zJ);
            }
            Context tU = tU();
            String tU2 = JEU.tU();
            vv vvVar2 = this.zJ;
            final boolean Ry3 = zJ.Ry(tU, tU2, vvVar2, xD.tU(vvVar2), null, true);
            qi.tU(new jC("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.ACI.Ry.Ry.QlQ.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Ry3) {
                        QM.Ry("oem_store", "1");
                    } else {
                        QM.Ry("oem_store", "-2");
                    }
                }
            });
            return Ry3;
        } catch (Throwable th2) {
            AC.Ry("GPDownLoader", th2.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void LbE() {
        if (tU() == null) {
            return;
        }
        if (zJ()) {
            this.zJ.zJ(true);
        } else if (Ry()) {
            this.zJ.zJ(true);
        } else if (KN()) {
        } else {
            if (QlQ()) {
                this.zJ.zJ(true);
            } else if (this.zJ.XXD() == null && this.zJ.rn() != null) {
                kV.Ry(tU(), this.zJ.rn(), this.zJ, xD.Ry(this.LbE), this.LbE, true);
                this.zJ.zJ(true);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public boolean QlQ() {
        if (this.tU != null && Ry(tU(), this.tU.Ry(), this.tU.zJ())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void Ry(boolean z10) {
    }

    protected Context tU() {
        WeakReference<Context> weakReference = this.ISU;
        if (weakReference != null && weakReference.get() != null) {
            return this.ISU.get();
        }
        return FtF.Ry();
    }

    public boolean zJ() {
        com.bytedance.sdk.openadsdk.core.LbE.Ry(this.zJ, this.LbE, 1, null);
        jOT akK = this.zJ.akK();
        if (akK == null) {
            com.bytedance.sdk.openadsdk.core.LbE.Ry(this.zJ, this.LbE, -1, null);
            return false;
        }
        HashMap hashMap = new HashMap();
        Ry(hashMap);
        String Ry2 = akK.Ry();
        Context tU = tU();
        vv vvVar = this.zJ;
        if (zJ.Ry(tU, Ry2, vvVar, xD.tU(vvVar), hashMap, true)) {
            return true;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.zJ, this.LbE, "open_fallback_url", hashMap);
        return false;
    }

    public static boolean Ry(Context context, String str, String str2, String str3, vv vvVar) {
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str3, "store_open", (JSONObject) null);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri parse = Uri.parse(AuthenticationConstants.Broker.PLAY_STORE_INSTALL_PREFIX.concat(str2));
                intent2.setData(parse);
                for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent2, ImageSize.MAX_IMAGE_SIDE_DIMENSION)) {
                    if (resolveInfo.activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(parse);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str3, "store_open", (JSONObject) null);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th2);
            }
        }
        return false;
    }

    public static boolean Ry(vv vvVar, String str, Context context, String str2, Map<String, Object> map) {
        Intent Ry2;
        if (vvVar != null && vvVar.bB() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (Ry2 = xD.Ry(context, str)) == null) {
                return false;
            }
            Ry2.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                Ry2.addFlags(268435456);
            }
            context.startActivity(Ry2);
            if (map == null) {
                map = new HashMap<>();
            }
            if (vvVar != null && vvVar.zX() == 0) {
                map.put("auto_click", Boolean.valueOf(!vvVar.QlQ()));
            }
            map.put("can_query_install", Integer.valueOf(ISU() ? 1 : 0));
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void Ry(int i10) {
        this.QlQ = i10;
    }

    public boolean Ry(Context context, String str, String str2) {
        return Ry(context, str, str2, this.LbE, this.zJ);
    }

    private void Ry(Map<String, Object> map) {
        vv vvVar = this.zJ;
        if (vvVar != null && vvVar.zX() == 0) {
            vv vvVar2 = this.zJ;
            map.put("auto_click", Boolean.valueOf((vvVar2 == null || vvVar2.QlQ()) ? false : true));
        }
        vv vvVar3 = this.zJ;
        if (vvVar3 != null && vvVar3.zX() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.QlQ >= 11));
        }
        map.put("can_query_install", Integer.valueOf(ISU() ? 1 : 0));
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public boolean Ry() {
        if (this.tU == null) {
            return false;
        }
        vv vvVar = this.zJ;
        if (vvVar == null || vvVar.bB() != 0) {
            String zJ = this.tU.zJ();
            if (TextUtils.isEmpty(zJ)) {
                return false;
            }
            Context tU = tU();
            if (!ISU() || xD.tU(tU, zJ)) {
                return Ry(this.zJ, zJ, tU, this.LbE, new HashMap());
            }
            return false;
        }
        return false;
    }
}
