package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.targetSdkVersion);
        }
        return "";
    }

    public static /* synthetic */ String f(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.minSdkVersion);
        }
        return "";
    }

    public static /* synthetic */ String g(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        if (i10 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
            return "embedded";
        }
        return "";
    }

    public static /* synthetic */ String h(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName != null) {
            return i(installerPackageName);
        }
        return "";
    }

    private static String i(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc.c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(id.c.b());
        arrayList.add(com.google.firebase.heartbeatinfo.a.g());
        arrayList.add(id.h.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(id.h.b("fire-core", "20.3.1"));
        arrayList.add(id.h.b("device-name", i(Build.PRODUCT)));
        arrayList.add(id.h.b("device-model", i(Build.DEVICE)));
        arrayList.add(id.h.b("device-brand", i(Build.BRAND)));
        arrayList.add(id.h.c("android-target-sdk", new g()));
        arrayList.add(id.h.c("android-min-sdk", new h()));
        arrayList.add(id.h.c("android-platform", new i()));
        arrayList.add(id.h.c("android-installer", new j()));
        String a10 = id.e.a();
        if (a10 != null) {
            arrayList.add(id.h.b("kotlin", a10));
        }
        return arrayList;
    }
}
