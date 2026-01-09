package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.Context;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
import com.yubico.yubikit.android.transport.nfc.NfcNotAvailable;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Callable;
import oi.e;
import oi.h;
import oi.j;
import wi.a;
import wi.d;
/* loaded from: classes4.dex */
public class YubiKitNfcSmartcardCertBasedAuthManager extends AbstractNfcSmartcardCertBasedAuthManager {
    private static final String DEVICE_ERROR_MESSAGE = "No NFC device is currently connected.";
    private static final int NFC_TIMEOUT = 5000;
    private static final String TAG = "YubiKitNfcSmartcardCertBasedAuthManager";
    private static final Object sDeviceLock = new Object();
    private h mNfcDevice;
    private final j mNfcYubiKitManager;
    private byte[] mTagId;

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements a<h> {
        final /* synthetic */ String val$methodTag;

        AnonymousClass1(String str) {
            this.val$methodTag = str;
        }

        @Override // wi.a
        public void invoke(h hVar) {
            Logger.info(this.val$methodTag, "A YubiKey device was connected via NFC.");
            YubiKitNfcSmartcardCertBasedAuthManager.this.mNfcDevice = hVar;
            byte[] id2 = YubiKitNfcSmartcardCertBasedAuthManager.this.mNfcDevice.c().getId();
            YubiKitNfcSmartcardCertBasedAuthManager yubiKitNfcSmartcardCertBasedAuthManager = YubiKitNfcSmartcardCertBasedAuthManager.this;
            yubiKitNfcSmartcardCertBasedAuthManager.isDeviceChanged = (yubiKitNfcSmartcardCertBasedAuthManager.mTagId == null || Arrays.equals(YubiKitNfcSmartcardCertBasedAuthManager.this.mTagId, id2)) ? false : true;
            YubiKitNfcSmartcardCertBasedAuthManager.this.mTagId = id2;
            IConnectionCallback iConnectionCallback = YubiKitNfcSmartcardCertBasedAuthManager.this.mConnectionCallback;
            if (iConnectionCallback != null) {
                iConnectionCallback.onCreateConnection();
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements a<d<e, IOException>> {
        final /* synthetic */ AbstractSmartcardCertBasedAuthManager.ISessionCallback val$callback;

        AnonymousClass2(AbstractSmartcardCertBasedAuthManager.ISessionCallback iSessionCallback) {
            this.val$callback = iSessionCallback;
        }

        @Override // wi.a
        public void invoke(d<e, IOException> dVar) {
            try {
                this.val$callback.onGetSession(new YubiKitSmartcardSession(new com.yubico.yubikit.piv.a(dVar.b())));
            } catch (Exception e10) {
                this.val$callback.onException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements a<a<d<com.yubico.yubikit.piv.a, Exception>>> {
        final /* synthetic */ String val$methodTag;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        public class AnonymousClass1 implements a<d<e, IOException>> {
            final /* synthetic */ a val$callback;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$3$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            public class CallableC04451 implements Callable<com.yubico.yubikit.piv.a> {
                final /* synthetic */ d val$value;

                CallableC04451(d dVar) {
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
            public void invoke(d<e, IOException> dVar) {
                this.val$callback.invoke(d.c(new CallableC04451(dVar)));
            }
        }

        AnonymousClass3(String str) {
            this.val$methodTag = str;
        }

        @Override // wi.a
        public void invoke(a<d<com.yubico.yubikit.piv.a, Exception>> aVar) {
            synchronized (YubiKitNfcSmartcardCertBasedAuthManager.sDeviceLock) {
                if (YubiKitNfcSmartcardCertBasedAuthManager.this.isDeviceConnected()) {
                    YubiKitNfcSmartcardCertBasedAuthManager.this.mNfcDevice.j(e.class, new AnonymousClass1(aVar));
                    return;
                }
                Logger.error(this.val$methodTag, YubiKitNfcSmartcardCertBasedAuthManager.DEVICE_ERROR_MESSAGE, null);
                aVar.invoke(d.a(new Exception(YubiKitNfcSmartcardCertBasedAuthManager.DEVICE_ERROR_MESSAGE)));
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.YubiKitNfcSmartcardCertBasedAuthManager$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ IDisconnectionCallback val$callback;
        final /* synthetic */ String val$methodTag;

        AnonymousClass4(String str, IDisconnectionCallback iDisconnectionCallback) {
            this.val$methodTag = str;
            this.val$callback = iDisconnectionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.info(this.val$methodTag, "YubiKey connected via NFC has been disconnected");
            YubiKitNfcSmartcardCertBasedAuthManager.this.mNfcDevice = null;
            this.val$callback.onClosedConnection();
        }
    }

    public YubiKitNfcSmartcardCertBasedAuthManager(Context context) {
        this.mNfcYubiKitManager = new j(context.getApplicationContext(), null);
        this.isDeviceChanged = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractNfcSmartcardCertBasedAuthManager
    public void disconnect(IDisconnectionCallback iDisconnectionCallback) {
        String str = TAG + ":disconnect";
        synchronized (sDeviceLock) {
            h hVar = this.mNfcDevice;
            if (hVar != null) {
                hVar.i(new AnonymousClass4(str, iDisconnectionCallback));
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
            if (this.mNfcDevice != null) {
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
        YubiKeyPivProviderManager.removePivProvider();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void requestDeviceSession(AbstractSmartcardCertBasedAuthManager.ISessionCallback iSessionCallback) {
        String str = TAG + "requestDeviceSession:";
        synchronized (sDeviceLock) {
            if (isDeviceConnected()) {
                this.mNfcDevice.j(e.class, new AnonymousClass2(iSessionCallback));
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
        Logger.info(str, "Starting YubiKey discovery for NFC");
        try {
            this.mNfcYubiKitManager.d(activity, new oi.a().e(5000), new AnonymousClass1(str));
            return false;
        } catch (NfcNotAvailable unused) {
            Logger.info(str, "Device has NFC functionality turned off.");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager
    public void stopDiscovery(Activity activity) {
        Logger.info(TAG + ":stopDiscovery", "Stopping YubiKey discovery for NFC");
        synchronized (sDeviceLock) {
            this.mNfcDevice = null;
            this.mNfcYubiKitManager.c(activity);
        }
    }
}
