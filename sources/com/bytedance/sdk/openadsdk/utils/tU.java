package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;
/* loaded from: classes.dex */
public class tU {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.vv> Ry;

    public static com.bytedance.sdk.openadsdk.core.model.vv Ry() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.vv> softReference = Ry;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null) {
            return;
        }
        Ry = new SoftReference<>(vvVar);
    }
}
