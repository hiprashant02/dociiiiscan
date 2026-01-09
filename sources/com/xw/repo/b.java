package com.xw.repo;

import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.TypedValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BubbleUtils.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static Properties f41189a = new Properties();

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f41190b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i10) {
        return (int) TypedValue.applyDimension(1, i10, Resources.getSystem().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b() {
        FileInputStream fileInputStream;
        Boolean bool = f41190b;
        if (bool != null) {
            return bool.booleanValue();
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 26) {
            try {
                fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
            } catch (IOException e11) {
                e = e11;
            }
            try {
                f41189a.load(fileInputStream);
                fileInputStream.close();
            } catch (IOException e12) {
                e = e12;
                fileInputStream2 = fileInputStream;
                e.printStackTrace();
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                f41190b = Boolean.valueOf(f41189a.containsKey("ro.miui.ui.version.name"));
                return f41190b.booleanValue();
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
            f41190b = Boolean.valueOf(f41189a.containsKey("ro.miui.ui.version.name"));
            return f41190b.booleanValue();
        }
        try {
            boolean z10 = true;
            if (TextUtils.isEmpty((String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, "ro.miui.ui.version.name"))) {
                z10 = false;
            }
            f41190b = Boolean.valueOf(z10);
        } catch (Exception unused) {
            f41190b = Boolean.FALSE;
        }
        return f41190b.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(int i10) {
        return (int) TypedValue.applyDimension(2, i10, Resources.getSystem().getDisplayMetrics());
    }
}
