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
public class CreatePhonePeQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String name;
    EditText qrTypeName;
    EditText qrTypeUpiId;
    String upiId;

    public CreatePhonePeQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrTypeUpiId.addTextChangedListener(new AnonymousClass1());
        this.qrTypeName.addTextChangedListener(new AnonymousClass2());
        this.qrTypeName.setOnFocusChangeListener(new v(this, view));
        this.qrTypeUpiId.setOnFocusChangeListener(new w(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeUpiId = (EditText) view.findViewById(R.id.qr_phone_pe_type_upi_id);
        this.qrTypeName = (EditText) view.findViewById(R.id.qr_phone_pe_type_name);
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

    private String upiUrl() {
        if (this.upiId.contains("@")) {
            String str = this.upiId;
            this.upiId = str.replaceAll(str.substring(str.indexOf("@")), "");
        }
        return "upi://pay?pa=" + this.upiId + "@ybl&pn=" + this.name;
    }

    public Boolean validateUpiUrl() {
        this.name = this.qrTypeName.getText().toString().trim();
        this.upiId = this.qrTypeUpiId.getText().toString().trim();
        if (!this.name.isEmpty() && !this.upiId.isEmpty()) {
            return Boolean.valueOf(Validators.validateUpiId(this.upiId));
        }
        return Boolean.FALSE;
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateUpiUrl().booleanValue()) {
            return new QRDetail(upiUrl(), "PhonePe", upiUrl());
        }
        return null;
    }

    public CreatePhonePeQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreatePhonePeQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreatePhonePeQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_phone_pe_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreatePhonePeQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreatePhonePeQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreatePhonePeQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreatePhonePeQRCodeLayout.this.validateUpiUrl().booleanValue()) {
                CreatePhonePeQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreatePhonePeQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreatePhonePeQRCodeLayout$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 implements TextWatcher {
        AnonymousClass2() {
            CreatePhonePeQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreatePhonePeQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreatePhonePeQRCodeLayout.this.validateUpiUrl().booleanValue()) {
                CreatePhonePeQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreatePhonePeQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
