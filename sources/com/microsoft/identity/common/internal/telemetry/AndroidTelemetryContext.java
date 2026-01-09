package com.microsoft.identity.common.internal.telemetry;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.content.pm.f;
import com.microsoft.identity.common.java.telemetry.AbstractTelemetryContext;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidTelemetryContext extends AbstractTelemetryContext {
    private static final String TAG = "com.microsoft.identity.common.internal.telemetry.AndroidTelemetryContext";

    public AndroidTelemetryContext(@NonNull Context context) {
        super(new AndroidTelemetryPropertiesCache(context));
        if (context != null) {
            addApplicationInfo(context);
            addDeviceInfo(Build.MANUFACTURER, Build.MODEL, Build.DEVICE);
            addOsInfo();
            return;
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    private void addApplicationInfo(@NonNull Context context) {
        String str;
        String str2;
        if (context != null) {
            String str3 = TAG + ":addApplicationInfo";
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                long a10 = f.a(packageInfo);
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str = applicationInfo.packageName;
                    int i10 = applicationInfo.labelRes;
                    if (i10 == 0) {
                        CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                        if (charSequence != null) {
                            str2 = charSequence.toString();
                        }
                    } else {
                        str2 = context.getString(i10);
                    }
                    super.addApplicationInfo(str, str2, packageInfo.versionName, String.valueOf(a10));
                    return;
                }
                str = "";
                str2 = str;
                super.addApplicationInfo(str, str2, packageInfo.versionName, String.valueOf(a10));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.warn(str3, "Unable to find the app's package name from PackageManager.");
                return;
            }
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    private void addOsInfo() {
        super.addOsInfo("android", Build.VERSION.RELEASE);
        put(TelemetryEventStrings.Os.SECURITY_PATCH, Build.VERSION.SECURITY_PATCH);
    }

    public void isNetworkConnected(boolean z10) {
        put(TelemetryEventStrings.Key.NETWORK_CONNECTION, String.valueOf(z10));
    }

    public void isNetworkDisabledFromOptimizations(boolean z10) {
        put(TelemetryEventStrings.Key.POWER_OPTIMIZATION, String.valueOf(z10));
    }
}
