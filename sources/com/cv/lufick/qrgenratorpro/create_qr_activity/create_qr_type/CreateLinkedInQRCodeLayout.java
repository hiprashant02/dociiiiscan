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
public class CreateLinkedInQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String linkedInUrl;
    CardView qrLinkedIn;
    EditText qrTypeLinkedInUrl;

    public CreateLinkedInQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrLinkedIn.setOnClickListener(new t(this));
        this.qrTypeLinkedInUrl.addTextChangedListener(new AnonymousClass1());
        this.qrTypeLinkedInUrl.setOnFocusChangeListener(new u(this, view));
    }

    private void initializeView(View view) {
        this.qrTypeLinkedInUrl = (EditText) view.findViewById(R.id.qr_linkedin_type_url);
        this.qrLinkedIn = (CardView) view.findViewById(R.id.qr_linkedin);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view) {
        this.qrLinkedIn.requestFocus();
        ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateLinkedInUrl().booleanValue()) {
            return new QRDetail("url:http://" + this.linkedInUrl, "LinkedIn", this.linkedInUrl);
        }
        return null;
    }

    Boolean validateLinkedInUrl() {
        boolean z10;
        String trim = this.qrTypeLinkedInUrl.getText().toString().trim();
        this.linkedInUrl = trim;
        if (!trim.isEmpty()) {
            if (Validators.isBasicallyValidURI(this.linkedInUrl) && this.linkedInUrl.contains("linkedin.com")) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
        return Boolean.FALSE;
    }

    public CreateLinkedInQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateLinkedInQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateLinkedInQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_linkedin_qr_layout, this);
        initializeView(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateLinkedInQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateLinkedInQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateLinkedInQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateLinkedInQRCodeLayout.this.validateLinkedInUrl().booleanValue()) {
                CreateLinkedInQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateLinkedInQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
