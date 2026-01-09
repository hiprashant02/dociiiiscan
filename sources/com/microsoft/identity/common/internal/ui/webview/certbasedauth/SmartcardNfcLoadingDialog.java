package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
/* loaded from: classes4.dex */
public class SmartcardNfcLoadingDialog extends SmartcardDialog {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardNfcLoadingDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c a10 = new c.a(SmartcardNfcLoadingDialog.this.mActivity, R.style.UserChoiceAlertDialogTheme).t(R.string.smartcard_nfc_loading_dialog_title).h(R.string.smartcard_nfc_loading_dialog_message).v(SmartcardNfcLoadingDialog.this.mActivity.getLayoutInflater().inflate(R.layout.nfc_loading_layout, (ViewGroup) null)).a();
            a10.setCanceledOnTouchOutside(false);
            SmartcardNfcLoadingDialog.this.mDialog = a10;
        }
    }

    public SmartcardNfcLoadingDialog(Activity activity) {
        super(activity);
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
