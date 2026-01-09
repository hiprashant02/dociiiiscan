package com.microsoft.identity.common.internal.platform;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.platform.AbstractDeviceMetadata;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidDeviceMetadata extends AbstractDeviceMetadata {
    private static final String ANDROID_DEVICE_TYPE = "Android";
    private static final String DEVICE_TYPE = "DeviceType";
    private static final String MOBILE_DEVICE = "mobileDevice";
    private static final String TAG = "AndroidDeviceMetadata";
    private static final String UNKNOWN_DEVICE = "unknown";

    public static String getAndroidDeviceTypeFromMetadata(@NonNull Context context) {
        if (context != null) {
            String str = TAG + " :getDeviceType";
            try {
                String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(DEVICE_TYPE, MOBILE_DEVICE);
                Logger.verbose(str, "Setting the deviceType as " + string);
                return string;
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.warn(str, "Unable to find the app's package name from PackageManager.");
                return "unknown";
            }
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getCpu() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            return strArr[0];
        }
        return "UNKNOWN";
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getDeviceModel() {
        return Build.MODEL;
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getDeviceType() {
        return "Android";
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getOsForDrs() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getOsForEsts() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @Override // com.microsoft.identity.common.java.platform.IDeviceMetadata
    @NonNull
    public String getOsForMats() {
        return Build.VERSION.RELEASE;
    }
}
