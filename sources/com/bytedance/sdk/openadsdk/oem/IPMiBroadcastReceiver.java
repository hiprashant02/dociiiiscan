package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.kp;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver Ry;
    private int LbE = 0;
    private final LruCache<String, vv> tU;
    private Ry zJ;

    private IPMiBroadcastReceiver() {
        int i10 = 10;
        int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("ip_data_config", "ip_ad_cache_count", 10);
        if (Ry2 > 0 && Ry2 <= 200) {
            i10 = Ry2;
        }
        this.tU = new LruCache<>(i10);
    }

    static /* synthetic */ int Ry(IPMiBroadcastReceiver iPMiBroadcastReceiver, int i10) {
        iPMiBroadcastReceiver.LbE = i10;
        return i10;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            qi.zJ(new jC("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    final int i10;
                    final int i11;
                    final int i12;
                    try {
                        final int intExtra = intent.getIntExtra("errorCode", 0);
                        if (intExtra < 0) {
                            int intExtra2 = intent.getIntExtra("reason", 0);
                            if (intExtra == -4 && intExtra2 == -1) {
                                return;
                            }
                            i10 = intExtra2;
                        } else {
                            i10 = 0;
                        }
                        if (intExtra == 5) {
                            i11 = intent.getIntExtra("status", 0);
                            if (i11 == -2) {
                                i12 = intent.getIntExtra("progress", 0);
                                if (i12 < 100) {
                                    return;
                                }
                            } else {
                                i12 = 0;
                            }
                        } else {
                            i11 = 0;
                            i12 = 0;
                        }
                        String stringExtra = intent.getStringExtra("packageName");
                        Ry ry = IPMiBroadcastReceiver.this.zJ;
                        if (intExtra > 0 && ry != null) {
                            ry.Ry(stringExtra, intExtra);
                        }
                        vv Ry2 = IPMiBroadcastReceiver.this.Ry(stringExtra);
                        AC.Ry("IPMiBroadcastReceiver", "err_code=", Integer.valueOf(intExtra), " reason=", Integer.valueOf(i10), " status=", Integer.valueOf(i11), " progress=", Integer.valueOf(i12));
                        if (Ry2 != null) {
                            zJ.Ry(System.currentTimeMillis(), Ry2, xD.Ry(Ry2), "ip_listener_log", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                                public JSONObject Ry() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ip_error_code", intExtra);
                                        int i13 = intExtra;
                                        if (i13 > 0) {
                                            if (i13 == 5) {
                                                jSONObject3.put("ip_status", i11);
                                                jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.LbE);
                                            }
                                            if (i11 == -2) {
                                                jSONObject3.put("ip_progress", i12);
                                            }
                                        }
                                        if (intExtra < 0) {
                                            jSONObject3.put("ip_reason", i10);
                                        }
                                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                                        jSONObject.put("ad_extra_data", jSONObject2);
                                    } catch (Throwable th2) {
                                        AC.Ry("IPMiBroadcastReceiver", th2.getMessage());
                                    }
                                    return jSONObject;
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        AC.Ry("IPMiBroadcastReceiver", th2.getMessage());
                    }
                }
            });
        }
    }

    public void Ry(String str, vv vvVar) {
        if (TextUtils.isEmpty(str) || vvVar == null || this.tU.get(str) != null) {
            return;
        }
        this.tU.put(str, vvVar);
    }

    public vv Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.tU.get(str);
    }

    public void Ry(Ry ry) {
        this.zJ = ry;
    }

    public void Ry() {
        this.zJ = null;
    }

    public static IPMiBroadcastReceiver Ry(Context context) {
        int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("ip_data_config", "ip_link_listener", 0);
        AC.Ry("IPMiBroadcastReceiver", "open =", Integer.valueOf(Ry2));
        if (Ry2 == 0) {
            return null;
        }
        if (Ry == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                if (Ry == null) {
                    Ry = new IPMiBroadcastReceiver();
                    IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                    if (Build.VERSION.SDK_INT >= 34 && xD.BOt(context) >= 34) {
                        context.registerReceiver(Ry, intentFilter, 2);
                    } else {
                        context.registerReceiver(Ry, intentFilter);
                    }
                }
            }
        }
        return Ry;
    }

    public static void Ry(final Context context, vv vvVar) {
        kp JEU;
        if (Ry == null && vvVar != null && (JEU = vvVar.JEU()) != null && JEU.Ry()) {
            fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.Ry(FtF.Ry(context));
                    } catch (Throwable th2) {
                        AC.Ry("IPMiBroadcastReceiver", th2.getMessage());
                    }
                }
            });
        }
    }
}
