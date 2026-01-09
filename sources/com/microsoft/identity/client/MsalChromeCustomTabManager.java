package com.microsoft.identity.client;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.e;
import androidx.browser.customtabs.i;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.client.internal.MsalUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class MsalChromeCustomTabManager {
    private static final long CUSTOM_TABS_MAX_CONNECTION_TIMEOUT = 1;
    private static final String TAG = "MsalChromeCustomTabManager";
    private String mChromePackageWithCustomTabSupport;
    private d mCustomTabsIntent;
    private MsalCustomTabsServiceConnection mCustomTabsServiceConnection;
    private Activity mParentActivity;

    /* loaded from: classes4.dex */
    private static class MsalCustomTabsServiceConnection extends e {
        private c mCustomTabsClient;
        private boolean mCustomTabsServiceIsBound;
        private i mCustomTabsSession;
        private final WeakReference<CountDownLatch> mLatchWeakReference;

        MsalCustomTabsServiceConnection(CountDownLatch countDownLatch) {
            this.mLatchWeakReference = new WeakReference<>(countDownLatch);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void unbindCustomTabsService() {
            this.mCustomTabsClient = null;
            this.mCustomTabsServiceIsBound = false;
        }

        boolean getCustomTabsServiceIsBound() {
            return this.mCustomTabsServiceIsBound;
        }

        i getCustomTabsSession() {
            return this.mCustomTabsSession;
        }

        @Override // androidx.browser.customtabs.e
        public void onCustomTabsServiceConnected(ComponentName componentName, c cVar) {
            CountDownLatch countDownLatch = this.mLatchWeakReference.get();
            this.mCustomTabsServiceIsBound = true;
            this.mCustomTabsClient = cVar;
            cVar.g(0L);
            this.mCustomTabsSession = this.mCustomTabsClient.e(null);
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            unbindCustomTabsService();
        }
    }

    public MsalChromeCustomTabManager(Activity activity) {
        if (activity != null) {
            this.mParentActivity = activity;
            this.mChromePackageWithCustomTabSupport = MsalUtils.getChromePackageWithCustomTabSupport(activity.getApplicationContext());
            return;
        }
        throw new IllegalArgumentException("Activity parameter cannot be null");
    }

    private boolean waitForServiceConnectionToEstablish(CountDownLatch countDownLatch) {
        String str = TAG + ":waitForServiceConnectionToEstablish";
        try {
            if (!(!countDownLatch.await(1L, TimeUnit.SECONDS))) {
                return true;
            }
            com.microsoft.identity.common.logging.Logger.warn(str, "Connection to CustomTabs timed out. Skipping warmup.");
            return false;
        } catch (InterruptedException e10) {
            com.microsoft.identity.common.logging.Logger.error(str, "Failed to connect to CustomTabs. Skipping warmup.", e10);
            return false;
        }
    }

    public synchronized void bindCustomTabsService() {
        d.C0028d c0028d;
        if (this.mChromePackageWithCustomTabSupport != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            MsalCustomTabsServiceConnection msalCustomTabsServiceConnection = new MsalCustomTabsServiceConnection(countDownLatch);
            this.mCustomTabsServiceConnection = msalCustomTabsServiceConnection;
            c.a(this.mParentActivity, this.mChromePackageWithCustomTabSupport, msalCustomTabsServiceConnection);
            if (waitForServiceConnectionToEstablish(countDownLatch)) {
                c0028d = new d.C0028d(this.mCustomTabsServiceConnection.getCustomTabsSession());
            } else {
                c0028d = new d.C0028d();
            }
            d a10 = c0028d.o(true).a();
            this.mCustomTabsIntent = a10;
            a10.f1995a.setPackage(this.mChromePackageWithCustomTabSupport);
        }
    }

    public void launchChromeTabOrBrowserForUrl(String str) {
        String str2 = TAG + ":launchChromeTabOrBrowserForUrl";
        if (this.mChromePackageWithCustomTabSupport != null && this.mCustomTabsIntent != null) {
            com.microsoft.identity.common.logging.Logger.info(str2, "ChromeCustomTab support is available, launching chrome tab.");
            this.mCustomTabsIntent.a(this.mParentActivity, Uri.parse(str));
            return;
        }
        com.microsoft.identity.common.logging.Logger.info(str2, "Chrome tab support is not available, launching chrome browser.");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setPackage(MsalUtils.getChromePackage(this.mParentActivity.getApplicationContext()));
        intent.addCategory("android.intent.category.BROWSABLE");
        this.mParentActivity.startActivity(intent);
    }

    public synchronized void unbindCustomTabsService() {
        MsalCustomTabsServiceConnection msalCustomTabsServiceConnection = this.mCustomTabsServiceConnection;
        if (msalCustomTabsServiceConnection != null && msalCustomTabsServiceConnection.getCustomTabsServiceIsBound()) {
            this.mParentActivity.unbindService(this.mCustomTabsServiceConnection);
            this.mCustomTabsServiceConnection.unbindCustomTabsService();
        }
    }

    protected void verifyChromeTabOrBrowser() {
        String str = TAG + ":verifyChromeTabOrBrowser";
        if (this.mChromePackageWithCustomTabSupport == null) {
            com.microsoft.identity.common.logging.Logger.warn(str, "Custom tab is not supported by Chrome.");
        } else if (MsalUtils.getChromePackage(this.mParentActivity.getApplicationContext()) != null) {
        } else {
            com.microsoft.identity.common.logging.Logger.warn(str, "Chrome is not installed.");
            throw new MsalClientException("chrome_not_installed", "Chrome is not installed.");
        }
    }
}
