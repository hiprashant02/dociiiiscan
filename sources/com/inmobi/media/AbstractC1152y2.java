package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.webkit.WebResourceResponse;
import android.widget.RelativeLayout;
import java.io.InputStream;
import java.util.Map;
import org.json.JSONArray;
/* renamed from: com.inmobi.media.y2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1152y2 {
    public static final boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static final int b(float f10) {
        int b10;
        try {
            b10 = lk.c.b(f10);
            return b10;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int c(float f10) {
        try {
            return (int) (f10 / N3.b());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final boolean a(JSONArray jSONArray) {
        kotlin.jvm.internal.r.g(jSONArray, "<this>");
        return jSONArray.length() == 0;
    }

    public static final WebResourceResponse a(InputStream inputStream, String mimeType) {
        kotlin.jvm.internal.r.g(inputStream, "<this>");
        kotlin.jvm.internal.r.g(mimeType, "mimeType");
        Map e10 = yj.j0.e(xj.u.a("Access-Control-Allow-Origin", "*"));
        if (E3.G()) {
            return new WebResourceResponse(mimeType, "UTF-8", 200, "OK", e10, inputStream);
        }
        return new WebResourceResponse(mimeType, "UTF-8", inputStream);
    }

    public static final int a(int i10) {
        try {
            return (int) (i10 / N3.b());
        } catch (Exception unused) {
            return i10;
        }
    }

    public static final float a(float f10) {
        int b10;
        b10 = lk.c.b(f10 * 10.0f);
        return b10 / 10.0f;
    }

    public static final Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter filter) {
        Intent registerReceiver;
        kotlin.jvm.internal.r.g(context, "<this>");
        kotlin.jvm.internal.r.g(filter, "filter");
        if (E3.f21428a.B()) {
            registerReceiver = context.registerReceiver(broadcastReceiver, filter, 2);
            return registerReceiver;
        }
        return context.registerReceiver(broadcastReceiver, filter);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(android.content.Context r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.r.g(r4, r0)
            com.inmobi.media.E3 r0 = com.inmobi.media.E3.f21428a
            boolean r0 = r0.D()
            r1 = 0
            if (r0 == 0) goto L32
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: java.lang.Exception -> L2c
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Exception -> L2c
            r2 = 0
            android.content.pm.PackageManager$PackageInfoFlags r2 = af.x7.a(r2)     // Catch: java.lang.Exception -> L2c
            android.content.pm.PackageInfo r4 = af.y7.a(r0, r4, r2)     // Catch: java.lang.Exception -> L2c
            java.lang.String r0 = "getPackageInfo(...)"
            kotlin.jvm.internal.r.f(r4, r0)     // Catch: java.lang.Exception -> L2c
            android.content.pm.ApplicationInfo r4 = r4.applicationInfo     // Catch: java.lang.Exception -> L2c
            if (r4 == 0) goto L2c
            int r4 = r4.targetSdkVersion     // Catch: java.lang.Exception -> L2c
            goto L2d
        L2c:
            r4 = -1
        L2d:
            r0 = 35
            if (r4 < r0) goto L32
            r1 = 1
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC1152y2.a(android.content.Context):boolean");
    }

    public static final void a(Od od2, RelativeLayout.LayoutParams layoutParams, I9 orientation) {
        kotlin.jvm.internal.r.g(od2, "<this>");
        kotlin.jvm.internal.r.g(layoutParams, "layoutParams");
        kotlin.jvm.internal.r.g(orientation, "orientation");
        od2.getClass();
        kotlin.jvm.internal.r.g(orientation, "orientation");
        Nd nd2 = (Nd) od2.f21796a.get(orientation);
        int i10 = nd2 != null ? nd2.f21773a : 0;
        kotlin.jvm.internal.r.g(orientation, "orientation");
        Nd nd3 = (Nd) od2.f21796a.get(orientation);
        int i11 = nd3 != null ? nd3.f21775c : 0;
        kotlin.jvm.internal.r.g(orientation, "orientation");
        Nd nd4 = (Nd) od2.f21796a.get(orientation);
        layoutParams.setMargins(i10, 0, i11, nd4 != null ? nd4.f21776d : 0);
    }
}
