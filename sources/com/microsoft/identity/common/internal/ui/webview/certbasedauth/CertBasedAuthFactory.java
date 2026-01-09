package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.UserChoiceDialog;
import com.microsoft.identity.common.java.opentelemetry.CertBasedAuthChoice;
import com.microsoft.identity.common.java.opentelemetry.CertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
/* loaded from: classes4.dex */
public class CertBasedAuthFactory {
    private static final String NON_APPLICABLE = "N/A";
    private static final String USER_CANCEL_MESSAGE = "User canceled smartcard CBA flow.";
    private final Activity mActivity;
    private final IDialogHolder mDialogHolder;
    private final AbstractNfcSmartcardCertBasedAuthManager mNfcSmartcardCertBasedAuthManager;
    private final AbstractUsbSmartcardCertBasedAuthManager mUsbSmartcardCertBasedAuthManager;

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements UserChoiceDialog.PositiveButtonListener {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$callback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass1(ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper, CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback) {
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
            this.val$callback = certBasedAuthChallengeHandlerCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.UserChoiceDialog.PositiveButtonListener
        public void onClick(int i10) {
            if (i10 == 0) {
                CertBasedAuthFactory.this.mDialogHolder.dismissDialog();
                this.val$telemetryHelper.setUserChoice(CertBasedAuthChoice.ON_DEVICE_CHOICE);
                this.val$callback.onReceived(new OnDeviceCertBasedAuthChallengeHandler(CertBasedAuthFactory.this.mActivity, this.val$telemetryHelper));
                return;
            }
            this.val$telemetryHelper.setUserChoice(CertBasedAuthChoice.SMARTCARD_CHOICE);
            CertBasedAuthFactory.this.setUpForSmartcardCertBasedAuth(this.val$callback, this.val$telemetryHelper);
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements ICancelCbaCallback {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$callback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass2(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
            this.val$callback = certBasedAuthChallengeHandlerCallback;
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ICancelCbaCallback
        public void onCancel() {
            CertBasedAuthFactory.this.onCancelHelper(this.val$callback, this.val$telemetryHelper);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements IDismissCallback {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$callback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass3(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
            this.val$callback = certBasedAuthChallengeHandlerCallback;
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDismissCallback
        public void onDismiss() {
            if (CertBasedAuthFactory.this.mUsbSmartcardCertBasedAuthManager == null || !CertBasedAuthFactory.this.mUsbSmartcardCertBasedAuthManager.isDeviceConnected()) {
                CertBasedAuthFactory.this.showSmartcardPromptDialogAndSetConnectionCallback(this.val$callback, this.val$telemetryHelper);
            } else {
                this.val$callback.onReceived(new UsbSmartcardCertBasedAuthChallengeHandler(CertBasedAuthFactory.this.mActivity, CertBasedAuthFactory.this.mUsbSmartcardCertBasedAuthManager, CertBasedAuthFactory.this.mDialogHolder, this.val$telemetryHelper));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements ICancelCbaCallback {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$challengeHandlerCallback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass4(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
            this.val$challengeHandlerCallback = certBasedAuthChallengeHandlerCallback;
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ICancelCbaCallback
        public void onCancel() {
            if (CertBasedAuthFactory.this.mNfcSmartcardCertBasedAuthManager != null) {
                CertBasedAuthFactory.this.mNfcSmartcardCertBasedAuthManager.stopDiscovery(CertBasedAuthFactory.this.mActivity);
            }
            CertBasedAuthFactory.this.onCancelHelper(this.val$challengeHandlerCallback, this.val$telemetryHelper);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements IConnectionCallback {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$challengeHandlerCallback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass5(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
            this.val$challengeHandlerCallback = certBasedAuthChallengeHandlerCallback;
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IConnectionCallback
        public void onCreateConnection() {
            if (CertBasedAuthFactory.this.mNfcSmartcardCertBasedAuthManager != null) {
                CertBasedAuthFactory.this.mNfcSmartcardCertBasedAuthManager.stopDiscovery(CertBasedAuthFactory.this.mActivity);
                CertBasedAuthFactory.this.clearAllSmartcardConnectionAndDisconnectionCallbacks();
            }
            this.val$challengeHandlerCallback.onReceived(new UsbSmartcardCertBasedAuthChallengeHandler(CertBasedAuthFactory.this.mActivity, CertBasedAuthFactory.this.mUsbSmartcardCertBasedAuthManager, CertBasedAuthFactory.this.mDialogHolder, this.val$telemetryHelper));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass6 implements IConnectionCallback {
        final /* synthetic */ CertBasedAuthChallengeHandlerCallback val$challengeHandlerCallback;
        final /* synthetic */ ICertBasedAuthTelemetryHelper val$telemetryHelper;

        AnonymousClass6(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
            this.val$challengeHandlerCallback = certBasedAuthChallengeHandlerCallback;
            this.val$telemetryHelper = iCertBasedAuthTelemetryHelper;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IConnectionCallback
        public void onCreateConnection() {
            if (CertBasedAuthFactory.this.mUsbSmartcardCertBasedAuthManager != null) {
                CertBasedAuthFactory.this.clearAllSmartcardConnectionAndDisconnectionCallbacks();
            }
            CertBasedAuthFactory.this.mDialogHolder.showSmartcardNfcLoadingDialog();
            this.val$challengeHandlerCallback.onReceived(new NfcSmartcardCertBasedAuthChallengeHandler(CertBasedAuthFactory.this.mActivity, CertBasedAuthFactory.this.mNfcSmartcardCertBasedAuthManager, CertBasedAuthFactory.this.mDialogHolder, this.val$telemetryHelper));
        }
    }

    /* loaded from: classes4.dex */
    public interface CertBasedAuthChallengeHandlerCallback {
        void onReceived(AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler);
    }

    public CertBasedAuthFactory(Activity activity) {
        this.mActivity = activity;
        AbstractUsbSmartcardCertBasedAuthManager createUsbSmartcardCertBasedAuthManager = SmartcardCertBasedAuthManagerFactory.createUsbSmartcardCertBasedAuthManager(activity.getApplicationContext());
        this.mUsbSmartcardCertBasedAuthManager = createUsbSmartcardCertBasedAuthManager;
        this.mNfcSmartcardCertBasedAuthManager = SmartcardCertBasedAuthManagerFactory.createNfcSmartcardCertBasedAuthManager(activity.getApplicationContext());
        this.mDialogHolder = new DialogHolder(activity);
        if (createUsbSmartcardCertBasedAuthManager != null) {
            createUsbSmartcardCertBasedAuthManager.startDiscovery(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCancelHelper(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        this.mDialogHolder.dismissDialog();
        iCertBasedAuthTelemetryHelper.setResultFailure(USER_CANCEL_MESSAGE);
        this.mNfcSmartcardCertBasedAuthManager.clearConnectionCallback();
        this.mUsbSmartcardCertBasedAuthManager.clearConnectionCallback();
        certBasedAuthChallengeHandlerCallback.onReceived(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpForSmartcardCertBasedAuth(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager = this.mUsbSmartcardCertBasedAuthManager;
        if (abstractUsbSmartcardCertBasedAuthManager != null && abstractUsbSmartcardCertBasedAuthManager.isDeviceConnected()) {
            certBasedAuthChallengeHandlerCallback.onReceived(new UsbSmartcardCertBasedAuthChallengeHandler(this.mActivity, this.mUsbSmartcardCertBasedAuthManager, this.mDialogHolder, iCertBasedAuthTelemetryHelper));
            return;
        }
        AbstractNfcSmartcardCertBasedAuthManager abstractNfcSmartcardCertBasedAuthManager = this.mNfcSmartcardCertBasedAuthManager;
        if (abstractNfcSmartcardCertBasedAuthManager != null && abstractNfcSmartcardCertBasedAuthManager.startDiscovery(this.mActivity)) {
            this.mDialogHolder.showSmartcardNfcReminderDialog(new AnonymousClass3(certBasedAuthChallengeHandlerCallback, iCertBasedAuthTelemetryHelper));
        } else {
            showSmartcardPromptDialogAndSetConnectionCallback(certBasedAuthChallengeHandlerCallback, iCertBasedAuthTelemetryHelper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSmartcardPromptDialogAndSetConnectionCallback(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        this.mDialogHolder.showSmartcardPromptDialog(new AnonymousClass4(certBasedAuthChallengeHandlerCallback, iCertBasedAuthTelemetryHelper));
        AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager = this.mUsbSmartcardCertBasedAuthManager;
        if (abstractUsbSmartcardCertBasedAuthManager != null) {
            abstractUsbSmartcardCertBasedAuthManager.setConnectionCallback(new AnonymousClass5(certBasedAuthChallengeHandlerCallback, iCertBasedAuthTelemetryHelper));
        }
        AbstractNfcSmartcardCertBasedAuthManager abstractNfcSmartcardCertBasedAuthManager = this.mNfcSmartcardCertBasedAuthManager;
        if (abstractNfcSmartcardCertBasedAuthManager == null) {
            return;
        }
        abstractNfcSmartcardCertBasedAuthManager.setConnectionCallback(new AnonymousClass6(certBasedAuthChallengeHandlerCallback, iCertBasedAuthTelemetryHelper));
    }

    public void clearAllSmartcardConnectionAndDisconnectionCallbacks() {
        this.mUsbSmartcardCertBasedAuthManager.clearConnectionCallback();
        this.mUsbSmartcardCertBasedAuthManager.clearDisconnectionCallback();
        this.mNfcSmartcardCertBasedAuthManager.clearConnectionCallback();
    }

    public void createCertBasedAuthChallengeHandler(CertBasedAuthChallengeHandlerCallback certBasedAuthChallengeHandlerCallback) {
        CertBasedAuthTelemetryHelper certBasedAuthTelemetryHelper = new CertBasedAuthTelemetryHelper();
        certBasedAuthTelemetryHelper.setUserChoice(CertBasedAuthChoice.NON_APPLICABLE);
        certBasedAuthTelemetryHelper.setCertBasedAuthChallengeHandler(NON_APPLICABLE);
        AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager = this.mUsbSmartcardCertBasedAuthManager;
        if (abstractUsbSmartcardCertBasedAuthManager != null && abstractUsbSmartcardCertBasedAuthManager.isDeviceConnected()) {
            certBasedAuthTelemetryHelper.setUserChoice(CertBasedAuthChoice.SMARTCARD_CHOICE);
            certBasedAuthChallengeHandlerCallback.onReceived(new UsbSmartcardCertBasedAuthChallengeHandler(this.mActivity, this.mUsbSmartcardCertBasedAuthManager, this.mDialogHolder, certBasedAuthTelemetryHelper));
            return;
        }
        this.mDialogHolder.showUserChoiceDialog(new AnonymousClass1(certBasedAuthTelemetryHelper, certBasedAuthChallengeHandlerCallback), new AnonymousClass2(certBasedAuthChallengeHandlerCallback, certBasedAuthTelemetryHelper));
    }

    public void onDestroy() {
        AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager = this.mUsbSmartcardCertBasedAuthManager;
        if (abstractUsbSmartcardCertBasedAuthManager != null) {
            abstractUsbSmartcardCertBasedAuthManager.onDestroy(this.mActivity);
        }
        AbstractNfcSmartcardCertBasedAuthManager abstractNfcSmartcardCertBasedAuthManager = this.mNfcSmartcardCertBasedAuthManager;
        if (abstractNfcSmartcardCertBasedAuthManager != null) {
            abstractNfcSmartcardCertBasedAuthManager.onDestroy(this.mActivity);
        }
    }

    protected CertBasedAuthFactory(Activity activity, AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager, AbstractNfcSmartcardCertBasedAuthManager abstractNfcSmartcardCertBasedAuthManager, IDialogHolder iDialogHolder) {
        this.mActivity = activity;
        this.mUsbSmartcardCertBasedAuthManager = abstractUsbSmartcardCertBasedAuthManager;
        this.mNfcSmartcardCertBasedAuthManager = abstractNfcSmartcardCertBasedAuthManager;
        this.mDialogHolder = iDialogHolder;
    }
}
