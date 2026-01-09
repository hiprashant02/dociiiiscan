package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
/* loaded from: classes.dex */
public class QlQ {
    private static boolean Ry = false;

    public static void Ry(boolean z10) {
        Ry = z10;
    }

    public static ISDKTypeFactory Ry(PAGLoadListener pAGLoadListener) {
        if (Ry) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(-1, PAGErrorCode.LOAD_SDK_DISABLE_MSG);
            }
            return null;
        }
        ISDKTypeFactory sdkTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (sdkTypeFactory == null) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(5000, PAGErrorCode.LOAD_FACTORY_NULL_MSG);
            }
            return null;
        }
        return sdkTypeFactory;
    }

    public static boolean Ry() {
        return Ry;
    }
}
