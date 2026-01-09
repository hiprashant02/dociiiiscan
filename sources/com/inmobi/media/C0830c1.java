package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.HashMap;
/* renamed from: com.inmobi.media.c1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0830c1 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f22293a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f22294b;

    /* renamed from: c  reason: collision with root package name */
    public static final String f22295c;

    /* renamed from: d  reason: collision with root package name */
    public static final String f22296d;

    /* renamed from: e  reason: collision with root package name */
    public static final HashMap f22297e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public static final byte f22298f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo;
        long longVersionCode;
        String valueOf;
        byte b10 = 2;
        f22298f = (byte) 2;
        Context d10 = Kb.d();
        String str = null;
        if (d10 != null) {
            try {
                packageManager = d10.getPackageManager();
            } catch (Exception unused) {
            }
        } else {
            packageManager = null;
        }
        if (packageManager != null) {
            applicationInfo = packageManager.getApplicationInfo(d10.getPackageName(), 128);
        } else {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            String str2 = applicationInfo.packageName;
            f22293a = str2;
            f22296d = applicationInfo.loadLabel(packageManager).toString();
            kotlin.jvm.internal.r.d(str2);
            f22294b = packageManager.getInstallerPackageName(str2);
        }
        if (packageManager != null) {
            packageInfo = packageManager.getPackageInfo(d10.getPackageName(), 128);
        } else {
            packageInfo = null;
        }
        if (packageInfo != null && ((str = packageInfo.versionName) == null || str.length() == 0)) {
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
                valueOf = String.valueOf(longVersionCode);
            } else {
                valueOf = String.valueOf(packageInfo.versionCode);
            }
            str = valueOf;
        }
        if (AbstractC1152y2.a(str)) {
            f22295c = str;
        }
        try {
            if (E3.f21428a.H()) {
                b10 = !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            } else {
                b10 = 0;
            }
        } catch (Error | Exception unused2) {
        }
        f22298f = b10;
        String str3 = f22293a;
        if (str3 != null) {
            f22297e.put("u-appbid", str3);
        }
        String str4 = f22296d;
        if (str4 != null) {
            f22297e.put("u-appdnm", str4);
        }
        String str5 = f22295c;
        if (str5 != null) {
            f22297e.put("u-appver", str5);
        }
        f22297e.put("u-appsecure", String.valueOf((int) b10));
    }
}
