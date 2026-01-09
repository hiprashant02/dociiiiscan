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
/* loaded from: classes2.dex */
public class CreateInstagramQRCodeLayout extends LinearLayout implements QRGeneratorLayout {
    CreateQRActivity createQRActivity;
    CardView qrInstagram;
    EditText qrTypeInstagramId;

    public CreateInstagramQRCodeLayout(Context context) {
        super(context);
    }

    private void addListenerToViews(View view) {
        this.qrInstagram.setOnClickListener(new r(this));
        this.qrTypeInstagramId.addTextChangedListener(new AnonymousClass1());
        this.qrTypeInstagramId.setOnFocusChangeListener(new s(this, view));
    }

    private void initializeViews(View view) {
        this.qrTypeInstagramId = (EditText) view.findViewById(R.id.qr_instagram_type_instagram_id);
        this.qrInstagram = (CardView) view.findViewById(R.id.qr_instagram);
        this.createQRActivity.inVisible();
    }

    public /* synthetic */ void lambda$addListenerToViews$0(View view) {
        this.qrInstagram.requestFocus();
        ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    public /* synthetic */ void lambda$addListenerToViews$1(View view, View view2, boolean z10) {
        if (!z10) {
            ((InputMethodManager) this.createQRActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.cv.lufick.qrgenratorpro.create_qr_activity.QRGeneratorLayout
    public QRDetail createQr() {
        String str = "https://www.instagram.com/" + this.qrTypeInstagramId.getText().toString() + "/";
        return new QRDetail(str, "Instagram", str);
    }

    public CreateInstagramQRCodeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreateInstagramQRCodeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CreateInstagramQRCodeLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.createQRActivity = (CreateQRActivity) context;
        View inflate = View.inflate(context, R.layout.create_instagram_qr_layout, this);
        initializeViews(inflate);
        addListenerToViews(inflate);
    }

    /* renamed from: com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type.CreateInstagramQRCodeLayout$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements TextWatcher {
        AnonymousClass1() {
            CreateInstagramQRCodeLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CreateInstagramQRCodeLayout.this.createQRActivity.inVisible();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (charSequence.length() > 0) {
                CreateInstagramQRCodeLayout.this.createQRActivity.visible();
            } else {
                CreateInstagramQRCodeLayout.this.createQRActivity.inVisible();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
