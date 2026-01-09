package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class VgX {
    private static volatile boolean LbE = true;
    private static String Ry;
    private static String tU;
    private static String zJ;

    /* loaded from: classes.dex */
    public static class Ry extends com.bytedance.sdk.component.jC.jC {
        public static AtomicBoolean Ry = new AtomicBoolean(false);
        private static final AtomicLong tU = new AtomicLong(0);

        public Ry(String str, int i10) {
            super(str, i10);
        }

        public static void Ry() {
            if (!Ry.get()) {
                long currentTimeMillis = System.currentTimeMillis();
                AtomicLong atomicLong = tU;
                if (currentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                    return;
                }
                atomicLong.set(currentTimeMillis);
                qi.tU((com.bytedance.sdk.component.jC.jC) new Ry("UpdateSimStatusTask", 5));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Ry.set(true);
            VgX.QlQ();
            Ry.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void QlQ() {
        String str;
        String str2;
        String str3;
        String str4;
        if (com.bytedance.sdk.openadsdk.core.FtF.Ry() == null) {
            return;
        }
        LbE = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService(BoxUser.FIELD_PHONE);
            int simState = telephonyManager.getSimState();
            if (simState != 0) {
                if (simState == 1) {
                    LbE = false;
                }
            } else {
                LbE = false;
            }
            if (LbE) {
                str = "Have SIM card";
            } else {
                str = "No SIM card";
            }
            com.bytedance.sdk.component.utils.AC.Ry("MCC", str);
            String str5 = null;
            try {
                str2 = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                str2 = null;
            }
            try {
                str3 = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                str3 = null;
            }
            if (str3 == null || str3.length() < 5) {
                try {
                    str3 = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (!TextUtils.isEmpty(str3) && str3.length() > 4) {
                String substring = str3.substring(0, 3);
                str4 = str3.substring(3);
                str5 = substring;
            } else {
                str4 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                Ry = str2;
            }
            if (!TextUtils.isEmpty(str5)) {
                tU = str5;
            }
            if (!TextUtils.isEmpty(str4)) {
                zJ = str4;
            }
        } catch (Throwable unused4) {
        }
    }

    public static String Ry() {
        Ry.Ry();
        return Ry;
    }

    public static String tU() {
        String str;
        String str2;
        try {
            Ry.Ry();
            if (!LbE) {
                StringBuilder sb2 = new StringBuilder("getMCC");
                if (LbE) {
                    str2 = "Have SIM card";
                } else {
                    str2 = "No SIM card, MCC returns null";
                }
                sb2.append(str2);
                com.bytedance.sdk.component.utils.AC.Ry("MCC", sb2.toString());
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources().getConfiguration();
            int i10 = configuration.mcc;
            if (i10 != 0) {
                str = String.valueOf(i10);
            } else {
                str = tU;
            }
            com.bytedance.sdk.component.utils.AC.Ry("MCC", "config=" + configuration.mcc + ",sMCC=" + tU);
            return str;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("SimUtils", th2.getMessage());
            return null;
        }
    }

    public static String zJ() {
        Ry.Ry();
        return zJ;
    }
}
