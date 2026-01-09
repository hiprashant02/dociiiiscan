package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;
/* loaded from: classes4.dex */
public final class k1 {

    /* renamed from: a  reason: collision with root package name */
    public static final k1 f24987a = new k1();

    private k1() {
    }

    public static final int a() {
        int extensionVersion;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            extensionVersion = SdkExtensions.getExtensionVersion(1000000);
            return extensionVersion;
        } catch (Exception e10) {
            o9.d().a(e10);
            return 0;
        }
    }

    public static final MeasurementManager a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            if (a() >= 4) {
                try {
                } catch (Exception unused) {
                    return null;
                }
            }
            return (MeasurementManager) context.getSystemService(MeasurementManager.class);
        }
        return null;
    }

    public static /* synthetic */ void b() {
    }
}
