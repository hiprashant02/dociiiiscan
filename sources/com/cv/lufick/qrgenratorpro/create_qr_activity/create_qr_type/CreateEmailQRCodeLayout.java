package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRDetail;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.Validators;
/* loaded from: classes2.dex */
public class CreateEmailQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String email;
    String emailContent;
    String emailSubject;
    EditText qrTypeEmail;
    EditText qrTypeEmailContent;
    EditText qrTypeEmailSubject;

    public CreateEmailQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrTypeEmail.addTextChangedListener(new AnonymousClass1());
        this.qrTypeEmailContent.addTextChangedListener(new AnonymousClass2());
        this.qrTypeEmail.setOnFocusChangeListener(new h(this, view));
        this.qrTypeEmailContent.setOnFocusChangeListener(new i(this, view));
        this.qrTypeEmailSubject.setOnFocusChangeListener(new j(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeEmail = (EditText) view.findViewById(R.id.qr_type_email);
        this.qrTypeEmailContent = (EditText) view.findViewById(R.id.qr_type_email_content);
        this.qrTypeEmailSubject = (EditText) view.findViewById(R.id.qr_type_email_subject);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public /* synthetic */ void lambda$addListenerToViews$2(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateEmail().booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("mailto:");
            sb2.append(this.email);
            sb2.append("?subject=");
            if (!this.emailSubject.isEmpty()) {
                sb2.append(this.qrTypeEmailSubject.getText().toString());
            }
            sb2.append("&body=");
            sb2.append(this.emailContent);
            String sb3 = sb2.toString();
            return new QRDetail(sb3, "E-mail", "E-mail: " + this.email);
        }
        return null;
    }

    Boolean validateEmail() {
        this.email = this.qrTypeEmail.getText().toString();
        this.emailContent = this.qrTypeEmailContent.getText().toString();
        this.emailSubject = this.qrTypeEmailSubject.getText().toString();
        if (!this.emailContent.isEmpty() && !this.email.isEmpty()) {
            return Validators.validateEmail(this.email);
        }
        return Boolean.FALSE;
    }

    public CreateEmailQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateEmailQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateEmailQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_email_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateEmailQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateEmailQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateEmailQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateEmailQRCodeLayout.this.validateEmail().booleanValue()) {
                CreateEmailQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateEmailQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateEmailQRCodeLayout$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 implements TextWatcher {
        AnonymousClass2() {
            CreateEmailQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateEmailQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateEmailQRCodeLayout.this.validateEmail().booleanValue()) {
                CreateEmailQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateEmailQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
