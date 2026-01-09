package com.microsoft.identity.common.internal.cache;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public class HelloCache {
    private static final String SHARED_PREFERENCE_NAME = "com.microsoft.common.ipc.hello.cache";
    private static final String TAG = "HelloCache";
    private static boolean sIsEnabled = true;
    private final Context mContext;
    private final INameValueStorage<String> mFileManager;
    private final String mProtocolName;
    private final String mTargetAppPackageName;

    public HelloCache(Context context, String str, String str2, IPlatformComponents iPlatformComponents) {
        this.mFileManager = iPlatformComponents.getNameValueStore(SHARED_PREFERENCE_NAME, String.class);
        this.mContext = context;
        this.mProtocolName = str;
        this.mTargetAppPackageName = str2;
    }

    private String getNegotiatedProtocolVersionCacheKey(String str, String str2) {
        return this.mProtocolName + b9.i.f23666d + str + SchemaConstants.SEPARATOR_COMMA + str2 + "]:" + this.mTargetAppPackageName + b9.i.f23666d + getVersionCode() + b9.i.f23668e;
    }

    public static void setIsEnabled(boolean z10) {
        synchronized (HelloCache.class) {
            sIsEnabled = z10;
        }
    }

    public void clearCache() {
        this.mFileManager.clear();
    }

    public String getVersionCode() {
        long longVersionCode;
        PackageInfo packageInfo = this.mContext.getPackageManager().getPackageInfo(this.mTargetAppPackageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            return String.valueOf(longVersionCode);
        }
        return String.valueOf(packageInfo.versionCode);
    }

    public void saveNegotiatedProtocolVersion(String str, String str2, String str3) {
        String str4 = TAG + ":saveNegotiatedProtocolVersion";
        if (!sIsEnabled) {
            Logger.infoPII(str4, "hello cache is not enabled.");
            return;
        }
        try {
            this.mFileManager.put(getNegotiatedProtocolVersionCacheKey(str, str2), str3);
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.error(str4, "Failed to retrieve key", e10);
        }
    }

    public String tryGetNegotiatedProtocolVersion(String str, String str2) {
        String str3 = TAG + ":tryGetNegotiatedProtocolVersion";
        if (!sIsEnabled) {
            Logger.infoPII(str3, "hello cache is not enabled.");
            return null;
        }
        try {
            return this.mFileManager.get(getNegotiatedProtocolVersionCacheKey(str, str2));
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.error(str3, "Failed to retrieve key", e10);
            return null;
        }
    }
}
