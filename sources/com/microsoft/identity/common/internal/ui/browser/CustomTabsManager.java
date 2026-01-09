package com.microsoft.identity.common.internal.ui.browser;

import android.content.ComponentName;
import android.content.Context;
import androidx.browser.customtabs.b;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.e;
import androidx.browser.customtabs.i;
import com.microsoft.identity.common.logging.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes4.dex */
public class CustomTabsManager {
    private static final long CUSTOM_TABS_MAX_CONNECTION_TIMEOUT = 1;
    private static final String TAG = "CustomTabsManager";
    private final WeakReference<Context> mContextRef;
    private d mCustomTabsIntent;
    private boolean mCustomTabsServiceIsBound;
    private e mCustomTabsServiceConnection = new AnonymousClass1();
    private final AtomicReference<c> mCustomTabsClient = new AtomicReference<>();
    private final CountDownLatch mClientLatch = new CountDownLatch(1);

    /* renamed from: com.microsoft.identity.common.internal.ui.browser.CustomTabsManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends e {
        AnonymousClass1() {
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            String className;
            String str = CustomTabsManager.TAG + ":onBindingDied";
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Binding died callback on custom tabs service, there will likely be failures.  Component class that failed: ");
            if (componentName == null) {
                className = "null";
            } else {
                className = componentName.getClassName();
            }
            sb2.append(className);
            Logger.warn(str, sb2.toString());
            super.onBindingDied(componentName);
        }

        @Override // androidx.browser.customtabs.e
        public void onCustomTabsServiceConnected(ComponentName componentName, c cVar) {
            Logger.info(CustomTabsManager.TAG + ":onCustomTabsServiceConnection", "CustomTabsService is connected");
            cVar.g(0L);
            CustomTabsManager.this.mCustomTabsServiceIsBound = true;
            CustomTabsManager.this.mCustomTabsClient.set(cVar);
            CustomTabsManager.this.mClientLatch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            String className;
            String str = CustomTabsManager.TAG + ":onNullBinding";
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Null binding callback on custom tabs service, there will likely be failures. Component class that failed: ");
            if (componentName == null) {
                className = "null";
            } else {
                className = componentName.getClassName();
            }
            sb2.append(className);
            Logger.warn(str, sb2.toString());
            super.onNullBinding(componentName);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.info(CustomTabsManager.TAG + ":onServiceDisconnected", "CustomTabsService is disconnected");
            CustomTabsManager.this.mCustomTabsServiceIsBound = false;
            CustomTabsManager.this.mCustomTabsClient.set(null);
            CustomTabsManager.this.mClientLatch.countDown();
        }
    }

    public CustomTabsManager(Context context) {
        this.mContextRef = new WeakReference<>(context);
    }

    private i createSession(b bVar) {
        String str = TAG + ":createSession";
        c client = getClient();
        if (client == null) {
            Logger.warn(str, "Failed to create custom tabs session with null CustomTabClient.");
            return null;
        }
        i e10 = client.e(bVar);
        if (e10 == null) {
            Logger.warn(str, "Failed to create custom tabs session through custom tabs client.");
        }
        return e10;
    }

    public synchronized boolean bind(Context context, String str) {
        String str2;
        String str3 = TAG + ":bind";
        if (context != null && c.a(context, str, this.mCustomTabsServiceConnection)) {
            d a10 = new d.C0028d(createSession(null)).o(true).a();
            this.mCustomTabsIntent = a10;
            a10.f1995a.setPackage(str);
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to bind custom tabs service ");
        if (context == null) {
            str2 = "because the context was null";
        } else {
            str2 = "because the bind call failed";
        }
        sb2.append(str2);
        Logger.info(str3, sb2.toString());
        this.mClientLatch.countDown();
        return false;
    }

    public c getClient() {
        String str = TAG + ":getClient";
        try {
            this.mClientLatch.await(1L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Logger.info(str, "Interrupted while waiting for browser connection");
            this.mClientLatch.countDown();
        }
        return this.mCustomTabsClient.get();
    }

    public d getCustomTabsIntent() {
        return this.mCustomTabsIntent;
    }

    public synchronized void unbind() {
        String str = TAG + ":unbind";
        Context context = this.mContextRef.get();
        if (context != null && this.mCustomTabsServiceIsBound) {
            try {
                context.unbindService(this.mCustomTabsServiceConnection);
            } catch (Exception e10) {
                Logger.warn(str, "Error unbinding custom tabs service, likely failed to bind or previously died: " + e10.getMessage());
                if (e10 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        this.mCustomTabsServiceIsBound = false;
        this.mCustomTabsClient.set(null);
        Logger.info(str, "CustomTabsService is unbound.");
    }
}
