package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
import java.io.IOException;
import java.util.concurrent.Callable;
import pi.f;
import pi.h;
import qi.g;
import wi.a;
import wi.d;
/* loaded from: classes4.dex */
public class YubiKitUsbSmartcardCertBasedAuthManager extends AbstractUsbSmartcardCertBasedAuthManager {
    private static final String DEVICE_ERROR_MESSAGE = "No USB device is currently connected.";
    private static final String TAG = "YubiKitUsbSmartcardCertBasedAuthManager";
    public static final int YUBICO_VENDOR_ID = 4176;
    private static final Object sDeviceLock = new Object();
    private f mUsbDevice;
    private final h mUsbYubiKeyManager;

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements a<f> {
        final /* synthetic */ String val$methodTag;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC04461 implements Runnable {
            RunnableC04461() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Logger.info(AnonymousClass1.this.val$methodTag, "A YubiKey device was disconnected via USB.");
                synchronized (YubiKitUsbSmartcardCertBasedAuthManager.sDeviceLock) {
                    YubiKitUsbSmartcardCertBasedAuthManager.this.mUsbDevice = null;
                }
                YubiKeyPivProviderManager.removePivProvider();
                IDisconnectionCallback iDisconnectionCallback = YubiKitUsbSmartcardCertBasedAuthManager.this.mDisconnectionCallback;
                if (iDisconnectionCallback != null) {
                    iDisconnectionCallback.onClosedConnection();
                }
            }
        }

        AnonymousClass1(String str) {
            this.val$methodTag = str;
        }

        @Override // wi.a
        public void invoke(f fVar) {
            Logger.info(this.val$methodTag, "A YubiKey device was connected via USB.");
            synchronized (YubiKitUsbSmartcardCertBasedAuthManager.sDeviceLock) {
                YubiKitUsbSmartcardCertBasedAuthManager.this.mUsbDevice = fVar;
                IConnectionCallback iConnectionCallback = YubiKitUsbSmartcardCertBasedAuthManager.this.mConnectionCallback;
                if (iConnectionCallback != null) {
                    iConnectionCallback.onCreateConnection();
                }
                YubiKitUsbSmartcardCertBasedAuthManager.this.mUsbDevice.v(new RunnableC04461());
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements a<d<g, IOException>> {
        final /* synthetic */ AbstractSmartcardCertBasedAuthManager.ISessionCallback val$callback;

        AnonymousClass2(AbstractSmartcardCertBasedAuthManager.ISessionCallback iSessionCallback) {
            this.val$callback = iSessionCallback;
        }

        @Override // wi.a
        public void invoke(d<g, IOException> dVar) {
            try {
                this.val$callback.onGetSession(new YubiKitSmartcardSession(new com.yubico.yubikit.piv.a(dVar.b())));
            } catch (Exception e10) {
                this.val$callback.onException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements a<a<d<com.yubico.yubikit.piv.a, Exception>>> {
        final /* synthetic */ String val$methodTag;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        public class AnonymousClass1 implements a<d<g, IOException>> {
            final /* synthetic */ a val$callback;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitUsbSmartcardCertBasedAuthManager$3$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            public class CallableC04471 implements Callable<com.yubico.yubikit.piv.a> {
                final /* synthetic */ d val$value;

                CallableC04471(d dVar) {
                    this.val$value = dVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public com.yubico.yubikit.piv.a call() {
                    return new com.yubico.yubikit.piv.a((vi.d) this.val$value.b());
                }
            }

            AnonymousClass1(a aVar) {
                this.val$callback = aVar;
            }

            @Override // wi.a
            public void invoke(d<g, IOException> dVar) {
                this.val$callback.invoke(d.c(new CallableC04471(dVar)));
            }
        }

        AnonymousClass3(String str) {
            this.val$methodTag = str;
        }

        @Override // wi.a
        public void invoke(a<d<com.yubico.yubikit.piv.a, Exception>> aVar) {
            synchronized (YubiKitUsbSmartcardCertBasedAuthManager.sDeviceLock) {
                if (YubiKitUsbSmartcardCertBasedAuthManager.this.isDeviceConnected()) {
                    YubiKitUsbSmartcardCertBasedAuthManager.this.mUsbDevice.u(g.class, new AnonymousClass1(aVar));
                    return;
                }
                Logger.error(this.val$methodTag, YubiKitUsbSmartcardCertBasedAuthManager.DEVICE_ERROR_MESSAGE, null);
                aVar.invoke(d.a(new Exception(YubiKitUsbSmartcardCertBasedAuthManager.DEVICE_ERROR_MESSAGE)));
            }
        }
    }

    public YubiKitUsbSmartcardCertBasedAuthManager(Context context) {
        this.mUsbYubiKeyManager = new h(context.getApplicationContext());
        for (UsbDevice usbDevice : ((UsbManager) context.getSystemService("usb")).getDeviceList().values()) {
            if (usbDevice.getVendorId() == 4176) {
                Logger.verbose(TAG, "A YubiKey device is plugged-in upon manager start-up.");
                this.mUsbDeviceInitiallyPluggedIn = true;
                return;
            }
        }
    }

    a<a<d<com.yubico.yubikit.piv.a, Exception>>> getPivProviderCallback() {
        return new AnonymousClass3(TAG + "getPivProviderCallback:");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void initBeforeProceedingWithRequest(ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        YubiKeyPivProviderManager.addPivProvider(iCertBasedAuthTelemetryHelper, getPivProviderCallback());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public boolean isDeviceConnected() {
        boolean z10;
        synchronized (sDeviceLock) {
            if (this.mUsbDevice != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void onDestroy(Activity activity) {
        stopDiscovery(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void requestDeviceSession(AbstractSmartcardCertBasedAuthManager.ISessionCallback iSessionCallback) {
        String str = TAG + "requestDeviceSession:";
        synchronized (sDeviceLock) {
            if (isDeviceConnected()) {
                this.mUsbDevice.u(g.class, new AnonymousClass2(iSessionCallback));
                return;
            }
            Logger.error(str, DEVICE_ERROR_MESSAGE, null);
            iSessionCallback.onException(new Exception());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public boolean startDiscovery(Activity activity) {
        String str = TAG + ":startDiscovery";
        Logger.info(str, "Starting YubiKey discovery for USB");
        this.mUsbYubiKeyManager.e(new pi.a(), new AnonymousClass1(str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void stopDiscovery(Activity activity) {
        Logger.info(TAG + ":stopDiscovery", "Stopping YubiKey discovery for USB");
        synchronized (sDeviceLock) {
            this.mUsbDevice = null;
            this.mUsbYubiKeyManager.d();
        }
    }
}
