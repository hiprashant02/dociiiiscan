package com.microsoft.identity.common.internal.platform;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.net.DefaultConnectionService;
import com.microsoft.identity.common.internal.broker.BrokerValidator;
import com.microsoft.identity.common.internal.broker.IntuneMAMEnrollmentIdGateway;
import com.microsoft.identity.common.internal.ui.webview.WebViewUtil;
import com.microsoft.identity.common.java.commands.ICommand;
import com.microsoft.identity.common.java.commands.InteractiveTokenCommand;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import com.microsoft.identity.common.java.util.IPlatformUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.net.ssl.KeyManagerFactory;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidPlatformUtil implements IPlatformUtil {
    private static final String TAG = "AndroidPlatformUtil";
    private final Activity mActivity;
    @NonNull
    private final Context mContext;

    public AndroidPlatformUtil(@NonNull Context context, Activity activity) {
        if (context != null) {
            this.mContext = context;
            this.mActivity = activity;
            return;
        }
        throw new NullPointerException("mContext is marked non-null but is null");
    }

    private static boolean hasTaskAffinity(@NonNull Activity activity) {
        ActivityInfo activityInfo;
        if (activity != null) {
            String str = TAG + ":hasTaskAffinity";
            PackageManager packageManager = activity.getPackageManager();
            try {
                ComponentName componentName = activity.getComponentName();
                if (componentName != null) {
                    activityInfo = packageManager.getActivityInfo(componentName, 0);
                } else {
                    activityInfo = null;
                }
                if (activityInfo == null) {
                    return false;
                }
                if (activityInfo.taskAffinity != null) {
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.warn(str, "Unable to get ActivityInfo for activity provided to start authorization.");
                return true;
            }
        }
        throw new NullPointerException("activity is marked non-null but is null");
    }

    private void optionallyReorderTasks(@NonNull ICommand<?> iCommand) {
        if (iCommand != null) {
            String str = TAG + ":optionallyReorderTasks";
            if (iCommand instanceof InteractiveTokenCommand) {
                if (this.mActivity != null) {
                    if (((InteractiveTokenCommandParameters) ((InteractiveTokenCommand) iCommand).getParameters()).getHandleNullTaskAffinity() && !hasTaskAffinity(this.mActivity)) {
                        ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
                        if (activityManager != null) {
                            activityManager.moveTaskToFront(this.mActivity.getTaskId(), 0);
                            return;
                        } else {
                            Logger.warn(str, "ActivityManager was null; Unable to bring task for the foreground.");
                            return;
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Activity cannot be null in an interactive session.");
            }
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public List<BrowserDescriptor> getBrowserSafeListForBroker() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.add("7fmduHKTdHHrlMvldlEqAIlSfii1tl35bxj1OXN5Ve8c4lU6URVu4xtSHc3BVZxS6WWJnxMDhIfQN0N0K2NDJg==");
        arrayList.add(new BrowserDescriptor(MsalUtils.CHROME_PACKAGE, hashSet, (String) null, (String) null));
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public String getEnrollmentId(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                return IntuneMAMEnrollmentIdGateway.getInstance().getEnrollmentId(this.mContext, str, str2);
            }
            throw new NullPointerException("packageName is marked non-null but is null");
        }
        throw new NullPointerException("userId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public String getInstalledCompanyPortalVersion() {
        try {
            return this.mContext.getPackageManager().getPackageInfo(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public long getNanosecondTime() {
        return SystemClock.elapsedRealtimeNanos();
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public String getPackageNameFromUid(int i10) {
        return this.mContext.getPackageManager().getNameForUid(i10);
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public KeyManagerFactory getSslContextKeyManagerFactory() {
        return KeyManagerFactory.getInstance("X509");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public boolean isValidCallingApp(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                return BrokerValidator.isValidBrokerRedirect(str, this.mContext, str2);
            }
            throw new NullPointerException("packageName is marked non-null but is null");
        }
        throw new NullPointerException("redirectUri is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public void onReturnCommandResult(@NonNull ICommand<?> iCommand) {
        if (iCommand != null) {
            optionallyReorderTasks(iCommand);
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public void postCommandResult(@NonNull Runnable runnable) {
        if (runnable != null) {
            new Handler(Looper.getMainLooper()).post(runnable);
            return;
        }
        throw new NullPointerException("runnable is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public void removeCookiesFromWebView() {
        WebViewUtil.removeCookiesFromWebView(this.mContext);
    }

    @Override // com.microsoft.identity.common.java.util.IPlatformUtil
    public void throwIfNetworkNotAvailable(boolean z10) {
        DefaultConnectionService defaultConnectionService = new DefaultConnectionService(this.mContext);
        if (z10 && defaultConnectionService.isNetworkDisabledFromOptimizations()) {
            throw new ClientException(ErrorStrings.NO_NETWORK_CONNECTION_POWER_OPTIMIZATION, "Connection is not available to refresh token because power optimization is enabled. And the device is in doze mode or the app is standby");
        }
        if (defaultConnectionService.isConnectionAvailable()) {
            return;
        }
        throw new ClientException("device_network_not_available", "Connection is not available to refresh token");
    }
}
