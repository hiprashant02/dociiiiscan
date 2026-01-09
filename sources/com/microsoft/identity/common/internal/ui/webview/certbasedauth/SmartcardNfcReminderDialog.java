package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
/* loaded from: classes4.dex */
public class SmartcardNfcReminderDialog extends SmartcardDialog {
    private final IDismissCallback mDismissCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardNfcReminderDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardNfcReminderDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04401 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04401() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardNfcReminderDialog.this.mDismissCallback.onDismiss();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardNfcReminderDialog$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements DialogInterface.OnCancelListener {
            AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SmartcardNfcReminderDialog.this.mDismissCallback.onDismiss();
            }
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c a10 = new c.a(SmartcardNfcReminderDialog.this.mActivity, R.style.UserChoiceAlertDialogTheme).t(R.string.smartcard_nfc_reminder_dialog_title).h(R.string.smartcard_nfc_reminder_dialog_message).p(R.string.smartcard_nfc_reminder_dialog_positive_button, new DialogInterface$OnClickListenerC04401()).a();
            a10.setCanceledOnTouchOutside(false);
            a10.setOnCancelListener(new AnonymousClass2());
            SmartcardNfcReminderDialog.this.mDialog = a10;
        }
    }

    public SmartcardNfcReminderDialog(IDismissCallback iDismissCallback, Activity activity) {
        super(activity);
        this.mDismissCallback = iDismissCallback;
        createDialog();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    void createDialog() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void onUnexpectedUnplug() {
    }
}
