package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SmartcardPromptDialog extends SmartcardDialog {
    private final ICancelCbaCallback mCancelCbaCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPromptDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPromptDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04431 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04431() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardPromptDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPromptDialog$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements DialogInterface.OnCancelListener {
            AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SmartcardPromptDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c a10 = new c.a(SmartcardPromptDialog.this.mActivity, R.style.UserChoiceAlertDialogTheme).t(R.string.smartcard_prompt_dialog_title).h(R.string.smartcard_prompt_dialog_message).k(R.string.smartcard_prompt_dialog_negative_button, new DialogInterface$OnClickListenerC04431()).a();
            a10.setCanceledOnTouchOutside(false);
            a10.setOnCancelListener(new AnonymousClass2());
            SmartcardPromptDialog.this.mDialog = a10;
        }
    }

    public SmartcardPromptDialog(@NonNull ICancelCbaCallback iCancelCbaCallback, @NonNull Activity activity) {
        super(activity);
        if (iCancelCbaCallback != null) {
            if (activity != null) {
                this.mCancelCbaCallback = iCancelCbaCallback;
                createDialog();
                return;
            }
            throw new NullPointerException("activity is marked non-null but is null");
        }
        throw new NullPointerException("cancelCbaCallback is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    void createDialog() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void onUnexpectedUnplug() {
        this.mCancelCbaCallback.onCancel();
    }
}
