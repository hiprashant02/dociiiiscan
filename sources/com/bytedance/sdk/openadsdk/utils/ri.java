package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.i;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import java.util.HashMap;
/* loaded from: classes.dex */
public class ri {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.fzd.Ry.tU tU(String str, int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar = new com.bytedance.sdk.openadsdk.fzd.Ry.tU();
        tUVar.Ry(str);
        tUVar.Ry(vvVar);
        tUVar.tU(xD.Ry(vvVar));
        tUVar.Ry(i10);
        tUVar.Ry(false);
        tUVar.tU(vvVar.HVo());
        return tUVar;
    }

    public static boolean Ry(Context context, final String str, final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final String str2) {
        if (context instanceof Activity) {
            if (!Ry((Activity) context)) {
                context = null;
            }
        } else {
            Activity tU = com.bytedance.sdk.openadsdk.core.kj.Ry().QlQ().tU();
            if (tU != null && Ry(tU)) {
                context = tU;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        }
        if (context == null) {
            return false;
        }
        final String Ry = xD.Ry(vvVar);
        if (!com.bytedance.sdk.component.utils.kj.Ry(str)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU(str2, 5, vvVar));
            return false;
        }
        final String tU2 = com.bytedance.sdk.openadsdk.core.model.vv.tU(context, vvVar);
        if (!TextUtils.isEmpty(tU2)) {
            try {
                final d.C0028d c0028d = new d.C0028d();
                c0028d.p(false);
                c0028d.n(2);
                final Context context2 = context;
                new AdActAction(context, vvVar, str2, str).Ry(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.ri.1
                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindFail(int i10, String str3) {
                        com.bytedance.sdk.openadsdk.fzd.Ry.tU tU3 = ri.tU(str2, i10, vvVar);
                        tU3.zJ(str3);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU3);
                        ri.tU(context2, str, vvVar, str2, Ry);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindSuccess(i iVar) {
                        if (iVar != null) {
                            try {
                                d.C0028d.this.k(iVar);
                            } catch (Throwable th2) {
                                String message = th2.getMessage();
                                com.bytedance.sdk.component.utils.AC.Ry("OpenUtils", message);
                                com.bytedance.sdk.openadsdk.fzd.Ry.tU tU3 = ri.tU(str2, 13, vvVar);
                                tU3.zJ(message);
                                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU3);
                                ri.tU(context2, str, vvVar, str2, Ry);
                                return;
                            }
                        }
                        d a10 = d.C0028d.this.a();
                        if (!(context2 instanceof Activity)) {
                            a10.f1995a.addFlags(268435456);
                        }
                        com.bytedance.sdk.openadsdk.core.act.zJ.Ry(context2, tU2, a10, Uri.parse(str));
                        Context context3 = context2;
                        if (context3 instanceof TTBaseActivity) {
                            ((TTBaseActivity) context3).tU(true);
                        }
                        com.bytedance.sdk.openadsdk.fzd.Ry.tU tU4 = ri.tU(str2, 100, vvVar);
                        tU4.Ry(true);
                        tU4.tU(8);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU4);
                    }
                });
                return true;
            } catch (Throwable th2) {
                String message = th2.getMessage();
                com.bytedance.sdk.component.utils.AC.Ry("OpenUtils", message);
                com.bytedance.sdk.openadsdk.fzd.Ry.tU tU3 = tU(str2, 12, vvVar);
                tU3.zJ(message);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU3);
                return tU(context, str, vvVar, str2, Ry);
            }
        }
        return tU(context, str, vvVar, str2, Ry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tU(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.fzd.Ry.tU tU = tU(str2, 100, vvVar);
                tU.Ry(true);
                tU.tU(2);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU);
                return true;
            } catch (Throwable th2) {
                String message = th2.getMessage();
                com.bytedance.sdk.openadsdk.fzd.Ry.tU tU2 = tU(str2, 7, vvVar);
                tU2.zJ(message);
                tU2.tU(2);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU2);
                return false;
            }
        } catch (Throwable th3) {
            String message2 = th3.getMessage();
            com.bytedance.sdk.openadsdk.fzd.Ry.tU tU3 = tU(str2, 6, vvVar);
            tU3.zJ(message2);
            tU3.tU(2);
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU3);
            return false;
        }
    }

    public static boolean Ry(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean Ry(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean tU(Context context, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str2) {
        if (context instanceof Activity) {
            if (!Ry((Activity) context)) {
                context = null;
            }
        } else {
            Activity tU = com.bytedance.sdk.openadsdk.core.kj.Ry().QlQ().tU();
            if (tU != null && Ry(tU)) {
                context = tU;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        }
        Context context2 = context;
        if (context2 != null && Ry(str)) {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            HashMap hashMap = new HashMap();
            hashMap.put("deeplink_url", str);
            hashMap.put("jsb_deeplink", 1);
            if (com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry()) {
                return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.zJ.Ry(context2, str, vvVar, xD.tU(vvVar), hashMap, true);
            }
            if (xD.jC(context2)) {
                if (xD.Ry(context2, intent)) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, "open_url_app", hashMap);
                    try {
                        if (!(context2 instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context2.startActivity(intent);
                        com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(hashMap).Ry(vvVar, str2);
                        return true;
                    } catch (Throwable unused) {
                    }
                }
                return false;
            }
            try {
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, "open_url_app", hashMap);
                context2.startActivity(intent);
                com.bytedance.sdk.openadsdk.LbE.AC.Ry().Ry(hashMap).Ry(vvVar, str2);
                return true;
            } catch (Exception unused2) {
                return false;
            }
        }
        return false;
    }
}
