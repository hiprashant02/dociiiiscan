package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.c;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SmartcardPinDialog extends SmartcardDialog {
    private static final String TAG = "SmartcardPinDialog";
    private final ICancelCbaCallback mCancelCbaCallback;
    private View mPinLayout;
    private final PositiveButtonListener mPositiveButtonListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class DialogInterface$OnClickListenerC04411 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC04411() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                SmartcardPinDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$1$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass2 implements DialogInterface.OnCancelListener {
            AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                SmartcardPinDialog.this.mCancelCbaCallback.onCancel();
            }
        }

        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartcardPinDialog smartcardPinDialog = SmartcardPinDialog.this;
            smartcardPinDialog.mPinLayout = smartcardPinDialog.mActivity.getLayoutInflater().inflate(R.layout.pin_textview_layout, (ViewGroup) null);
            c a10 = new c.a(SmartcardPinDialog.this.mActivity, R.style.CertAlertDialogTheme).t(R.string.smartcard_pin_dialog_title).h(R.string.smartcard_pin_dialog_message).v(SmartcardPinDialog.this.mPinLayout).p(R.string.smartcard_pin_dialog_positive_button, null).k(R.string.smartcard_pin_dialog_negative_button, new DialogInterface$OnClickListenerC04411()).a();
            a10.setCanceledOnTouchOutside(false);
            a10.setOnCancelListener(new AnonymousClass2());
            SmartcardPinDialog.this.mDialog = a10;
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EditText editText = (EditText) SmartcardPinDialog.this.mPinLayout.findViewById(R.id.pinEditText);
            editText.getText().clear();
            editText.setBackgroundTintList(ColorStateList.valueOf(SmartcardPinDialog.this.mActivity.getResources().getColor(R.color.dialogErrorText)));
            ((TextView) SmartcardPinDialog.this.mPinLayout.findViewById(R.id.errorTextView)).setText(R.string.smartcard_pin_dialog_error_message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((TextView) SmartcardPinDialog.this.mPinLayout.findViewById(R.id.errorTextView)).setText("");
            ((EditText) SmartcardPinDialog.this.mPinLayout.findViewById(R.id.pinEditText)).setBackgroundTintList(ColorStateList.valueOf(SmartcardPinDialog.this.mActivity.getResources().getColor(R.color.dialogPinEditText)));
        }
    }

    /* loaded from: classes4.dex */
    public interface PositiveButtonListener {
        void onClick(@NonNull char[] cArr);
    }

    public SmartcardPinDialog(@NonNull PositiveButtonListener positiveButtonListener, @NonNull ICancelCbaCallback iCancelCbaCallback, @NonNull Activity activity) {
        super(activity);
        if (positiveButtonListener != null) {
            if (iCancelCbaCallback != null) {
                if (activity != null) {
                    this.mPositiveButtonListener = positiveButtonListener;
                    this.mCancelCbaCallback = iCancelCbaCallback;
                    createDialog();
                    return;
                }
                throw new NullPointerException("activity is marked non-null but is null");
            }
            throw new NullPointerException("cancelCbaCallback is marked non-null but is null");
        }
        throw new NullPointerException("positiveButtonListener is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    protected void createDialog() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void onUnexpectedUnplug() {
        this.mCancelCbaCallback.onCancel();
    }

    public void resetErrorMode() {
        this.mActivity.runOnUiThread(new AnonymousClass4());
    }

    public void setErrorMode() {
        this.mActivity.runOnUiThread(new AnonymousClass3());
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog
    public void show() {
        this.mActivity.runOnUiThread(new AnonymousClass2(TAG + ":show"));
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ String val$methodTag;

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$2$2  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class View$OnClickListenerC04422 implements View.OnClickListener {
            final /* synthetic */ EditText val$pinEditText;

            View$OnClickListenerC04422(EditText editText) {
                this.val$pinEditText = editText;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                char[] cArr = new char[this.val$pinEditText.length()];
                this.val$pinEditText.getText().getChars(0, this.val$pinEditText.length(), cArr, 0);
                SmartcardPinDialog.this.mPositiveButtonListener.onClick(cArr);
            }
        }

        AnonymousClass2(String str) {
            this.val$methodTag = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartcardPinDialog.this.mDialog.show();
            EditText editText = (EditText) SmartcardPinDialog.this.mPinLayout.findViewById(R.id.pinEditText);
            if (editText == null) {
                SmartcardPinDialog.this.mCancelCbaCallback.onCancel();
                Logger.error(this.val$methodTag, "Error while retrieving dialog EditText component.", null);
                return;
            }
            editText.addTextChangedListener(new AnonymousClass1());
            ((c) SmartcardPinDialog.this.mDialog).c(-1).setOnClickListener(new View$OnClickListenerC04422(editText));
        }

        /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardPinDialog$2$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements TextWatcher {
            AnonymousClass1() {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (i10 == 0) {
                    SmartcardPinDialog.this.resetErrorMode();
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }
    }
}
