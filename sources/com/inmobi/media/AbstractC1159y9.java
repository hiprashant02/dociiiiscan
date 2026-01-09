package com.inmobi.media;

import android.os.Debug;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.y9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1159y9 {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashConfig f23133a;

    static {
        LinkedHashMap linkedHashMap = K2.f21604a;
        f23133a = (CrashConfig) V4.a("crashReporting", "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig", null);
        System.currentTimeMillis();
    }

    public static void a(JSONObject payload, boolean z10, boolean z11, long j10) {
        AbstractC0967l3 crashType;
        int i10;
        int i11;
        float f10;
        long[] jArr;
        Long r10;
        Long r11;
        kotlin.jvm.internal.r.g(payload, "payload");
        if (!f23133a.getCrashConfig().getReportOOMInfo() || !z10) {
            return;
        }
        if (z11) {
            crashType = C0952k3.f22640d;
        } else {
            crashType = C0922i3.f22564d;
        }
        kotlin.jvm.internal.r.g(crashType, "type");
        C0865e6 a10 = AbstractC1169z5.a();
        if (a10 != null) {
            String key = crashType.f22656c;
            kotlin.jvm.internal.r.g(key, "key");
            a10.a(crashType.f22656c, a10.f22432a.getInt(key, 0) + 1, true);
        }
        kotlin.jvm.internal.r.g(crashType, "crashType");
        C0865e6 a11 = AbstractC1169z5.a();
        if (a11 != null) {
            String key2 = crashType.f22654a;
            kotlin.jvm.internal.r.g(key2, "key");
            long j11 = a11.f22432a.getLong(key2, 0L);
            String str = crashType.f22655b;
            if (j11 == 0) {
                a11.a(str, j10, true);
            } else {
                a11.a(str, j10 - j11, true);
            }
        }
        if (!z11) {
            return;
        }
        C0952k3 type = C0952k3.f22640d;
        kotlin.jvm.internal.r.g(type, "type");
        C0865e6 a12 = AbstractC1169z5.a();
        if (a12 != null) {
            String key3 = type.f22656c;
            kotlin.jvm.internal.r.g(key3, "key");
            i10 = a12.f22432a.getInt(key3, 0);
        } else {
            i10 = 0;
        }
        C0922i3 type2 = C0922i3.f22564d;
        kotlin.jvm.internal.r.g(type2, "type");
        C0865e6 a13 = AbstractC1169z5.a();
        if (a13 != null) {
            String key4 = type2.f22656c;
            kotlin.jvm.internal.r.g(key4, "key");
            i11 = a13.f22432a.getInt(key4, 0);
        } else {
            i11 = 0;
        }
        int i12 = i10 + i11;
        if (i12 > 0) {
            f10 = (i10 * 100.0f) / i12;
        } else {
            f10 = 0.0f;
        }
        payload.put("inmobiOOMCount", i10);
        payload.put("appOOMCount", i11);
        payload.put("appOomCrashInterval", AbstractC1169z5.a(type2));
        payload.put("inmOOMCrashInterval", AbstractC1169z5.a(type));
        payload.put("oomRatioInMobiToApp", Float.valueOf(f10));
        if (!E3.f21428a.H()) {
            jArr = null;
        } else {
            long j12 = 0;
            long j13 = 0;
            for (Map.Entry<String, String> entry : Debug.getRuntimeStats().entrySet()) {
                String key5 = entry.getKey();
                String value = entry.getValue();
                if (kotlin.jvm.internal.r.b(key5, "art.gc.blocking-gc-count")) {
                    kotlin.jvm.internal.r.d(value);
                    r10 = kotlin.text.t.r(value);
                    if (r10 != null) {
                        j12 = r10.longValue();
                    } else {
                        j12 = 0;
                    }
                } else if (kotlin.jvm.internal.r.b(key5, "art.gc.gc-count")) {
                    kotlin.jvm.internal.r.d(value);
                    r11 = kotlin.text.t.r(value);
                    if (r11 != null) {
                        j13 = r11.longValue();
                    } else {
                        j13 = 0;
                    }
                }
            }
            jArr = new long[]{j12, j13};
        }
        if (jArr != null) {
            payload.put("blockingGcCount", jArr[0]);
            payload.put("gcCount", jArr[1]);
        }
    }
}
