package com.bytedance.sdk.openadsdk.ACI.Ry.Ry;

import android.app.Activity;
import android.content.ComponentName;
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
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE implements KN {
    private final WeakReference<Context> ISU;
    protected int KN;
    protected com.bytedance.sdk.openadsdk.core.model.zJ Ry;
    protected vv tU;
    protected String zJ;
    protected boolean LbE = false;
    protected final AtomicBoolean QlQ = new AtomicBoolean(false);
    private boolean jC = false;

    public LbE(Context context, vv vvVar, String str) {
        this.ISU = new WeakReference<>(context);
        this.tU = vvVar;
        this.Ry = vvVar.XXD();
        this.zJ = str;
        "====tag===".concat(String.valueOf(str));
        if (FtF.Ry() == null) {
            FtF.tU(context);
        }
    }

    public boolean KN() {
        kp JEU;
        IPMiBroadcastReceiver Ry;
        try {
            vv vvVar = this.tU;
            if (vvVar == null || (JEU = vvVar.JEU()) == null || TextUtils.isEmpty(JEU.tU())) {
                return false;
            }
            if (JEU.Ry() && this.tU.XXD() != null && !TextUtils.isEmpty(this.tU.XXD().zJ()) && (Ry = IPMiBroadcastReceiver.Ry(zJ())) != null) {
                Ry.Ry(this.tU.XXD().zJ(), this.tU);
            }
            final boolean Ry2 = tU.Ry(zJ(), JEU.tU(), this.tU);
            qi.tU(new jC("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Ry2) {
                        QM.Ry("oem_store", "1");
                    } else {
                        QM.Ry("oem_store", "-2");
                    }
                }
            });
            return Ry2;
        } catch (Throwable th2) {
            AC.Ry("GPDownLoader", th2.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void LbE() {
        if (zJ() == null) {
            return;
        }
        if (tU()) {
            this.QlQ.set(true);
            this.tU.zJ(true);
        } else if (Ry()) {
            this.tU.zJ(true);
        } else if (KN()) {
        } else {
            if (QlQ()) {
                this.tU.zJ(true);
            } else if (this.tU.XXD() == null && this.tU.rn() != null) {
                kV.Ry(zJ(), this.tU.rn(), this.tU, xD.Ry(this.zJ), this.zJ, true);
                this.tU.zJ(true);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public boolean QlQ() {
        this.QlQ.set(true);
        if (this.Ry != null && Ry(zJ(), this.Ry.Ry(), this.Ry.zJ())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void Ry(boolean z10) {
        this.jC = z10;
    }

    public boolean tU() {
        com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, 1, null);
        if (this.tU.akK() != null) {
            String Ry = this.tU.akK().Ry();
            if (!TextUtils.isEmpty(Ry)) {
                Uri parse = Uri.parse(Ry);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                xD.tU tU = xD.tU(zJ(), intent);
                if (tU.tU > 0) {
                    if (!(zJ() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        Map<String, Object> hashMap = new HashMap<>();
                        Ry(hashMap);
                        hashMap.put("matched_count", Integer.valueOf(tU.tU));
                        hashMap.put("url", Ry);
                        ComponentName componentName = tU.Ry;
                        if (componentName != null) {
                            intent.setComponent(componentName);
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.tU, this.zJ, "open_url_app", hashMap);
                        zJ().startActivity(intent);
                        com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(hashMap).Ry(this.tU, this.zJ);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("dp_start_act_success", this.tU, this.zJ, hashMap);
                        return true;
                    } catch (Throwable th2) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", th2.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, -4, jSONObject);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("intent", intent.toString());
                        jSONObject2.put("can_query_install", 1);
                    } catch (Exception unused2) {
                    }
                    com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, -3, jSONObject2);
                }
            } else {
                vv vvVar = this.tU;
                com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, this.zJ, -2, vvVar.akK().LbE());
            }
            if (!this.LbE || this.QlQ.get()) {
                this.LbE = true;
                Map<String, Object> hashMap2 = new HashMap<>();
                Ry(hashMap2);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.tU, this.zJ, "open_fallback_url", hashMap2);
                return false;
            }
            return false;
        }
        com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, -1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context zJ() {
        WeakReference<Context> weakReference = this.ISU;
        if (weakReference != null && weakReference.get() != null) {
            return this.ISU.get();
        }
        return FtF.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public void Ry(int i10) {
        this.KN = i10;
    }

    public boolean Ry(Context context, String str, String str2) {
        return Ry(context, str, str2, this.zJ, this.tU);
    }

    public static boolean Ry(Context context, String str, String str2, String str3, vv vvVar) {
        if (zJ.Ry()) {
            return QlQ.Ry(context, str, str2, str3, vvVar);
        }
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

    private void Ry(Map<String, Object> map) {
        vv vvVar = this.tU;
        if (vvVar != null && vvVar.zX() == 0) {
            vv vvVar2 = this.tU;
            map.put("auto_click", Boolean.valueOf((vvVar2 == null || vvVar2.QlQ()) ? false : true));
        }
        vv vvVar3 = this.tU;
        if (vvVar3 != null && vvVar3.zX() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.KN >= 11));
        }
        map.put("can_query_install", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public boolean Ry() {
        Intent Ry;
        if (this.Ry == null) {
            return false;
        }
        vv vvVar = this.tU;
        if (vvVar == null || vvVar.bB() != 0) {
            String zJ = this.Ry.zJ();
            if (TextUtils.isEmpty(zJ) || !xD.tU(zJ(), zJ) || (Ry = xD.Ry(zJ(), zJ)) == null) {
                return false;
            }
            Ry.putExtra("START_ONLY_FOR_ANDROID", true);
            try {
                zJ().startActivity(Ry);
                HashMap hashMap = new HashMap();
                Ry(hashMap);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.tU, this.zJ, "click_open", hashMap);
                return true;
            } catch (Throwable th2) {
                AC.Ry("GPDownLoader", th2.getMessage());
                return false;
            }
        }
        return false;
    }
}
