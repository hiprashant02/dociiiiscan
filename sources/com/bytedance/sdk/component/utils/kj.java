package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.x8;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* loaded from: classes.dex */
public class kj {
    public static String ISU(Context context) {
        int zJ = zJ(context);
        if (zJ != 2) {
            if (zJ != 3) {
                if (zJ != 4) {
                    if (zJ != 5) {
                        if (zJ != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return x8.f28357b;
            }
            return x8.f28356a;
        }
        return "2g";
    }

    public static boolean KN(Context context) {
        if (zJ(context) == 6) {
            return true;
        }
        return false;
    }

    public static boolean LbE(Context context) {
        if (zJ(context) == 4) {
            return true;
        }
        return false;
    }

    public static boolean QlQ(Context context) {
        if (zJ(context) == 5) {
            return true;
        }
        return false;
    }

    public static boolean Ry(Context context) {
        return zJ(context) != 0;
    }

    public static boolean jC(Context context) {
        if (context == null) {
            return false;
        }
        int zJ = zJ(context);
        char c10 = 2;
        if (zJ != 2) {
            c10 = 3;
            if (zJ != 3) {
                c10 = 4;
                if (zJ != 4) {
                    if (zJ != 5) {
                        if (zJ != 6) {
                            c10 = 0;
                        } else {
                            c10 = 5;
                        }
                    }
                } else {
                    c10 = 1;
                }
            }
        }
        if (c10 == 0) {
            return false;
        }
        return true;
    }

    public static int tU(Context context) {
        int zJ = zJ(context);
        if (zJ != 1) {
            if (zJ == 4) {
                return 1;
            }
            if (zJ == 5) {
                return 4;
            }
            if (zJ == 6) {
                return 6;
            }
            return zJ;
        }
        return 0;
    }

    public static int zJ(Context context) {
        return kp.Ry(context, 60000L);
    }

    public static boolean Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX);
    }
}
