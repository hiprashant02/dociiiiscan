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
public class CreateGooglePayQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String name;
    EditText qrTypeGooglePayName;
    EditText qrTypeGooglePayUpiId;
    String upiId;

    public CreateGooglePayQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrTypeGooglePayUpiId.addTextChangedListener(new AnonymousClass1());
        this.qrTypeGooglePayName.addTextChangedListener(new AnonymousClass2());
        this.qrTypeGooglePayUpiId.setOnFocusChangeListener(new p(this, view));
        this.qrTypeGooglePayName.setOnFocusChangeListener(new q(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeGooglePayUpiId = (EditText) view.findViewById(R.id.qr_google_pay_type_upi_id);
        this.qrTypeGooglePayName = (EditText) view.findViewById(R.id.qr_google_pay_type_name);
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

    public Boolean validateUpiId() {
        this.upiId = this.qrTypeGooglePayUpiId.getText().toString().trim();
        String trim = this.qrTypeGooglePayName.getText().toString().trim();
        this.name = trim;
        if (!trim.isEmpty() && !this.upiId.isEmpty()) {
            return Boolean.valueOf(Validators.validateUpiId(this.upiId));
        }
        return Boolean.FALSE;
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateUpiId().booleanValue()) {
            return new QRDetail("upi://pay?pa=" + this.upiId + "&pn=" + this.name, "GooglePay", "upi://pay?pa=" + this.upiId + "&pn=" + this.name);
        }
        return null;
    }

    public CreateGooglePayQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateGooglePayQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateGooglePayQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_google_pay_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGooglePayQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateGooglePayQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateGooglePayQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateGooglePayQRCodeLayout.this.validateUpiId().booleanValue()) {
                CreateGooglePayQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateGooglePayQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateGooglePayQRCodeLayout$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 implements TextWatcher {
        AnonymousClass2() {
            CreateGooglePayQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateGooglePayQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateGooglePayQRCodeLayout.this.validateUpiId().booleanValue()) {
                CreateGooglePayQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateGooglePayQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
