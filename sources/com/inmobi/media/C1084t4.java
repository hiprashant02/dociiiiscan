package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.sdk.InMobiSdk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.t4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084t4 {

    /* renamed from: a  reason: collision with root package name */
    public static final C1084t4 f22928a = new C1084t4();

    /* renamed from: b  reason: collision with root package name */
    public static JSONObject f22929b;

    /* renamed from: c  reason: collision with root package name */
    public static JSONObject f22930c;

    /* renamed from: d  reason: collision with root package name */
    public static JSONObject f22931d;

    /* renamed from: e  reason: collision with root package name */
    public static RootConfig f22932e;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject c() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1084t4.c():org.json.JSONObject");
    }

    public static final byte e() {
        JSONObject c10 = c();
        if (c10 == null) {
            return (byte) -1;
        }
        if (!c10.has(InMobiSdk.IM_GDPR_CONSENT_IAB)) {
            if (!c10.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
                return (byte) -1;
            }
            try {
                return c10.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) ? (byte) 1 : (byte) 0;
            } catch (JSONException unused) {
                return (byte) -1;
            }
        }
        return (byte) 1;
    }

    public static final void h() {
        HashMap hashMap = AbstractC1153y3.f23119a;
        Config a10 = AbstractC1153y3.a(Kb.b(), "root");
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
        f22932e = (RootConfig) a10;
    }

    public static final void i() {
        f22929b = null;
        f22930c = null;
        f22931d = null;
        f22932e = null;
    }

    public final void a(JSONObject jSONObject) {
        f22931d = jSONObject;
    }

    public final JSONObject b() {
        return f22931d;
    }

    public final JSONObject g() {
        return f22929b;
    }

    public final void j() {
        LinkedHashMap linkedHashMap = K2.f21604a;
        f22932e = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
    }

    public static /* synthetic */ boolean a(C1084t4 c1084t4, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c1084t4.a(z10);
    }

    public static final void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            f22929b = jSONObject;
        }
    }

    public final boolean a(boolean z10) {
        if (f22932e == null) {
            j();
        }
        byte e10 = e();
        RootConfig rootConfig = f22932e;
        return e10 == 1 || kotlin.jvm.internal.r.b(rootConfig != null ? Boolean.valueOf(rootConfig.shouldTransmitRequest()) : null, Boolean.TRUE) || z10;
    }

    public final boolean a() {
        return a(this, false, 1, null);
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public static final void c(JSONObject jSONObject) {
        if (jSONObject != null) {
            f22930c = jSONObject;
        }
    }
}
