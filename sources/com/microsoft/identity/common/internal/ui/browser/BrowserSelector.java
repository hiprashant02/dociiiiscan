package com.microsoft.identity.common.internal.ui.browser;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.microsoft.identity.common.internal.broker.PackageHelper;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import com.microsoft.identity.common.java.util.BrokerProtocolVersionUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.logging.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class BrowserSelector {
    private static final String LOGGING_MSG_BROWSER = "Browser: ";
    private static final String SCHEME_HTTP = "http";
    private static final String SCHEME_HTTPS = "https";
    private static final String TAG = "BrowserSelector";

    protected static List<Browser> getBrowsers(Context context, BrowserDescriptor browserDescriptor) {
        String str = TAG + ":getBrowsers";
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        if (browserDescriptor != null) {
            Logger.info(str, "Querying preferred browser: " + browserDescriptor.getPackageName());
            intent.setPackage(browserDescriptor.getPackageName());
        }
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65600);
        Logger.verbose(str, "Querying browsers. Got back " + queryIntentActivities.size() + " browsers.");
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            if (!isFullBrowser(resolveInfo)) {
                Logger.verbose(str, LOGGING_MSG_BROWSER + resolveInfo.activityInfo.packageName + " is not a full browser app.");
            } else {
                try {
                    PackageInfo packageInfo = PackageHelper.getPackageInfo(packageManager, resolveInfo.activityInfo.packageName);
                    if (isCustomTabsServiceSupported(context, packageInfo)) {
                        Logger.verbose(str, LOGGING_MSG_BROWSER + resolveInfo.activityInfo.packageName + " supports custom tab.");
                        arrayList.add(new Browser(packageInfo, Boolean.TRUE));
                    } else {
                        Logger.verbose(str, LOGGING_MSG_BROWSER + resolveInfo.activityInfo.packageName + " does NOT support custom tab.");
                        arrayList.add(new Browser(packageInfo, Boolean.FALSE));
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Logger.warn(str, LOGGING_MSG_BROWSER + resolveInfo.activityInfo.packageName + " cannot be generated without the package info.");
                }
            }
        }
        Logger.verbose(str, null, "Found " + arrayList.size() + " browsers.");
        return arrayList;
    }

    private static Browser getDefaultBrowser(Context context, List<BrowserDescriptor> list) {
        String str = TAG + ":getDefaultBrowser";
        for (Browser browser : getBrowsers(context, null)) {
            for (BrowserDescriptor browserDescriptor : list) {
                if (matches(browserDescriptor, browser)) {
                    Logger.info(str, "Browser's package name: " + browser.getPackageName() + " version: " + browser.getVersion());
                    return browser;
                }
            }
        }
        return null;
    }

    private static Browser getPreferredBrowser(Context context, BrowserDescriptor browserDescriptor) {
        String str = TAG + ":getPreferredBrowser";
        for (Browser browser : getBrowsers(context, browserDescriptor)) {
            if (matches(browserDescriptor, browser)) {
                Logger.info(str, "Preferred Browser's package name: " + browser.getPackageName() + " version: " + browser.getVersion());
                return browser;
            }
        }
        return null;
    }

    private static boolean isCustomTabsServiceSupported(Context context, PackageInfo packageInfo) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        intent.setPackage(packageInfo.packageName);
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return false;
        }
        return true;
    }

    private static boolean isFullBrowser(ResolveInfo resolveInfo) {
        if (!resolveInfo.filter.hasAction("android.intent.action.VIEW") || !resolveInfo.filter.hasCategory("android.intent.category.BROWSABLE") || resolveInfo.filter.schemesIterator() == null || resolveInfo.filter.authoritiesIterator() != null) {
            return false;
        }
        Iterator<String> schemesIterator = resolveInfo.filter.schemesIterator();
        boolean z10 = false;
        boolean z11 = false;
        while (schemesIterator.hasNext()) {
            String next = schemesIterator.next();
            z10 |= SCHEME_HTTP.equals(next);
            z11 |= "https".equals(next);
            if (z10 && z11) {
                return true;
            }
        }
        return false;
    }

    private static boolean matches(BrowserDescriptor browserDescriptor, Browser browser) {
        String str = TAG + ":matches";
        if (!StringUtil.equalsIgnoreCase(browserDescriptor.getPackageName(), browser.getPackageName())) {
            return false;
        }
        if (!browserDescriptor.getSignatureHashes().equals(browser.getSignatureHashes())) {
            Logger.warn(str, LOGGING_MSG_BROWSER + browser.getPackageName() + " signature hash not match");
            return false;
        } else if (!StringUtil.isNullOrEmpty(browserDescriptor.getVersionLowerBound()) && BrokerProtocolVersionUtil.compareSemanticVersion(browser.getVersion(), browserDescriptor.getVersionLowerBound()) == -1) {
            Logger.warn(str, LOGGING_MSG_BROWSER + browser.getPackageName() + " version too low (Expected: " + browserDescriptor.getVersionLowerBound() + " Get: " + browser.getVersion() + ")");
            return false;
        } else if (StringUtil.isNullOrEmpty(browserDescriptor.getVersionUpperBound()) || BrokerProtocolVersionUtil.compareSemanticVersion(browser.getVersion(), browserDescriptor.getVersionUpperBound()) != 1) {
            return true;
        } else {
            Logger.warn(str, LOGGING_MSG_BROWSER + browser.getPackageName() + " version too high (Expected: " + browserDescriptor.getVersionUpperBound() + " Get: " + browser.getVersion() + ")");
            return false;
        }
    }

    public static Browser select(Context context, List<BrowserDescriptor> list, BrowserDescriptor browserDescriptor) {
        Browser preferredBrowser;
        String str = TAG + ":select";
        Logger.verbose(str, "Select the browser to launch.");
        if (browserDescriptor != null && (preferredBrowser = getPreferredBrowser(context, browserDescriptor)) != null) {
            return preferredBrowser;
        }
        Browser defaultBrowser = getDefaultBrowser(context, list);
        if (defaultBrowser != null) {
            return defaultBrowser;
        }
        Logger.error(str, ErrorStrings.NO_AVAILABLE_BROWSER_FOUND, null);
        throw new ClientException(ErrorStrings.NO_AVAILABLE_BROWSER_FOUND, ErrorStrings.NO_AVAILABLE_BROWSER_FOUND);
    }
}
