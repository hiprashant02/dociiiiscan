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
public class CreateFacebookQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    String facebookUrl;
    CardView qrFacebook;
    EditText qrTypeFacebookId;

    public CreateFacebookQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrFacebook.setOnClickListener(new k(this));
        this.qrTypeFacebookId.addTextChangedListener(new AnonymousClass1());
        this.qrTypeFacebookId.setOnFocusChangeListener(new l(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeFacebookId = (EditText) view.findViewById(R.id.qr_facebook_type_facebook_id);
        this.qrFacebook = (CardView) view.findViewById(R.id.qr_facebook);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view) {
        this.qrFacebook.requestFocus();
        ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        if (validateFacebookUrl().booleanValue()) {
            return new QRDetail("url:http://" + this.facebookUrl, "Facebook", this.facebookUrl);
        }
        return null;
    }

    Boolean validateFacebookUrl() {
        String trim = this.qrTypeFacebookId.getText().toString().trim();
        this.facebookUrl = trim;
        if (!trim.isEmpty()) {
            if (!this.facebookUrl.contains("facebook.com") && !this.facebookUrl.contains("fb.com")) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Validators.isBasicallyValidURI(this.facebookUrl));
        }
        return Boolean.FALSE;
    }

    public CreateFacebookQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateFacebookQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateFacebookQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        View inflate = View.inflate(context, R.layout.create_facebook_qr_layout, this);
        this.createQRActivity = (CreateQRActivity) context;
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateFacebookQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateFacebookQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateFacebookQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CreateFacebookQRCodeLayout.this.validateFacebookUrl().booleanValue()) {
                CreateFacebookQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateFacebookQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
