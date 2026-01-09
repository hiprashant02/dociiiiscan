package com.bytedance.sdk.openadsdk.FtF;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.Map;
/* loaded from: classes.dex */
public class tU implements com.bytedance.sdk.component.ISU.zJ.tU {
    public static String Ry = "sp_multi_ttadnet_config";
    private final Context tU;

    public tU(Context context) {
        this.tU = context;
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public String[] KN() {
        String[] strArr = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String MC = FtF.LbE().MC();
        if (!TextUtils.isEmpty(MC)) {
            if ("SG".equals(MC) || "CN".equals(MC)) {
                return new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"};
            }
            return strArr;
        }
        int pjf = xD.pjf();
        if (pjf == 2 || pjf == 1) {
            return new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"};
        }
        return strArr;
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public int LbE() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public String QlQ() {
        return AC.Ry(this.tU);
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public Address Ry(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public String tU() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public String zJ() {
        return "android";
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public int Ry() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public String Ry(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU(Ry, str, str2);
    }

    @Override // com.bytedance.sdk.component.ISU.zJ.tU
    public void Ry(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry(Ry, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry(Ry, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry(Ry, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry(Ry, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry(Ry, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
