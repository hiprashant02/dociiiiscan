package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.webkit.ClientCertRequest;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.internal.ui.webview.ISendResultCallback;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public class NfcSmartcardCertBasedAuthChallengeHandler extends AbstractSmartcardCertBasedAuthChallengeHandler<AbstractNfcSmartcardCertBasedAuthManager> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements IDismissCallback {
        final /* synthetic */ AtomicBoolean val$hasCallbackBeenCalled;
        final /* synthetic */ IDisconnectionCallback val$nextInteractionCallback;

        AnonymousClass1(AtomicBoolean atomicBoolean, IDisconnectionCallback iDisconnectionCallback) {
            this.val$hasCallbackBeenCalled = atomicBoolean;
            this.val$nextInteractionCallback = iDisconnectionCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDismissCallback
        public void onDismiss() {
            if (this.val$hasCallbackBeenCalled.compareAndSet(false, true)) {
                NfcSmartcardCertBasedAuthChallengeHandler nfcSmartcardCertBasedAuthChallengeHandler = NfcSmartcardCertBasedAuthChallengeHandler.this;
                ((AbstractNfcSmartcardCertBasedAuthManager) nfcSmartcardCertBasedAuthChallengeHandler.mCbaManager).stopDiscovery(nfcSmartcardCertBasedAuthChallengeHandler.mActivity);
                this.val$nextInteractionCallback.onClosedConnection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements IDisconnectionCallback {
        final /* synthetic */ AtomicBoolean val$hasCallbackBeenCalled;
        final /* synthetic */ IDisconnectionCallback val$nextInteractionCallback;

        AnonymousClass2(AtomicBoolean atomicBoolean, IDisconnectionCallback iDisconnectionCallback) {
            this.val$hasCallbackBeenCalled = atomicBoolean;
            this.val$nextInteractionCallback = iDisconnectionCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
        public void onClosedConnection() {
            if (this.val$hasCallbackBeenCalled.compareAndSet(false, true)) {
                NfcSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.dismissDialog();
                NfcSmartcardCertBasedAuthChallengeHandler nfcSmartcardCertBasedAuthChallengeHandler = NfcSmartcardCertBasedAuthChallengeHandler.this;
                ((AbstractNfcSmartcardCertBasedAuthManager) nfcSmartcardCertBasedAuthChallengeHandler.mCbaManager).stopDiscovery(nfcSmartcardCertBasedAuthChallengeHandler.mActivity);
                this.val$nextInteractionCallback.onClosedConnection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements SmartcardPinDialog.PositiveButtonListener {
        final /* synthetic */ ICertDetails val$certDetails;
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ ClientCertRequest val$request;

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements ICancelCbaCallback {
            AnonymousClass1() {
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ICancelCbaCallback
            public void onCancel() {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                NfcSmartcardCertBasedAuthChallengeHandler.this.getGeneralCancelCbaCallback(anonymousClass3.val$request).onCancel();
                NfcSmartcardCertBasedAuthChallengeHandler nfcSmartcardCertBasedAuthChallengeHandler = NfcSmartcardCertBasedAuthChallengeHandler.this;
                ((AbstractNfcSmartcardCertBasedAuthManager) nfcSmartcardCertBasedAuthChallengeHandler.mCbaManager).stopDiscovery(nfcSmartcardCertBasedAuthChallengeHandler.mActivity);
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements IConnectionCallback {
            final /* synthetic */ char[] val$pin;

            /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3$2$1  reason: invalid class name */
            /* loaded from: classes4.dex */
            class AnonymousClass1 implements IDisconnectionCallback {
                AnonymousClass1() {
                }

                @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
                public void onClosedConnection() {
                    Logger.info(AnonymousClass3.this.val$methodTag, "Device connected via NFC is different from initially connected device.");
                    NfcSmartcardCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure("Device connected via NFC is different from initially connected device.");
                    NfcSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.showErrorDialog(R.string.smartcard_general_error_dialog_title, R.string.smartcard_general_error_dialog_message);
                }
            }

            /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3$2$2  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            class C04362 implements AbstractSmartcardCertBasedAuthManager.ISessionCallback {

                /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$3$2$2$1  reason: invalid class name */
                /* loaded from: classes4.dex */
                class AnonymousClass1 implements IDisconnectionCallback {
                    final /* synthetic */ Exception val$e;

                    AnonymousClass1(Exception exc) {
                        this.val$e = exc;
                    }

                    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
                    public void onClosedConnection() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        NfcSmartcardCertBasedAuthChallengeHandler.this.indicateGeneralException(anonymousClass3.val$methodTag, this.val$e);
                    }
                }

                C04362() {
                }

                @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
                public void onException(Exception exc) {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    NfcSmartcardCertBasedAuthChallengeHandler.this.clearPin(anonymousClass2.val$pin);
                    AnonymousClass3.this.val$request.cancel();
                    NfcSmartcardCertBasedAuthChallengeHandler.this.prepForNextUserInteraction(new AnonymousClass1(exc));
                }

                @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
                public void onGetSession(ISmartcardSession iSmartcardSession) {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    NfcSmartcardCertBasedAuthChallengeHandler.this.tryUsingSmartcardWithPin(anonymousClass2.val$pin, anonymousClass3.val$certDetails, anonymousClass3.val$request, iSmartcardSession);
                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                    NfcSmartcardCertBasedAuthChallengeHandler.this.clearPin(anonymousClass22.val$pin);
                }
            }

            AnonymousClass2(char[] cArr) {
                this.val$pin = cArr;
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IConnectionCallback
            public void onCreateConnection() {
                NfcSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.showSmartcardNfcLoadingDialog();
                if (((AbstractNfcSmartcardCertBasedAuthManager) NfcSmartcardCertBasedAuthChallengeHandler.this.mCbaManager).isDeviceChanged()) {
                    NfcSmartcardCertBasedAuthChallengeHandler.this.clearPin(this.val$pin);
                    AnonymousClass3.this.val$request.cancel();
                    NfcSmartcardCertBasedAuthChallengeHandler.this.prepForNextUserInteraction(new AnonymousClass1());
                    return;
                }
                ((AbstractNfcSmartcardCertBasedAuthManager) NfcSmartcardCertBasedAuthChallengeHandler.this.mCbaManager).requestDeviceSession(new C04362());
            }
        }

        AnonymousClass3(ClientCertRequest clientCertRequest, String str, ICertDetails iCertDetails) {
            this.val$request = clientCertRequest;
            this.val$methodTag = str;
            this.val$certDetails = iCertDetails;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog.PositiveButtonListener
        public void onClick(char[] cArr) {
            NfcSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.showSmartcardNfcPromptDialog(new AnonymousClass1());
            ((AbstractNfcSmartcardCertBasedAuthManager) NfcSmartcardCertBasedAuthChallengeHandler.this.mCbaManager).setConnectionCallback(new AnonymousClass2(cArr));
            NfcSmartcardCertBasedAuthChallengeHandler nfcSmartcardCertBasedAuthChallengeHandler = NfcSmartcardCertBasedAuthChallengeHandler.this;
            ((AbstractNfcSmartcardCertBasedAuthManager) nfcSmartcardCertBasedAuthChallengeHandler.mCbaManager).startDiscovery(nfcSmartcardCertBasedAuthChallengeHandler.mActivity);
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.NfcSmartcardCertBasedAuthChallengeHandler$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements IDisconnectionCallback {
        final /* synthetic */ ISendResultCallback val$callback;

        AnonymousClass4(ISendResultCallback iSendResultCallback) {
            this.val$callback = iSendResultCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
        public void onClosedConnection() {
            this.val$callback.onResultReady();
        }
    }

    public NfcSmartcardCertBasedAuthChallengeHandler(Activity activity, AbstractNfcSmartcardCertBasedAuthManager abstractNfcSmartcardCertBasedAuthManager, IDialogHolder iDialogHolder, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        super(activity, abstractNfcSmartcardCertBasedAuthManager, iDialogHolder, iCertBasedAuthTelemetryHelper, NfcSmartcardCertBasedAuthChallengeHandler.class.getSimpleName());
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void clearAllManagerCallbacks() {
        ((AbstractNfcSmartcardCertBasedAuthManager) this.mCbaManager).clearConnectionCallback();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected SmartcardPinDialog.PositiveButtonListener getSmartcardPinDialogPositiveButtonListener(ICertDetails iCertDetails, ClientCertRequest clientCertRequest) {
        return new AnonymousClass3(clientCertRequest, this.TAG + ":getSmartcardPinDialogPositiveButtonListener", iCertDetails);
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void prepForNextUserInteraction(IDisconnectionCallback iDisconnectionCallback) {
        if (!((AbstractNfcSmartcardCertBasedAuthManager) this.mCbaManager).isDeviceConnected()) {
            iDisconnectionCallback.onClosedConnection();
            return;
        }
        clearAllManagerCallbacks();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.mDialogHolder.showSmartcardRemovalPromptDialog(new AnonymousClass1(atomicBoolean, iDisconnectionCallback));
        ((AbstractNfcSmartcardCertBasedAuthManager) this.mCbaManager).disconnect(new AnonymousClass2(atomicBoolean, iDisconnectionCallback));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    public void promptSmartcardRemovalForResult(ISendResultCallback iSendResultCallback) {
        if (((AbstractNfcSmartcardCertBasedAuthManager) this.mCbaManager).isDeviceConnected()) {
            prepForNextUserInteraction(new AnonymousClass4(iSendResultCallback));
        } else {
            iSendResultCallback.onResultReady();
        }
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void setPinDialogForIncorrectAttempt(ICertDetails iCertDetails, ClientCertRequest clientCertRequest) {
        this.mDialogHolder.showPinDialog(getSmartcardPinDialogPositiveButtonListener(iCertDetails, clientCertRequest), getGeneralCancelCbaCallback(clientCertRequest));
        this.mDialogHolder.setPinDialogErrorMode();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler
    protected void indicateDisconnectionError(String str) {
    }
}
