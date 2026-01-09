package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.microsoft.identity.common.R;
/* loaded from: classes4.dex */
public class SmartcardRemovalPromptDialog extends SmartcardDialog {
    private final IDismissCallback mDismissCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardRemovalPromptDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardRemovalPromptDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04441 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04441() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardRemovalPromptDialog.this.mDismissCallback.onDismiss();
            }
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog create = new AlertDialog.Builder(SmartcardRemovalPromptDialog.this.mActivity, R.style.TitleOnlyAlertDialogTheme).setTitle(R.string.smartcard_removal_prompt_dialog_title).setPositiveButton(R.string.smartcard_removal_prompt_dialog_positive_button, new DialogInterface$OnClickListenerC04441()).create();
            create.setCanceledOnTouchOutside(false);
            SmartcardRemovalPromptDialog.this.mDialog = create;
        }
    }

    public SmartcardRemovalPromptDialog(IDismissCallback iDismissCallback, Activity activity) {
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
        this.mDismissCallback.onDismiss();
    }
}
