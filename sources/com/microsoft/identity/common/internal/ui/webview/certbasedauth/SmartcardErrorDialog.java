package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
/* loaded from: classes4.dex */
public class SmartcardErrorDialog extends SmartcardDialog {
    private final IDismissCallback mDismissCallback;
    private final int mMessageStringResourceId;
    private final int mTitleStringResourceId;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardErrorDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardErrorDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04381 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04381() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardErrorDialog.this.mDismissCallback.onDismiss();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardErrorDialog$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements DialogInterface.OnCancelListener {
            AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SmartcardErrorDialog.this.mDismissCallback.onDismiss();
            }
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c a10 = new c.a(SmartcardErrorDialog.this.mActivity, R.style.ErrorAlertDialogTheme).t(SmartcardErrorDialog.this.mTitleStringResourceId).h(SmartcardErrorDialog.this.mMessageStringResourceId).p(R.string.smartcard_error_dialog_positive_button, new DialogInterface$OnClickListenerC04381()).a();
            a10.setCanceledOnTouchOutside(false);
            a10.setOnCancelListener(new AnonymousClass2());
            SmartcardErrorDialog.this.mDialog = a10;
        }
    }

    public SmartcardErrorDialog(int i10, int i11, IDismissCallback iDismissCallback, Activity activity) {
        super(activity);
        this.mTitleStringResourceId = i10;
        this.mMessageStringResourceId = i11;
        this.mDismissCallback = iDismissCallback;
        createDialog();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    protected void createDialog() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void onUnexpectedUnplug() {
        this.mDismissCallback.onDismiss();
    }
}
