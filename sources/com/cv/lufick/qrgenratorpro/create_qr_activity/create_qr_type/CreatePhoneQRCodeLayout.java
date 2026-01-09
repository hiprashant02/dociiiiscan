package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.create_qr_activity.CreateQRActivity;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRDetail;
import com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout;
import com.cv.lufick.qrgenratorpro.create_qr_activity.Validators;
/* loaded from: classes2.dex */
public class CreatePhoneQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String phone;
    CardView qrPhone;
    EditText qrTypePhone;

    public CreatePhoneQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrPhone.setOnClickListener(new x(this));
        this.qrTypePhone.addTextChangedListener(new AnonymousClass1());
        this.qrTypePhone.setOnFocusChangeListener(new y(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypePhone = (EditText) view.findViewById(R.id.qr_type_phone_phone);
        this.qrPhone = (CardView) view.findViewById(R.id.qr_phone);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view) {
        this.qrPhone.requestFocus();
        ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validatePhone().booleanValue()) {
            return new QRDetail("tel:" + Validators.filterNumber(this.phone), "Phone", Validators.filterNumber(this.phone));
        }
        return null;
    }

    Boolean validatePhone() {
        String obj = this.qrTypePhone.getText().toString();
        this.phone = obj;
        if (!obj.isEmpty()) {
            return Boolean.valueOf(Validators.isPhoneNumberValid(this.phone));
        }
        return Boolean.FALSE;
    }

    public CreatePhoneQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreatePhoneQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreatePhoneQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_phone_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreatePhoneQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreatePhoneQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreatePhoneQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreatePhoneQRCodeLayout.this.validatePhone().booleanValue()) {
                CreatePhoneQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreatePhoneQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
