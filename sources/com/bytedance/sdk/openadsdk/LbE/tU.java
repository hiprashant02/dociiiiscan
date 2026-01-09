package com.bytedance.sdk.openadsdk.LbE;

import com.bytedance.sdk.openadsdk.LbE.zJ.Ry;
import com.ironsource.m5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class tU {
    public static final String Ry = Ry.InterfaceC0220Ry.Ry;
    public static final String tU = Ry.InterfaceC0220Ry.tU;
    public static final String zJ = Ry.InterfaceC0220Ry.zJ;
    public static final String LbE = Ry.InterfaceC0220Ry.LbE;
    public static final String QlQ = Ry.InterfaceC0220Ry.QlQ;
    public static final String KN = Ry.InterfaceC0220Ry.KN;
    public static final Set<String> ISU = new HashSet(Arrays.asList("click", m5.f25288v, "insight_log"));

    /* loaded from: classes.dex */
    public static class Ry {
        public static String LbE = "saLandingPageLinks";
        public static String Ry = "openDetailPage";
        public static String tU = "openAdLandPageLinks";
        public static String zJ = "direct";
    }

    /* renamed from: com.bytedance.sdk.openadsdk.LbE.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0219tU {
        public static int Ry = 1;
        public static int tU = 2;
        public static int zJ = 100;
    }

    public static boolean Ry(String str) {
        if (!"embeded_ad".equals(str) && !"banner_ad".equals(str) && !"interaction".equals(str) && !"slide_banner_ad".equals(str)) {
            return false;
        }
        return true;
    }
}
