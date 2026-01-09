package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
/* loaded from: classes.dex */
public class zJ {
    private static volatile zJ Ry;

    private zJ() {
    }

    public static zJ Ry(Context context) {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new zJ();
                }
            }
        }
        return Ry;
    }

    public String tU(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("ttopenadsdk", str, str2);
    }

    public int tU(String str, int i10) {
        return com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("ttopenadsdk", str, i10);
    }

    public Long tU(String str, long j10) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("ttopenadsdk", str, j10));
    }

    public void Ry(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("ttopenadsdk", str, str2);
    }

    public void Ry(String str, int i10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("ttopenadsdk", str, Integer.valueOf(i10));
    }

    public void Ry(String str, long j10) {
        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("ttopenadsdk", str, Long.valueOf(j10));
    }
}
