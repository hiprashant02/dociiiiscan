package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.FtF;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* loaded from: classes.dex */
public class LbE {
    public static String Ry = "com.bytedance.openadsdk";
    public static String tU = AuthenticationConstants.BrokerContentProvider.CONTENT_SCHEME + Ry + ".TTMultiProvider";

    static {
        Ry();
    }

    public static void Ry() {
        if (FtF.Ry() != null) {
            Ry = FtF.Ry().getPackageName();
            tU = AuthenticationConstants.BrokerContentProvider.CONTENT_SCHEME + Ry + ".TTMultiProvider";
        }
    }
}
