package com.microsoft.identity.common.internal.util;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.os.UserManager;
import com.box.androidsdk.content.models.BoxUser;
import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public final class AccountManagerUtil {
    private static final String MANIFEST_PERMISSION_MANAGE_ACCOUNTS = "android.permission.MANAGE_ACCOUNTS";
    private static final String TAG = "AccountManagerUtil";

    private AccountManagerUtil() {
    }

    public static boolean canUseAccountManagerOperation(Context context) {
        String[] accountTypesWithManagementDisabled;
        String str = TAG + ":canUseAccountManagerOperation:";
        if (((UserManager) context.getSystemService(BoxUser.TYPE)).hasUserRestriction("no_modify_accounts")) {
            Logger.verbose(str, "UserManager.DISALLOW_MODIFY_ACCOUNTS is enabled for this user.");
            return false;
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
        if (devicePolicyManager != null && (accountTypesWithManagementDisabled = devicePolicyManager.getAccountTypesWithManagementDisabled()) != null) {
            for (String str2 : accountTypesWithManagementDisabled) {
                if (AuthenticationConstants.Broker.BROKER_ACCOUNT_TYPE.equalsIgnoreCase(str2)) {
                    Logger.verbose(str, "Broker account type is disabled by MDM.");
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean isPermissionGranted(Context context, String str) {
        boolean z10;
        String str2 = TAG + ":isPermissionGranted";
        if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Logger.verbose(str2, "is " + str + " granted? [" + z10 + b9.i.f23668e);
        return z10;
    }
}
