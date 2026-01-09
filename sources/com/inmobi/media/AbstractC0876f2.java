package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
/* renamed from: com.inmobi.media.f2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0876f2 {
    public static HashMap a() {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        String sb2;
        HashMap hashMap = new HashMap();
        Context d10 = Kb.d();
        if (d10 == null) {
            return hashMap;
        }
        String b10 = Kb.b();
        LinkedHashMap linkedHashMap = K2.f21604a;
        String str2 = null;
        Config a10 = I2.a("signals", b10, null);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
        int cellOperatorFlag = ((SignalsConfig) a10).getIceConfig().getCellOperatorFlag();
        boolean z10 = (cellOperatorFlag & 2) == 2;
        boolean z11 = (cellOperatorFlag & 1) == 1;
        Object systemService = d10.getSystemService(BoxUser.FIELD_PHONE);
        kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (z10) {
            str = null;
            i10 = -1;
            i11 = -1;
        } else {
            int[] a11 = a(telephonyManager.getNetworkOperator());
            i11 = a11[0];
            i10 = a11[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale ENGLISH = Locale.ENGLISH;
                kotlin.jvm.internal.r.f(ENGLISH, "ENGLISH");
                str = networkCountryIso.toLowerCase(ENGLISH);
                kotlin.jvm.internal.r.f(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
        }
        if (z11) {
            i12 = -1;
            i13 = -1;
        } else {
            int[] a12 = a(telephonyManager.getSimOperator());
            i13 = a12[0];
            i12 = a12[1];
        }
        if (i13 == -1 && i12 == -1) {
            sb2 = null;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i13);
            sb3.append('_');
            sb3.append(i12);
            sb2 = sb3.toString();
        }
        if (sb2 != null) {
            hashMap.put("s-ho", sb2);
        }
        if (i11 != -1 || i10 != -1) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(i11);
            sb4.append('_');
            sb4.append(i10);
            str2 = sb4.toString();
        }
        if (str2 != null) {
            hashMap.put("s-co", str2);
        }
        if (str != null) {
            hashMap.put("s-iso", str);
        }
        hashMap.put("s-cn", E3.f21428a.a(d10));
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r0).getIceConfig().isConnectedCellTowerEnabled() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap b() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC0876f2.b():java.util.HashMap");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r0).getIceConfig().isVisibleCellTowerEnabled() != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap c() {
        /*
            boolean r0 = com.inmobi.media.Kb.q()
            r1 = 1
            if (r0 == 0) goto L9f
            boolean r0 = d()
            if (r0 == 0) goto L9f
            boolean r0 = e()
            if (r0 == 0) goto L9f
            com.inmobi.media.Kb r0 = com.inmobi.media.Kb.f21625a
            java.lang.String r0 = r0.h()
            if (r0 == 0) goto L36
            java.util.LinkedHashMap r2 = com.inmobi.media.K2.f21604a
            java.lang.String r2 = "signals"
            r3 = 0
            com.inmobi.commons.core.configs.Config r0 = com.inmobi.media.I2.a(r2, r0, r3)
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            kotlin.jvm.internal.r.e(r0, r2)
            com.inmobi.commons.core.configs.SignalsConfig r0 = (com.inmobi.commons.core.configs.SignalsConfig) r0
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r0 = r0.getIceConfig()
            boolean r0 = r0.isVisibleCellTowerEnabled()
            if (r0 == 0) goto L9f
        L36:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L42
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto La4
        L42:
            java.lang.String r2 = "phone"
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            kotlin.jvm.internal.r.e(r0, r2)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = r0.getNetworkOperator()
            int[] r3 = a(r3)
            r4 = 0
            r4 = r3[r4]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r3 = r3[r1]
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.util.List r5 = r0.getAllCellInfo()
            if (r5 == 0) goto L9d
            java.util.Iterator r5 = r5.iterator()
        L73:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L9d
            java.lang.Object r6 = r5.next()
            android.telephony.CellInfo r6 = (android.telephony.CellInfo) r6
            boolean r7 = r6.isRegistered()
            if (r7 != 0) goto L73
            com.inmobi.media.e2 r7 = new com.inmobi.media.e2
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 30
            if (r8 < r9) goto L92
            int r8 = r0.getDataNetworkType()
            goto L96
        L92:
            int r8 = r0.getNetworkType()
        L96:
            r7.<init>(r6, r4, r3, r8)
            r2.add(r7)
            goto L73
        L9d:
            r0 = r2
            goto La4
        L9f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        La4:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto Ld6
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            int r4 = r0.size()
            int r4 = r4 - r1
            java.lang.Object r0 = r0.get(r4)
            com.inmobi.media.e2 r0 = (com.inmobi.media.C0861e2) r0
            org.json.JSONObject r0 = r0.a()
            r3.put(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.r.f(r0, r1)
            java.lang.String r1 = "v-sc"
            r2.put(r1, r0)
        Ld6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC0876f2.c():java.util.HashMap");
    }

    public static boolean d() {
        if (!Kb.q()) {
            return false;
        }
        boolean a10 = P9.a(Kb.d(), "android.permission.READ_PHONE_STATE");
        boolean a11 = P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 29) {
            if (!a11) {
                kotlin.jvm.internal.r.f("f2", "TAG");
            }
            return a11;
        } else if (i10 >= 30) {
            if (!a11 || !a10) {
                kotlin.jvm.internal.r.f("f2", "TAG");
            }
            if (!a11 || !a10) {
                return false;
            }
            return true;
        } else {
            boolean a12 = P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION");
            if (!a12 && !a11) {
                kotlin.jvm.internal.r.f("f2", "TAG");
            }
            if (!a12 && !a11) {
                return false;
            }
            return true;
        }
    }

    public static boolean e() {
        Object obj;
        boolean isLocationEnabled;
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        Context d10 = Kb.d();
        LocationManager locationManager = null;
        if (d10 != null) {
            obj = d10.getSystemService("location");
        } else {
            obj = null;
        }
        if (obj instanceof LocationManager) {
            locationManager = (LocationManager) obj;
        }
        if (locationManager != null) {
            isLocationEnabled = locationManager.isLocationEnabled();
            if (isLocationEnabled) {
                return true;
            }
        }
        return false;
    }

    public static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !kotlin.jvm.internal.r.b("", str)) {
            try {
                String substring = str.substring(0, 3);
                kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                String substring2 = str.substring(3);
                kotlin.jvm.internal.r.f(substring2, "this as java.lang.String).substring(startIndex)");
                int parseInt2 = Integer.parseInt(substring2);
                iArr[0] = parseInt;
                iArr[1] = parseInt2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }
}
