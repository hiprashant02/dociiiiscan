package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.webkit.ClientCertRequest;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.internal.ui.webview.ISendResultCallback;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public class UsbSmartcardCertBasedAuthChallengeHandler extends AbstractSmartcardCertBasedAuthChallengeHandler<AbstractUsbSmartcardCertBasedAuthManager> {

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IConnectionCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IConnectionCallback
        public void onCreateConnection() {
            UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.dismissDialog();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements IDisconnectionCallback {
        AnonymousClass2() {
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
        public void onClosedConnection() {
            if (UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.isDialogShowing()) {
                UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.onUnexpectedUnplug();
                if (!UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.isSmartcardRemovalPromptDialogShowing()) {
                    UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.showErrorDialog(R.string.smartcard_early_unplug_dialog_title, R.string.smartcard_early_unplug_dialog_message);
                    Logger.verbose(UsbSmartcardCertBasedAuthChallengeHandler.this.TAG, "Smartcard was disconnected while dialog was still displayed.");
                }
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements SmartcardPinDialog.PositiveButtonListener {
        final /* synthetic */ ICertDetails val$certDetails;
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ ClientCertRequest val$request;

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements AbstractSmartcardCertBasedAuthManager.ISessionCallback {
            final /* synthetic */ char[] val$pin;

            AnonymousClass1(char[] cArr) {
                this.val$pin = cArr;
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
            public void onException(Exception exc) {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                UsbSmartcardCertBasedAuthChallengeHandler.this.indicateGeneralException(anonymousClass3.val$methodTag, exc);
                UsbSmartcardCertBasedAuthChallengeHandler.this.clearAllManagerCallbacks();
                AnonymousClass3.this.val$request.cancel();
                UsbSmartcardCertBasedAuthChallengeHandler.this.clearPin(this.val$pin);
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
            public void onGetSession(ISmartcardSession iSmartcardSession) {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                UsbSmartcardCertBasedAuthChallengeHandler.this.tryUsingSmartcardWithPin(this.val$pin, anonymousClass3.val$certDetails, anonymousClass3.val$request, iSmartcardSession);
                UsbSmartcardCertBasedAuthChallengeHandler.this.clearPin(this.val$pin);
            }
        }

        AnonymousClass3(ICertDetails iCertDetails, ClientCertRequest clientCertRequest, String str) {
            this.val$certDetails = iCertDetails;
            this.val$request = clientCertRequest;
            this.val$methodTag = str;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog.PositiveButtonListener
        public void onClick(char[] cArr) {
            ((AbstractUsbSmartcardCertBasedAuthManager) UsbSmartcardCertBasedAuthChallengeHandler.this.mCbaManager).requestDeviceSession(new AnonymousClass1(cArr));
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements IDisconnectionCallback {
        final /* synthetic */ ISendResultCallback val$callback;

        AnonymousClass4(ISendResultCallback iSendResultCallback) {
            this.val$callback = iSendResultCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
        public void onClosedConnection() {
            UsbSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.dismissDialog();
            this.val$callback.onResultReady();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.UsbSmartcardCertBasedAuthChallengeHandler$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass5 implements IDismissCallback {
        final /* synthetic */ ISendResultCallback val$callback;

        AnonymousClass5(ISendResultCallback iSendResultCallback) {
            this.val$callback = iSendResultCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDismissCallback
        public void onDismiss() {
            this.val$callback.onResultReady();
        }
    }

    public UsbSmartcardCertBasedAuthChallengeHandler(Activity activity, AbstractUsbSmartcardCertBasedAuthManager abstractUsbSmartcardCertBasedAuthManager, IDialogHolder iDialogHolder, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        super(activity, abstractUsbSmartcardCertBasedAuthManager, iDialogHolder, iCertBasedAuthTelemetryHelper, UsbSmartcardCertBasedAuthChallengeHandler.class.getSimpleName());
        ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).setConnectionCallback(new AnonymousClass1());
        ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).setDisconnectionCallback(new AnonymousClass2());
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void clearAllManagerCallbacks() {
        ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).clearConnectionCallback();
        ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).clearDisconnectionCallback();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected SmartcardPinDialog.PositiveButtonListener getSmartcardPinDialogPositiveButtonListener(ICertDetails iCertDetails, ClientCertRequest clientCertRequest) {
        return new AnonymousClass3(iCertDetails, clientCertRequest, this.TAG + ":getSmartcardPinDialogPositiveButtonListener");
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void indicateDisconnectionError(String str) {
        this.mDialogHolder.showErrorDialog(R.string.smartcard_early_unplug_dialog_title, R.string.smartcard_early_unplug_dialog_message);
        Logger.verbose(this.TAG + ":" + str, "Smartcard was disconnected while dialog was still displayed.");
        ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).clearDisconnectionCallback();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void prepForNextUserInteraction(IDisconnectionCallback iDisconnectionCallback) {
        iDisconnectionCallback.onClosedConnection();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    public void promptSmartcardRemovalForResult(ISendResultCallback iSendResultCallback) {
        if (((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).isDeviceConnected() && !((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).isUsbDeviceInitiallyPluggedIn()) {
            ((AbstractUsbSmartcardCertBasedAuthManager) this.mCbaManager).setDisconnectionCallback(new AnonymousClass4(iSendResultCallback));
            this.mDialogHolder.showSmartcardRemovalPromptDialog(new AnonymousClass5(iSendResultCallback));
            return;
        }
        iSendResultCallback.onResultReady();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void setPinDialogForIncorrectAttempt(ICertDetails iCertDetails, ClientCertRequest clientCertRequest) {
        this.mDialogHolder.setPinDialogErrorMode();
    }
}
