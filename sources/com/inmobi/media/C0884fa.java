package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.fa  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0884fa {

    /* renamed from: a  reason: collision with root package name */
    public static String f22458a;

    /* renamed from: b  reason: collision with root package name */
    public static C1132wa f22459b;

    /* renamed from: c  reason: collision with root package name */
    public static final SignalsConfig f22460c;

    /* renamed from: d  reason: collision with root package name */
    public static int f22461d;

    /* renamed from: e  reason: collision with root package name */
    public static final xj.j f22462e;

    static {
        xj.j a10;
        LinkedHashMap linkedHashMap = K2.f21604a;
        f22460c = (SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null);
        a10 = xj.l.a(C0869ea.f22435a);
        f22462e = a10;
    }

    public static boolean a(Context context) {
        boolean z10;
        short s10;
        String str;
        kotlin.jvm.internal.r.g(context, "context");
        if (!E3.G()) {
            return false;
        }
        if (!((Boolean) f22462e.getValue()).booleanValue()) {
            AbstractC0989ma.a(new C0929ia((short) 2230));
            return false;
        }
        kotlin.jvm.internal.r.g(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.r.f(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                str = bundle.getString("com.google.android.play.billingclient.version");
            } else {
                str = null;
            }
            z10 = yj.z.E(f22460c.getPurchases().getVersionList(), str);
            if (!z10) {
                AbstractC0989ma.a(new C0959ka(str));
            }
        } catch (Exception unused) {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        int i10 = f22461d;
        if (i10 != 1 && i10 != 2) {
            return true;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                s10 = 0;
            } else {
                s10 = 2232;
            }
        } else {
            s10 = 2231;
        }
        AbstractC0989ma.a(new C0929ia(s10));
        return false;
    }
}
