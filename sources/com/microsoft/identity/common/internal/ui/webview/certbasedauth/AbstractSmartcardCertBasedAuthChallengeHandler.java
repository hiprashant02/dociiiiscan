package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.webkit.ClientCertRequest;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.internal.ui.webview.ISendResultCallback;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class AbstractSmartcardCertBasedAuthChallengeHandler<T extends AbstractSmartcardCertBasedAuthManager> extends AbstractCertBasedAuthChallengeHandler {
    protected static final String MAX_ATTEMPTS_MESSAGE = "User has reached the maximum failed attempts allowed.";
    protected static final String NO_PIV_CERTS_FOUND_MESSAGE = "No PIV certificates found on smartcard device.";
    protected static final String USER_CANCEL_MESSAGE = "User canceled smartcard CBA flow.";
    protected final String TAG;
    protected final Activity mActivity;
    protected final T mCbaManager;
    protected final IDialogHolder mDialogHolder;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements AbstractSmartcardCertBasedAuthManager.ISessionCallback {
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ ClientCertRequest val$request;

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class C04351 implements IDisconnectionCallback {
            final /* synthetic */ List val$certList;
            final /* synthetic */ int val$pinAttemptsRemaining;

            C04351(int i10, List list) {
                this.val$pinAttemptsRemaining = i10;
                this.val$certList = list;
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
            public void onClosedConnection() {
                if (this.val$pinAttemptsRemaining == 0) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    AbstractSmartcardCertBasedAuthChallengeHandler.this.promptTooManyFailedPinAttempts(anonymousClass1.val$methodTag);
                    AnonymousClass1.this.val$request.cancel();
                } else if (this.val$certList.isEmpty()) {
                    Logger.info(AnonymousClass1.this.val$methodTag, AbstractSmartcardCertBasedAuthChallengeHandler.NO_PIV_CERTS_FOUND_MESSAGE);
                    AbstractSmartcardCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure(AbstractSmartcardCertBasedAuthChallengeHandler.NO_PIV_CERTS_FOUND_MESSAGE);
                    AbstractSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.showErrorDialog(R.string.smartcard_no_cert_dialog_title, R.string.smartcard_no_cert_dialog_message);
                    AnonymousClass1.this.val$request.cancel();
                } else {
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    AbstractSmartcardCertBasedAuthChallengeHandler abstractSmartcardCertBasedAuthChallengeHandler = AbstractSmartcardCertBasedAuthChallengeHandler.this;
                    IDialogHolder iDialogHolder = abstractSmartcardCertBasedAuthChallengeHandler.mDialogHolder;
                    List<ICertDetails> list = this.val$certList;
                    SmartcardCertPickerDialog.PositiveButtonListener smartcardCertPickerDialogPositiveButtonListener = abstractSmartcardCertBasedAuthChallengeHandler.getSmartcardCertPickerDialogPositiveButtonListener(anonymousClass12.val$request);
                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                    iDialogHolder.showCertPickerDialog(list, smartcardCertPickerDialogPositiveButtonListener, AbstractSmartcardCertBasedAuthChallengeHandler.this.getGeneralCancelCbaCallback(anonymousClass13.val$request));
                }
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements IDisconnectionCallback {
            final /* synthetic */ Exception val$e;

            AnonymousClass2(Exception exc) {
                this.val$e = exc;
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
            public void onClosedConnection() {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                AbstractSmartcardCertBasedAuthChallengeHandler.this.indicateGeneralException(anonymousClass1.val$methodTag, this.val$e);
            }
        }

        AnonymousClass1(String str, ClientCertRequest clientCertRequest) {
            this.val$methodTag = str;
            this.val$request = clientCertRequest;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
        public void onException(Exception exc) {
            this.val$request.cancel();
            AbstractSmartcardCertBasedAuthChallengeHandler.this.prepForNextUserInteraction(new AnonymousClass2(exc));
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthManager.ISessionCallback
        public void onGetSession(ISmartcardSession iSmartcardSession) {
            AbstractSmartcardCertBasedAuthChallengeHandler.this.prepForNextUserInteraction(new C04351(iSmartcardSession.getPinAttemptsRemaining(), iSmartcardSession.getCertDetailsList()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements ICancelCbaCallback {
        final /* synthetic */ ClientCertRequest val$request;

        AnonymousClass2(ClientCertRequest clientCertRequest) {
            this.val$request = clientCertRequest;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ICancelCbaCallback
        public void onCancel() {
            AbstractSmartcardCertBasedAuthChallengeHandler.this.mDialogHolder.dismissDialog();
            AbstractSmartcardCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure(AbstractSmartcardCertBasedAuthChallengeHandler.USER_CANCEL_MESSAGE);
            this.val$request.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements SmartcardCertPickerDialog.PositiveButtonListener {
        final /* synthetic */ ClientCertRequest val$request;

        AnonymousClass3(ClientCertRequest clientCertRequest) {
            this.val$request = clientCertRequest;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog.PositiveButtonListener
        public void onClick(ICertDetails iCertDetails) {
            AbstractSmartcardCertBasedAuthChallengeHandler abstractSmartcardCertBasedAuthChallengeHandler = AbstractSmartcardCertBasedAuthChallengeHandler.this;
            abstractSmartcardCertBasedAuthChallengeHandler.mDialogHolder.showPinDialog(abstractSmartcardCertBasedAuthChallengeHandler.getSmartcardPinDialogPositiveButtonListener(iCertDetails, this.val$request), AbstractSmartcardCertBasedAuthChallengeHandler.this.getGeneralCancelCbaCallback(this.val$request));
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements IDisconnectionCallback {
        final /* synthetic */ int val$attemptsRemaining;
        final /* synthetic */ ICertDetails val$certDetails;
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ ClientCertRequest val$request;

        AnonymousClass4(int i10, String str, ClientCertRequest clientCertRequest, ICertDetails iCertDetails) {
            this.val$attemptsRemaining = i10;
            this.val$methodTag = str;
            this.val$request = clientCertRequest;
            this.val$certDetails = iCertDetails;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDisconnectionCallback
        public void onClosedConnection() {
            if (this.val$attemptsRemaining == 0) {
                AbstractSmartcardCertBasedAuthChallengeHandler.this.promptTooManyFailedPinAttempts(this.val$methodTag);
                this.val$request.cancel();
                return;
            }
            AbstractSmartcardCertBasedAuthChallengeHandler.this.setPinDialogForIncorrectAttempt(this.val$certDetails, this.val$request);
        }
    }

    public AbstractSmartcardCertBasedAuthChallengeHandler(Activity activity, T t10, IDialogHolder iDialogHolder, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper, String str) {
        this.TAG = str;
        this.mActivity = activity;
        this.mIsCertBasedAuthProceeding = false;
        this.mCbaManager = t10;
        this.mDialogHolder = iDialogHolder;
        this.mTelemetryHelper = iCertBasedAuthTelemetryHelper;
        iCertBasedAuthTelemetryHelper.setCertBasedAuthChallengeHandler(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SmartcardCertPickerDialog.PositiveButtonListener getSmartcardCertPickerDialogPositiveButtonListener(ClientCertRequest clientCertRequest) {
        return new AnonymousClass3(clientCertRequest);
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractCertBasedAuthChallengeHandler
    public void cleanUp() {
        this.mDialogHolder.dismissDialog();
        clearAllManagerCallbacks();
    }

    protected abstract void clearAllManagerCallbacks();

    /* JADX INFO: Access modifiers changed from: protected */
    public void clearPin(char[] cArr) {
        Arrays.fill(cArr, (char) 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ICancelCbaCallback getGeneralCancelCbaCallback(ClientCertRequest clientCertRequest) {
        return new AnonymousClass2(clientCertRequest);
    }

    protected abstract SmartcardPinDialog.PositiveButtonListener getSmartcardPinDialogPositiveButtonListener(ICertDetails iCertDetails, ClientCertRequest clientCertRequest);

    protected abstract void indicateDisconnectionError(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public void indicateGeneralException(String str, Exception exc) {
        Logger.error(str, exc.getMessage(), exc);
        this.mTelemetryHelper.setResultFailure(exc);
        this.mDialogHolder.showErrorDialog(R.string.smartcard_general_error_dialog_title, R.string.smartcard_general_error_dialog_message);
    }

    protected abstract void prepForNextUserInteraction(IDisconnectionCallback iDisconnectionCallback);

    public abstract void promptSmartcardRemovalForResult(ISendResultCallback iSendResultCallback);

    protected void promptTooManyFailedPinAttempts(String str) {
        Logger.info(str, MAX_ATTEMPTS_MESSAGE);
        this.mTelemetryHelper.setResultFailure(MAX_ATTEMPTS_MESSAGE);
        this.mDialogHolder.showErrorDialog(R.string.smartcard_max_attempt_dialog_title, R.string.smartcard_max_attempt_dialog_message);
    }

    protected abstract void setPinDialogForIncorrectAttempt(ICertDetails iCertDetails, ClientCertRequest clientCertRequest);

    /* JADX INFO: Access modifiers changed from: protected */
    public void tryUsingSmartcardWithPin(char[] cArr, ICertDetails iCertDetails, ClientCertRequest clientCertRequest, ISmartcardSession iSmartcardSession) {
        String str = this.TAG + ":tryUsingSmartcardWithPin";
        if (iSmartcardSession.verifyPin(cArr)) {
            useSmartcardCertForAuth(iCertDetails, cArr, iSmartcardSession, clientCertRequest);
        } else {
            prepForNextUserInteraction(new AnonymousClass4(iSmartcardSession.getPinAttemptsRemaining(), str, clientCertRequest, iCertDetails));
        }
    }

    protected void useSmartcardCertForAuth(ICertDetails iCertDetails, char[] cArr, ISmartcardSession iSmartcardSession, ClientCertRequest clientCertRequest) {
        this.mCbaManager.initBeforeProceedingWithRequest(this.mTelemetryHelper);
        PrivateKey keyForAuth = iSmartcardSession.getKeyForAuth(iCertDetails, cArr);
        X509Certificate[] x509CertificateArr = {iCertDetails.getCertificate()};
        this.mDialogHolder.dismissDialog();
        this.mIsCertBasedAuthProceeding = true;
        clientCertRequest.proceed(keyForAuth, x509CertificateArr);
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.challengehandlers.IChallengeHandler
    public Void processChallenge(ClientCertRequest clientCertRequest) {
        this.mCbaManager.requestDeviceSession(new AnonymousClass1(this.TAG + ":processChallenge", clientCertRequest));
        return null;
    }
}
