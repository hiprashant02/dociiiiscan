package com.microsoft.identity.common.internal.broker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Base64;
import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.logging.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes4.dex */
public class PackageHelper {
    private static final String TAG = "CallerInfo";
    private PackageManager mPackageManager;

    public PackageHelper(PackageManager packageManager) {
        this.mPackageManager = packageManager;
    }

    public static String getBrokerRedirectUrl(String str, String str2) {
        if (!StringExtensions.isNullOrBlank(str) && !StringExtensions.isNullOrBlank(str2)) {
            try {
                return String.format("%s://%s/%s", "msauth", URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                Logger.error("CallerInfo:getBrokerRedirectUrl", "", "Encoding is not supported", e10);
            }
        }
        return "";
    }

    public static PackageInfo getPackageInfo(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, getPackageManagerSignaturesFlag());
    }

    public static int getPackageManagerSignaturesFlag() {
        if (Build.VERSION.SDK_INT >= 28) {
            return 134217728;
        }
        return 64;
    }

    public static Signature[] getSignatures(PackageInfo packageInfo) {
        SigningInfo signingInfo;
        SigningInfo signingInfo2;
        boolean hasMultipleSigners;
        SigningInfo signingInfo3;
        Signature[] signingCertificateHistory;
        SigningInfo signingInfo4;
        Signature[] apkContentsSigners;
        if (packageInfo == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            signingInfo = packageInfo.signingInfo;
            if (signingInfo == null) {
                return null;
            }
            signingInfo2 = packageInfo.signingInfo;
            hasMultipleSigners = signingInfo2.hasMultipleSigners();
            if (hasMultipleSigners) {
                signingInfo4 = packageInfo.signingInfo;
                apkContentsSigners = signingInfo4.getApkContentsSigners();
                return apkContentsSigners;
            }
            signingInfo3 = packageInfo.signingInfo;
            signingCertificateHistory = signingInfo3.getSigningCertificateHistory();
            return signingCertificateHistory;
        }
        return packageInfo.signatures;
    }

    public String getCurrentSignatureForPackage(String str) {
        try {
            return getCurrentSignatureForPackage(getPackageInfo(this.mPackageManager, str));
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.error("CallerInfo:getCurrentSignatureForPackage", "Calling App's package does not exist in PackageManager. ", "", e10);
            return null;
        }
    }

    public int getUIDForPackage(String str) {
        try {
            ApplicationInfo applicationInfo = this.mPackageManager.getApplicationInfo(str, 0);
            if (applicationInfo == null) {
                return 0;
            }
            return applicationInfo.uid;
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.error("CallerInfo:getUIDForPackage", "Package is not found. ", "Package name: " + str, e10);
            return 0;
        }
    }

    public boolean isPackageInstalledAndEnabled(Context context, String str) {
        boolean z10 = false;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                z10 = applicationInfo.enabled;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.error("CallerInfo:isPackageInstalledAndEnabled", "Package is not found. Package name: " + str, e10);
        }
        Logger.info("CallerInfo:isPackageInstalledAndEnabled", " Is package installed and enabled? [" + z10 + b9.i.f23668e);
        return z10;
    }

    public static String getCurrentSignatureForPackage(PackageInfo packageInfo) {
        try {
            Signature[] signatures = getSignatures(packageInfo);
            if (signatures == null || signatures.length <= 0) {
                return null;
            }
            Signature signature = signatures[0];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(signature.toByteArray());
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (NoSuchAlgorithmException e10) {
            Logger.error("CallerInfo:getCurrentSignatureForPackage", "Digest SHA algorithm does not exists. ", "", e10);
            return null;
        }
    }

    public static Signature[] getSignatures(Context context) {
        return getSignatures(getPackageInfo(context.getPackageManager(), context.getPackageName()));
    }
}
