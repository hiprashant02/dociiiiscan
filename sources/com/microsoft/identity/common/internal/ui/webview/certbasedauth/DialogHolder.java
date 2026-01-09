package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardCertPickerDialog;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.UserChoiceDialog;
import java.util.List;
/* loaded from: classes4.dex */
public class DialogHolder implements IDialogHolder {
    private final Activity mActivity;
    private SmartcardDialog mCurrentDialog = null;

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.DialogHolder$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IDismissCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDismissCallback
        public void onDismiss() {
            DialogHolder.this.dismissDialog();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.DialogHolder$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements IDismissCallback {
        final /* synthetic */ IDismissCallback val$dismissCallback;

        AnonymousClass2(IDismissCallback iDismissCallback) {
            this.val$dismissCallback = iDismissCallback;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDismissCallback
        public void onDismiss() {
            DialogHolder.this.dismissDialog();
            IDismissCallback iDismissCallback = this.val$dismissCallback;
            if (iDismissCallback != null) {
                iDismissCallback.onDismiss();
            }
        }
    }

    public DialogHolder(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void dismissDialog() {
        showDialog(null);
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized boolean isDialogShowing() {
        boolean z10;
        if (this.mCurrentDialog != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized boolean isSmartcardRemovalPromptDialogShowing() {
        return this.mCurrentDialog instanceof SmartcardRemovalPromptDialog;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void onUnexpectedUnplug() {
        SmartcardDialog smartcardDialog = this.mCurrentDialog;
        if (smartcardDialog != null) {
            smartcardDialog.onUnexpectedUnplug();
        }
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void setPinDialogErrorMode() {
        SmartcardDialog smartcardDialog = this.mCurrentDialog;
        if (smartcardDialog instanceof SmartcardPinDialog) {
            ((SmartcardPinDialog) smartcardDialog).setErrorMode();
        }
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showCertPickerDialog(List<ICertDetails> list, SmartcardCertPickerDialog.PositiveButtonListener positiveButtonListener, ICancelCbaCallback iCancelCbaCallback) {
        showDialog(new SmartcardCertPickerDialog(list, positiveButtonListener, iCancelCbaCallback, this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showDialog(SmartcardDialog smartcardDialog) {
        SmartcardDialog smartcardDialog2 = this.mCurrentDialog;
        if (smartcardDialog2 != null) {
            smartcardDialog2.dismiss();
        }
        this.mCurrentDialog = smartcardDialog;
        if (smartcardDialog != null) {
            smartcardDialog.show();
        }
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showErrorDialog(int i10, int i11) {
        showDialog(new SmartcardErrorDialog(i10, i11, new AnonymousClass1(), this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showPinDialog(SmartcardPinDialog.PositiveButtonListener positiveButtonListener, ICancelCbaCallback iCancelCbaCallback) {
        showDialog(new SmartcardPinDialog(positiveButtonListener, iCancelCbaCallback, this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showSmartcardNfcLoadingDialog() {
        showDialog(new SmartcardNfcLoadingDialog(this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showSmartcardNfcPromptDialog(ICancelCbaCallback iCancelCbaCallback) {
        showDialog(new SmartcardNfcPromptDialog(iCancelCbaCallback, this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showSmartcardNfcReminderDialog(IDismissCallback iDismissCallback) {
        showDialog(new SmartcardNfcReminderDialog(iDismissCallback, this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showSmartcardPromptDialog(ICancelCbaCallback iCancelCbaCallback) {
        showDialog(new SmartcardPromptDialog(iCancelCbaCallback, this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showSmartcardRemovalPromptDialog(IDismissCallback iDismissCallback) {
        showDialog(new SmartcardRemovalPromptDialog(new AnonymousClass2(iDismissCallback), this.mActivity));
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.IDialogHolder
    public synchronized void showUserChoiceDialog(UserChoiceDialog.PositiveButtonListener positiveButtonListener, ICancelCbaCallback iCancelCbaCallback) {
        showDialog(new UserChoiceDialog(positiveButtonListener, iCancelCbaCallback, this.mActivity));
    }
}
