package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
/* loaded from: classes.dex */
public class tU {
    public static Boolean Ry;

    public static void Ry() {
        Boolean bool = Boolean.TRUE;
        Ry = bool;
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void tU() {
        Ry = Boolean.FALSE;
        BinderPoolService.Ry = true;
    }

    public static boolean zJ() {
        Boolean bool = Ry;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!fzd.QlQ()) {
            return false;
        }
        if (Ry == null) {
            Ry = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_info", "is_support_multi_process", false));
        }
        return Ry.booleanValue();
    }
}
