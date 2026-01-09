package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_text;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQRActivity;
import com.cv.lufick.qrgenratorpro.edit_qr_activity.EditQrOptions;
/* loaded from: classes2.dex */
public class EditTextQrCodeLayout extends LinearLayout implements EditQrOptions {
    EditQRActivity editQRActivity;
    EditText editQREditText;

    public EditTextQrCodeLayout(Context context) {
        super(context);
    }

    private void addListeners(View view) {
        this.editQREditText.addTextChangedListener(new AnonymousClass1(view));
        this.editQREditText.setOnFocusChangeListener(new a(this, view));
    }

    public /* synthetic */ void lambda$addListeners$0(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.editQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void setText(Context context) {
        String str = ((EditQRActivity) context).textForEditTextQr;
        if (str != null) {
            this.editQREditText.setText(str);
        }
    }

    public EditTextQrCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EditTextQrCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public EditTextQrCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        View inflate = View.inflate(context, R.layout.edit_text_qr_layout, this);
        this.editQRActivity = (EditQRActivity) context;
        this.editQREditText = (EditText) inflate.findViewById(R.id.logo_text_edit_text);
        addListeners(inflate);
        setText(context);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_text.EditTextQrCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        final /* synthetic */ View val$view;

        AnonymousClass1(View view) {
            EditTextQrCodeLayout.this = r1;
            this.val$view = view;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            EditTextQrCodeLayout editTextQrCodeLayout = EditTextQrCodeLayout.this;
            editTextQrCodeLayout.editQRActivity.customizeLogoText(editTextQrCodeLayout.editQREditText.getText().toString().trim(), "#000000");
            if (this.val$view.getContext() != null) {
                ((EditQRActivity) this.val$view.getContext()).textForEditTextQr = charSequence.toString();
            }
            if (EditTextQrCodeLayout.this.editQREditText.getText().toString().length() >= 20) {
                Toast.makeText(EditTextQrCodeLayout.this.editQRActivity, q3.e(R.string.reached_max_character_limit), 0).show();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
